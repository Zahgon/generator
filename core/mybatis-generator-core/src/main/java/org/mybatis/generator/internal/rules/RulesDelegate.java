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

/**
 * This class can be used by plugins to easily implement a custom rules
 * implementation. Plugins should respect the rules implementation calculated by
 * the generator, as well as implementations from other plugins. In general if
 * something is disabled by the default rules, or is disabled by some other
 * plugin, it should not be re-enabled. Therefore, the following pattern of use
 * is recommended:
 *
 * <pre>
 * public class MyPlugin extends PluginAdapter {
 *   &#64;Override
 *   public void initialized(IntrospectedTable introspectedTable) {
 *     MyRules myRules = new MyRules(introspectedTable.getRules());
 *     introspectedTable.setRules(myRules);
 *   }
 * }
 *
 * public class MyRules extends RulesDelegate (
 *   public MyRules(Rules rules) {
 *     super(rules);
 *   }
 *
 *   &#64;Override
 *   public boolean generateInsert() {
 *     boolean rc = super.generateInsert();
 *     if (rc) {
 *       // Other plugins, and the default rules, enable generation
 *       // of the insert method.  We can decide to disable it here
 *       // if needed.
 *     }
 *
 *     return rc;
 *   }
 * </pre>
 *
 * @author Jeff Butler
 */
public class RulesDelegate implements Rules {

    protected final Rules rules;

    public RulesDelegate(Rules rules) {
        this.rules = rules;
    }

    @Override
    public FullyQualifiedJavaType calculateAllFieldsClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateBaseRecordClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateBaseResultMap() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateCountByExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateDeleteByExample() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateDeleteByPrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateExampleClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateInsert() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateInsertSelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generatePrimaryKeyClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateRecordWithBLOBsClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateResultMapWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateSelectByExampleWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateSelectByExampleWithoutBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateSelectByPrimaryKey() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateSQLExampleWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateMyBatis3UpdateByExampleWhereClause() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleSelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByExampleWithoutBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByPrimaryKeySelective() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByPrimaryKeyWithBLOBs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean generateUpdateByPrimaryKeyWithoutBLOBs() {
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
