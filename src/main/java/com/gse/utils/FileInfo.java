package com.gse.utils;

import java.util.Objects;

// Direct is for when the file can be directly access like "C:\Windows\example.png".
// Shouldn't be used unless for testing purpose.

// Internal uses files stored inside of GSE, although this won't be used as often.
// The rest should be direct to files stored inside the scenario folder.
public record FileInfo(String path, boolean direct, boolean internal) {
    public static FileInfo from(String file) {
        return new FileInfo(file, false, false);
    }

    public static FileInfo internal(String file) {
        return new FileInfo(file, false, true);
    }

    public static FileInfo direct(String file) {
        return new FileInfo(file, true, false);
    }

    public int hashCode(String scenario) {
        return Objects.hash(scenario, path, direct, internal);
    }
}