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
package org.mybatis.generator.api;

import static org.mybatis.generator.internal.util.messages.Messages.getString;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.mybatis.generator.config.Configuration;
import org.mybatis.generator.config.xml.ConfigurationParser;
import org.mybatis.generator.exception.InvalidConfigurationException;
import org.mybatis.generator.exception.XMLParserException;
import org.mybatis.generator.internal.DefaultShellCallback;
import org.mybatis.generator.internal.util.StringUtility;

/**
 * This class allows the code generator to be run from the command line.
 *
 * @author Jeff Butler
 */
public class ShellRunner {

    //$NON-NLS-1$
    private static final String CONFIG_FILE = "-configfile";

    //$NON-NLS-1$
    private static final String OVERWRITE = "-overwrite";

    //$NON-NLS-1$
    private static final String CONTEXT_IDS = "-contextids";

    //$NON-NLS-1$
    private static final String TABLES = "-tables";

    //$NON-NLS-1$
    private static final String VERBOSE = "-verbose";

    private static final String JAVA_MERGE_ENABLED = "-javaMergeEnabled";

    //$NON-NLS-1$
    private static final String HELP_1 = "-?";

    //$NON-NLS-1$
    private static final String HELP_2 = "-h";

    public static void main(String[] args) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static void usage() {
        //$NON-NLS-1$
        writeLine(getString("Usage"));
    }

    private static void writeLine(String message) {
        System.out.println(message);
    }

    private static void writeLine() {
        System.out.println();
    }

    private static Map<String, String> parseCommandLine(String[] args) {
        List<String> errors = new ArrayList<>();
        Map<String, String> arguments = new HashMap<>();
        for (int i = 0; i < args.length; i++) {
            if (CONFIG_FILE.equalsIgnoreCase(args[i])) {
                if ((i + 1) < args.length) {
                    arguments.put(CONFIG_FILE, args[i + 1]);
                } else {
                    //$NON-NLS-1$
                    errors.add(getString("RuntimeError.19", CONFIG_FILE));
                }
                i++;
            } else if (OVERWRITE.equalsIgnoreCase(args[i])) {
                //$NON-NLS-1$
                arguments.put(OVERWRITE, "Y");
            } else if (VERBOSE.equalsIgnoreCase(args[i])) {
                //$NON-NLS-1$
                arguments.put(VERBOSE, "Y");
            } else if (JAVA_MERGE_ENABLED.equalsIgnoreCase(args[i])) {
                //$NON-NLS-1$
                arguments.put(JAVA_MERGE_ENABLED, "Y");
            } else if (HELP_1.equalsIgnoreCase(args[i])) {
                //$NON-NLS-1$
                arguments.put(HELP_1, "Y");
            } else if (HELP_2.equalsIgnoreCase(args[i])) {
                // put HELP_1 in the map here too - so we only
                // have to check for one entry in the mainline
                //$NON-NLS-1$
                arguments.put(HELP_1, "Y");
            } else if (CONTEXT_IDS.equalsIgnoreCase(args[i])) {
                if ((i + 1) < args.length) {
                    arguments.put(CONTEXT_IDS, args[i + 1]);
                } else {
                    //$NON-NLS-1$
                    errors.add(getString("RuntimeError.19", CONTEXT_IDS));
                }
                i++;
            } else if (TABLES.equalsIgnoreCase(args[i])) {
                if ((i + 1) < args.length) {
                    arguments.put(TABLES, args[i + 1]);
                } else {
                    //$NON-NLS-1$
                    errors.add(getString("RuntimeError.19", TABLES));
                }
                i++;
            } else {
                //$NON-NLS-1$
                errors.add(getString("RuntimeError.20", args[i]));
            }
        }
        if (!errors.isEmpty()) {
            for (String error : errors) {
                writeLine(error);
            }
            System.exit(-1);
        }
        return arguments;
    }
}
