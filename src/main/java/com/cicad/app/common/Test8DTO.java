package com.cicad.app.common;

import java.io.Serializable;

public class Test8DTO implements Serializable {
    private String key1;
    private Test8InnerDTO key2;

    public Test8DTO(String key1, Test8InnerDTO key2) {
        this.key1 = key1;
        this.key2 = key2;
    }

    public String getKey1() {
        return key1;
    }

    public void setKey1(String key1) {
        this.key1 = key1;
    }

    public Test8InnerDTO getKey2() {
        return key2;
    }

    public void setKey2(Test8InnerDTO key2) {
        this.key2 = key2;
    }
}