package org.das.oneread.core.utils;

import org.apache.tika.Tika;
import org.das.oneread.core.model.FileStreamInput;
import org.das.oneread.core.model.Format;

import java.io.*;
import java.nio.charset.StandardCharsets;

public class Utility {
    private static Tika tika = new Tika();
    public static Format getFileExtension(String extension){
        for(Format format : Format.values()){
            if(format.getValue().contains(extension)){
                return format;
            }
        }
        return null;
    }

    public static String getType(File file){
        try {
            String fileType = tika.detect(file);
            return fileType.split("/")[1];
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static String getType(InputStream inputStream){
        try {
            inputStream = new BufferedInputStream(inputStream);
            inputStream.mark(8192);
            byte[] buffer = new byte[8192];
            int bytesRead = inputStream.read(buffer);
            inputStream.reset();
            if (bytesRead <= 0)
                return "octet-stream";
            String type = tika.detect(new ByteArrayInputStream(buffer, 0, bytesRead));
            if (!type.equals("plain") && !type.equals("octet-stream")) {
                return type;
            }
            String content = new String(buffer, 0, bytesRead, StandardCharsets.UTF_8).trim();
            if (content.startsWith("{") || content.startsWith("[")) {
                return "json";
            }
            if (content.contains(":") && !content.contains("{") && content.contains("\n")) {
                return "yaml";
            }
            if (content.contains(",") && content.contains("\n")) {
                return "csv";
            }
            if (content.contains(":") && !content.contains("\n")) {
                return "yaml";
            }
            return "plain";
        } catch (IOException e) {
            throw new RuntimeException("Failed to detect file type from stream", e);
        }
    }
}
