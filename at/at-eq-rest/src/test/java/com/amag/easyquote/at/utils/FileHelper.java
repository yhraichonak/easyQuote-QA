package com.amag.easyquote.at.utils;

import org.apache.commons.lang3.SystemUtils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Utility class to work with files/resources
 *
 * @author Evgeniy Hraichonak
 * @date   08/03/2018
 */
public class FileHelper {
    public static String getResourceFileContent(String fileName) {
        String result;
        try {
            result = new String(Files.readAllBytes(Paths.get(getResourceFile(fileName).toURI())));
        } catch (IOException ex) {
            throw new RuntimeException("Error occured during the attempt to read file content: " + fileName);
        }
        return result;
    }

    /**
     * Get resource file by name
     *
     * @param fileName - String - target file name (relative to test resources folder)
     * @return - File - Target file object
     */
   public static File getResourceFile(String fileName) {
        File result=null;
        try {
            result=new File(URLDecoder.decode(getResourceUrl(FileHelper.class, fileName).getPath(), "UTF-8"));
        }catch (Exception ex){}
        return result;
    }

    /**
     * Get resource URL
     *
     * @param clazz - Class - class name to get resource
     * @param fileName - String - target file name
     * @return - URL - target resource object
     */
    private static URL getResourceUrl(Class clazz, String fileName) {
        URL resourceURL;
        if (SystemUtils.IS_OS_WINDOWS) {
            resourceURL = clazz.getClassLoader().getResource(fileName);
        } else {
            resourceURL = (fileName.startsWith(File.separator)) ?
                    clazz.getResource(fileName) :
                    clazz.getResource(File.separator + fileName);
        }
        return resourceURL;
    }
    public static File newFile(File destinationDir, ZipEntry zipEntry) throws IOException {
        File destFile = new File(destinationDir, zipEntry.getName());

        String destDirPath = destinationDir.getCanonicalPath();
        String destFilePath = destFile.getCanonicalPath();

        if (!destFilePath.startsWith(destDirPath + File.separator)) {
            throw new IOException("Entry is outside of the target dir: " + zipEntry.getName());
        }

        return destFile;
    }
    static public List<File> extractZipEntries(byte[] content) {
        byte[] buffer = new byte[1024];
        List<File> unzippedFiles=new ArrayList<>();
        ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(content));
        try {
            ZipEntry zipEntry = zis.getNextEntry();
            while (zipEntry != null) {
                File newFile = newFile(new File("."), zipEntry);
                if (zipEntry.isDirectory()) {
                    if (!newFile.isDirectory() && !newFile.mkdirs()) {
                        throw new IOException("Failed to create directory " + newFile);
                    }
                } else {
                    unzippedFiles.add(newFile);
                    File parent = newFile.getParentFile();
                    if (!parent.isDirectory() && !parent.mkdirs()) {
                        throw new IOException("Failed to create directory " + parent);
                    }
                    FileOutputStream fos = new FileOutputStream(newFile);
                    int len;
                    while ((len = zis.read(buffer)) > 0) {
                        fos.write(buffer, 0, len);
                    }
                    fos.close();
                }
                zipEntry = zis.getNextEntry();
            }
            zis.closeEntry();
            zis.close();
        }catch ( Throwable t){
            throw new RuntimeException("Exception occurred on attempt to extract zip content",t);
        }
        return unzippedFiles;
    }
}
