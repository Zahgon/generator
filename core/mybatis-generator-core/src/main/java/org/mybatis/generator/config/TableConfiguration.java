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
package org.mybatis.generator.config;

import static org.mybatis.generator.internal.util.StringUtility.composeFullyQualifiedTableName;
import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.KnownRuntime;
import org.mybatis.generator.exception.InvalidConfigurationException;
import org.mybatis.generator.internal.util.messages.Messages;

public class TableConfiguration extends PropertyHolder {

    private final boolean insertStatementEnabled;

    private final boolean selectByPrimaryKeyStatementEnabled;

    private final boolean selectByExampleStatementEnabled;

    private final boolean updateByPrimaryKeyStatementEnabled;

    private final boolean deleteByPrimaryKeyStatementEnabled;

    private final boolean deleteByExampleStatementEnabled;

    private final boolean countByExampleStatementEnabled;

    private final boolean updateByExampleStatementEnabled;

    private final List<ColumnOverride> columnOverrides;

    // this is a Map for validation purposes. Initially, all items will be FALSE. When accessed, an item will
    // be made TRUE. This allows us to generate warning for columns configured to be ignored but not found.
    private final Map<IgnoredColumn, Boolean> ignoredColumns;

    @Nullable
    private GeneratedKey generatedKey;

    @Nullable
    private final String catalog;

    @Nullable
    private final String schema;

    private final String tableName;

    @Nullable
    private final String domainObjectName;

    @Nullable
    private final String alias;

    @Nullable
    private final ModelType modelType;

    private final boolean wildcardEscapingEnabled;

    private final boolean delimitIdentifiers;

    @Nullable
    private final DomainObjectRenamingRule domainObjectRenamingRule;

    @Nullable
    private final ColumnRenamingRule columnRenamingRule;

    private final boolean isAllColumnDelimitingEnabled;

    @Nullable
    private final String mapperName;

    @Nullable
    private final String sqlProviderName;

    private final List<IgnoredColumnPattern> ignoredColumnPatterns;

    private final String fullyQualifiedName;

    protected TableConfiguration(Builder builder) {
        super(builder);
        catalog = builder.catalog;
        schema = builder.schema;
        tableName = Objects.requireNonNull(builder.tableName);
        domainObjectName = builder.domainObjectName;
        alias = builder.alias;
        modelType = builder.modelType;
        insertStatementEnabled = builder.insertStatementEnabled;
        selectByPrimaryKeyStatementEnabled = builder.selectByPrimaryKeyStatementEnabled;
        selectByExampleStatementEnabled = builder.selectByExampleStatementEnabled;
        updateByPrimaryKeyStatementEnabled = builder.updateByPrimaryKeyStatementEnabled;
        deleteByPrimaryKeyStatementEnabled = builder.deleteByPrimaryKeyStatementEnabled;
        deleteByExampleStatementEnabled = builder.deleteByExampleStatementEnabled;
        countByExampleStatementEnabled = builder.countByExampleStatementEnabled;
        updateByExampleStatementEnabled = builder.updateByExampleStatementEnabled;
        wildcardEscapingEnabled = builder.wildcardEscapingEnabled;
        delimitIdentifiers = builder.delimitIdentifiers;
        isAllColumnDelimitingEnabled = builder.isAllColumnDelimitingEnabled;
        mapperName = builder.mapperName;
        sqlProviderName = builder.sqlProviderName;
        columnOverrides = Collections.unmodifiableList(builder.columnOverrides);
        ignoredColumns = builder.ignoredColumns;
        generatedKey = builder.generatedKey;
        domainObjectRenamingRule = builder.domainObjectRenamingRule;
        columnRenamingRule = builder.columnRenamingRule;
        ignoredColumnPatterns = Collections.unmodifiableList(builder.ignoredColumnPatterns);
        fullyQualifiedName = composeFullyQualifiedTableName(catalog, schema, tableName, '.');
    }

    public boolean isDeleteByPrimaryKeyStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isInsertStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelectByPrimaryKeyStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUpdateByPrimaryKeyStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColumnIgnored(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSelectByExampleStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * May return null if the column has not been overridden.
     *
     * @param columnName
     *            the column name
     * @return the column override (if any) related to this column
     */
    public Optional<ColumnOverride> getColumnOverride(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<GeneratedKey> getGeneratedKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDeleteByExampleStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean areAnyStatementsEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getCatalog() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getDomainObjectName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getSchema() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullyQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<ColumnOverride> getColumnOverrides() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a List of Strings. The values are the columns
     * that were specified to be ignored in the table but do not exist in the
     * table.
     *
     * @return a List of Strings - the columns that were improperly configured
     *         as ignored columns
     */
    public List<String> getIgnoredColumnsInError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ModelType> getModelType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isWildcardEscapingEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDelimitIdentifiers() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isCountByExampleStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isUpdateByExampleStatementEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validate(List<String> errors, int listPosition, Context context, KnownRuntime knownRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> validateGeneratedKey(GeneratedKey generatedKey, Context context, KnownRuntime knownRuntime) {
        List<String> errors = new ArrayList<>();
        // if the model type is immutable or record, then we cannot have generated keys
        ModelType mt = getModelType().orElseGet(context::getDefaultModelType);
        if (mt == ModelType.RECORD) {
            errors.add(//$NON-NLS-1$
            Messages.//$NON-NLS-1$
            getString(//$NON-NLS-1$
            "ValidationError.30", //$NON-NLS-1$
            fullyQualifiedName, //$NON-NLS-1$
            context.getId(), //$NON-NLS-1$
            "record"));
        }
        // we're going to allow generated keys for Kotlin even if the rest of the model is immutable
        if (isImmutable(context) && knownRuntime != KnownRuntime.MYBATIS3_KOTLIN) {
            errors.add(//$NON-NLS-1$
            Messages.//$NON-NLS-1$
            getString(//$NON-NLS-1$
            "ValidationError.30", //$NON-NLS-1$
            fullyQualifiedName, //$NON-NLS-1$
            context.getId(), //$NON-NLS-1$
            "immutable"));
        }
        generatedKey.validate(errors, fullyQualifiedName, context.getId());
        return errors;
    }

    public void updateGeneratedKey(GeneratedKey generatedKey, IntrospectedColumn introspectedColumn, Context context, KnownRuntime knownRuntime) throws InvalidConfigurationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isImmutable(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean generateKotlinV1Model(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public DomainObjectRenamingRule getDomainObjectRenamingRule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<ColumnRenamingRule> getColumnRenamingRule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAllColumnDelimitingEnabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getMapperName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getSqlProviderName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getDynamicSqlSupportClassName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getDynamicSqlTableObjectName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private ModelType modelType;

        @Nullable
        private String catalog;

        @Nullable
        private String schema;

        @Nullable
        private String tableName;

        @Nullable
        private String domainObjectName;

        @Nullable
        private String alias;

        private boolean insertStatementEnabled = true;

        private boolean selectByPrimaryKeyStatementEnabled = true;

        private boolean selectByExampleStatementEnabled = true;

        private boolean updateByPrimaryKeyStatementEnabled = true;

        private boolean deleteByPrimaryKeyStatementEnabled = true;

        private boolean deleteByExampleStatementEnabled = true;

        private boolean countByExampleStatementEnabled = true;

        private boolean updateByExampleStatementEnabled = true;

        private boolean wildcardEscapingEnabled;

        private boolean delimitIdentifiers;

        private boolean isAllColumnDelimitingEnabled;

        @Nullable
        private String mapperName;

        @Nullable
        private String sqlProviderName;

        @Nullable
        private GeneratedKey generatedKey;

        @Nullable
        private DomainObjectRenamingRule domainObjectRenamingRule;

        @Nullable
        private ColumnRenamingRule columnRenamingRule;

        private final List<IgnoredColumnPattern> ignoredColumnPatterns = new ArrayList<>();

        private final List<ColumnOverride> columnOverrides = new ArrayList<>();

        private final Map<IgnoredColumn, Boolean> ignoredColumns = new HashMap<>();

        public TableConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withModelType(@Nullable String tableModelType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withCatalog(@Nullable String catalog) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withSchema(@Nullable String schema) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTableName(@Nullable String tableName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withDomainObjectName(@Nullable String domainObjectName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withAlias(@Nullable String alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withInsertStatementEnabled(boolean insertStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withSelectByPrimaryKeyStatementEnabled(boolean selectByPrimaryKeyStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withSelectByExampleStatementEnabled(boolean selectByExampleStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withUpdateByPrimaryKeyStatementEnabled(boolean updateByPrimaryKeyStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withDeleteByPrimaryKeyStatementEnabled(boolean deleteByPrimaryKeyStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withDeleteByExampleStatementEnabled(boolean deleteByExampleStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withCountByExampleStatementEnabled(boolean countByExampleStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withUpdateByExampleStatementEnabled(boolean updateByExampleStatementEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withWildcardEscapingEnabled(boolean wildcardEscapingEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withDelimitIdentifiers(boolean delimitIdentifiers) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withAllColumnDelimitingEnabled(boolean isAllColumnDelimitingEnabled) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withMapperName(@Nullable String mapperName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withSqlProviderName(@Nullable String sqlProviderName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withGeneratedKey(@Nullable GeneratedKey generatedKey) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withDomainObjectRenamingRule(@Nullable DomainObjectRenamingRule domainObjectRenamingRule) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withColumnRenamingRule(@Nullable ColumnRenamingRule columnRenamingRule) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withIgnoredColumnPattern(IgnoredColumnPattern ignoredColumnPattern) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withIgnoredColumn(IgnoredColumn ignoredColumn) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @SuppressWarnings("UnusedReturnValue")
        public Builder withColumnOverride(ColumnOverride columnOverride) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
