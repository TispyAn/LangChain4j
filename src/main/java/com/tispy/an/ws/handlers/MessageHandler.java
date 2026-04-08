package com.tispy.an.ws.handlers;


import com.tispy.an.ws.UserSession;
import com.tispy.an.ws.WebSocketEndpoint;

import java.io.InputStream;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/7 17:37
 */
@FunctionalInterface
public interface MessageHandler {

    /**
     * 处理消息
     *
     * @param webSocketEndpoint ws endpoint
     * @param userSession       userSession
     * @param msgId             消息ID
     * @param in                消息data部分
     */
    void onMessage(WebSocketEndpoint webSocketEndpoint, UserSession userSession, String msgId, InputStream in);

}
