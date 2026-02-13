package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Vivo implements Mobile{
    public void call(){
        System.out.println("Vivo is calling");
    }
}
