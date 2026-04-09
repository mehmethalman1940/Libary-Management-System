package com.mehmethalman.libarymanagementsystem.controller.impl;

import com.mehmethalman.libarymanagementsystem.entities.RootEntity;

public class RestBaseController {

    public <T>RootEntity<T> ok(T data){
        return RootEntity.ok(data);
    }

    public <T> RootEntity<T> error(String errorMessage){
        return RootEntity.error(errorMessage);
    }
}
