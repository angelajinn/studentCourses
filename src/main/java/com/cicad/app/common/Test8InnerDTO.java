package com.cicad.app.common;


import java.io.Serializable;
import java.util.Collection;

public class Test8InnerDTO implements Serializable {
    private Integer key2_1;
    private Collection<Integer> key2_2;

    public Integer getKey2_1() {
        return key2_1;
    }

    public void setKey2_1(Integer key2_1) {
        this.key2_1 = key2_1;
    }

    public Collection<Integer> getKey2_2() {
        return key2_2;
    }

    public void setKey2_2(Collection<Integer> key2_2) {
        this.key2_2 = key2_2;
    }
}