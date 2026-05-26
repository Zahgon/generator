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
package org.mybatis.generator.api.dom.kotlin.render;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.mybatis.generator.api.dom.kotlin.KotlinFunction;

public class KotlinFunctionRenderer {

    public List<String> render(KotlinFunction function) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String renderFirstLine(KotlinFunction function) {
        String firstLine = KotlinRenderingUtilities.renderModifiers(function.getModifiers()) + //$NON-NLS-1$
        "fun " + function.getName() + //$NON-NLS-1$
        "(";
        firstLine += renderArguments(function);
        //$NON-NLS-1$
        firstLine += ")";
        firstLine += renderReturnType(function);
        if (!function.getCodeLines().isEmpty()) {
            if (function.isOneLineFunction()) {
                //$NON-NLS-1$
                firstLine += " =";
            } else {
                //$NON-NLS-1$
                firstLine += " {";
            }
        }
        return firstLine;
    }

    private String renderArguments(KotlinFunction function) {
        KotlinArgRenderer argRenderer = new KotlinArgRenderer();
        return function.getArguments().stream().map(argRenderer::render).collect(//$NON-NLS-1$
        Collectors.joining(", "));
    }

    private String renderReturnType(KotlinFunction function) {
        return function.getExplicitReturnType().map(//$NON-NLS-1$
        s -> ": " + s).orElse(//$NON-NLS-1$
        "");
    }
}
