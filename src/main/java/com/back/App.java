package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;

import java.io.IOException;
import java.util.Scanner;

import static com.back.domain.util.FileUtil.makeDir;

public class App {
    private final Scanner scanner;

    public App() {
        this.scanner = AppContext.scanner;
    }

    public void run() throws IOException {
        makeDir();
        System.out.println("== 명언 앱 ==");

        WiseSayingController wiseSayingController = new WiseSayingController();
        SystemController systemController = new SystemController();

        while(true) {
            System.out.print("명령) ");
            String cmd = scanner.nextLine();

            Rq rq = new Rq(cmd);

            switch (rq.getActionName()) {
                case "등록" -> wiseSayingController.actionWrite();
                case "목록" -> wiseSayingController.actionList(rq);
                case "삭제" -> wiseSayingController.actionDelete(rq);
                case "수정" -> wiseSayingController.actionModify(rq);
                case "빌드" -> wiseSayingController.actionBuild();
                case "종료" -> {
                    systemController.actionExit();
                    return;
                }


            }
        }
    }
}
