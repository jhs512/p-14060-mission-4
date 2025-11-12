package com.back.domain.wiseSaying.service;

import com.back.AppContext;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;

import java.util.List;

public class WiseSayingService {
    WiseSayingRepository wiseSayingRepository;
    public WiseSayingService () {
        wiseSayingRepository = AppContext.wiseSayingRepository;
    }
    public WiseSaying create(String content,String author) {
        WiseSaying w = new WiseSaying(content,author);
        wiseSayingRepository.create(w);
        return w;
    }

    public List<WiseSaying> findAll() {
        return wiseSayingRepository.findAll();
    }
}
