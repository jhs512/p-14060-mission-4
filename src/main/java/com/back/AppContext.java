package com.back;

import com.back.domain.system.controller.SystemController;
import com.back.domain.wiseSaying.controller.WiseSayingController;
import com.back.domain.wiseSaying.repository.WiseSayingRepository;
import com.back.domain.wiseSaying.service.WiseSayingService;

import java.util.Scanner;

public class AppContext {
    public static Scanner scanner;
    public static WiseSayingController wiseSayingController;
    public static WiseSayingService wiseSayingService;
    public static WiseSayingRepository wiseSayingRepository;
    public static SystemController systemController;

    public static void renew(){
        scanner = new Scanner(System.in);
        wiseSayingController = new WiseSayingController();
        wiseSayingService = new WiseSayingService();
        wiseSayingRepository = new WiseSayingRepository();
        systemController = new SystemController();

    }
    public static void renew(Scanner sc){
        scanner = sc;
    }



}
