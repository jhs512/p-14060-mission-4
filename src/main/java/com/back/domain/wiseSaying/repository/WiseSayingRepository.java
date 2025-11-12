package com.back.domain.wiseSaying.repository;

import com.back.domain.wiseSaying.entity.WiseSaying;

import java.util.ArrayList;
import java.util.List;

public class WiseSayingRepository {
    private final List<WiseSaying> wiseSayings = new ArrayList<>();
    private int lastId = 0;
    public void create(WiseSaying w) {
        w.setId(++lastId);
        wiseSayings.add(w);
    }

    public List<WiseSaying> findAll() {
        return wiseSayings.reversed();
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


}
