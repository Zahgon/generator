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

import java.sql.Types;
import java.util.Objects;
import java.util.Optional;
import java.util.Properties;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.internal.util.StringUtility;

/**
 * This class holds information about an introspected column.
 *
 * @author Jeff Butler
 */
public class IntrospectedColumn {

    /**
     * Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected String actualColumnName;

    protected int jdbcType;

    /**
     * The platform specific data type name as reported from DatabaseMetadata.getColumns().
     *
     * <p>Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected String actualTypeName;

    @Nullable
    protected String jdbcTypeName;

    protected boolean nullable;

    protected int length;

    protected int scale;

    protected boolean identity;

    protected boolean isSequenceColumn;

    /**
     * Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected String javaProperty;

    /**
     * Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected FullyQualifiedJavaType fullyQualifiedJavaType;

    @Nullable
    protected String tableAlias;

    @Nullable
    protected String typeHandler;

    /**
     * Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected Context context;

    protected boolean isColumnNameDelimited;

    /**
     * Only nullable because instances of this class are built through introspection. Not null in practice.
     */
    @Nullable
    protected IntrospectedTable introspectedTable;

    protected final Properties properties;

    // any database comment associated with this column. May be null
    @Nullable
    protected String remarks;

    @Nullable
    protected String defaultValue;

    /**
     * true if the JDBC driver reports that this column is auto-increment.
     */
    protected boolean isAutoIncrement;

    /**
     * true if the JDBC driver reports that this column is generated.
     */
    protected boolean isGeneratedColumn;

    /**
     * True if there is a column override that defines this column as GENERATED ALWAYS.
     */
    protected boolean isGeneratedAlways;

    /**
     * Constructs a Column definition. This object holds all the information
     * about a column that is required to generate Java objects and SQL maps;
     */
    public IntrospectedColumn() {
        properties = new Properties();
    }

    public int getJdbcType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJdbcType(int jdbcType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getLength() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setLength(int length) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNullable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNullable(boolean nullable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getScale() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setScale(int scale) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /*
     * This method is primarily used for debugging, so we don't externalize the
     * strings
     */
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActualColumnName(String actualColumnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isIdentity() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isBLOBColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStringColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJdbcCharacterColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJavaProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJavaProperty(@Nullable String prefix) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJavaProperty(String javaProperty) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJDBCDateColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isJDBCTimeColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getTypeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTypeHandler(String typeHandler) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getActualColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setColumnNameDelimited(boolean isColumnNameDelimited) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColumnNameDelimited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getJdbcTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setJdbcTypeName(@Nullable String jdbcTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FullyQualifiedJavaType getFullyQualifiedJavaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFullyQualifiedJavaType(FullyQualifiedJavaType fullyQualifiedJavaType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getTableAlias() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTableAlias(@Nullable String tableAlias) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Context getContext() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setContext(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public IntrospectedTable getIntrospectedTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setIntrospectedTable(IntrospectedTable introspectedTable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Properties getProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setProperties(Properties properties) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getRemarks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemarks(String remarks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getDefaultValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefaultValue(@Nullable String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSequenceColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAutoIncrement() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAutoIncrement(boolean isAutoIncrement) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGeneratedColumn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneratedColumn(boolean isGeneratedColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGeneratedAlways() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setGeneratedAlways(boolean isGeneratedAlways) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The platform specific type name as reported by the JDBC driver. This value is determined
     * from the DatabaseMetadata.getColumns() call - specifically ResultSet.getString("TYPE_NAME").
     * This value is platform dependent.
     *
     * @return the platform specific type name as reported by the JDBC driver
     */
    public String getActualTypeName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setActualTypeName(String actualTypeName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void acceptGeneratedKey(GeneratedKey generatedKey) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
