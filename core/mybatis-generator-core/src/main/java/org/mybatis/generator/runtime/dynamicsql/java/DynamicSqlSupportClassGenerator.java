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
package org.mybatis.generator.runtime.dynamicsql.java;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForJava;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getEscapedColumnName;
import java.util.List;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.codegen.AbstractGenerator;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.util.JavaBeansUtil;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.internal.util.messages.Messages;

public class DynamicSqlSupportClassGenerator extends AbstractGenerator {

    private final boolean useSnakeCase;

    private DynamicSqlSupportClassGenerator(Builder builder) {
        super(builder);
        useSnakeCase = introspectedTable.findTableOrClientGeneratorPropertyAsBoolean(PropertyRegistry.ANY_USE_SNAKE_CASE_IDENTIFIERS);
    }

    public TopLevelClass generate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private TopLevelClass buildBasicClass() {
        TopLevelClass topLevelClass = new TopLevelClass(introspectedTable.getMyBatisDynamicSqlSupportType());
        topLevelClass.setVisibility(JavaVisibility.PUBLIC);
        topLevelClass.setFinal(true);
        //$NON-NLS-1$
        topLevelClass.addImportedType(new FullyQualifiedJavaType("org.mybatis.dynamic.sql.SqlColumn"));
        topLevelClass.addImportedType(//$NON-NLS-1$
        new FullyQualifiedJavaType("org.mybatis.dynamic.sql.AliasableSqlTable"));
        //$NON-NLS-1$
        topLevelClass.addImportedType(new FullyQualifiedJavaType("java.sql.JDBCType"));
        return topLevelClass;
    }

    private InnerClass buildInnerTableClass(TopLevelClass topLevelClass) {
        FullyQualifiedJavaType fqjt = new FullyQualifiedJavaType(introspectedTable.getMyBatisDynamicSQLTableObjectName());
        InnerClass innerClass = new InnerClass(fqjt.getShortName());
        innerClass.setVisibility(JavaVisibility.PUBLIC);
        innerClass.setStatic(true);
        innerClass.setFinal(true);
        innerClass.setSuperClass(new FullyQualifiedJavaType(//$NON-NLS-1$
        "org.mybatis.dynamic.sql.AliasableSqlTable<" + fqjt.getShortName() + //$NON-NLS-1$
        ">"));
        Method method = new Method(fqjt.getShortName());
        method.setVisibility(JavaVisibility.PUBLIC);
        method.setConstructor(true);
        method.addBodyLine(//$NON-NLS-1$
        "super(\"" + escapeStringForJava(introspectedTable.getFullyQualifiedTableNameAtRuntime()) + "\", " + fqjt.getShortName() + //$NON-NLS-1$ //$NON-NLS-2$
        "::new" + //$NON-NLS-1$
        ");");
        innerClass.addMethod(method);
        commentGenerator.addClassAnnotation(innerClass, introspectedTable, topLevelClass.getImportedTypes());
        return innerClass;
    }

    private Field calculateTableDefinition(TopLevelClass topLevelClass) {
        FullyQualifiedJavaType fqjt = new FullyQualifiedJavaType(introspectedTable.getMyBatisDynamicSQLTableObjectName());
        String fieldName = JavaBeansUtil.getValidPropertyName(introspectedTable.getMyBatisDynamicSQLTableObjectName());
        if (useSnakeCase) {
            fieldName = StringUtility.convertCamelCaseToSnakeCase(fieldName);
        }
        Field field = new Field(fieldName, fqjt);
        commentGenerator.addFieldAnnotation(field, introspectedTable, topLevelClass.getImportedTypes());
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setStatic(true);
        field.setFinal(true);
        String initializationString = //$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "new %s()", escapeStringForJava(introspectedTable.getMyBatisDynamicSQLTableObjectName()));
        field.setInitializationString(initializationString);
        return field;
    }

    private void handleColumn(TopLevelClass topLevelClass, InnerClass innerClass, IntrospectedColumn column, String tableFieldName) {
        topLevelClass.addImportedType(column.getFullyQualifiedJavaType());
        FullyQualifiedJavaType javaType;
        if (column.getFullyQualifiedJavaType().isPrimitive()) {
            javaType = column.getFullyQualifiedJavaType().getPrimitiveTypeWrapper();
        } else {
            javaType = column.getFullyQualifiedJavaType();
        }
        FullyQualifiedJavaType fieldType = calculateFieldType(javaType);
        String fieldName = column.getJavaProperty();
        if (useSnakeCase) {
            fieldName = StringUtility.convertCamelCaseToSnakeCase(fieldName);
        }
        if (fieldName.equals(tableFieldName)) {
            // name collision, skip the shortcut field
            warnings.add(//$NON-NLS-1$
            Messages.//$NON-NLS-1$
            getString(//$NON-NLS-1$
            "Warning.29", fieldName, topLevelClass.getType().getFullyQualifiedName()));
        } else {
            // shortcut field
            Field field = new Field(fieldName, fieldType);
            field.setVisibility(JavaVisibility.PUBLIC);
            field.setStatic(true);
            field.setFinal(true);
            //$NON-NLS-1$
            field.setInitializationString(tableFieldName + "." + fieldName);
            commentGenerator.addFieldAnnotation(field, introspectedTable, column, topLevelClass.getImportedTypes());
            topLevelClass.addField(field);
        }
        // inner class field
        Field field = new Field(fieldName, fieldType);
        field.setVisibility(JavaVisibility.PUBLIC);
        field.setFinal(true);
        field.setInitializationString(calculateInnerInitializationString(column, javaType));
        innerClass.addField(field);
    }

    private FullyQualifiedJavaType calculateFieldType(FullyQualifiedJavaType javaType) {
        //$NON-NLS-1$
        return new FullyQualifiedJavaType(String.format("SqlColumn<%s>", javaType.getShortName()));
    }

    private String calculateInnerInitializationString(IntrospectedColumn column, FullyQualifiedJavaType javaType) {
        StringBuilder initializationString = new StringBuilder();
        initializationString.append(//$NON-NLS-1$ //$NON-NLS-2$
        String.//$NON-NLS-1$ //$NON-NLS-2$
        format(//$NON-NLS-1$ //$NON-NLS-2$
        "column(\"%s\", JDBCType.%s", escapeStringForJava(getEscapedColumnName(column)), column.getJdbcTypeName()));
        column.getTypeHandler().ifPresentOrElse(//$NON-NLS-1$
        th -> initializationString.append(String.format(", \"%s\")", th)), () -> initializationString.append(')'));
        if (StringUtility.isTrue(column.getProperties().getProperty(PropertyRegistry.COLUMN_OVERRIDE_FORCE_JAVA_TYPE))) {
            //$NON-NLS-1$
            initializationString.append(".withJavaType(");
            initializationString.append(javaType.getShortName());
            //$NON-NLS-1$
            initializationString.append(".class)");
        }
        //$NON-NLS-1$
        initializationString.append(".withJavaProperty(\"");
        initializationString.append(column.getJavaProperty());
        //$NON-NLS-1$
        initializationString.append("\")");
        return initializationString.toString();
    }

    public static class Builder extends AbstractGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public DynamicSqlSupportClassGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
