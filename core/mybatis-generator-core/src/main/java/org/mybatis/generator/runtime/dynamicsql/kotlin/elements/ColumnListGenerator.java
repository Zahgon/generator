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
import java.util.Set;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinModifier;
import org.mybatis.generator.api.dom.kotlin.KotlinProperty;
import org.mybatis.generator.codegen.AbstractGenerator;
import org.mybatis.generator.runtime.dynamicsql.kotlin.elements.KotlinFragmentGenerator.FieldNameAndImport;

public class ColumnListGenerator extends AbstractGenerator {

    private final String supportObjectImport;

    private final String tableFieldName;

    private final KotlinFragmentGenerator fragmentGenerator;

    private ColumnListGenerator(Builder builder) {
        super(builder);
        supportObjectImport = Objects.requireNonNull(builder.supportObjectImport);
        tableFieldName = Objects.requireNonNull(builder.tableFieldName);
        fragmentGenerator = Objects.requireNonNull(builder.fragmentGenerator);
    }

    public KotlinPropertyAndImports generatePropertyAndImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private FieldNameAndImport calculateFieldAndImport(IntrospectedColumn column) {
        return fragmentGenerator.calculateFieldNameAndImport(tableFieldName, supportObjectImport, column);
    }

    private String getInitializationString(List<FieldNameAndImport> fieldsAndImports) {
        return fieldsAndImports.stream().map(FieldNameAndImport::fieldName).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        Collectors.joining(", ", "listOf(", ")"));
    }

    private Set<String> getImports(List<FieldNameAndImport> fieldsAndImports) {
        return fieldsAndImports.stream().map(FieldNameAndImport::importString).collect(Collectors.toSet());
    }

    public boolean callPlugins(KotlinProperty kotlinProperty, KotlinFile kotlinFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractGeneratorBuilder<Builder> {

        @Nullable
        private String supportObjectImport;

        @Nullable
        private String tableFieldName;

        @Nullable
        private KotlinFragmentGenerator fragmentGenerator;

        public Builder withSupportObjectImport(String supportObjectImport) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTableFieldName(String tableFieldName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withFragmentGenerator(KotlinFragmentGenerator fragmentGenerator) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ColumnListGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
