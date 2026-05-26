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
package org.mybatis.generator.api;

import static org.mybatis.generator.internal.util.StringUtility.ifStringHasValueElse;
import static org.mybatis.generator.internal.util.StringUtility.isTrue;
import static org.mybatis.generator.internal.util.StringUtility.mapStringValueOrElseGet;
import static org.mybatis.generator.internal.util.StringUtility.stringValueOrElseGet;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.config.ClientGeneratorConfiguration;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.config.ModelGeneratorConfiguration;
import org.mybatis.generator.config.ModelType;
import org.mybatis.generator.config.PropertyHolder;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.config.SqlMapGeneratorConfiguration;
import org.mybatis.generator.config.TableConfiguration;
import org.mybatis.generator.exception.InternalException;
import org.mybatis.generator.internal.rules.Rules;

/**
 * This class holds calculated attributes for all code generator implementations. The class
 * is intended to be a super class of IntrospectedTable and is matched one-to-one with that
 * class (for purposes of preserving compatibility with the existing plugin methods). It is a separate class
 * because there are different responsibilities between IntrospectedTable and this class.
 *
 * @author Jeff Butler
 */
public abstract class CodeGenerationAttributes {

    protected final TableConfiguration tableConfiguration;

    protected final FullyQualifiedTable fullyQualifiedTable;

    protected final Context context;

    protected final KnownRuntime knownRuntime;

    /**
     * Plugins may use attributes to capture table-related state between
     * the different plugin calls.
     */
    protected final Map<String, Object> attributes = new HashMap<>();

    // these attributes are not final because we allow plugins to alter their values
    private String aliasedFullyQualifiedRuntimeTableName;

    private String baseColumnListId;

    private String baseRecordType;

    private String baseResultMapId;

    private String blobColumnListId;

    private String countByExampleStatementId;

    private String deleteByExampleStatementId;

    private String deleteByPrimaryKeyStatementId;

    private String exampleType;

    private String exampleWhereClauseId;

    private String fullyQualifiedTableNameAtRuntime;

    private String insertSelectiveStatementId;

    private String insertStatementId;

    private String kotlinRecordType;

    /**
     * also used as XML Mapper namespace if a Java mapper is generated.
     */
    @Nullable
    private String myBatis3JavaMapperType;

    @Nullable
    private String myBatis3SqlMapNamespace;

    @Nullable
    private String myBatis3SqlProviderType;

    private String myBatis3UpdateByExampleWhereClauseId;

    private String myBatis3XmlMapperFileName;

    @Nullable
    private String myBatis3XmlMapperPackage;

    private String myBatisDynamicSQLTableObjectName;

    @Nullable
    private String myBatisDynamicSqlSupportType;

    private String primaryKeyType;

    private String recordWithBLOBsType;

    private String resultMapWithBLOBsId;

    private Rules rules;

    private String selectAllStatementId;

    private String selectByExampleStatementId;

    private String selectByExampleWithBLOBsStatementId;

    private String selectByPrimaryKeyStatementId;

    private String updateByExampleStatementId;

    private String updateByExampleSelectiveStatementId;

    private String updateByExampleWithBLOBsStatementId;

    private String updateByPrimaryKeySelectiveStatementId;

    private String updateByPrimaryKeyStatementId;

    private String updateByPrimaryKeyWithBLOBsStatementId;

    protected abstract Rules calculateRules();

