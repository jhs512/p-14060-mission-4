package com.back.domain.wiseSaying.entity;

import lombok.*;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WiseSaying {
    private int id;
    private String content;
    private String author;

    public WiseSaying (String content,String author){
        this.content = content;
        this.author = author;
    }


}
