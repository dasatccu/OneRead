package org.das.oneread.core.model;

import org.das.oneread.core.interfaces.AllowedFileFormats;

import java.io.InputStream;

public class FileStreamInput implements AllowedFileFormats {
     private InputStream fileInputStream;
     public FileStreamInput(InputStream fileInputStream){
         this.fileInputStream = fileInputStream;
     }
     public InputStream getFileInputStream(){
         return this.fileInputStream;
     }
}
