package com.back.domain.wiseSaying.repository;

import com.back.domain.Page;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.util.FileUtil;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class WiseSayingRepository {
    private final List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;
    private final String dbPath = "db/wiseSaying";

    public void create(WiseSaying w) {
        w.setId(++lastId);
        wiseSayings.add(w);
        FileUtil.write(dbPath + "/%s.json".formatted(lastId)
                ,FileUtil.mapToJson(w.toMap()));
    }

    public List<WiseSaying> findAll(Page page) {
        return wiseSayings
                .stream()
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .skip((long) (page.getPageNo() - 1) *page.getPageSize())
                .limit(page.getPageSize())
                .toList();
    }
    public List<WiseSaying> findAll() {
        return wiseSayings
                .stream()
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .toList();
    }

    public WiseSaying findWiseSayingById(int id) {
        return wiseSayings
                .stream()
                .filter(w->w.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void delete(WiseSaying w) {
        wiseSayings.removeIf(wiseSaying->wiseSaying.equals(w));
    }


    public List<WiseSaying> findKeywordList(String keywordType, String keyword,Page page) {
        return wiseSayings
                .stream()
                .filter(w->{
                    if (keywordType.equals("content")) {
                        return w.getContent().contains(keyword);
                    }else if (keywordType.equals("author")) {
                        return w.getAuthor().contains(keyword);
                    }else{
                        return false;
                    }
                })
                .sorted(Comparator.comparing(WiseSaying::getId).reversed())
                .skip((long) (page.getPageNo() - 1) *page.getPageSize())
                .limit(page.getPageSize())
                .toList();
    }
}
