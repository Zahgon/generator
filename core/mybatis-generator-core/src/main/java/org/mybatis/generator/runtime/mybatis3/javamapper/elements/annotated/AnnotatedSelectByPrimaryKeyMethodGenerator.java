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
package org.mybatis.generator.runtime.mybatis3.javamapper.elements.annotated;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.runtime.JavaMethodParts;
import org.mybatis.generator.runtime.mybatis3.javamapper.elements.SelectByPrimaryKeyMethodGenerator;

public class AnnotatedSelectByPrimaryKeyMethodGenerator extends SelectByPrimaryKeyMethodGenerator {

    private final boolean useResultMapIfAvailable;

    protected AnnotatedSelectByPrimaryKeyMethodGenerator(AnnotatedBuilder builder) {
        super(builder);
        this.useResultMapIfAvailable = builder.useResultMapIfAvailable;
    }

    @Override
    protected JavaMethodParts extraMethodParts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void addAnnotations(JavaMethodParts.Builder builder) {
        builder.withAnnotations(buildInitialSelectAnnotationStrings());
        String annotation = indenter.javaIndent(1) + //$NON-NLS-1$
        "\"from " + escapeStringForJava(introspectedTable.getAliasedFullyQualifiedRuntimeTableName()) + //$NON-NLS-1$
        "\",";
        builder.withAnnotation(annotation);
        builder.withAnnotations(buildByPrimaryKeyWhereClause());
        //$NON-NLS-1$
        builder.withAnnotation("})");
        if (useResultMapAnnotation()) {
            builder.withAnnotation(getResultMapAnnotation());
        } else {
            builder.withAnnotations(getAnnotatedResultAnnotations(true));
        }
    }

    private boolean useResultMapAnnotation() {
        return useResultMapIfAvailable && (introspectedTable.getRules().generateBaseResultMap() || introspectedTable.getRules().generateResultMapWithBLOBs());
    }

    private String getResultMapAnnotation() {
        return //$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "@ResultMap(\"%s.%s\")", introspectedTable.getMyBatis3SqlMapNamespace(), introspectedTable.getRules().generateResultMapWithBLOBs() ? introspectedTable.getResultMapWithBLOBsId() : introspectedTable.getBaseResultMapId());
    }

    private void addImports(JavaMethodParts.Builder builder) {
        //$NON-NLS-1$
        builder.withImport(new FullyQualifiedJavaType("org.apache.ibatis.annotations.Select"));
        if (useResultMapAnnotation()) {
            //$NON-NLS-1$
            builder.withImport(new FullyQualifiedJavaType("org.apache.ibatis.annotations.ResultMap"));
        } else {
            builder.withImports(getAnnotatedSelectImports());
            for (IntrospectedColumn introspectedColumn : introspectedTable.getNonPrimaryKeyColumns()) {
                builder.withImports(getAnnotatedResultImports(introspectedColumn));
            }
        }
    }

    public static class AnnotatedBuilder extends SelectByPrimaryKeyMethodGenerator.AbstractBuilder<AnnotatedBuilder> {

        private boolean useResultMapIfAvailable;

        public AnnotatedBuilder useResultMapIfAvailable(boolean useResultMapIfAvailable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected AnnotatedBuilder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public AnnotatedSelectByPrimaryKeyMethodGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
