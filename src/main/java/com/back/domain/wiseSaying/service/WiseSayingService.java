package com.back.domain.wiseSaying.service;

import com.back.AppContext;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;
import com.back.standard.dto.Pageable;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WiseSayingService {
    private final WiseSayingRepository wiseSayingRepository;

    public WiseSayingService() {
        this.wiseSayingRepository = AppContext.wiseSayingRepository;
    }

    public WiseSaying write(String content, String author) throws IOException {
        WiseSaying wiseSaying = new WiseSaying(content, author);

        return wiseSayingRepository.save(wiseSaying);
    }

    public List<WiseSaying> findForList(String keywordType, String keyword, Pageable pageable) throws IOException {
        if (keyword.isBlank()) return wiseSayingRepository.findForList(pageable);

        return switch (keywordType) {
            case "content" -> wiseSayingRepository.findForListByContentContains(keyword, pageable);
            case "author" -> wiseSayingRepository.findForListByAuthorContaining(keyword, pageable);
            default -> wiseSayingRepository.findForListByAuthorOrContentContaining(keyword, keyword, pageable);
        };
    }

    public boolean delete(int id) throws IOException {
        WiseSaying wiseSaying = wiseSayingRepository.findById(id);

        if (wiseSaying == null) return false;

        return wiseSayingRepository.delete(wiseSaying);
    }


    public WiseSaying findById(int id) throws IOException {
        return wiseSayingRepository.findById(id);
    }

    public void modify(WiseSaying wiseSaying, String content, String author) throws IOException {
        wiseSaying.setContent(content);
        wiseSaying.setAuthor(author);

        wiseSayingRepository.modify(wiseSaying);
    }

    public void buildService() throws IOException {
        wiseSayingRepository.buildAll();
    }
}
