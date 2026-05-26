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
package org.mybatis.generator.config;

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.exception.InvalidConfigurationException;

public class Configuration {

    private final List<Context> contexts;

    private final List<String> classPathEntries;

    @Nullable
    private final IndentationConfiguration indentationConfiguration;

    @Nullable
    private final JavaMergeConfiguration javaMergeConfiguration;

    private Configuration(Builder builder) {
        contexts = builder.contexts;
        classPathEntries = builder.classPathEntries;
        indentationConfiguration = builder.indentationConfiguration;
        javaMergeConfiguration = builder.javaMergeConfiguration;
    }

    public List<String> getClassPathEntries() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Context> getContexts() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<IndentationConfiguration> getIndentationConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<JavaMergeConfiguration> getJavaMergeConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method does a simple validation, it makes sure that all required fields have been filled in and that all
     * implementation classes exist and are of the proper type. It does not do any more complex operations such as
     * validating that database tables exist or validating that named columns exist
     *
     * @throws InvalidConfigurationException
     *             the invalid configuration exception
     */
    public void validate() throws InvalidConfigurationException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private final List<Context> contexts = new ArrayList<>();

        private final List<String> classPathEntries = new ArrayList<>();

        @Nullable
        private IndentationConfiguration indentationConfiguration;

        @Nullable
        private JavaMergeConfiguration javaMergeConfiguration;

        public Builder withContext(Context context) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withClassPathEntry(@Nullable String classPathEntry) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withIndentationConfiguration(IndentationConfiguration indentationConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaMergeConfiguration(JavaMergeConfiguration javaMergeConfiguration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Configuration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
