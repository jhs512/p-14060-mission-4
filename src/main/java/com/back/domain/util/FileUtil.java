package com.back.domain.util;

import com.back.domain.wiseSaying.entity.WiseSaying;

import java.io.*;

public class FileUtil {
    private static final String BASE_PATH = "C:\\Users\\KIMHS\\Desktop\\devcourse\\db\\wiseSaying";

    public static String getJsonPath(long id) {
        return BASE_PATH + "\\" + id + ".json";
    }

    public static String getLastIdPath() {
        return BASE_PATH + "\\lastId.txt";
    }

    public static String getBasePath() {
        return BASE_PATH;
    }

    public static void makeDir() throws IOException {
        // 디렉토리 생성
        File dir = new File(BASE_PATH);
        if(!dir.exists()) {
            dir.mkdirs();
        }

        File lastIdFile = new File(BASE_PATH + "\\lastId.txt");
        lastIdFile.createNewFile();
    }

    public static void deleteDir() throws IOException {
        File dir = new File(BASE_PATH);
        if(dir.exists()) {
            File[] deleteDir = dir.listFiles();
            for(int i = 0; i < deleteDir.length; i++) {
                System.out.println(deleteDir[i]);
                deleteDir[i].delete();
            }
            dir.delete();
        }
        File folder = new File("C:\\Users\\KIMHS\\Desktop\\devcourse\\db");
        folder.delete();
    }


    public static String getJson(WiseSaying ws) {
        String obj = "{ " + "\n" +
                "\"id\": " + ws.getId() + " ,\n" +
                "\"content\": \"" + ws.getContent() + "\",\n" +
                "\"author\": \"" + ws.getAuthor() + "\"\n" +
                "}";
        return obj;
    }

    public static int getLastId() throws IOException {
        int lastId = 0;
        BufferedReader reader = new BufferedReader(new FileReader(BASE_PATH + "\\lastId.txt"));
        String str;
        while ((str = reader.readLine()) != null) {
            lastId = Integer.parseInt(str);
        }
        return lastId;
    }

    public static void fileWrite(File file, String content) {
        try {
            file.createNewFile();
            FileWriter fw = new FileWriter(file);
            fw.write(content);
            fw.flush();
            fw.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static WiseSaying getWiseSaying(long i) {
        String id = "";
        String content = "";
        String author = "";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(BASE_PATH + "\\" + i +".json"));
            String line;
            while((line = reader.readLine()) != null) {
                if (line.startsWith("\"id\":")) {
                    id = line.split(":")[1].trim();
                    id = id.substring(0, id.length() - 1).trim();
                }
                if (line.startsWith("\"content\":")) {
                    content = line.split(":")[1].trim();
                    content = content.substring(1, content.length() - 2);
                }
                else if (line.startsWith("\"author\":")) {
                    author = line.split(":")[1].trim();
                    author = author.substring(1, author.length() - 1);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        WiseSaying wiseSaying = new WiseSaying(Integer.parseInt(id), content, author);
        return wiseSaying;
    }
}
