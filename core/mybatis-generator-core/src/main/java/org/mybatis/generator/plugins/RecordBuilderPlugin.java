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
package org.mybatis.generator.plugins;

import java.util.List;
import java.util.stream.Collectors;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.Parameter;
import org.mybatis.generator.api.dom.java.TopLevelRecord;

public class RecordBuilderPlugin extends BaseRecordPlugin {

    //$NON-NLS-1$
    private static final FullyQualifiedJavaType BUILDER_TYPE = new FullyQualifiedJavaType("Builder");

    public RecordBuilderPlugin() {
        //$NON-NLS-1$
        super("skipRecordBuilderPlugin");
    }

    @Override
    protected void execute(TopLevelRecord topLevelRecord, IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Method generateNewBuilderMethod() {
        //$NON-NLS-1$
        Method method = new Method("newBuilder");
        method.setStatic(true);
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setReturnType(BUILDER_TYPE);
        //$NON-NLS-1$
        method.addBodyLine("return new Builder();");
        return method;
    }

    private InnerClass generateBuilderClass(IntrospectedTable table, List<IntrospectedColumn> columns, boolean jspecifyEnabled) {
        InnerClass innerClass = new InnerClass(BUILDER_TYPE);
        innerClass.setStatic(true);
        innerClass.setVisibility(JavaVisibility.PUBLIC);
        for (IntrospectedColumn column : columns) {
            innerClass.addField(generateBuilderField(column, jspecifyEnabled));
            innerClass.addMethod(generateBuilderMethod(column));
        }
        innerClass.addMethod(generateBuildMethod(table, columns, jspecifyEnabled));
        return innerClass;
    }

    private Field generateBuilderField(IntrospectedColumn column, boolean jspecifyEnabled) {
        Field field = new Field(column.getJavaProperty(), column.getFullyQualifiedJavaType());
        if (jspecifyEnabled && !column.getFullyQualifiedJavaType().isPrimitive()) {
            field.addAnnotation(JSpecifyPlugin.NULLABLE_ANNOTATION);
        }
        field.setVisibility(JavaVisibility.PRIVATE);
        return field;
    }

    private Method generateBuilderMethod(IntrospectedColumn column) {
        Method method = new Method(column.getJavaProperty());
        method.setReturnType(BUILDER_TYPE);
        method.setVisibility(JavaVisibility.PUBLIC);
        method.addParameter(new Parameter(column.getFullyQualifiedJavaType(), column.getJavaProperty()));
        method.addBodyLine(//$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "this.%s = %s;", //$NON-NLS-1$
        column.getJavaProperty(), column.getJavaProperty()));
        //$NON-NLS-1$
        method.addBodyLine("return this;");
        return method;
    }

    private Method generateBuildMethod(IntrospectedTable table, List<IntrospectedColumn> columns, boolean jspecifyEnabled) {
        FullyQualifiedJavaType returnType = new FullyQualifiedJavaType(table.getBaseRecordType());
        //$NON-NLS-1$
        Method method = new Method("build");
        method.setReturnType(returnType);
        method.setVisibility(JavaVisibility.PUBLIC);
        method.addBodyLine(calculateReturnNewLine(columns, returnType, jspecifyEnabled));
        return method;
    }

    private String calculateReturnNewLine(List<IntrospectedColumn> columns, FullyQualifiedJavaType returnType, boolean jspecifyEnabled) {
        //$NON-NLS-1$ //$NON-NLS-2$
        String prefix = "return new " + returnType.getShortName() + "(";
        return columns.stream().map(c -> calculateParameter(c, jspecifyEnabled)).collect(//$NON-NLS-1$ //$NON-NLS-2$
        Collectors.joining(", ", prefix, ");"));
    }

    private String calculateParameter(IntrospectedColumn column, boolean jspecifyEnabled) {
        if (column.isNullable() || !jspecifyEnabled) {
            return column.getJavaProperty();
        } else {
            //$NON-NLS-1$ //$NON-NLS-2$
            return "Objects.requireNonNull(" + column.getJavaProperty() + ")";
        }
    }
}
