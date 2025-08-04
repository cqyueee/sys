package org.example.springboot.common;

public enum ModuleEnum {
    BIRDS("科普"),

    NOTEBOOK("笔记") ;


    private String value;

    public String getValue() {
        return value;
    }

    ModuleEnum(String value) {
        this.value = value;
    }
}
