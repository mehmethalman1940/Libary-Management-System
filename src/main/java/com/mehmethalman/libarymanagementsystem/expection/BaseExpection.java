package com.mehmethalman.libarymanagementsystem.expection;

public class BaseExpection extends RuntimeException{
    public BaseExpection() {
    }
    public BaseExpection(ErrorMessage errorMessage) {
        super(errorMessage.prepareErrorMessage());//Burada RuntimeException un basesine bu error mesajı göndermiş oluyorum
    }
}
