package com.cicad.app.entities;

public class CourseFilter {
//    private String name;
    private Integer minAverage;
    private Integer maxAverage;

//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }

    public Integer getMinAverage() {
        return minAverage;
    }

    public void setMinAverage(Integer minAverage) {
        this.minAverage = minAverage;
    }

    public Integer getMaxAverage() {
        return maxAverage;
    }

    public void setMaxAverage(Integer maxAverage) {
        this.maxAverage = maxAverage;
    }
}