    protected CodeGenerationAttributes(AbstractBuilder<?> builder) {
        this.knownRuntime = Objects.requireNonNull(builder.knownRuntime);
        this.tableConfiguration = Objects.requireNonNull(builder.tableConfiguration);
        this.fullyQualifiedTable = Objects.requireNonNull(builder.fullyQualifiedTable);
        this.context = Objects.requireNonNull(builder.context);
        String modelPackage = calculateModelPackage();
        aliasedFullyQualifiedRuntimeTableName = fullyQualifiedTable.getAliasedFullyQualifiedTableNameAtRuntime();
        //$NON-NLS-1$
        baseColumnListId = "Base_Column_List";
        baseRecordType = calculateBaseRecordType(modelPackage);
        //$NON-NLS-1$
        baseResultMapId = "BaseResultMap";
        //$NON-NLS-1$
        blobColumnListId = "Blob_Column_List";
        //$NON-NLS-1$
        countByExampleStatementId = "countByExample";
        //$NON-NLS-1$
        deleteByExampleStatementId = "deleteByExample";
        //$NON-NLS-1$
        deleteByPrimaryKeyStatementId = "deleteByPrimaryKey";
        exampleType = calculateExampleType(modelPackage);
        //$NON-NLS-1$
        exampleWhereClauseId = "Example_Where_Clause";
        fullyQualifiedTableNameAtRuntime = fullyQualifiedTable.getFullyQualifiedTableNameAtRuntime();
        //$NON-NLS-1$
        insertSelectiveStatementId = "insertSelective";
        //$NON-NLS-1$
        insertStatementId = "insert";
        kotlinRecordType = calculateKotlinRecordType(modelPackage);
        //$NON-NLS-1$
        myBatis3UpdateByExampleWhereClauseId = "Update_By_Example_Where_Clause";
        myBatis3XmlMapperFileName = calculateMyBatis3XmlMapperFileName();
        myBatisDynamicSQLTableObjectName = calculateMyBatisDynamicSQLTableObjectName();
        primaryKeyType = calculatePrimaryKeyType(modelPackage);
        recordWithBLOBsType = calculateRecordWithBLOBsType(modelPackage);
        //$NON-NLS-1$
        resultMapWithBLOBsId = "ResultMapWithBLOBs";
        rules = calculateRules();
        //$NON-NLS-1$
        selectAllStatementId = "selectAll";
        //$NON-NLS-1$
        selectByExampleStatementId = "selectByExample";
        //$NON-NLS-1$
        selectByExampleWithBLOBsStatementId = "selectByExampleWithBLOBs";
        //$NON-NLS-1$
        selectByPrimaryKeyStatementId = "selectByPrimaryKey";
        //$NON-NLS-1$
        updateByExampleStatementId = "updateByExample";
        //$NON-NLS-1$
        updateByExampleSelectiveStatementId = "updateByExampleSelective";
        //$NON-NLS-1$
        updateByExampleWithBLOBsStatementId = "updateByExampleWithBLOBs";
        //$NON-NLS-1$
        updateByPrimaryKeySelectiveStatementId = "updateByPrimaryKeySelective";
        //$NON-NLS-1$
        updateByPrimaryKeyStatementId = "updateByPrimaryKey";
        //$NON-NLS-1$
        updateByPrimaryKeyWithBLOBsStatementId = "updateByPrimaryKeyWithBLOBs";
        context.getSqlMapGeneratorConfiguration().ifPresent(config -> myBatis3XmlMapperPackage = calculateSqlMapPackage(config));
        context.getClientGeneratorConfiguration().ifPresent(config -> {
            myBatis3JavaMapperType = calculateMyBatis3JavaMapperType(config);
            myBatis3SqlProviderType = calculateMyBatis3SqlProviderType(config);
            myBatisDynamicSqlSupportType = calculateMyBatisDynamicSqlSupportType(config);
        });
        myBatis3SqlMapNamespace = calculateMyBatis3SqlMapNamespace();
    }

