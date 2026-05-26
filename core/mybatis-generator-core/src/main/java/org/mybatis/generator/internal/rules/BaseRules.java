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
package org.mybatis.generator.internal.rules;

import org.mybatis.generator.api.IntrospectedTable;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.config.TableConfiguration;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;

/**
 * This class centralizes all the rules related to code generation - including
 * the methods and objects to create, and certain attributes related to those
 * objects.
 *
 * @author Jeff Butler
 */
public abstract class BaseRules implements Rules {

    protected final TableConfiguration tableConfiguration;

    protected final IntrospectedTable introspectedTable;

    protected final boolean isModelOnly;

    protected BaseRules(IntrospectedTable introspectedTable) {
        this.introspectedTable = introspectedTable;
        this.tableConfiguration = introspectedTable.getTableConfiguration();
        String modelOnly = tableConfiguration.getProperty(PropertyRegistry.TABLE_MODEL_ONLY);
        isModelOnly = StringUtility.isTrue(modelOnly);
    }

    /**
     * Implements the rule for generating the insert SQL Map element and mapper
     * method. If the insert statement is allowed, then generate the element and
     * method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the insert selective SQL Map element
     * and mapper method. If the insert statement is allowed, then generate the
     * element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateInsertSelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Calculates the class that contains all fields. This class is used as the
     * insert statement parameter, as well as the returned value from the select
     * by primary key method. The actual class depends on how the domain model
     * is generated.
     *
     * @return the type of the class that holds all fields
     */
    @Override
    public FullyQualifiedJavaType calculateAllFieldsClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the update by primary key without
     * BLOBs SQL Map element and mapper method. If the table has a primary key as
     * well as other non-BLOB fields, and the updateByPrimaryKey statement is
     * allowed, then generate the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateUpdateByPrimaryKeyWithoutBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the update by primary key with BLOBs
     * SQL Map element and mapper method. If the table has a primary key as well as
     * other BLOB fields, and the updateByPrimaryKey statement is allowed, then
     * generate the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateUpdateByPrimaryKeyWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the update by primary key selective
     * SQL Map element and mapper method. If the table has a primary key as well as
     * other fields, and the updateByPrimaryKey statement is allowed, then
     * generate the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateUpdateByPrimaryKeySelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the delete by primary key SQL Map
     * element and mapper method. If the table has a primary key, and the
     * deleteByPrimaryKey statement is allowed, then generate the element and
     * method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateDeleteByPrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the delete by example SQL Map element
     * and mapper method. If the deleteByExample statement is allowed, then
     * generate the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateDeleteByExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the result map without BLOBs. If
     * either select method is allowed, then generate the result map.
     *
     * @return true if the result map should be generated
     */
    @Override
    public boolean generateBaseResultMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the result map with BLOBs. If the
     * table has BLOB columns, and either select method is allowed, then
     * generate the result map.
     *
     * @return true if the result map should be generated
     */
    @Override
    public boolean generateResultMapWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the SQL example where clause element.
     *
     * <p>In MyBatis3, generate the element if the selectByExample,
     * deleteByExample, or countByExample statements are allowed.
     *
     * @return true if the SQL where clause element should be generated
     */
    @Override
    public boolean generateSQLExampleWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the SQL example where clause element
     * specifically for use in the update by example methods.
     *
     * <p>In MyBatis3, generate the element if the updateByExample statements are
     * allowed.
     *
     * @return true if the SQL where clause element should be generated
     */
    @Override
    public boolean generateMyBatis3UpdateByExampleWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the select by primary key SQL Map
     * element and mapper method. If the table has a primary key as well as other
     * fields, and the selectByPrimaryKey statement is allowed, then generate
     * the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateSelectByPrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the select by example without BLOBs
     * SQL Map element and mapper method. If the selectByExample statement is
     * allowed, then generate the element and method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateSelectByExampleWithoutBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating the select by example with BLOBs SQL
     * Map element and mapper method. If the table has BLOB fields and the
     * selectByExample statement is allowed, then generate the element and
     * method.
     *
     * @return true if the element and method should be generated
     */
    @Override
    public boolean generateSelectByExampleWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Implements the rule for generating an example class. The class should be
     * generated if the selectByExample or deleteByExample or countByExample
     * methods are allowed.
     *
     * @return true if the example class should be generated
     */
    @Override
    public boolean generateExampleClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateCountByExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleSelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleWithoutBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public IntrospectedTable getIntrospectedTable() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateBaseColumnList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateBlobColumnList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateClient() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateDeleteByPrimaryKeyForDSQL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateMultipleRowInsertForDSQL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateSelectByPrimaryKeyForDSQL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByPrimaryKeyForDSQL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
