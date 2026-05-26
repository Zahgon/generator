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

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.StringTokenizer;
import java.util.stream.Collectors;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.exception.TypeParsingException;

public class FullyQualifiedJavaType implements Comparable<FullyQualifiedJavaType> {

    //$NON-NLS-1$
    private static final String JAVA_LANG = "java.lang";

    @Nullable
    private static FullyQualifiedJavaType intInstance = null;

    @Nullable
    private static FullyQualifiedJavaType stringInstance = null;

    @Nullable
    private static FullyQualifiedJavaType booleanPrimitiveInstance = null;

    @Nullable
    private static FullyQualifiedJavaType objectInstance = null;

    @Nullable
    private static FullyQualifiedJavaType dateInstance = null;

    @Nullable
    private static FullyQualifiedJavaType criteriaInstance = null;

    @Nullable
    private static FullyQualifiedJavaType generatedCriteriaInstance = null;

    /**
     * The short name without any generic arguments.
     */
    //$NON-NLS-1$
    private String baseShortName = "";

    /**
     * The fully qualified name without any generic arguments.
     */
    //$NON-NLS-1$
    private String baseQualifiedName = "";

    private boolean explicitlyImported;

    //$NON-NLS-1$
    private String packageName = "";

    private boolean primitive;

    private boolean isArray;

    @Nullable
    private PrimitiveTypeWrapper primitiveTypeWrapper;

    private final List<FullyQualifiedJavaType> typeArguments;

    // the following three values are used for dealing with wildcard types
    private boolean wildcardType;

    private boolean boundedWildcard;

    private boolean extendsBoundedWildcard;

    /**
     * Use this constructor to construct a generic type with the specified type parameters.
     *
     * @param fullTypeSpecification
     *            the full type specification
     */
    public FullyQualifiedJavaType(String fullTypeSpecification) {
        super();
        typeArguments = new ArrayList<>();
        parse(fullTypeSpecification);
    }

    public boolean isExplicitlyImported() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns the fully qualified name - including any generic type parameters.
     *
     * @return Returns the fullyQualifiedName.
     */
    public String getFullyQualifiedName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getFullyQualifiedNameWithoutTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The name (fully qualified) that should be imported.
     *
     * @return the fully qualified name that should be imported. Does not include the wildcard bounds.
     */
    public String getImportName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a list of Strings that are the fully qualified names of this type, and any generic type argument
     * associated with this type.
     *
     * @return the import list
     */
    public List<String> getImportList() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateActualImport(String name) {
        String answer = name;
        if (this.isArray()) {
            int index = name.indexOf('[');
            if (index != -1) {
                answer = name.substring(0, index);
            }
        }
        return answer;
    }

