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
package org.mybatis.generator.merge.xml;

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.jspecify.annotations.Nullable;
import org.mybatis.generator.exception.MergeException;
import org.w3c.dom.Attr;
import org.w3c.dom.CDATASection;
import org.w3c.dom.Comment;
import org.w3c.dom.Document;
import org.w3c.dom.DocumentType;
import org.w3c.dom.Element;
import org.w3c.dom.EntityReference;
import org.w3c.dom.NamedNodeMap;
import org.w3c.dom.Node;
import org.w3c.dom.ProcessingInstruction;
import org.w3c.dom.Text;

/**
 * This class is used to generate a String representation of an XML document. It
 * is very much based on the class dom.Writer from the Apache Xerces examples,
 * but I've simplified and updated it.
 *
 * @author Andy Clark, IBM (Original work)
 * @author Jeff Butler (derivation)
 */
public class DomWriter {

    protected final PrintWriter printWriter;

    protected final StringWriter sw;

    protected final Document document;

    protected boolean isXML11;

    public DomWriter(Document document) {
        sw = new StringWriter();
        printWriter = new PrintWriter(sw);
        this.document = document;
    }

    public synchronized String getFormattedDocument() throws MergeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Attr[] sortAttributes(@Nullable NamedNodeMap attrs) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void normalizeAndPrint(@Nullable String s, boolean isAttValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void normalizeAndPrint(char c, boolean isAttValue) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void handleDefault(char c, boolean isAttValue) {
        // In XML 1.1, control chars in the ranges [#x1-#x1F, #x7F-#x9F]
        // must be escaped.
        //
        // Escape space characters that would be normalized to #x20 in
        // attribute values
        // when the document is reparsed.
        //
        // Escape NEL (0x85) and LSEP (0x2028) that appear in content
        // if the document is XML 1.1, since they would be normalized to LF
        // when the document is reparsed.
        if (isXML11 && ((c >= 0x01 && c <= 0x1F && c != 0x09 && c != 0x0A) || (c >= 0x7F && c <= 0x9F) || c == 0x2028) || isAttValue && (c == 0x09 || c == 0x0A)) {
            //$NON-NLS-1$
            printWriter.print("&#x");
            printWriter.print(Integer.toHexString(c).toUpperCase());
            printWriter.print(';');
        } else {
            printWriter.print(c);
        }
    }

    private void handleLineFeed() {
        // If LF is part of the document's content, it
        // should be printed back out with the system default
        // line separator.  XML parsing forces \n only after a parse,
        // but we should write it out as it was to avoid whitespace
        // commits on some version control systems.
        printWriter.print(System.lineSeparator());
    }

    private void handleCarriageReturn() {
        // If CR is part of the document's content, it
        // must be printed as a literal otherwise
        // it would be normalized to LF when the document
        // is reparsed.
        //$NON-NLS-1$
        printWriter.print("&#xD;");
    }

    private void handleDoubleQuote(boolean isAttValue) {
        // A '"' that appears in character data
        // does not need to be escaped.
        if (isAttValue) {
            //$NON-NLS-1$
            printWriter.print("&quot;");
        } else {
            printWriter.print('"');
        }
    }

    private void handleAmpersand() {
        //$NON-NLS-1$
        printWriter.print("&amp;");
    }

    private void handleGreaterThan() {
        //$NON-NLS-1$
        printWriter.print("&gt;");
    }

    private void handleLessThan() {
        //$NON-NLS-1$
        printWriter.print("&lt;");
    }

    /**
     * Extracts the XML version from the Document.
     *
     * @param document
     *            the document
     * @return the version
     */
    protected String getVersion(Document document) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void writeAnyNode(Node node) throws MergeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(Document node) throws MergeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(DocumentType node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(Element node) throws MergeException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(EntityReference node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(CDATASection node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(Text node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(ProcessingInstruction node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected void write(Comment node) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
