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

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.KotlinArg;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinFunction;
import org.mybatis.generator.runtime.KotlinFunctionAndImports;
import org.mybatis.generator.runtime.KotlinFunctionParts;
import org.mybatis.generator.runtime.mybatis3.ListUtilities;

public class InsertSelectiveExtensionFunctionGenerator extends AbstractKotlinMapperFunctionGenerator {

    private final FullyQualifiedKotlinType recordType;

    private final String mapperName;

    private final String supportObjectImport;

    private final KotlinFragmentGenerator fragmentGenerator;

    private InsertSelectiveExtensionFunctionGenerator(Builder builder) {
        super(builder);
        recordType = Objects.requireNonNull(builder.recordType);
        mapperName = Objects.requireNonNull(builder.mapperName);
        supportObjectImport = Objects.requireNonNull(builder.supportObjectImport);
        fragmentGenerator = Objects.requireNonNull(builder.fragmentGenerator);
    }

    @Override
    public Optional<KotlinFunctionAndImports> generateFunctionAndImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KotlinFunctionParts generateBody() {
        KotlinFunctionParts.Builder builder = new KotlinFunctionParts.Builder();
        builder.withCodeLine(//$NON-NLS-1$
        "insert(this::insert, row, " + tableFieldName + //$NON-NLS-1$
        ") {");
        List<IntrospectedColumn> columns = ListUtilities.filterColumnsForInsert(introspectedTable.getAllColumns());
        for (IntrospectedColumn column : columns) {
            KotlinFragmentGenerator.FieldNameAndImport fieldNameAndImport = fragmentGenerator.calculateFieldNameAndImport(tableFieldName, supportObjectImport, column);
            builder.withImport(fieldNameAndImport.importString());
            if (generateNonNullMethod(column)) {
                builder.withCodeLine(//$NON-NLS-1$
                Indenter.kotlinIndent(1) + "withMappedColumn(" + fieldNameAndImport.fieldName() + //$NON-NLS-1$
                ")");
            } else {
                builder.withCodeLine(//$NON-NLS-1$
                Indenter.kotlinIndent(1) + "withMappedColumnWhenPresent(" + fieldNameAndImport.fieldName() + //$NON-NLS-1$
                ", row::" + column.getJavaProperty() + //$NON-NLS-1$
                ")");
            }
        }
        return //$NON-NLS-1$
        builder.withCodeLine("}").build();
    }

    private boolean generateNonNullMethod(IntrospectedColumn column) {
        return column.isSequenceColumn() || (!introspectedTable.generateKotlinV1Model() && !column.isNullable());
    }

    @Override
    public boolean callPlugins(KotlinFunction kotlinFunction, KotlinFile kotlinFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends BaseBuilder<Builder> {

        @Nullable
        private FullyQualifiedKotlinType recordType;

        @Nullable
        private String mapperName;

        @Nullable
        private String supportObjectImport;

        @Nullable
        private KotlinFragmentGenerator fragmentGenerator;

        public Builder withRecordType(FullyQualifiedKotlinType recordType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withMapperName(String mapperName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withSupportObjectImport(String supportObjectImport) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withFragmentGenerator(KotlinFragmentGenerator fragmentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public InsertSelectiveExtensionFunctionGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
