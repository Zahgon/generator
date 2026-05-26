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
package org.mybatis.generator.runtime.dynamicsql.kotlin;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForKotlin;
import static org.mybatis.generator.runtime.mybatis3.MyBatis3FormattingUtilities.getEscapedColumnName;
import java.util.List;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.JavaToKotlinTypeConverter;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinProperty;
import org.mybatis.generator.api.dom.kotlin.KotlinType;
import org.mybatis.generator.codegen.AbstractGenerator;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.util.JavaBeansUtil;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.internal.util.messages.Messages;

public class KotlinDynamicSqlSupportClassGenerator extends AbstractGenerator {

    private final KotlinFile kotlinFile;

    private final KotlinType innerClass;

    private final KotlinType outerObject;

    private final KotlinProperty tableProperty;

    private final boolean useSnakeCase;

    public KotlinDynamicSqlSupportClassGenerator(Builder builder) {
        super(builder);
        useSnakeCase = introspectedTable.findTableOrClientGeneratorPropertyAsBoolean(PropertyRegistry.ANY_USE_SNAKE_CASE_IDENTIFIERS);
        FullyQualifiedJavaType type = new FullyQualifiedJavaType(introspectedTable.getMyBatisDynamicSqlSupportType());
        kotlinFile = buildBasicFile(type);
        outerObject = buildOuterObject(kotlinFile, type);
        tableProperty = calculateTableProperty();
        outerObject.addNamedItem(tableProperty);
        innerClass = buildInnerClass();
        List<IntrospectedColumn> columns = introspectedTable.getAllColumns();
        for (IntrospectedColumn column : columns) {
            handleColumn(kotlinFile, outerObject, innerClass, getTablePropertyName(), column);
        }
        outerObject.addNamedItem(innerClass);
    }

    public KotlinFile getKotlinFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTablePropertyName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinType getInnerClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinType getOuterObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTablePropertyImport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSupportObjectImport() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KotlinFile buildBasicFile(FullyQualifiedJavaType type) {
        KotlinFile kf = new KotlinFile(type.getShortNameWithoutTypeArguments());
        kf.setPackage(type.getPackageName());
        commentGenerator.addFileComment(kf);
        return kf;
    }

    private KotlinType buildOuterObject(KotlinFile kotlinFile, FullyQualifiedJavaType type) {
        KotlinType answer = KotlinType.newObject(type.getShortNameWithoutTypeArguments()).build();
        //$NON-NLS-1$
        kotlinFile.addImport("org.mybatis.dynamic.sql.AliasableSqlTable");
        //$NON-NLS-1$
        kotlinFile.addImport("org.mybatis.dynamic.sql.util.kotlin.elements.column");
        //$NON-NLS-1$
        kotlinFile.addImport("java.sql.JDBCType");
        kotlinFile.addNamedItem(answer);
        return answer;
    }

    private KotlinType buildInnerClass() {
        String domainObjectName = introspectedTable.getMyBatisDynamicSQLTableObjectName();
        return KotlinType.newClass(domainObjectName).withSuperType(//$NON-NLS-1$ //$NON-NLS-2$
        "AliasableSqlTable<" + domainObjectName + ">(\"" + escapeStringForKotlin(introspectedTable.getFullyQualifiedTableNameAtRuntime()) + "\", ::" + //$NON-NLS-1$
        domainObjectName + //$NON-NLS-1$
        ")").build();
    }

    private KotlinProperty calculateTableProperty() {
        String tableType = introspectedTable.getMyBatisDynamicSQLTableObjectName();
        String fieldName = JavaBeansUtil.getValidPropertyName(introspectedTable.getMyBatisDynamicSQLTableObjectName());
        if (useSnakeCase) {
            fieldName = StringUtility.convertCamelCaseToSnakeCase(fieldName);
        }
        return KotlinProperty.newVal(fieldName).withInitializationString(//$NON-NLS-1$
        tableType + "()").build();
    }

    private void handleColumn(KotlinFile kotlinFile, KotlinType outerObject, KotlinType innerClass, String tableFieldName, IntrospectedColumn column) {
        FullyQualifiedKotlinType kt = JavaToKotlinTypeConverter.convert(column.getFullyQualifiedJavaType());
        kotlinFile.addImports(kt.getImportList());
        String fieldName = column.getJavaProperty();
        if (useSnakeCase) {
            fieldName = StringUtility.convertCamelCaseToSnakeCase(fieldName);
        }
        // outer object
        if (fieldName.equals(tableFieldName)) {
            // name collision, skip the shortcut field
            warnings.add(//$NON-NLS-1$
            Messages.//$NON-NLS-1$
            getString(//$NON-NLS-1$
            "Warning.29", fieldName, getSupportObjectImport()));
        } else {
            KotlinProperty prop = KotlinProperty.newVal(fieldName).withInitializationString(tableFieldName + "." + fieldName).build();
            outerObject.addNamedItem(prop);
        }
        // inner class
        KotlinProperty property = KotlinProperty.newVal(fieldName).withInitializationString(calculateInnerInitializationString(column, kt)).build();
        innerClass.addNamedItem(property);
    }

    private String calculateInnerInitializationString(IntrospectedColumn column, FullyQualifiedKotlinType kt) {
        StringBuilder initializationString = new StringBuilder();
        initializationString.append(//$NON-NLS-1$
        String.//$NON-NLS-1$
        format(//$NON-NLS-1$
        "column<%s>(name = \"%s\", jdbcType = JDBCType.%s", kt.getShortNameWithTypeArguments(), escapeStringForKotlin(getEscapedColumnName(column)), column.getJdbcTypeName()));
        column.getTypeHandler().ifPresent(//$NON-NLS-1$
        th -> initializationString.append(String.format(", typeHandler = \"%s\"", th)));
        if (StringUtility.isTrue(column.getProperties().getProperty(PropertyRegistry.COLUMN_OVERRIDE_FORCE_JAVA_TYPE))) {
            initializationString.append(//$NON-NLS-1$
            String.format(", javaType = %s::class", kt.getShortNameWithoutTypeArguments()));
        }
        initializationString.append(//$NON-NLS-1$
        String.format(", javaProperty = \"%s\"", column.getJavaProperty()));
        //$NON-NLS-1$
        initializationString.append(')');
        return initializationString.toString();
    }

    public static class Builder extends AbstractGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinDynamicSqlSupportClassGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
