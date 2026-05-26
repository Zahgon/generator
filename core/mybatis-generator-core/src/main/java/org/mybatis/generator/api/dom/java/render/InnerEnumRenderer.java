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

import static org.mybatis.generator.internal.util.StringUtility.removeLastEmptyLine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.dom.java.CompilationUnit;
import org.mybatis.generator.api.dom.java.InnerEnum;
import org.mybatis.generator.api.dom.java.JavaDomUtils;
import org.mybatis.generator.internal.util.CustomCollectors;

public class InnerEnumRenderer extends AbstractJavaRenderer {

    public InnerEnumRenderer(Indenter indenter) {
        super(indenter);
    }

    public List<String> render(InnerEnum innerEnum, CompilationUnit compilationUnit) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String renderFirstLine(InnerEnum innerEnum, CompilationUnit compilationUnit) {
        StringBuilder sb = new StringBuilder();
        sb.append(innerEnum.getVisibility().getValue());
        if (innerEnum.isStatic()) {
            //$NON-NLS-1$
            sb.append("static ");
        }
        //$NON-NLS-1$
        sb.append("enum ");
        sb.append(innerEnum.getType().getShortName());
        sb.append(renderSuperInterfaces(innerEnum, compilationUnit));
        //$NON-NLS-1$
        sb.append(" {");
        return sb.toString();
    }

    private List<String> renderEnumConstants(InnerEnum innerEnum) {
        List<String> answer = new ArrayList<>();
        Iterator<String> iter = innerEnum.getEnumConstants().iterator();
        while (iter.hasNext()) {
            String enumConstant = iter.next();
            if (iter.hasNext()) {
                //$NON-NLS-1$
                answer.add(indenter.javaIndent(1) + enumConstant + ",");
            } else {
                //$NON-NLS-1$
                answer.add(indenter.javaIndent(1) + enumConstant + ";");
            }
        }
        //$NON-NLS-1$
        answer.add("");
        return answer;
    }

    // should return an empty string if no super interfaces
    private String renderSuperInterfaces(InnerEnum innerEnum, CompilationUnit compilationUnit) {
        return innerEnum.getSuperInterfaceTypes().stream().map(tp -> JavaDomUtils.calculateTypeName(compilationUnit, tp)).collect(//$NON-NLS-1$ //$NON-NLS-2$ //$NON-NLS-3$
        CustomCollectors.joining(", ", " implements ", ""));
    }
}
