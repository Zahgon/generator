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
import java.util.List;
import java.util.Optional;
import org.jspecify.annotations.Nullable;

/**
 * This class encapsulates the idea of an inner class - it has methods that make it easy to generate inner classes.
 *
 * @author Jeff Butler
 */
public class InnerClass extends AbstractJavaType {

    private final List<TypeParameter> typeParameters = new ArrayList<>();

    @Nullable
    private FullyQualifiedJavaType superClass;

    private boolean isAbstract;

    private final List<InitializationBlock> initializationBlocks = new ArrayList<>();

    private boolean isFinal;

    public InnerClass(FullyQualifiedJavaType type) {
        super(type);
    }

    public InnerClass(String type) {
        super(type);
    }

    public Optional<FullyQualifiedJavaType> getSuperClass() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuperClass(FullyQualifiedJavaType superClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setSuperClass(String superClassType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<TypeParameter> getTypeParameters() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addTypeParameter(TypeParameter typeParameter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<InitializationBlock> getInitializationBlocks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInitializationBlock(InitializationBlock initializationBlock) {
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

    public Method generateBasicConstructor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
