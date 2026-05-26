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
import org.mybatis.generator.api.KnownRuntime;

public class ClientGeneratorConfiguration extends PropertyHolder {

    private final String targetPackage;

    private final String targetProject;

    @Nullable
    private final LegacyClientType legacyClientType;

    protected ClientGeneratorConfiguration(Builder builder) {
        super(builder);
        targetPackage = Objects.requireNonNull(builder.targetPackage);
        targetProject = Objects.requireNonNull(builder.targetProject);
        legacyClientType = builder.legacyClientType;
    }

    public String getTargetProject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getTargetPackage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<LegacyClientType> getLegacyClientType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validate(List<String> errors, String contextId, KnownRuntime knownRuntime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean requiresXmlMapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends AbstractBuilder<Builder> {

        @Nullable
        private String targetPackage;

        @Nullable
        private String targetProject;

        @Nullable
        private LegacyClientType legacyClientType;

        public Builder withTargetPackage(@Nullable String targetPackage) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withTargetProject(@Nullable String targetProject) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withLegacyClientType(@Nullable LegacyClientType legacyClientType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public ClientGeneratorConfiguration build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        protected Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    public enum LegacyClientType {

        //$NON-NLS-1$
        ANNOTATED_MAPPER("AnnotatedMapper"),
        //$NON-NLS-1$
        MIXED_MAPPER("MixedMapper"),
        //$NON-NLS-1$
        XML_MAPPER("XmlMapper");

        private final String alias;

        LegacyClientType(String alias) {
            this.alias = alias;
        }

        @Nullable
        public static LegacyClientType getByAlias(String alias) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
