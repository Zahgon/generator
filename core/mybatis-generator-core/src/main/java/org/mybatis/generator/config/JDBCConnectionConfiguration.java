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
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class JDBCConnectionConfiguration extends PropertyHolder {

    private final String driverClass;

    private final String connectionURL;

    @Nullable
    private final String userId;

    @Nullable
    private final String password;

    protected JDBCConnectionConfiguration(Builder builder) {
        super(builder);
        this.driverClass = Objects.requireNonNull(builder.driverClass);
        this.connectionURL = Objects.requireNonNull(builder.connectionURL);
        this.userId = builder.userId;
        this.password = builder.password;
    }

    public String getConnectionURL() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getPassword() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getUserId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getDriverClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validate(List<String> errors) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private String driverClass;

        @Nullable
        private String connectionURL;

        @Nullable
        private String userId;

        @Nullable
        private String password;

        public Builder withDriverClass(@Nullable String driverClass) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withConnectionURL(@Nullable String connectionURL) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withUserId(@Nullable String userId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withPassword(@Nullable String password) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public JDBCConnectionConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
