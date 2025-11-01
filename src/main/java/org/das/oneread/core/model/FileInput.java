package org.das.oneread.core.model;

import org.das.oneread.core.interfaces.AllowedFileFormats;

import java.io.File;

public class FileInput implements AllowedFileFormats {
    private File file;
    public FileInput(File file){
        this.file = file;
    }
    public File getFile(){
        return this.file;
    }
}
