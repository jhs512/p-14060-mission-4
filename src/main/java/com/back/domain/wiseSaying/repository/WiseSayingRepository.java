package com.back.domain.wiseSaying.repository;

import com.back.domain.wiseSaying.entity.WiseSaying;

public class WiseSayingRepository {
    private int lastId = 0;
    public void create(WiseSaying w) {
        w.setId(++lastId);
    }
}
