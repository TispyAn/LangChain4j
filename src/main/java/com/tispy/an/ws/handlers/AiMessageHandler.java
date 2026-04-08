package com.tispy.an.ws.handlers;

import com.tispy.an.controller.ResponseResult;
import com.tispy.an.ws.UserSession;
import com.tispy.an.ws.WebSocketEndpoint;
import com.tispy.an.ws.msg.AiMessage;
import lombok.SneakyThrows;
import org.springframework.stereotype.Component;

import javax.websocket.Session;
import java.io.BufferedOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * This is Description
 * ai消息处理器
 *
 * @author chenwei
 * @date: 2026/4/7 17:40
 */
@Component
public class AiMessageHandler implements MessageHandler {

    private OutputStream outputStream;

    @Override
    @SneakyThrows
    public void onMessage(WebSocketEndpoint webSocketEndpoint, UserSession userSession, String msgId, InputStream in) {
        if (outputStream == null) {
            String fileName = userSession.getSession().getPathParameters().get("fileName");
            outputStream = new BufferedOutputStream(Files.newOutputStream(Paths.get(fileName)));
        }

        byte[] buf = new byte[8192];
        int len;
        while ((len = in.read(buf)) != -1) {
            outputStream.write(buf, 0, len);
        }
    }

    public void sendMessage(Session session, ResponseResult<String> content) {
        AiMessage msg = new AiMessage(content);
        WebSocketEndpoint.sendMessage(session, msg);
    }

}
