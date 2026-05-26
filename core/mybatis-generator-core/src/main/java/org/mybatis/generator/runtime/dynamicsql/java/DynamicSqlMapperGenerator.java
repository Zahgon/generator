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

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.Interface;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.TopLevelClass;
import org.mybatis.generator.codegen.AbstractJavaGenerator;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.internal.util.JavaBeansUtil;
import org.mybatis.generator.internal.util.StringUtility;
import org.mybatis.generator.runtime.JavaFieldAndImports;
import org.mybatis.generator.runtime.common.RootClassAndInterfaceUtility;
import org.mybatis.generator.runtime.dynamicsql.java.elements.BasicInsertMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.BasicMultipleInsertMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.BasicSelectManyMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.BasicSelectOneMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.DeleteByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.FragmentGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralCountMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralDeleteMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralSelectDistinctMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralSelectMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralSelectOneMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.GeneralUpdateMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.InsertMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.InsertMultipleMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.InsertSelectiveMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.SelectByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.SelectListGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.UpdateAllColumnsMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.UpdateByPrimaryKeyMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.UpdateByPrimaryKeySelectiveMethodGenerator;
import org.mybatis.generator.runtime.dynamicsql.java.elements.UpdateSelectiveColumnsMethodGenerator;

public class DynamicSqlMapperGenerator extends AbstractJavaGenerator {

    // record type for insert, select, update
    protected final FullyQualifiedJavaType recordType;

    // id to use for the common result map
    protected final String resultMapId;

    // name of the field containing the table in the support class
    protected final String tableFieldName;

    protected final FragmentGenerator fragmentGenerator;

    protected final boolean hasGeneratedKeys;

    public DynamicSqlMapperGenerator(Builder builder) {
        super(builder);
        recordType = new FullyQualifiedJavaType(introspectedTable.getBaseRecordType());
        //$NON-NLS-1$
        resultMapId = recordType.getShortNameWithoutTypeArguments() + "Result";
        boolean useSnakeCase = introspectedTable.findTableOrClientGeneratorPropertyAsBoolean(PropertyRegistry.ANY_USE_SNAKE_CASE_IDENTIFIERS);
        tableFieldName = calculateTableFieldName(useSnakeCase);
        fragmentGenerator = new FragmentGenerator.Builder().withIntrospectedTable(introspectedTable).withResultMapId(resultMapId).withTableFieldName(tableFieldName).useSnakeCase(useSnakeCase).withRecordType(recordType).withCommentGenerator(commentGenerator).withIndenter(indenter).build();
        hasGeneratedKeys = introspectedTable.getGeneratedKey().isPresent();
    }

    private String calculateTableFieldName(boolean useSnakeCase) {
        String name = JavaBeansUtil.getValidPropertyName(introspectedTable.getMyBatisDynamicSQLTableObjectName());
        if (useSnakeCase) {
            name = StringUtility.convertCamelCaseToSnakeCase(name);
        }
        return name;
    }

    @Override
    public List<CompilationUnit> getCompilationUnits() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Interface createBasicInterface() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected TopLevelClass getSupportClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertOneMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addCommonInsertInterface(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicInsertMultipleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertMultipleMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralCountMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralDeleteMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectListField(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralSelectMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectDistinctMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralSelectOneMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralUpdateMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateAllMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicSelectOneMethod(Interface interfaze, boolean reuseResultMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertSelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeySelectiveMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicInsertMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean addBasicSelectManyMethod(Interface interfaze) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractJavaGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public DynamicSqlMapperGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
