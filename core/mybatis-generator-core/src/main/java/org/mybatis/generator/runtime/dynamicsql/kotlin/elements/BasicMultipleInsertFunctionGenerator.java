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
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.dom.kotlin.FullyQualifiedKotlinType;
import org.mybatis.generator.api.dom.kotlin.KotlinArg;
import org.mybatis.generator.api.dom.kotlin.KotlinFile;
import org.mybatis.generator.api.dom.kotlin.KotlinFunction;
import org.mybatis.generator.config.GeneratedKey;
import org.mybatis.generator.runtime.KotlinFunctionAndImports;
import org.mybatis.generator.runtime.common.GeneratedKeyAnnotationUtility;

public class BasicMultipleInsertFunctionGenerator extends AbstractKotlinMapperFunctionGenerator {

    private final FullyQualifiedKotlinType recordType;

    private BasicMultipleInsertFunctionGenerator(Builder builder) {
        super(builder);
        recordType = Objects.requireNonNull(builder.recordType);
    }

    @Override
    public Optional<KotlinFunctionAndImports> generateFunctionAndImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private KotlinFunctionAndImports generateMethodWithGeneratedKeys(GeneratedKey gk) {
        Set<String> imports = new HashSet<>();
        //$NON-NLS-1$
        imports.add("org.mybatis.dynamic.sql.util.SqlProviderAdapter");
        //$NON-NLS-1$
        imports.add("org.apache.ibatis.annotations.InsertProvider");
        //$NON-NLS-1$
        imports.add("org.apache.ibatis.annotations.Param");
        KotlinFunction function = //$NON-NLS-1$
        KotlinFunction.newOneLineFunction("insertMultiple").withExplicitReturnType(//$NON-NLS-1$
        "Int").withArgument(//$NON-NLS-1$
        KotlinArg.newArg("insertStatement").withAnnotation(//$NON-NLS-1$
        "@Param(\"insertStatement\")").withDataType(//$NON-NLS-1$
        "String").build()).withArgument(//$NON-NLS-1$
        KotlinArg.newArg("records").withAnnotation(//$NON-NLS-1$
        "@Param(\"records\")").withDataType(//$NON-NLS-1$
        "List<" + recordType.getShortNameWithTypeArguments() + //$NON-NLS-1$
        ">").build()).withAnnotation(//$NON-NLS-1$
        "@InsertProvider(type = SqlProviderAdapter::class," + //$NON-NLS-1$
        " method = \"insertMultipleWithGeneratedKeys\")").build();
        commentGenerator.addGeneralFunctionComment(function, introspectedTable, imports);
        KotlinFunctionAndImports.Builder builder = KotlinFunctionAndImports.withFunction(function).withImports(imports).withImports(recordType.getImportList());
        GeneratedKeyAnnotationUtility.getKotlinMultiRowGeneratedKeyAnnotation(introspectedTable, gk).ifPresent(builder::withExtraFunctionParts);
        return builder.build();
    }

    @Override
    public boolean callPlugins(KotlinFunction kotlinFunction, KotlinFile kotlinFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends BaseBuilder<Builder> {

        @Nullable
        private FullyQualifiedKotlinType recordType;

        public Builder withRecordType(FullyQualifiedKotlinType recordType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public BasicMultipleInsertFunctionGenerator build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
