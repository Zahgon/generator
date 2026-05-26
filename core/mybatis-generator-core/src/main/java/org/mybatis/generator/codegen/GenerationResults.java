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
package org.mybatis.generator.codegen;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.GeneratedJavaFile;
import org.mybatis.generator.api.GeneratedKotlinFile;
import org.mybatis.generator.api.GeneratedXmlFile;
import org.mybatis.generator.api.GenericGeneratedFile;
import org.mybatis.generator.api.JavaFormatter;
import org.mybatis.generator.api.KotlinFormatter;
import org.mybatis.generator.api.XmlFormatter;

/**
 * Container for generated files from a single context.
 * Also includes information needed for writing those files to disk.
 */
public class GenerationResults {

    private final CalculatedContextValues contextValues;

    private final List<GeneratedJavaFile> generatedJavaFiles;

    private final List<GeneratedXmlFile> generatedXmlFiles;

    private final List<GeneratedKotlinFile> generatedKotlinFiles;

    private final List<GenericGeneratedFile> generatedGenericFiles;

    protected GenerationResults(Builder builder) {
        contextValues = Objects.requireNonNull(builder.contextValues);
        generatedJavaFiles = builder.generatedJavaFiles;
        generatedXmlFiles = builder.generatedXmlFiles;
        generatedKotlinFiles = builder.generatedKotlinFiles;
        generatedGenericFiles = builder.generatedGenericFiles;
    }

    public JavaFormatter javaFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public KotlinFormatter kotlinFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public XmlFormatter xmlFormatter() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String javaFileEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public String kotlinFileEncoding() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeneratedJavaFile> generatedJavaFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeneratedXmlFile> generatedXmlFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GeneratedKotlinFile> generatedKotlinFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<GenericGeneratedFile> generatedGenericFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int getNumberOfGeneratedFiles() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        @Nullable
        private CalculatedContextValues contextValues;

        private final List<GeneratedJavaFile> generatedJavaFiles = new ArrayList<>();

        private final List<GeneratedXmlFile> generatedXmlFiles = new ArrayList<>();

        private final List<GeneratedKotlinFile> generatedKotlinFiles = new ArrayList<>();

        private final List<GenericGeneratedFile> generatedGenericFiles = new ArrayList<>();

        public Builder withContextValues(CalculatedContextValues contextValues) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withGeneratedJavaFiles(List<GeneratedJavaFile> generatedJavaFiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withGeneratedKotlinFiles(List<GeneratedKotlinFile> generatedKotlinFiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withGeneratedXmlFiles(List<GeneratedXmlFile> generatedXmlFiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withGeneratedGenericFiles(List<GenericGeneratedFile> generatedGenericFiles) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public GenerationResults build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
