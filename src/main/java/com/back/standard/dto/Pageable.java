package com.back.standard.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.stream.IntStream;

@Getter
@Setter
public class Pageable {
    private int pageNo;
    private int pageSize;

    public Pageable(int pageNo, int pageSize) {
        this.pageNo = pageNo;
        this.pageSize = pageSize;
    }

    public long getSkipCount() {
        return (pageNo - 1) * pageSize;
    }
}
