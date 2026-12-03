package io.github.lmcuong2k1.walletledger.service;

import org.springframework.beans.factory.annotation.Qualifier;

public class OTPService {
    private final MessageService messageService;
    public OTPService(@Qualifier("sms") MessageService sms){
        this.messageService = sms;
    }
}
