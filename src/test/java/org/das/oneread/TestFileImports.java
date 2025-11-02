package org.das.oneread;

import org.das.oneread.core.interfaces.FileFormat;
import org.das.oneread.core.model.FileLocation;
import org.junit.Test;

public class TestFileImports implements FileFormat {
     @Test
     public void testFileFormatForLocation(){
          FileLocation fileLocation = new FileLocation("C:\\Users\\HL997UG\\Downloads\\new.csv");
          System.out.println(getFileFormat(fileLocation));
          fileLocation = new FileLocation("C:\\Users\\HL997UG\\Downloads\\new.json");
          System.out.println(getFileFormat(fileLocation));
          fileLocation = new FileLocation("C:\\Users\\HL997UG\\Downloads\\new.yaml");
          System.out.println(getFileFormat(fileLocation));
     }

     @Test
     public void testFileFormatFromFiles(){

     }
}
