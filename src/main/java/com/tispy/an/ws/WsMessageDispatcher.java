package com.tispy.an.ws;

import com.tispy.an.ws.handlers.AiMessageHandler;
import com.tispy.an.ws.handlers.MessageHandler;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

import static com.tispy.an.common.Constant.KEY_CATEGORY;
import static com.tispy.an.common.Constant.KEY_MSG_ID;

/**
 * This is Description
 * Websocket消息分发器
 *
 * @author chenwei
 * @date: 2026/4/7 17:46
 */
@Component
public class WsMessageDispatcher implements InitializingBean {

    @Resource
    AiMessageHandler channelMessageHandler;

    private Map<String, MessageHandler> handlerMap;

    /**
     * websocket消息分发
     *
     * @param webSocketEndpoint socket连接器
     * @param session 用户会话
     * @param in 二进制消息
     */
    public void dispatch(WebSocketEndpoint webSocketEndpoint, UserSession session, InputStream in) {
        Map<String, Object> userProperties = session.getSession().getUserProperties();
        String category = (String) userProperties.get(KEY_CATEGORY);
        Assert.notNull(category, "消息类型不能为空");

        String msgId = (String) userProperties.get(KEY_MSG_ID);
        Assert.notNull(msgId, "消息id不能为空");

        MessageHandler handler = handlerMap.get(category);
        Assert.notNull(handler, "未找到:" + category + "匹配的消息处理器");

        handler.onMessage(webSocketEndpoint, session, msgId, in);
    }

    @Override
    public void afterPropertiesSet() {
        handlerMap = new HashMap<>(1);
        handlerMap.put(Categories.AI_MESSAGE, channelMessageHandler);
    }
}