    public String getPackageName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getShortName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getShortNameWithoutTypeArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String calculateBaseType(String name) {
        StringBuilder sb = new StringBuilder();
        if (wildcardType) {
            sb.append('?');
            if (boundedWildcard) {
                if (extendsBoundedWildcard) {
                    //$NON-NLS-1$
                    sb.append(" extends ");
                } else {
                    //$NON-NLS-1$
                    sb.append(" super ");
                }
                sb.append(name);
            }
        } else {
            sb.append(name);
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isPrimitive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public PrimitiveTypeWrapper getPrimitiveTypeWrapper() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getIntInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getNewListInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getNewHashMapInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getNewArrayListInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getNewIteratorInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getStringInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getBooleanPrimitiveInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getObjectInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getDateInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getCriteriaInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static FullyQualifiedJavaType getGeneratedCriteriaInstance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int compareTo(FullyQualifiedJavaType other) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTypeArgument(FullyQualifiedJavaType type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void parse(String fullTypeSpecification) {
        String spec = fullTypeSpecification.trim();
        if (spec.startsWith("?")) {
            //$NON-NLS-1$
            wildcardType = true;
            spec = spec.substring(1).trim();
            if (spec.startsWith("extends ")) {
                //$NON-NLS-1$
                boundedWildcard = true;
                extendsBoundedWildcard = true;
                // "extends ".length()
                spec = spec.substring(8);
            } else if (spec.startsWith("super ")) {
                //$NON-NLS-1$
                boundedWildcard = true;
                extendsBoundedWildcard = false;
                // "super ".length()
                spec = spec.substring(6);
            } else {
                boundedWildcard = false;
            }
            parse(spec);
        } else {
            int index = fullTypeSpecification.indexOf('<');
            if (index == -1) {
                simpleParse(fullTypeSpecification);
            } else {
                simpleParse(fullTypeSpecification.substring(0, index));
                int endIndex = fullTypeSpecification.lastIndexOf('>');
                if (endIndex == -1) {
                    //$NON-NLS-1$
                    throw new TypeParsingException(getString("RuntimeError.22", fullTypeSpecification));
                }
                genericParse(fullTypeSpecification.substring(index, endIndex + 1));
            }
            // this is far from a perfect test for detecting arrays, but is close
            // enough for most cases. It will not detect an improperly specified
            // array type like byte], but it will detect byte[] and byte[ ]
            // which are both valid
            //$NON-NLS-1$
            isArray = fullTypeSpecification.endsWith("]");
        }
    }

    private void simpleParse(String typeSpecification) {
        baseQualifiedName = typeSpecification.trim();
        if (baseQualifiedName.contains(".")) {
            //$NON-NLS-1$
            packageName = getPackage(baseQualifiedName);
            baseShortName = baseQualifiedName.substring(packageName.length() + 1);
            int index = baseShortName.lastIndexOf('.');
            if (index != -1) {
                baseShortName = baseShortName.substring(index + 1);
            }
            //$NON-NLS-1$
            explicitlyImported = !JAVA_LANG.equals(packageName);
        } else {
            baseShortName = baseQualifiedName;
            explicitlyImported = false;
            //$NON-NLS-1$
            packageName = "";
            switch(baseQualifiedName) {
                case //$NON-NLS-1$
                "byte":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getByteInstance();
                    break;
                case //$NON-NLS-1$
                "short":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getShortInstance();
                    break;
                case //$NON-NLS-1$
                "int":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getIntegerInstance();
                    break;
                case //$NON-NLS-1$
                "long":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getLongInstance();
                    break;
                case //$NON-NLS-1$
                "char":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getCharacterInstance();
                    break;
                case //$NON-NLS-1$
                "float":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getFloatInstance();
                    break;
                case //$NON-NLS-1$
                "double":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getDoubleInstance();
                    break;
                case //$NON-NLS-1$
                "boolean":
                    primitive = true;
                    primitiveTypeWrapper = PrimitiveTypeWrapper.getBooleanInstance();
                    break;
                default:
                    primitive = false;
                    primitiveTypeWrapper = null;
                    break;
            }
        }
    }

    private void genericParse(String genericSpecification) {
        int lastIndex = genericSpecification.lastIndexOf('>');
        if (lastIndex == -1) {
            // shouldn't happen - should be caught already, but just in case...
            //$NON-NLS-1$
            throw new TypeParsingException(getString("RuntimeError.22", genericSpecification));
        }
        String argumentString = genericSpecification.substring(1, lastIndex);
        // need to find "," outside a <> bounds
        //$NON-NLS-1$
        StringTokenizer st = new StringTokenizer(argumentString, ",<>", true);
        int openCount = 0;
        StringBuilder sb = new StringBuilder();
        while (st.hasMoreTokens()) {
            String token = st.nextToken();
            if ("<".equals(token)) {
                //$NON-NLS-1$
                sb.append(token);
                openCount++;
            } else if (">".equals(token)) {
                //$NON-NLS-1$
                sb.append(token);
                openCount--;
            } else if (",".equals(token)) {
                //$NON-NLS-1$
                if (openCount == 0) {
                    typeArguments.add(new FullyQualifiedJavaType(sb.toString()));
                    sb.setLength(0);
                } else {
                    sb.append(token);
                }
            } else {
                sb.append(token);
            }
        }
        if (openCount != 0) {
            //$NON-NLS-1$
            throw new TypeParsingException(getString("RuntimeError.22", genericSpecification));
        }
        String finalType = sb.toString();
        if (stringHasValue(finalType)) {
            typeArguments.add(new FullyQualifiedJavaType(finalType));
        }
    }

    /**
     * Returns the package name of a fully qualified type.
     *
     * <p>This method calculates the package as the part of the fully qualified name up to, but not including, the last
     * element. Therefore, it does not support fully qualified inner classes. Not totally foolproof, but correct in
     * most instances.
     *
     * @param baseQualifiedName
     *            the base qualified name
     *
     * @return the package
     */
    private static String getPackage(String baseQualifiedName) {
        int index = baseQualifiedName.lastIndexOf('.');
        return baseQualifiedName.substring(0, index);
    }

    public boolean isArray() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FullyQualifiedJavaType> getTypeArguments() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
