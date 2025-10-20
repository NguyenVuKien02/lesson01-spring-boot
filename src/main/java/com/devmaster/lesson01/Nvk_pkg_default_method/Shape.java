package com.devmaster.lesson01.Nvk_pkg_default_method;

public interface Shape {
    void draw();
    default void setColor(String Color ) {
        System.out.println("Vẽ hình với màu:"+Color);
    }
}
