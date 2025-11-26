package com.back;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SystemControllerTest {
    @Test
    @DisplayName("종료")
    void t1() throws IOException {
        String rs = AppTestRunner.run("");

        assertThat(rs)
                .contains("프로그램이 종료됩니다.");
    }

}
