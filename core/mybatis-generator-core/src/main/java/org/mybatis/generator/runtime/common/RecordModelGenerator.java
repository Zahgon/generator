/*
 *    Copyright 2006-2026 the original author or authors.
 *
 *    Licensed under the Apache License, Version 2.0 (the "License");
 *    you may not use this file except in compliance with the License.
 *    You may obtain a copy of the License at
 *
 *       https://www.apache.org/licenses/LICENSE-2.0
 *
 *    Unless required by applicable law or agreed to in writing, software
 *    distributed under the License is distributed on an "AS IS" BASIS,
 *    WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *    See the License for the specific language governing permissions and
 *    limitations under the License.
 */
package org.mybatis.generator.runtime.common;

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.api.dom.java.TopLevelRecord;
import org.mybatis.generator.codegen.AbstractJavaGenerator;

/**
 * This model generator builds a record-based model.
 * Records are inherently immutable and constructor-based, so specifying those attributes will have no effect.
 *
 * @author Jeff Butler
 */
public class RecordModelGenerator extends AbstractJavaGenerator {

    private final boolean includeNonBlobsConstructor;

    public RecordModelGenerator(Builder builder) {
        super(builder);
        includeNonBlobsConstructor = builder.includeNonBlobsConstructor;
    }

    @Override
    public List<CompilationUnit> getCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addParameters(TopLevelRecord topLevelRecord) {
        for (IntrospectedColumn introspectedColumn : introspectedTable.getAllColumns()) {
            FullyQualifiedJavaType parameterType = introspectedColumn.getFullyQualifiedJavaType();
            topLevelRecord.addImportedType(parameterType);
            topLevelRecord.addParameter(new Parameter(parameterType, introspectedColumn.getJavaProperty()));
        }
    }

    private void addNonBlobsConstructor(String methodName, TopLevelRecord topLevelRecord) {
        Method method = new Method(methodName);
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setConstructor(true);
        for (IntrospectedColumn introspectedColumn : introspectedTable.getAllColumns()) {
            if (!introspectedColumn.isBLOBColumn()) {
                FullyQualifiedJavaType parameterType = introspectedColumn.getFullyQualifiedJavaType();
                method.addParameter(new Parameter(parameterType, introspectedColumn.getJavaProperty()));
            }
        }
        method.addBodyLine(calculateNonBlobsConstructorBodyLine());
        commentGenerator.addGeneralMethodAnnotation(method, introspectedTable, topLevelRecord.getImportedTypes());
        topLevelRecord.addMethod(method);
    }

    private String calculateNonBlobsConstructorBodyLine() {
        return introspectedTable.getAllColumns().stream().map(introspectedColumn -> {
            if (introspectedColumn.isBLOBColumn()) {
                //$NON-NLS-1$
                return "null";
            } else {
                return introspectedColumn.getJavaProperty();
            }
        }).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        Collectors.joining(", ", "this(", ");"));
    }

    public static class Builder extends AbstractJavaGeneratorBuilder<Builder> {

        private boolean includeNonBlobsConstructor;

        public Builder includeNonBlobsConstructor(boolean includeNonBlobsConstructor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public RecordModelGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
