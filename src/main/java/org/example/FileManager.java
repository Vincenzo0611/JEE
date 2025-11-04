package org.example;

import jakarta.enterprise.context.ApplicationScoped;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@ApplicationScoped
public class FileManager {

    private static Path PATH = Path.of("uploads/avatars");

    public static String saveToFile(String path, String fileName)
    {
        try(InputStream inputStream = FileManager.class.getResourceAsStream(path)){
            if(inputStream == null){
                throw new RuntimeException("File not found: " + path);
            }
            Path target = PATH.resolve(fileName);
            Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
            return target.toString();
        }
        catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public static Path saveUploadedFile(InputStream inputStream, String fileName)
    {
        try{
            Path target = PATH.resolve(fileName + ".png");
            Files.copy(inputStream, target, StandardCopyOption.REPLACE_EXISTING);
            return target;
        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }

    public static void deleteFile(String path)
    {
        try{
            if(path == null){
                return;
            }
            Path target = Paths.get(path);
            if(Files.notExists(target)){
                return;
            }
            Files.delete(target);
            return;
        }catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
