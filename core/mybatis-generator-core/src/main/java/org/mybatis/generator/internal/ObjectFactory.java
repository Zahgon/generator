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
package org.mybatis.generator.internal;

import static org.mybatis.generator.internal.util.StringUtility.stringValueOrElse;
import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.mybatis.generator.api.CommentGenerator;
import org.mybatis.generator.api.ConnectionFactory;
import org.mybatis.generator.api.Indenter;
import org.mybatis.generator.api.IntrospectedColumn;
import org.mybatis.generator.api.JavaFormatter;
import org.mybatis.generator.api.JavaTypeResolver;
import org.mybatis.generator.api.KnownRuntime;
import org.mybatis.generator.api.KotlinFormatter;
import org.mybatis.generator.api.Plugin;
import org.mybatis.generator.api.XmlFormatter;
import org.mybatis.generator.config.CommentGeneratorConfiguration;
import org.mybatis.generator.config.ConnectionFactoryConfiguration;
import org.mybatis.generator.config.Context;
import org.mybatis.generator.config.Defaults;
import org.mybatis.generator.config.JavaTypeResolverConfiguration;
import org.mybatis.generator.config.PluginConfiguration;
import org.mybatis.generator.config.PropertyRegistry;
import org.mybatis.generator.exception.InternalException;

/**
 * This class creates the different objects needed by the generator.
 *
 * @author Jeff Butler
 */
public class ObjectFactory {

    private static final List<ClassLoader> externalClassLoaders;

    static {
        externalClassLoaders = new ArrayList<>();
    }

    /**
     * Utility class. No instances allowed.
     */
    private ObjectFactory() {
        super();
    }

    /**
     * Clears the class loaders.  This method should be called at the beginning of
     * a generation run so that and change to the classloading configuration
     * will be reflected.  For example, if the eclipse launcher changes configuration
     * it might not be updated if eclipse hasn't been restarted.
     */
    public static void reset() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Adds a custom classloader to the collection of classloaders searched for "external" classes. These are classes
     * that do not depend on any of the generator's classes or interfaces. Examples are JDBC drivers, root classes, root
     * interfaces, etc.
     *
     * @param classLoader
     *            the class loader
     */
    public static synchronized void addExternalClassLoader(ClassLoader classLoader) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Returns a class loaded from the context classloader, or the classloader supplied by a client. This is
     * appropriate for JDBC drivers, model root classes, etc. It is not appropriate for any class that extends one of
     * the supplied classes or interfaces.
     *
     * @param type
     *            the type
     * @return the Class loaded from the external classloader
     * @throws ClassNotFoundException
     *             the class not found exception
     */
    @SuppressWarnings("unchecked")
    public static <T> Class<T> externalClassForName(String type) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T createExternalObject(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    public static <T> Class<T> internalClassForName(String type) throws ClassNotFoundException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Optional<URL> getResource(String resource) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static <T> T createInternalObject(String type) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaTypeResolver createJavaTypeResolver(Context context, List<String> warnings) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Plugin createPlugin(Context context, PluginConfiguration pluginConfiguration, CommentGenerator commentGenerator, KnownRuntime knownRuntime, Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static CommentGenerator createCommentGenerator(Context context, Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static ConnectionFactory createConnectionFactory(ConnectionFactoryConfiguration config) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static JavaFormatter createJavaFormatter(Context context, Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static KotlinFormatter createKotlinFormatter(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static XmlFormatter createXmlFormatter(Context context, Indenter indenter) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static IntrospectedColumn createIntrospectedColumn(Context context) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
