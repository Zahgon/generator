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
package org.mybatis.generator.internal.util;

import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import org.jspecify.annotations.Nullable;

public class StringUtility {

    /**
     * Utility class. No instances allowed
     */
    private StringUtility() {
        super();
    }

    @Nullable
    public static String trimToNull(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Nullable
    public static Boolean parseNullableBoolean(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean stringHasValue(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String stringValueOrElse(@Nullable String s, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T extends Throwable> String stringValueOrElseThrow(@Nullable String s, Supplier<T> exceptionSupplier) throws T {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String stringValueOrElseGet(@Nullable String s, Supplier<String> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T mapStringValueOrElseGet(@Nullable String s, Function<String, T> mapper, Supplier<T> supplier) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String mapStringValueOrElse(@Nullable String s, UnaryOperator<String> mapper, String defaultValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void ifStringHasValueElse(@Nullable String s, Consumer<String> consumer, Runnable runnable) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String composeFullyQualifiedTableName(@Nullable String catalog, @Nullable String schema, String tableName, char separator) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean stringContainsSpace(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String escapeStringForJava(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String escapeStringForKotlin(String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean isTrue(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static boolean stringContainsSQLWildcard(@Nullable String s) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Given an input string, tokenize on the commas and trim all tokens. Returns an empty set if the input string is
     * null.
     *
     * @param in string to tokenize.
     *
     * @return Set of tokens
     */
    public static Set<String> tokenize(@Nullable String in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String convertCamelCaseToSnakeCase(String in) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> removeLastEmptyLine(List<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