    public FullyQualifiedTable getFullyQualifiedTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<GeneratedKey> getGeneratedKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String getTableConfigurationProperty(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public Object getAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Object removeAttribute(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAttribute(String name, Object value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAliasedFullyQualifiedRuntimeTableName(String aliasedFullyQualifiedRuntimeTableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getAliasedFullyQualifiedRuntimeTableName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseColumnListId(String baseColumnListId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseColumnListId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseRecordType(String baseRecordType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Gets the base record type.
     *
     * @return the type for the record (the class that holds non-primary key and non-BLOB fields). Note that the value
     *         will be calculated regardless of whether the table has these columns or not.
     */
    public String getBaseRecordType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBaseResultMapId(String baseResultMapId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBaseResultMapId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setBlobColumnListId(String blobColumnListId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getBlobColumnListId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setCountByExampleStatementId(String countByExampleStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getCountByExampleStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteByExampleStatementId(String deleteByExampleStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteByExampleStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDeleteByPrimaryKeyStatementId(String deleteByPrimaryKeyStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDeleteByPrimaryKeyStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExampleType(String exampleType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExampleType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setExampleWhereClauseId(String exampleWhereClauseId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getExampleWhereClauseId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullyQualifiedTableNameAtRuntime(String fullyQualifiedTableNameAtRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullyQualifiedTableNameAtRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsertSelectiveStatementId(String insertSelectiveStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInsertSelectiveStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setInsertStatementId(String insertStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getInsertStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setKotlinRecordType(String kotlinRecordType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getKotlinRecordType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3JavaMapperType(String myBatis3JavaMapperType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3JavaMapperType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3SqlMapNamespace(String myBatis3SqlMapNamespace) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3SqlMapNamespace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3SqlProviderType(String myBatis3SqlProviderType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3SqlProviderType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3UpdateByExampleWhereClauseId(String myBatis3UpdateByExampleWhereClauseId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3UpdateByExampleWhereClauseId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3XmlMapperFileName(String myBatis3XmlMapperFileName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3XmlMapperFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatis3XmlMapperPackage(String myBatis3XmlMapperPackage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatis3XmlMapperPackage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatisDynamicSqlSupportType(String myBatisDynamicSqlSupportType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatisDynamicSqlSupportType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setMyBatisDynamicSQLTableObjectName(String myBatisDynamicSQLTableObjectName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getMyBatisDynamicSQLTableObjectName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPrimaryKeyType(String primaryKeyType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getPrimaryKeyType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRecordWithBLOBsType(String recordWithBLOBsType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getRecordWithBLOBsType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setResultMapWithBLOBsId(String resultMapWithBLOBsId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getResultMapWithBLOBsId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method exists to give plugins the opportunity to replace the calculated rules if necessary.
     *
     * @param rules
     *            the new rules
     */
    public void setRules(Rules rules) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Rules getRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectAllStatementId(String selectAllStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectAllStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectByExampleStatementId(String selectByExampleStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectByExampleStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectByExampleWithBLOBsStatementId(String selectByExampleWithBLOBsStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectByExampleWithBLOBsStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSelectByPrimaryKeyStatementId(String selectByPrimaryKeyStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getSelectByPrimaryKeyStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByExampleStatementId(String updateByExampleStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByExampleStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByExampleSelectiveStatementId(String updateByExampleSelectiveStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByExampleSelectiveStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByExampleWithBLOBsStatementId(String updateByExampleWithBLOBsStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByExampleWithBLOBsStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByPrimaryKeySelectiveStatementId(String updateByPrimaryKeySelectiveStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByPrimaryKeySelectiveStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByPrimaryKeyStatementId(String updateByPrimaryKeyStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByPrimaryKeyStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setUpdateByPrimaryKeyWithBLOBsStatementId(String updateByPrimaryKeyWithBLOBsStatementId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getUpdateByPrimaryKeyWithBLOBsStatementId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean isSubPackagesEnabled(PropertyHolder propertyHolder) {
        return isTrue(propertyHolder.getProperty(PropertyRegistry.ANY_ENABLE_SUB_PACKAGES));
    }

    protected String calculateClientInterfacePackage(ClientGeneratorConfiguration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected String calculateDynamicSqlSupportPackage(ClientGeneratorConfiguration c) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateMyBatisDynamicSQLTableObjectName() {
        return stringValueOrElseGet(getTableConfiguration().getDynamicSqlTableObjectName(), () -> getFullyQualifiedTable().getDomainObjectName());
    }

    private String calculateMyBatis3JavaMapperType(ClientGeneratorConfiguration config) {
        StringBuilder sb = new StringBuilder();
        sb.append(calculateClientInterfacePackage(config));
        sb.append('.');
        ifStringHasValueElse(getTableConfiguration().getMapperName(), sb::append, () -> {
            getFullyQualifiedTable().getDomainObjectSubPackage().ifPresent(sp -> sb.append(sp).append('.'));
            sb.append(getFullyQualifiedTable().getDomainObjectName());
            //$NON-NLS-1$
            sb.append("Mapper");
        });
        return sb.toString();
    }

    private String calculateMyBatis3SqlProviderType(ClientGeneratorConfiguration config) {
        StringBuilder sb = new StringBuilder();
        sb.append(calculateClientInterfacePackage(config));
        sb.append('.');
        ifStringHasValueElse(getTableConfiguration().getSqlProviderName(), sb::append, () -> {
            getFullyQualifiedTable().getDomainObjectSubPackage().ifPresent(sp -> sb.append(sp).append('.'));
            sb.append(getFullyQualifiedTable().getDomainObjectName());
            //$NON-NLS-1$
            sb.append("SqlProvider");
        });
        return sb.toString();
    }

    private String calculateMyBatisDynamicSqlSupportType(ClientGeneratorConfiguration config) {
        StringBuilder sb = new StringBuilder();
        sb.append(calculateDynamicSqlSupportPackage(config));
        sb.append('.');
        ifStringHasValueElse(getTableConfiguration().getDynamicSqlSupportClassName(), sb::append, () -> {
            getFullyQualifiedTable().getDomainObjectSubPackage().ifPresent(sp -> sb.append(sp).append('.'));
            sb.append(getFullyQualifiedTable().getDomainObjectName());
            //$NON-NLS-1$
            sb.append("DynamicSqlSupport");
        });
        return sb.toString();
    }

    private String calculateModelPackage() {
        ModelGeneratorConfiguration config = context.getModelGeneratorConfiguration();
        return config.getTargetPackage() + getFullyQualifiedTable().getSubPackageForModel(isSubPackagesEnabled(config));
    }

    private String calculatePrimaryKeyType(String modelPackage) {
        //$NON-NLS-1$
        return modelPackage + '.' + getFullyQualifiedTable().getDomainObjectName() + "Key";
    }

    private String calculateBaseRecordType(String modelPackage) {
        return modelPackage + '.' + getFullyQualifiedTable().getDomainObjectName();
    }

    private String calculateKotlinRecordType(String modelPackage) {
        return modelPackage + '.' + getFullyQualifiedTable().getDomainObjectName();
    }

    private String calculateRecordWithBLOBsType(String modelPackage) {
        //$NON-NLS-1$
        return modelPackage + '.' + getFullyQualifiedTable().getDomainObjectName() + "WithBLOBs";
    }

    private String calculateExampleType(String modelPackage) {
        return calculateModelExamplePackage(modelPackage) + '.' + getFullyQualifiedTable().getDomainObjectName() + //$NON-NLS-1$
        "Example";
    }

    /**
     * If property exampleTargetPackage specified, for example, use the specified value, else
     * use the default value (targetPackage).
     *
     * @return the calculated package
     */
    protected String calculateModelExamplePackage(String modelPackage) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateSqlMapPackage(SqlMapGeneratorConfiguration config) {
        StringBuilder sb = new StringBuilder();
        sb.append(config.getTargetPackage());
        sb.append(getFullyQualifiedTable().getSubPackageForClientOrSqlMap(isSubPackagesEnabled(config)));
        ifStringHasValueElse(getTableConfiguration().getMapperName(), mapperName -> {
            int ind = mapperName.lastIndexOf('.');
            if (ind != -1) {
                sb.append('.').append(mapperName, 0, ind);
            }
        }, () -> getFullyQualifiedTable().getDomainObjectSubPackage().ifPresent(sp -> sb.append('.').append(sp)));
        return sb.toString();
    }

    protected String calculateMyBatis3XmlMapperFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // this method should be called after myBatis3JavaMapperType and myBatis3XmlMapperPackage values
    // are initialized
    @Nullable
    private String calculateMyBatis3SqlMapNamespace() {
        if (myBatis3JavaMapperType == null) {
            return calculateMyBatis3FallbackSqlMapNamespace();
        } else {
            return myBatis3JavaMapperType;
        }
    }

    @Nullable
    private String calculateMyBatis3FallbackSqlMapNamespace() {
        if (myBatis3XmlMapperPackage == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(myBatis3XmlMapperPackage);
        sb.append('.');
        ifStringHasValueElse(getTableConfiguration().getMapperName(), sb::append, () -> {
            sb.append(getFullyQualifiedTable().getDomainObjectName());
            //$NON-NLS-1$
            sb.append("Mapper");
        });
        return sb.toString();
    }

    public TableConfiguration getTableConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KnownRuntime getKnownRuntime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isImmutable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean generateKotlinV1Model() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConstructorBased() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private <T> T requireNonNullElseInternalError(@Nullable T obj, String message) {
        if (obj == null) {
            throw new InternalException(message);
        }
        return obj;
    }

    public Context getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ModelType getModelType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isRecordBased() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> findTableOrModelGeneratorProperty(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> findTableOrClientGeneratorProperty(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean findTableOrClientGeneratorPropertyAsBoolean(String property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public abstract static class AbstractBuilder<T extends AbstractBuilder<T>> {

        @Nullable
        private KnownRuntime knownRuntime;

        @Nullable
        private TableConfiguration tableConfiguration;

        @Nullable
        private FullyQualifiedTable fullyQualifiedTable;

        @Nullable
        private Context context;

        public T withKnownRuntime(KnownRuntime knownRuntime) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withTableConfiguration(TableConfiguration tableConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withFullyQualifiedTable(FullyQualifiedTable fullyQualifiedTable) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public T withContext(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        protected abstract T getThis();
    }
}
