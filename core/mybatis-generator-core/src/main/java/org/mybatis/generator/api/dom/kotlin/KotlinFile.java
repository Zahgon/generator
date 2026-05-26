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
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import org.jspecify.annotations.Nullable;

public class KotlinFile {

    private final String fileName;

    private final List<String> fileCommentLines = new ArrayList<>();

    private final Set<String> imports = new TreeSet<>();

    @Nullable
    private String packageDefinition;

    private final List<KotlinNamedItem> namedItems = new ArrayList<>();

    public KotlinFile(String fileName) {
        Objects.requireNonNull(fileName);
        if (fileName.endsWith(".kt")) {
            //$NON-NLS-1$
            this.fileName = fileName;
        } else {
            //$NON-NLS-1$
            this.fileName = fileName + ".kt";
        }
    }

    public String getFileName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> getFileCommentLines() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addFileCommentLine(String fileCommentLine) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<String> getImports() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addImport(String i) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addImports(Collection<String> imports) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Optional<String> getPackage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void setPackage(String p) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addNamedItem(KotlinNamedItem namedItem) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<KotlinNamedItem> getNamedItems() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
