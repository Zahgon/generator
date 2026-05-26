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
package org.mybatis.generator.api.dom.kotlin;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class KotlinType extends KotlinNamedItemContainer {

    public static final String DEFAULT_COMPANION_OBJECT_NAME = "companion";

    private final List<KotlinProperty> constructorProperties = new ArrayList<>();

    private final Type type;

    private final Set<String> superTypes = new HashSet<>();

    public enum Type {

        //$NON-NLS-1$
        CLASS("class"),
        //$NON-NLS-1$
        INTERFACE("interface"),
        //$NON-NLS-1$
        OBJECT("object"),
        //$NON-NLS-1$
        COMPANION_OBJECT("companion object");

        private final String value;

        Type(String value) {
            this.value = value;
        }

        public String getValue() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    private KotlinType(Builder builder) {
        super(builder);
        this.type = Objects.requireNonNull(builder.type);
        constructorProperties.addAll(builder.constructorProperties);
        superTypes.addAll(builder.superTypes);
    }

    public List<KotlinProperty> getConstructorProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Type getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getSuperTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addConstructorProperty(KotlinProperty property) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSuperType(String superType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R accept(KotlinNamedItemVisitor<R> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newClass(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newInterface(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newObject(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newCompanionObject() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder newCompanionObject(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static class Builder extends NamedItemContainerBuilder<Builder> {

        private final Type type;

        private final List<KotlinProperty> constructorProperties = new ArrayList<>();

        private final List<String> superTypes = new ArrayList<>();

        private Builder(Type type, String name) {
            super(name);
            this.type = type;
        }

        public Builder withConstructorProperty(KotlinProperty kotlinProperty) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public Builder withSuperType(String superType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder getThis() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        public KotlinType build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
