package com.back;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Scanner;

public class AppTestRunner {
    public static String run(String input) throws IOException {
        Scanner scanner = TestUtil.genScanner(input + "\n종료");

        ByteArrayOutputStream output = TestUtil.setOutToByteArray();
        AppContext.renew(scanner);
        new App().run();

        return output.toString();
    }

}
