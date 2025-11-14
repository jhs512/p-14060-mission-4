package com.back.standard.util;

import java.io.File;
import java.io.IOException;
import java.nio.channels.ScatteringByteChannel;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileUtil {
    public static String mapToJson(Map<String, Object> w) {
        return """
                {
                    "id" : %s,
                    "content" : "%s",
                    "author" : "%s"
                }
                """.formatted(w.get("id"),w.get("content"),w.get("author")).stripIndent().trim();
    }

    public static Map<String, Object> jsonToMap(String in) {
        return Map.of();
    }

    public static boolean exist(String path) {
        return true;
    }

    public static boolean notExist(String path) {
        return false;
    }

    public static void write(String path, String s) {
    }

    public static void delete(String path, String s) {
    }

    public static String read(String path) {
        return "";
    }

    public static void mkdir(String tempPath) {
        try{
            Path path = Paths.get(tempPath);
            Files.createDirectories(path);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    //빈디렉토리 삭제
    public static void rmdir(String tempPath) {
        try{
            Path path = Paths.get(tempPath);
            deleteFiles(tempPath);
            Files.delete(path);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void deleteFiles(String tempPath) {
        File directory = new File(tempPath);
        File[] files = directory.listFiles(); // 반환 타입: File[]

        if (files == null) {
            // 경로가 디렉토리가 아니거나 접근할 수 없을 때
            return;
        }

        for( File file : files){
            try{
                Files.delete(file.toPath());
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
