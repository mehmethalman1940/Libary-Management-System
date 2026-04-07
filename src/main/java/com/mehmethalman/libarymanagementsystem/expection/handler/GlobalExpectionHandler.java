package com.mehmethalman.libarymanagementsystem.expection.handler;

import com.mehmethalman.libarymanagementsystem.expection.BaseExpection;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Date;

@ControllerAdvice
public class GlobalExpectionHandler {

    @ExceptionHandler(value = {BaseExpection.class})
    public ResponseEntity<ApiError> hadleBaseExpection(BaseExpection expection, WebRequest webRequest){
        return ResponseEntity.badRequest().body(createApierror(expection.getMessage(), webRequest));
    }

    private String getHostName(){//bu şekilde sisteme login olan kişinin host namesini  alabilriz
        try {
            return InetAddress.getLocalHost().getHostName();
        }
        catch (UnknownHostException e){
            System.out.println("Hata oluştu"+e.getMessage());
        }
        return  null;
    }

    public <E> ApiError<E> createApierror(E message,WebRequest webRequest){
        ApiError<E> apiError = new ApiError<>();
        apiError.setStatus(HttpStatus.BAD_REQUEST.value());
        Expection<E> expection = new Expection<>();
        expection.setCreateTime(new Date());
        expection.setHostName(getHostName());
        expection.setPath(webRequest.getDescription(false));
        expection.setMessage(message);

        apiError.setExpection(expection);

        return apiError;
    }

}
