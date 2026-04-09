package com.mehmethalman.libarymanagementsystem.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.PrivilegedAction;

@Data
@AllArgsConstructor
@NoArgsConstructor 
public class RootEntity<T> {
    
    private boolean result; // servis baiarılı çalıştımı çalışmadımı ona bakacağız burada

    private String errorMessage; // burada result başarısız olmuşsa neden başarısız oldu onu tutacağız

    private T data;

    public static <T> RootEntity<T> ok(T data){
        RootEntity<T> rootEntity = new RootEntity<>();
        rootEntity.setData(data);
        rootEntity.setResult(true);
        rootEntity.setErrorMessage(null);
        return rootEntity;
    }

    public static <T> RootEntity<T> error(String errorMessage){
        RootEntity<T> rootEntity = new RootEntity<>();
        rootEntity.setErrorMessage(errorMessage);
        rootEntity.setData(null);
        rootEntity.setResult(false);
        return  rootEntity;
    }


}
