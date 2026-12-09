package com.github.pklhub.gradle.cli;

import java.nio.file.Path;
import org.pkl.commons.cli.CliBaseOptions;

/** Bridges the Pkl project lookup exposed through the relocated Kotlin companion. */
public final class PklProjectLookup {
    private PklProjectLookup() {}

    static Path findProjectFile(Path workingDir, Path rootDir) {
        return CliBaseOptions.Companion.getProjectFile(workingDir, rootDir);
    }
}
