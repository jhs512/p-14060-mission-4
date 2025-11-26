package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.Scanner;

public class AppContext {
    public static Scanner scanner;
    public static WiseSayingRepository wiseSayingRepository;
    public static WiseSayingService wiseSayingService;
    public static SystemController systemController;
    public static WiseSayingController wiseSayingController;


    public static void renew(Scanner _scanner) {
        scanner = _scanner;
        wiseSayingController = new WiseSayingController();
        wiseSayingRepository = new WiseSayingRepository();
        systemController = new SystemController();
        wiseSayingService = new WiseSayingService();
    }

    public static void renew() {
        renew(new Scanner(System.in));
    }
}
