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
package org.mybatis.generator.api.dom.java;

import java.util.Objects;
import org.jspecify.annotations.Nullable;

public class PrimitiveTypeWrapper extends FullyQualifiedJavaType {

    @Nullable
    private static PrimitiveTypeWrapper booleanInstance;

    @Nullable
    private static PrimitiveTypeWrapper byteInstance;

    @Nullable
    private static PrimitiveTypeWrapper characterInstance;

    @Nullable
    private static PrimitiveTypeWrapper doubleInstance;

    @Nullable
    private static PrimitiveTypeWrapper floatInstance;

    @Nullable
    private static PrimitiveTypeWrapper integerInstance;

    @Nullable
    private static PrimitiveTypeWrapper longInstance;

    @Nullable
    private static PrimitiveTypeWrapper shortInstance;

    private final String toPrimitiveMethod;

    /**
     * Use the static getXXXInstance methods to gain access to one of the type
     * wrappers.
     *
     * @param fullyQualifiedName
     *            fully qualified name of the wrapper type
     * @param toPrimitiveMethod
     *            the method that returns the wrapped primitive
     */
    private PrimitiveTypeWrapper(String fullyQualifiedName, String toPrimitiveMethod) {
        super(fullyQualifiedName);
        this.toPrimitiveMethod = toPrimitiveMethod;
    }

    public String getToPrimitiveMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getBooleanInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getByteInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getCharacterInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getDoubleInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getFloatInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getIntegerInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getLongInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static PrimitiveTypeWrapper getShortInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
