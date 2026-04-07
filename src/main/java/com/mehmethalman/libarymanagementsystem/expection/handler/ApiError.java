package com.mehmethalman.libarymanagementsystem.expection.handler;

import lombok.Data;

@Data
public class ApiError<E> {

    private Integer status;

    private Expection<E> expection;

}
