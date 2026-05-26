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

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

public class Method extends JavaElement {

    private final List<String> bodyLines = new ArrayList<>();

    private boolean constructor;

    @Nullable
    private FullyQualifiedJavaType returnType;

    private String name;

    private final List<TypeParameter> typeParameters = new ArrayList<>();

    private final List<Parameter> parameters = new ArrayList<>();

    private final List<FullyQualifiedJavaType> exceptions = new ArrayList<>();

    private boolean isSynchronized;

    private boolean isNative;

    private boolean isDefault;

    private boolean isAbstract;

    private boolean isFinal;

    private final List<String> returnTypeAnnotations = new ArrayList<>();

    public Method(String name) {
        this.name = name;
    }

    /**
     * Copy constructor. Not a truly deep copy, but close enough for most purposes.
     *
     * @param original
     *            the original
     */
    public Method(Method original) {
        super(original);
        this.bodyLines.addAll(original.bodyLines);
        this.constructor = original.constructor;
        this.exceptions.addAll(original.exceptions);
        this.name = original.name;
        this.typeParameters.addAll(original.typeParameters);
        this.parameters.addAll(original.parameters);
        this.returnType = original.returnType;
        this.isNative = original.isNative;
        this.isSynchronized = original.isSynchronized;
        this.isDefault = original.isDefault;
        this.isAbstract = original.isAbstract;
        this.isFinal = original.isFinal;
    }

    public List<String> getBodyLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBodyLine(String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBodyLine(int index, String line) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBodyLines(Collection<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addBodyLines(int index, Collection<String> lines) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setConstructor(boolean constructor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setName(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeParameter> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTypeParameter(TypeParameter typeParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTypeParameter(int index, TypeParameter typeParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Parameter> getParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameter(Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addParameter(int index, Parameter parameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<FullyQualifiedJavaType> getReturnType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setReturnType(FullyQualifiedJavaType returnType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<FullyQualifiedJavaType> getExceptions() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addException(FullyQualifiedJavaType exception) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isSynchronized() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSynchronized(boolean isSynchronized) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isNative() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setNative(boolean isNative) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isDefault() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setDefault(boolean isDefault) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isAbstract() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setAbstract(boolean isAbstract) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isFinal() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setFinal(boolean isFinal) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getReturnTypeAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addReturnTypeAnnotation(String annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
