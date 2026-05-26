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

import static org.mybatis.generator.internal.util.StringUtility.stringContainsSpace;
import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class ColumnOverride extends PropertyHolder {

    private final String columnName;

    @Nullable
    private final String javaProperty;

    @Nullable
    private final String jdbcType;

    @Nullable
    private final String javaType;

    @Nullable
    private final String typeHandler;

    private final boolean isColumnNameDelimited;

    /**
     * If true, the column is a GENERATED ALWAYS column which means
     * that it should not be used in insert or update statements.
     */
    private final boolean isGeneratedAlways;

    protected ColumnOverride(Builder builder) {
        super(builder);
        columnName = Objects.requireNonNull(builder.columnName);
        javaProperty = builder.javaProperty;
        jdbcType = builder.jdbcType;
        javaType = builder.javaType;
        typeHandler = builder.typeHandler;
        isGeneratedAlways = builder.isGeneratedAlways;
        isColumnNameDelimited = Objects.requireNonNullElseGet(builder.isColumnNameDelimited, () -> stringContainsSpace(columnName));
    }

    public String getColumnName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getJavaProperty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getJavaType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getJdbcType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getTypeHandler() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isColumnNameDelimited() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isGeneratedAlways() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validate(List<String> errors, String tableName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private String columnName;

        @Nullable
        private String javaProperty;

        @Nullable
        private String jdbcType;

        @Nullable
        private String javaType;

        @Nullable
        private String typeHandler;

        @Nullable
        private Boolean isColumnNameDelimited;

        private boolean isGeneratedAlways;

        public Builder withColumnName(@Nullable String columnName) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaProperty(@Nullable String javaProperty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJdbcType(@Nullable String jdbcType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withJavaType(@Nullable String javaType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTypeHandler(@Nullable String typeHandler) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withColumnNameDelimited(@Nullable Boolean isColumnNameDelimited) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withGeneratedAlways(boolean isGeneratedAlways) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ColumnOverride build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
