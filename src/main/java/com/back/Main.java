package com.back;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
//        lab1();
        AppContext.renew();
        new App().run();
    }

    private static void lab1() {
        String input = """
                등록
                나의 죽음을 적들에게 알리지 말라.
                """;

        Scanner sc = new Scanner(input);
        String cmd = sc.nextLine();
        String content = sc.nextLine();

        System.out.println(cmd);
        System.out.println(content);
    }

    private static void lab2() {
        System.out.println("안녕하세요.");

        // 기존의 output 스트림 저장
        PrintStream ORIGINAL_OUT = System.out;

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        PrintStream printStream = new PrintStream(byteArrayOutputStream, true);
        System.setOut(printStream);

        System.out.println("반값습니다.");
        String str1 = byteArrayOutputStream.toString();

        System.out.println("좋아요 하하");
        String str2 = byteArrayOutputStream.toString();

        // 기존의 output 스트림 복원
        System.setOut(ORIGINAL_OUT);
        System.out.println("str1 : " + str1);
        System.out.println("str2 : " + str2);


    }
}