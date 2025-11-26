package com.back.domain.wiseSaying.repository;

import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.standard.dto.Pageable;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import static com.back.domain.util.FileUtil.*;

public class WiseSayingRepository {
    private int lastId = 0;


    public WiseSaying save(WiseSaying wiseSaying) throws IOException {
        int id = getLastId() + 1;
        wiseSaying = new WiseSaying(id, wiseSaying.getContent(), wiseSaying.getAuthor());
        // 파일 쓰기
        File file = new File(getJsonPath(id));
        fileWrite(file, getJson(wiseSaying));
        // lastIdFile에 lastId로 갱신
        File lastFile = new File(getLastIdPath());
        fileWrite(lastFile, String.valueOf(id));

        return wiseSaying;
    }


    public List<WiseSaying> findList() throws IOException {
        List<WiseSaying> wiseSayings = new ArrayList<>();
        lastId = getLastId();
        for(long i = 1; i <= lastId; i++) {
            File f = new File(getJsonPath(i));
            if(f.exists()) {
                wiseSayings.add(getWiseSaying(i));
            }
        }
        return wiseSayings;
    }

    public WiseSaying findById(int id) throws IOException {
        return findList()
                .stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public boolean delete(WiseSaying wiseSaying) {
        File file = new File(getJsonPath(wiseSaying.getId()));
        if(file.exists()) {
            if(file.delete()) return true;
        }
        return false;
    }

    public void modify(WiseSaying wiseSaying) {
        int id = wiseSaying.getId();
        File file = new File(getJsonPath(id));
        WiseSaying ws = new WiseSaying(id, wiseSaying.getContent(), wiseSaying.getAuthor());
        // 파일에 저장
        fileWrite(file, getJson(ws));
    }

    public List<WiseSaying> findForList(Pageable pageable) throws IOException {
        return findList()
                .reversed()
                .stream()
                .skip(pageable.getSkipCount())
                .limit(pageable.getPageSize())
                .collect(Collectors.toList());
    }

    public List<WiseSaying> findForListByContentContains(String keyword, Pageable pageable) throws IOException {
        return findList()
                .reversed()
                .stream()
                .filter(
                        e -> e.getContent().contains(keyword)
                )
                .skip(pageable.getSkipCount())
                .limit(pageable.getPageSize())
                .collect(Collectors.toList());
    }

    public List<WiseSaying> findForListByAuthorContaining(String keyword, Pageable pageable) throws IOException {
        return findList()
                .reversed()
                .stream()
                .filter(
                        e -> e.getAuthor().contains(keyword)
                )
                .skip(pageable.getSkipCount())
                .limit(pageable.getPageSize())
                .collect(Collectors.toList());
    }

    public List<WiseSaying> findForListByAuthorOrContentContaining(String keyword1, String keyword2, Pageable pageable) throws IOException {
        return findList()
                .reversed()
                .stream()
                .filter(
                        e -> e.getAuthor().contains(keyword1) || e.getContent().contains(keyword2)
                )
                .skip(pageable.getSkipCount())
                .limit(pageable.getPageSize())
                .collect(Collectors.toList());

    }

    public void buildAll() throws IOException {
        lastId = getLastId();
        String result = "[ \n";
        for (int i = 1; i <= lastId; i++) {
            File file = new File(getJsonPath(i));
            if (file.exists()) {
                WiseSaying ws = getWiseSaying(i);
                String str = getJson(ws);
                result += str + "\n";
            }
        }
        result += "] \n";
        File f = new File(getBasePath() + "\\" + "data.json");
        fileWrite(f, result);
    }
}
