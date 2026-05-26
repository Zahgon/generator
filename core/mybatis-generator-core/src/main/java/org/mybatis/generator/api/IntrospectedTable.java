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

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.internal.rules.ConditionalModelRules;
import org.mybatis.generator.internal.rules.FlatModelRules;
import org.mybatis.generator.internal.rules.HierarchicalModelRules;
import org.mybatis.generator.internal.rules.Rules;

/**
 * This class holds the results of database introspection - namely the different columns associated with the table.
 * The class is a subclass of CodeGenerationAttributes for purposes of preserving compatibility with existing plugin
 * methods.
 *
 * @author Jeff Butler
 */
public class IntrospectedTable extends CodeGenerationAttributes {

    protected final List<IntrospectedColumn> primaryKeyColumns = new ArrayList<>();

    protected final List<IntrospectedColumn> baseColumns = new ArrayList<>();

    protected final List<IntrospectedColumn> blobColumns = new ArrayList<>();

    /**
     * Table remarks retrieved from database metadata.
     */
    @Nullable
    protected String remarks;

    /**
     * Table type retrieved from database metadata.
     *
     * <p>Non-null in practice
     */
    @Nullable
    protected String tableType;

    protected IntrospectedTable(Builder builder) {
        super(builder);
    }

    public Optional<IntrospectedColumn> getColumn(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean columnMatches(IntrospectedColumn introspectedColumn, String columnName) {
        if (introspectedColumn.isColumnNameDelimited()) {
            return introspectedColumn.getActualColumnName().equals(columnName);
        } else {
            return introspectedColumn.getActualColumnName().equalsIgnoreCase(columnName);
        }
    }

    /**
     * Returns true if any of the columns in the table are JDBC Dates (as
     * opposed to timestamps).
     *
     * @return true if the table contains DATE columns
     */
    public boolean hasJDBCDateColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns true if any of the columns in the table are JDBC Times (as
     * opposed to timestamps).
     *
     * @return true if the table contains TIME columns
     */
    public boolean hasJDBCTimeColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the columns in the primary key. If the generatePrimaryKeyClass()
     * method returns false, then these columns will be iterated as the
     * parameters of the selectByPrimaryKay and deleteByPrimaryKey methods
     *
     * @return a List of ColumnDefinition objects for columns in the primary key
     */
    public List<IntrospectedColumn> getPrimaryKeyColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasPrimaryKeyColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IntrospectedColumn> getBaseColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all columns in the table (for use by the select by primary key and
     * select by example with BLOBs methods).
     *
     * @return a List of ColumnDefinition objects for all columns in the table
     */
    public List<IntrospectedColumn> getAllColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns all columns except BLOBs (for use by the select by example without BLOBs method).
     *
     * @return a List of ColumnDefinition objects for columns in the table that are non BLOBs
     */
    public List<IntrospectedColumn> getNonBLOBColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getColumnCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNonBLOBColumnCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IntrospectedColumn> getNonPrimaryKeyColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<IntrospectedColumn> getBLOBColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBLOBColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasBaseColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean hasAnyColumns() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addColumn(IntrospectedColumn introspectedColumn) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addPrimaryKeyColumn(String columnName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getRemarks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setRemarks(String remarks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTableType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setTableType(String tableType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Rules calculateRules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        public IntrospectedTable build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
