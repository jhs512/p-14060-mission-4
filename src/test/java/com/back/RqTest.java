package com.back;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class RqTest {

    @Test
    @DisplayName("rq.getActionName()")
    void t1() {
        Rq rq = new Rq("수정?id=1");
        String actionName = rq.getActionName();
        assertEquals("수정", actionName);
    }

    @Test
    @DisplayName("rq.getActionName()")
    void t2() {
        Rq rq = new Rq("삭제?id=1");
        String actionName = rq.getActionName();
        assertEquals("삭제", actionName);
    }

    @Test
    @DisplayName("\"등록?이름=홍길동\" : rq.getParam()")
    void t3() {
        Rq rq = new Rq("등록?이름=홍길동");
        String name = rq.getParam("이름", "");
        assertEquals("홍길동", name);
    }

    @Test
    @DisplayName("\"등록?고향=남원\" : rq.getParam()")
    void t4() {
        Rq rq = new Rq("등록?고향=남원");
        String paramValue = rq.getParam("고향", "");
        assertEquals("남원", paramValue);
    }

    @Test
    @DisplayName("\"등록?이름=홍길동&등록?고향=남원\" : rq.getParam()")
    void t5() {
        Rq rq = new Rq("등록?이름=홍길동&등록?고향=남원");
        String paramValue = rq.getParam("이름", "");
        assertEquals("홍길동", paramValue);
    }

    @Test
    @DisplayName("\"등록?이름=홍길동&고향=남원\" : rq.getParam()")
    void t6() {
        Rq rq = new Rq("등록?이름=홍길동&고향=남원");
        String paramValue = rq.getParam("고향", "");
        assertEquals("남원", paramValue);
    }

    @Test
    @DisplayName("\"등록?이름=홍길동&고향=남원&성별=남성\" : rq.getParam()")
    void t7() {
        Rq rq = new Rq("등록?이름=홍길동&고향=남원&성별=남성");
        String paramValue = rq.getParam("성별", "");
        assertEquals("남성", paramValue);
    }

    @Test
    @DisplayName("\"등록?성별=\" : rq.getParam()")
    void t8() {
        Rq rq = new Rq("등록?성별=");
        String paramValue = rq.getParam("성별", "");
        assertEquals("", paramValue);
    }

    @Test
    @DisplayName("\"등록?성별\" : rq.getParam()")
    void t9() {
        Rq rq = new Rq("등록?성별");
        String paramValue = rq.getParam("성별", "모름");
        assertEquals("모름", paramValue);
    }

    @Test
    @DisplayName("\"등록\" : rq.getParam()")
    void t10() {
        Rq rq = new Rq("등록");
        String paramValue = rq.getParam("성별", "모름");
        // assertEquals("모름", paramValue);
        assertThat(paramValue).isEqualTo("모름");
    }

    @Test
    @DisplayName("\"목록?page=2\" : rq.getParamAsInt()")
    void t11() {
        Rq rq = new Rq("목록?page=2");
        int value = rq.getParamAsInt("page", 1);

        assertThat(value).isEqualTo(2);
    }

    @Test
    @DisplayName("\"목록?page=2번\" : rq.getParamAsInt()")
    void t12() {
        Rq rq = new Rq("목록?page=2번");
        int value = rq.getParamAsInt("page", 1);

        assertThat(value).isEqualTo(1);
    }
}
