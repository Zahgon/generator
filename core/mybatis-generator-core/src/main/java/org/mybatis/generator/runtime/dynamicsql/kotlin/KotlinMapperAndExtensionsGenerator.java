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

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.List;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinType;
import org.mybatis.generator.codegen.AbstractKotlinGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.BasicInsertFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.BasicMultipleInsertFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.BasicSelectManyFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.BasicSelectOneFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.ColumnListGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.DeleteByPrimaryKeyExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralCountExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralDeleteExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralSelectDistinctExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralSelectExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralSelectOneExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.GeneralUpdateExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.InsertExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.InsertMultipleExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.InsertMultipleVarargExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.InsertSelectiveExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.KotlinFragmentGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.KotlinPropertyAndImports;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.SelectByPrimaryKeyExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.UpdateAllColumnsExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.UpdateByPrimaryKeyExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.UpdateByPrimaryKeySelectiveExtensionFunctionGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.UpdateSelectiveColumnsExtensionFunctionGenerator;

public class KotlinMapperAndExtensionsGenerator extends AbstractKotlinGenerator {

    // record type for insert, select, update
    protected final FullyQualifiedKotlinType recordType;

    // id to use for the common result map
    protected final String resultMapId;

    protected final KotlinFragmentGenerator fragmentGenerator;

    protected final KotlinDynamicSqlSupportClassGenerator supportClassGenerator;

    protected final boolean hasGeneratedKeys;

    public KotlinMapperAndExtensionsGenerator(Builder builder) {
        super(builder);
        supportClassGenerator = initializeSubBuilder(new KotlinDynamicSqlSupportClassGenerator.Builder()).build();
        recordType = new FullyQualifiedKotlinType(introspectedTable.getKotlinRecordType());
        //$NON-NLS-1$
        resultMapId = recordType.getShortNameWithoutTypeArguments() + "Result";
        fragmentGenerator = new KotlinFragmentGenerator.Builder().withIntrospectedTable(introspectedTable).withResultMapId(resultMapId).withDynamicSqlSupportClassGenerator(supportClassGenerator).withTableFieldName(supportClassGenerator.getTablePropertyName()).build();
        hasGeneratedKeys = introspectedTable.getGeneratedKey().isPresent();
    }

    @Override
    public List<KotlinFile> getKotlinFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected KotlinFile createMapperInterfaceFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected KotlinType createMapperInterfaceType(KotlinFile mapperFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicInsertFunction(KotlinFile mapperFile, KotlinType mapperType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicInsertMultipleFunction(KotlinFile mapperFile, KotlinType mapperType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addBasicSelectOneFunction(KotlinFile mapperFile, KotlinType mapperType, boolean reuseResultMap) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected boolean addBasicSelectManyFunction(KotlinFile mapperFile, KotlinType mapperType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertOneExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addCommonInsertInterface(KotlinFile mapperFile, KotlinType mapperType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertMultipleExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertMultipleVarargExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralCountExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralDeleteExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addColumnListProperty(KotlinFile mapperFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralSelectExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectDistinctExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralSelectOneExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addGeneralUpdateExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateAllColumnsExtensionFunction(KotlinFile mapperFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateSelectiveColumnsExtensionFunction(KotlinFile mapperFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addDeleteByPrimaryKeyExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addInsertSelectiveExtensionFunction(KotlinFile mapperFile, KotlinType mapperType, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addSelectByPrimaryKeyExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeyExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void addUpdateByPrimaryKeySelectiveExtensionFunction(KotlinFile mapperFile, String mapperName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractKotlinGeneratorBuilder<Builder> {

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public KotlinMapperAndExtensionsGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
