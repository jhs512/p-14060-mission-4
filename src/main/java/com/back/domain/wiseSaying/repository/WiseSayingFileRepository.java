package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.util.FileUtil;

import java.util.List;

public class WiseSayingFileRepository implements  WiseSayingRepository{
    private final String dbPath = "db/wiseSaying";

    private int getLastId(){
        return FileUtil.getLastId(dbPath + "/lastId.txt");
    }

    @Override
    public void create(WiseSaying w) {
        int lastId = getLastId();
        FileUtil.write(dbPath + "/%s.json".formatted(lastId)
                ,FileUtil.mapToJson(w.toMap()));
    }

    @Override
    public List<WiseSaying> findAll(Page page) {
        return List.of();
    }

    @Override
    public List<WiseSaying> findAll() {
        return List.of();
    }

    @Override
    public WiseSaying findWiseSayingById(int id) {
        return null;
    }

    @Override
    public void delete(WiseSaying w) {

    }

    @Override
    public List<WiseSaying> findKeywordList(String keywordType, String keyword, Page page) {
        return List.of();
    }
}
