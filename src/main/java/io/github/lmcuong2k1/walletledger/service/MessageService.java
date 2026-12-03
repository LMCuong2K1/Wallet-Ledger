package io.github.lmcuong2k1.walletledger.service;

import java.nio.channels.Channel;

public interface MessageService {
    public ChannelMessage getChannelMessage();
    public String sendMessage();
}
