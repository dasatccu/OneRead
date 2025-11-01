package org.das.oneread.core.model;

import org.das.oneread.core.interfaces.AllowedFileFormats;

public class FileLocation implements AllowedFileFormats {
    private String fileLocation;
    public FileLocation(String fileLocation){
        this.fileLocation = fileLocation;
    }
    public String getFileLocation(){
        return this.fileLocation;
    }
}
