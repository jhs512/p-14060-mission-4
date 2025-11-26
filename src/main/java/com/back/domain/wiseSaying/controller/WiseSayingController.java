package com.back.domain.wiseSaying.controller;

import com.back.AppContext;
import com.back.Rq;
import com.back.domain.wiseSaying.entity.WiseSaying;
import com.back.domain.wiseSaying.service.WiseSayingService;
import com.back.standard.dto.Pageable;

import java.io.IOException;
import java.util.*;

public class WiseSayingController {
    private Scanner scanner;

    private final WiseSayingService wiseSayingService;
    public WiseSayingController() {
        this.scanner = AppContext.scanner;
        this.wiseSayingService = AppContext.wiseSayingService;
    }

    public void actionWrite() throws IOException {
        System.out.print("명언 : ");
        String content = scanner.nextLine();

        System.out.print("작가 : ");
        String author = scanner.nextLine();

        WiseSaying wiseSaying = wiseSayingService.write(content, author);

        System.out.println("%d번 명언이 등록되었습니다.".formatted(wiseSaying.getId()));
    }


    public void actionList(Rq rq) throws IOException {
        System.out.println("번호 / 작가 / 명언");
        System.out.println("--------------------");

        int pageSize = rq.getParamAsInt("pageSize", 5);
        int pageNo = rq.getParamAsInt("page", 1);

        Pageable pageable = new Pageable(pageNo, pageSize);

        String keywordType = rq.getParam("keywordType", "all");
        String keyword = rq.getParam("keyword", "");

        for(WiseSaying wiseSaying : wiseSayingService.findForList(keywordType, keyword, pageable)) {
            System.out.println(("%d / %s / %s").formatted(wiseSaying.getId(), wiseSaying.getAuthor(), wiseSaying.getContent()));
        }
    }

    public void actionDelete(Rq rq) throws IOException {

        int id = rq.getParamAsInt("id", -1);

        if (id == -1) {
            System.out.println("id를 정확히 입력해주세요.");
            return;
        }

        boolean deleted =  wiseSayingService.delete(id);

        if(!deleted) {
            System.out.println("%d번 명언은 존재하지 않습니다.".formatted(id));
            return;
        }

        System.out.println("%d번 명언이 삭제되었습니다.".formatted(id));
    }

    public void actionModify(Rq rq) throws IOException {
        int id = rq.getParamAsInt("id", -1);

        if (id == -1) {
            System.out.println("id를 정확히 입력해주세요.");
            return;
        }

        WiseSaying wiseSaying = wiseSayingService.findById(id);
        if (wiseSaying == null) {
            System.out.println("%d번 명언은 존재하지 않습니다.\n".formatted(id));
            return;
        }

        System.out.print("명언(기존) : %s\n".formatted(wiseSaying.getContent()));
        System.out.print("명언 : ");
        String content = scanner.nextLine();

        System.out.print("작가(기존) : %s\n".formatted(wiseSaying.getAuthor()));
        System.out.print("작가 : ");
        String author = scanner.nextLine();

        wiseSayingService.modify(wiseSaying, content, author);
    }

    public void actionBuild() throws IOException {
        wiseSayingService.buildService();
        System.out.println("data.json 파일의 내용이 갱신되었습니다.");
    }

}
