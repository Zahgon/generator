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

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.JavaDomUtils;
import org.mybatis.generator.api.dom.java.JavaVisibility;
import org.mybatis.generator.api.dom.java.Method;
import org.mybatis.generator.internal.util.CustomCollectors;

public class MethodRenderer {

    private final TypeParameterRenderer typeParameterRenderer = new TypeParameterRenderer();

    private final ParameterRenderer parameterRenderer = new ParameterRenderer();

    private final BodyLineRenderer bodyLineRenderer;

    public MethodRenderer(Indenter indenter) {
        bodyLineRenderer = new BodyLineRenderer(indenter);
    }

    public List<String> render(Method method, boolean inInterface, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String getFirstLine(Method method, boolean inInterface, CompilationUnit compilationUnit) {
        StringBuilder sb = new StringBuilder();
        sb.append(renderVisibility(method, inInterface));
        if (method.isAbstract() && !inInterface) {
            //$NON-NLS-1$
            sb.append("abstract ");
        }
        if (method.isDefault()) {
            //$NON-NLS-1$
            sb.append("default ");
        }
        if (method.isStatic()) {
            //$NON-NLS-1$
            sb.append("static ");
        }
        if (method.isFinal()) {
            //$NON-NLS-1$
            sb.append("final ");
        }
        if (method.isSynchronized()) {
            //$NON-NLS-1$
            sb.append("synchronized ");
        }
        if (method.isNative()) {
            //$NON-NLS-1$
            sb.append("native ");
        }
        sb.append(renderTypeParameters(method, compilationUnit));
        if (!method.isConstructor()) {
            sb.append(method.getReturnType().map(t -> renderReturnTypeAnnotations(method) + JavaDomUtils.calculateTypeName(compilationUnit, t)).orElse(//$NON-NLS-1$
            "void"));
            sb.append(' ');
        }
        sb.append(method.getName());
        sb.append(renderParameters(method, compilationUnit));
        sb.append(renderExceptions(method, compilationUnit));
        if (method.isAbstract() || method.isNative()) {
            sb.append(';');
        } else {
            //$NON-NLS-1$
            sb.append(" {");
        }
        return sb.toString();
    }

    private String renderVisibility(Method method, boolean inInterface) {
        if (inInterface && method.getVisibility() == JavaVisibility.PUBLIC) {
            //$NON-NLS-1$
            return "";
        }
        return method.getVisibility().getValue();
    }

    // should return an empty string if no type parameters
    private String renderTypeParameters(Method method, CompilationUnit compilationUnit) {
        return method.getTypeParameters().stream().map(tp -> typeParameterRenderer.render(tp, compilationUnit)).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(", ", "<", "> "));
    }

    private String renderParameters(Method method, CompilationUnit compilationUnit) {
        return method.getParameters().stream().map(p -> parameterRenderer.render(p, compilationUnit)).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        Collectors.joining(", ", "(", ")"));
    }

    // should return an empty string if no exceptions
    private String renderExceptions(Method method, CompilationUnit compilationUnit) {
        return method.getExceptions().stream().map(jt -> JavaDomUtils.calculateTypeName(compilationUnit, jt)).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(", ", " throws ", ""));
    }

    // should return empty string if no annotations
    private String renderReturnTypeAnnotations(Method method) {
        return method.getReturnTypeAnnotations().stream().collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(" ", "", " "));
    }
}
