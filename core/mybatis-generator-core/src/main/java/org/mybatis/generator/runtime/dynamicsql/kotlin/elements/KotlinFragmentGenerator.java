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
package org.mybatis.generator.runtime.dynamicsql.kotlin.elements;

import static org.mybatis.generator.internal.util.StringUtility.escapeStringForKotlin;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.JavaToKotlinTypeConverter;
import org.mybatis.generator.api.dom.kotlin.KotlinArg;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.runtime.KotlinFunctionParts;
import org.mybatis.generator.runtime.dynamicsql.kotlin.KotlinDynamicSqlSupportClassGenerator;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;

public class KotlinFragmentGenerator {

    private final IntrospectedTable introspectedTable;

    private final String resultMapId;

    private final String supportObjectImport;

    private final String tableFieldName;

    private final boolean useSnakeCase;

    private KotlinFragmentGenerator(Builder builder) {
        introspectedTable = Objects.requireNonNull(builder.introspectedTable);
        resultMapId = Objects.requireNonNull(builder.resultMapId);
        supportObjectImport = Objects.requireNonNull(builder.supportObjectImport);
        tableFieldName = Objects.requireNonNull(builder.tableFieldName);
        useSnakeCase = introspectedTable.findTableOrClientGeneratorPropertyAsBoolean(PropertyRegistry.ANY_USE_SNAKE_CASE_IDENTIFIERS);
    }

    public KotlinFunctionParts getPrimaryKeyWhereClauseAndParameters(boolean forUpdate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String singleColumnWhere(String columName, String property) {
        return //$NON-NLS-1$
        Indenter.kotlinIndent(1) + "where { " + composeIsEqualTo(columName, property) + //$NON-NLS-1$
        " }";
    }

    private String multiColumnWhere(String columName, String property) {
        //$NON-NLS-1$
        return Indenter.kotlinIndent(2) + composeIsEqualTo(columName, property);
    }

    private String multiColumnAnd(String columName, String property) {
        return //$NON-NLS-1$
        Indenter.kotlinIndent(2) + "and { " + composeIsEqualTo(columName, property) + //$NON-NLS-1$
        " }";
    }

    private String composeIsEqualTo(String columName, String property) {
        //$NON-NLS-1$
        return columName + " isEqualTo " + property;
    }

    public KotlinFunctionParts getAnnotatedArgs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getArgAnnotation(Set<String> imports, IntrospectedColumn introspectedColumn, boolean idColumn) {
        StringBuilder sb = new StringBuilder();
        //$NON-NLS-1$
        sb.append("@Arg(column=\"");
        sb.append(escapeStringForKotlin(introspectedColumn.getActualColumnName()));
        //$NON-NLS-1$
        sb.append("\"");
        introspectedColumn.getTypeHandler().ifPresent(th -> {
            imports.add(th);
            //$NON-NLS-1$
            sb.append(", typeHandler=");
            sb.append(new FullyQualifiedKotlinType(th).getShortNameWithoutTypeArguments());
            //$NON-NLS-1$
            sb.append("::class");
        });
        //$NON-NLS-1$
        sb.append(", jdbcType=JdbcType.");
        sb.append(introspectedColumn.getJdbcTypeName());
        FullyQualifiedKotlinType kt = JavaToKotlinTypeConverter.convert(introspectedColumn.getFullyQualifiedJavaType());
        imports.addAll(kt.getImportList());
        if (introspectedTable.generateKotlinV1Model() || introspectedColumn.isNullable() || introspectedColumn.isIdentity()) {
            //$NON-NLS-1$
            sb.append(", javaType=");
            sb.append(calculateNullableTypeForArgAnnotation(kt));
            //$NON-NLS-1$
            sb.append("::class");
        } else {
            //$NON-NLS-1$
            sb.append(", javaType=");
            sb.append(kt.getShortNameWithoutTypeArguments());
            //$NON-NLS-1$
            sb.append("::class");
        }
        if (idColumn) {
            //$NON-NLS-1$
            sb.append(", id=true");
        }
        sb.append(')');
        return sb.toString();
    }

    /**
     * Calculates the javaType for a constructor arg annotation. Kotlin nullable primitive types
     * map to the Java wrapper types, but all except <code>Int</code> have the same name as their
     * Java counterparts. MyBatis will get confused if we use the Kotlin type because, for example
     * <code>kotlin.Long</code> will map to Java's primitive <code>long</code>. In a constructor
     * mapping, the types must match exactly. So, for example, a <code>kotlin.Long?</code> needs
     * to map to a <code>java.lang.Long</code>.
     *
     * @param kt the Kotlin type
     * @return the type string for a constructor arg annotation
     */
    private String calculateNullableTypeForArgAnnotation(FullyQualifiedKotlinType kt) {
        return switch(kt.getShortNameWithoutTypeArguments()) {
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Int" ->
                "Integer";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Long" ->
                "java.lang.Long";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Short" ->
                "java.lang.Short";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Byte" ->
                "java.lang.Byte";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Float" ->
                "java.lang.Float";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Double" ->
                "java.lang.Double";
            //$NON-NLS-1$ //$NON-NLS-2$
            case "Boolean" ->
                "java.lang.Boolean";
            default ->
                kt.getShortNameWithoutTypeArguments();
        };
    }

    public KotlinFunctionParts getSetEqualLinesForUpdateStatement(List<IntrospectedColumn> columnList, boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinFunctionParts getSetEqualWhenPresentLinesForUpdateStatement(List<IntrospectedColumn> columnList, boolean terminate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FieldNameAndImport calculateFieldNameAndImport(String tableFieldName, String supportObjectImport, IntrospectedColumn column) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public record FieldNameAndImport(String fieldName, String importString) {
    }

    public KotlinFunctionParts generateInsertMultipleBody(String functionShortName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinFunctionParts generateInsertBody() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KotlinFunctionParts completeInsertBody(KotlinFunctionParts.Builder builder) {
        List<IntrospectedColumn> columns = ListUtilities.filterColumnsForInsert(introspectedTable.getAllColumns());
        for (IntrospectedColumn column : columns) {
            FieldNameAndImport fieldNameAndImport = calculateFieldNameAndImport(tableFieldName, supportObjectImport, column);
            builder.withImport(fieldNameAndImport.importString());
            builder.withCodeLine(//$NON-NLS-1$
            Indenter.kotlinIndent(1) + "withMappedColumn(" + fieldNameAndImport.fieldName() + //$NON-NLS-1$
            ")");
        }
        //$NON-NLS-1$
        builder.withCodeLine("}");
        return builder.build();
    }

    public static class Builder {

        @Nullable
        private IntrospectedTable introspectedTable;

        @Nullable
        private String resultMapId;

        @Nullable
        private String supportObjectImport;

        @Nullable
        private String tableFieldName;

        public Builder withIntrospectedTable(IntrospectedTable introspectedTable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withResultMapId(String resultMapId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDynamicSqlSupportClassGenerator(KotlinDynamicSqlSupportClassGenerator generator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTableFieldName(String tableFieldName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinFragmentGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
