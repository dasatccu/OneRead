package org.das.oneread.core.interfaces;

import org.das.oneread.core.model.FileInput;
import org.das.oneread.core.model.FileLocation;
import org.das.oneread.core.model.FileStreamInput;
import org.das.oneread.core.model.Format;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

import static org.das.oneread.core.utils.Utility.getFileExtension;
import static org.das.oneread.core.utils.Utility.getType;

public interface FileFormat<T extends AllowedFileFormats>{
     default Format getFileFormat(T obj){
          if(obj.getClass().equals(FileLocation.class)){
              String fileLocation = ((FileLocation) obj).getFileLocation();
              String extension = fileLocation.split("\\.")[1];
            return getFileExtension(extension);
          } else if (obj.getClass().equals(FileInput.class)) {
               File file = ((FileInput) obj).getFile();
               String fileType = getType(file);
            return getFileExtension(fileType);
          }else if(obj.getClass().equals(FileStreamInput.class)){
              InputStream fileInputStream = ((FileStreamInput) obj).getFileInputStream();
            return getFileExtension(getType(fileInputStream));
          }
          return null;
     }
}
