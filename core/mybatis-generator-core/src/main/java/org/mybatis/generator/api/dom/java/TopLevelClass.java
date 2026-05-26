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
import java.util.Set;
import java.util.TreeSet;

public class TopLevelClass extends InnerClass implements CompilationUnit {

    private final Set<FullyQualifiedJavaType> importedTypes = new TreeSet<>();

    private final Set<String> staticImports = new TreeSet<>();

    private final List<String> fileCommentLines = new ArrayList<>();

    public TopLevelClass(FullyQualifiedJavaType type) {
        super(type);
    }

    public TopLevelClass(String typeName) {
        this(new FullyQualifiedJavaType(typeName));
    }

    @Override
    public Set<FullyQualifiedJavaType> getImportedTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addImportedType(String importedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addImportedType(FullyQualifiedJavaType importedType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addFileCommentLine(String commentLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> getFileCommentLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addImportedTypes(Set<FullyQualifiedJavaType> importedTypes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Set<String> getStaticImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addStaticImport(String staticImport) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public void addStaticImports(Set<String> staticImports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public <R> R accept(CompilationUnitVisitor<R> visitor) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
