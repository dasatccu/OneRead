package org.das.oneread.core.interfaces;

import java.io.File;
import java.io.FileInputStream;

public interface FileReader {
    void readFile(FileInputStream inputStream);
    void readFile(File file);
    void readFile(String fileLocation);
}
