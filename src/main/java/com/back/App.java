package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.Scanner;

public class App {
    public void run() {
        Scanner sc = AppContext.scanner;
        SystemController systemController = AppContext.systemController;
        WiseSayingController wiseSayingController = AppContext.wiseSayingController;


        System.out.println("== 명언 앱 ==");
        System.out.print("명령) ");

        while(true){
            String cmd = sc.nextLine();
            switch (cmd){
                case "등록":
                    System.out.print("명언 :");
                    String content = sc.nextLine();

                    System.out.print("작가 :");
                    String author = sc.nextLine();

                    WiseSaying w = new WiseSaying();
                    System.out.println("1번 명언이 등록되었습니다.");
                case "목록":
                    System.out.println("ahrfhr");
                case "삭제":
                    System.out.println("ahrfhr");
                case "수정":
                    System.out.println("");
                case "종료":

                    return;
            }
        }







    }
}
