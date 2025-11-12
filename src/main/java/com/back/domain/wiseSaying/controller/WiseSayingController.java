package com.back.domain.wiseSaying.controller;

import com.back.AppContext;
import com.back.Rq;
import com.back.domain.wiseSaying.entity.WiseSaying;

import java.util.Scanner;

public class WiseSayingController {
    private final Scanner sc = AppContext.scanner;

    public void create() {
        System.out.print("명언 :");
        String content = sc.nextLine();

        System.out.print("작가 :");
        String author = sc.nextLine();

        WiseSaying w = new WiseSaying();
        System.out.println("1번 명언이 등록되었습니다.");
    }
}
