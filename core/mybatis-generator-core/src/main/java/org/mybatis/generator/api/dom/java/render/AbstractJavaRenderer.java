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
package org.mybatis.generator.api.dom.java.render;

import static org.mybatis.generator.internal.util.StringUtility.stringHasValue;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.dom.java.AbstractJavaType;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.Field;
import org.mybatis.generator.api.dom.java.FullyQualifiedJavaType;
import org.mybatis.generator.api.dom.java.InitializationBlock;
import org.mybatis.generator.api.dom.java.InnerClass;
import org.mybatis.generator.api.dom.java.InnerEnum;
import org.mybatis.generator.api.dom.java.InnerInterface;
import org.mybatis.generator.api.dom.java.InnerRecord;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.api.dom.java.TypeParameter;
import org.mybatis.generator.internal.util.CustomCollectors;

public abstract class AbstractJavaRenderer {

    protected final Indenter indenter;

    private final FieldRenderer fieldRenderer;

    private final MethodRenderer methodRenderer;

    private final TypeParameterRenderer typeParameterRenderer;

    @Nullable
    private InnerClassRenderer innerClassRenderer;

    @Nullable
    private InnerEnumRenderer innerEnumRenderer;

    @Nullable
    private InnerInterfaceRenderer innerInterfaceRenderer;

    @Nullable
    private InnerRecordRenderer innerRecordRenderer;

    protected AbstractJavaRenderer(Indenter indenter) {
        this.indenter = Objects.requireNonNull(indenter);
        fieldRenderer = new FieldRenderer();
        methodRenderer = new MethodRenderer(indenter);
        typeParameterRenderer = new TypeParameterRenderer();
    }

    // should return an empty string if no type parameters
    public String renderTypeParameters(List<TypeParameter> typeParameters, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> renderFields(List<Field> fields, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderField(Field field, CompilationUnit compilationUnit) {
        return addEmptyLine(fieldRenderer.render(field, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderInitializationBlocks(List<InitializationBlock> initializationBlocks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderInitializationBlock(InitializationBlock initializationBlock) {
        InitializationBlockRenderer initializationBlockRenderer = new InitializationBlockRenderer(indenter);
        return addEmptyLine(initializationBlockRenderer.render(initializationBlock).stream().map(this::javaIndent));
    }

    public List<String> renderClassOrEnumMethods(List<Method> methods, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> renderInterfaceMethods(List<Method> methods, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderMethod(Method method, boolean inInterface, CompilationUnit compilationUnit) {
        return addEmptyLine(methodRenderer.render(method, inInterface, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderInnerClasses(List<InnerClass> innerClasses, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderInnerClass(InnerClass innerClass, CompilationUnit compilationUnit) {
        innerClassRenderer = Objects.requireNonNullElseGet(innerClassRenderer, () -> new InnerClassRenderer(indenter));
        return addEmptyLine(innerClassRenderer.render(innerClass, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderInnerInterfaces(List<InnerInterface> innerInterfaces, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderInnerInterface(InnerInterface innerInterface, CompilationUnit compilationUnit) {
        innerInterfaceRenderer = Objects.requireNonNullElseGet(innerInterfaceRenderer, () -> new InnerInterfaceRenderer(indenter));
        return addEmptyLine(innerInterfaceRenderer.render(innerInterface, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderInnerEnums(List<InnerEnum> innerEnums, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderInnerEnum(InnerEnum innerEnum, CompilationUnit compilationUnit) {
        innerEnumRenderer = Objects.requireNonNullElseGet(innerEnumRenderer, () -> new InnerEnumRenderer(indenter));
        return addEmptyLine(innerEnumRenderer.render(innerEnum, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderInnerRecords(List<InnerRecord> innerRecords, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> renderInnerRecord(InnerRecord innerRecord, CompilationUnit compilationUnit) {
        innerRecordRenderer = Objects.requireNonNullElseGet(innerRecordRenderer, () -> new InnerRecordRenderer(indenter));
        return addEmptyLine(innerRecordRenderer.render(innerRecord, compilationUnit).stream().map(this::javaIndent));
    }

    public List<String> renderPackage(CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> renderStaticImports(CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> renderImports(CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Set<String> renderImports(Set<FullyQualifiedJavaType> imports) {
        return imports.stream().map(FullyQualifiedJavaType::getImportList).flatMap(List::stream).map(this::toFullImport).collect(Collectors.toCollection(TreeSet::new));
    }

    private String toFullImport(String s) {
        //$NON-NLS-1$ //$NON-NLS-2$
        return "import " + s + ";";
    }

    protected List<String> renderInnerTypes(AbstractJavaType abstractJavaType, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Stream<String> addEmptyLine(Stream<String> in) {
        return //$NON-NLS-1$
        Stream.of(in, Stream.of("")).flatMap(Function.identity());
    }

    private String javaIndent(String in) {
        if (in.isEmpty()) {
            // don't indent empty lines
            return in;
        }
        return indenter.javaIndent(1) + in;
    }
}
