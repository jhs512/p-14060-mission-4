package com.back.standard.dto;

import com.back.domain.wiseSaying.entity.WiseSaying;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;

import java.util.List;

@RequiredArgsConstructor
@Setter
@Getter
public class Page<T> {
    private final int totalCount;
    private final int pageNo;
    private final int pageSize;
    List<T> content;
}
