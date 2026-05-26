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

public abstract class JavaElement {

    private final List<String> javaDocLines = new ArrayList<>();

    private JavaVisibility visibility = JavaVisibility.DEFAULT;

    private boolean isStatic;

    private final List<String> annotations = new ArrayList<>();

    protected JavaElement() {
        super();
    }

    protected JavaElement(JavaElement original) {
        this.annotations.addAll(original.annotations);
        this.isStatic = original.isStatic;
        this.javaDocLines.addAll(original.javaDocLines);
        this.visibility = original.visibility;
    }

    public List<String> getJavaDocLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addJavaDocLine(String javaDocLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getAnnotations() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAnnotation(String annotation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addAnnotations(List<String> annotations) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public JavaVisibility getVisibility() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setVisibility(JavaVisibility visibility) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSuppressTypeWarningsAnnotation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isStatic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatic(boolean isStatic) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
