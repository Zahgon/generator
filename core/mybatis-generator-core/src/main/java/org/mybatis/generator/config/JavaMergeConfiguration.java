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

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class JavaMergeConfiguration {

    private final boolean isLexicalPreserving;

    private final ImportSortStrategy importSortStrategy;

    private final MergeStrategy mergeStrategy;

    private JavaMergeConfiguration(Builder builder) {
        isLexicalPreserving = builder.isLexicalPreserving;
        importSortStrategy = Objects.requireNonNullElse(builder.importSortStrategy, ImportSortStrategy.ECLIPSE);
        mergeStrategy = Objects.requireNonNullElse(builder.mergeStrategy, MergeStrategy.MERGE_INTO_EXISTING);
    }

    public boolean isLexicalPreserving() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public MergeStrategy mergeStrategy() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public ImportSortStrategy importSortType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaMergeConfiguration defaultMergeConfiguration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder {

        private boolean isLexicalPreserving;

        @Nullable
        private ImportSortStrategy importSortStrategy;

        @Nullable
        private MergeStrategy mergeStrategy;

        public Builder isLexicalPreserving(boolean isLexicalPreserving) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withImportSortType(@Nullable ImportSortStrategy importSortStrategy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withMergeStrategy(@Nullable MergeStrategy mergeStrategy) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JavaMergeConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
