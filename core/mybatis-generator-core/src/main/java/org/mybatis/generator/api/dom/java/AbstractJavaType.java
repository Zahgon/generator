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
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public abstract class AbstractJavaType extends JavaElement {

    private final FullyQualifiedJavaType type;

    private final Set<FullyQualifiedJavaType> superInterfaceTypes = new LinkedHashSet<>();

    private final List<InnerClass> innerClasses = new ArrayList<>();

    private final List<InnerEnum> innerEnums = new ArrayList<>();

    private final List<InnerInterface> innerInterfaces = new ArrayList<>();

    private final List<InnerRecord> innerRecords = new ArrayList<>();

    private final List<Field> fields = new ArrayList<>();

    private final List<Method> methods = new ArrayList<>();

    protected AbstractJavaType(FullyQualifiedJavaType type) {
        this.type = type;
    }

    protected AbstractJavaType(String type) {
        this.type = new FullyQualifiedJavaType(type);
    }

    public List<InnerClass> getInnerClasses() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInnerClass(InnerClass innerClass) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<InnerEnum> getInnerEnums() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInnerEnum(InnerEnum innerEnum) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<InnerInterface> getInnerInterfaces() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInnerInterface(InnerInterface innerInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<InnerRecord> getInnerRecords() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addInnerRecord(InnerRecord innerRecord) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Field> getFields() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addField(Field field) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Method> getMethods() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addMethod(Method method) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addSuperInterface(FullyQualifiedJavaType superInterface) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public FullyQualifiedJavaType getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Set<FullyQualifiedJavaType> getSuperInterfaceTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
