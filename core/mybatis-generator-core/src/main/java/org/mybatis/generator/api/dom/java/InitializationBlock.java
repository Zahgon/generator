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
import java.util.List;

public class InitializationBlock {

    private boolean isStatic;

    private final List<String> bodyLines = new ArrayList<>();

    private final List<String> javaDocLines = new ArrayList<>();

    public InitializationBlock() {
        this(false);
    }

    public InitializationBlock(boolean isStatic) {
        this.isStatic = isStatic;
    }

    public boolean isStatic() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setStatic(boolean isStatic) {
        throw new UnsupportedOperationException("STUB: not implemented");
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

    public List<String> getJavaDocLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addJavaDocLine(String javaDocLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
