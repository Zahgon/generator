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

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import static org.mybatis.generator.internal.util.StringUtility.escapeStringForKotlin;
import java.util.Optional;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.JavaToKotlinTypeConverter;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.runtime.JavaMethodParts;
import org.mybatis.generator.runtime.KotlinFunctionParts;

public class GeneratedKeyAnnotationUtility {

    //$NON-NLS-1$
    private static final String OPTIONS_IMPORT = "org.apache.ibatis.annotations.Options";

    //$NON-NLS-1$
    private static final String SELECT_KEY_IMPORT = "org.apache.ibatis.annotations.SelectKey";

    private static final String OPTIONS_TEMPLATE = //$NON-NLS-1$
    "@Options(useGeneratedKeys=true, keyProperty=\"%s\", keyColumn=\"%s\")";

    private static final String JAVA_SELECT_KEY_TEMPLATE = //$NON-NLS-1$
    "@SelectKey(statement=\"%s\", keyProperty=\"%s\", before=%s, resultType=%s.class)";

    private static final String KOTLIN_SELECT_KEY_TEMPLATE = //$NON-NLS-1$
    "@SelectKey(statement=[\"%s\"], keyProperty=\"%s\", before=%s, resultType=%s::class)";

    public static Optional<JavaMethodParts> getLegacyJavaGeneratedKeyAnnotation(IntrospectedTable introspectedTable, GeneratedKey gk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<JavaMethodParts> getJavaMultiRowGeneratedKeyAnnotation(IntrospectedTable introspectedTable, GeneratedKey gk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<JavaMethodParts> getJavaSingleRowGeneratedKeyAnnotation(IntrospectedTable introspectedTable, GeneratedKey gk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static JavaMethodParts calculateJavaSelectKeyAnnotation(Prefix prefix, IntrospectedColumn introspectedColumn, GeneratedKey gk) {
        JavaMethodParts.Builder builder = new JavaMethodParts.Builder();
        builder.withImport(new FullyQualifiedJavaType(SELECT_KEY_IMPORT));
        FullyQualifiedJavaType fqjt = introspectedColumn.getFullyQualifiedJavaType();
        String annotation = String.format(JAVA_SELECT_KEY_TEMPLATE, gk.getRuntimeSqlStatement(), prefix.value() + introspectedColumn.getJavaProperty(), !gk.isIdentity(), fqjt.getShortName());
        builder.withAnnotation(annotation);
        return builder.build();
    }

    private static JavaMethodParts calculateJavaOptionsAnnotation(Prefix prefix, IntrospectedColumn introspectedColumn) {
        JavaMethodParts.Builder builder = new JavaMethodParts.Builder();
        builder.withImport(new FullyQualifiedJavaType(OPTIONS_IMPORT));
        String annotation = String.format(OPTIONS_TEMPLATE, prefix.value() + introspectedColumn.getJavaProperty(), escapeStringForJava(introspectedColumn.getActualColumnName()));
        builder.withAnnotation(annotation);
        return builder.build();
    }

    public static Optional<KotlinFunctionParts> getKotlinMultiRowGeneratedKeyAnnotation(IntrospectedTable introspectedTable, GeneratedKey gk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<KotlinFunctionParts> getKotlinSingleRowGeneratedKeyAnnotation(IntrospectedTable introspectedTable, GeneratedKey gk) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static KotlinFunctionParts calculateKotlinOptionsAnnotation(Prefix prefix, IntrospectedColumn introspectedColumn) {
        KotlinFunctionParts.Builder builder = new KotlinFunctionParts.Builder();
        builder.withImport(OPTIONS_IMPORT);
        String annotation = String.format(OPTIONS_TEMPLATE, prefix.value() + introspectedColumn.getJavaProperty(), escapeStringForKotlin(introspectedColumn.getActualColumnName()));
        builder.withAnnotation(annotation);
        return builder.build();
    }

    private enum Prefix {

        //$NON-NLS-1$
        LEGACY(""),
        //$NON-NLS-1$
        DSQL_SINGLE_ROW("row."),
        //$NON-NLS-1$
        DSQL_MULTI_ROW("records.");

        private final String value;

        Prefix(String value) {
            this.value = value;
        }

        public String value() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
