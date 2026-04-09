package com.mehmethalman.libarymanagementsystem.expection.handler;

import lombok.Data;

import java.util.Date;

@Data
public class Expection<E> {

    private String hostName;

    private String path;

    private Date createTime;

    private E message;
}
