package com.tispy.an.ws;

import com.alibaba.fastjson.JSON;
import com.tispy.an.controller.ResponseResult;
import com.tispy.an.entity.User;
import com.tispy.an.exception.ServiceException;
import com.tispy.an.util.SpringContextUtil;
import com.tispy.an.util.UuidUtil;
import com.tispy.an.ws.msg.SystemMessage;
import com.tispy.an.ws.msg.WsMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.RequestHeader;

import javax.websocket.OnClose;
import javax.websocket.OnError;
import javax.websocket.OnMessage;
import javax.websocket.OnOpen;
import javax.websocket.Session;
import javax.websocket.server.PathParam;
import javax.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import static com.tispy.an.common.Constant.KEY_CATEGORY;
import static com.tispy.an.common.Constant.KEY_MSG_ID;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/7 17:35
 */
@ServerEndpoint("/ws/connect/{category}")
@Component
public class WebSocketEndpoint {

    private static Logger logger = LoggerFactory.getLogger(WebSocketEndpoint.class);

    protected static final Map<Session, User> sessionUserMap = new ConcurrentHashMap<>(16);

    @OnOpen
    public void onOpen(@RequestHeader Long userId, @PathParam("category") String category, Session session) {
        User user = getUser(userId);

        // 暂存消息分类
        Assert.isTrue(Categories.contains(category), "消息分类[" + category + "]不合法");
        session.getUserProperties().put(KEY_CATEGORY, category);
        session.getUserProperties().put(KEY_MSG_ID, UuidUtil.uuid());

        addSession(user, session);
        sendMessage(session, new SystemMessage(ResponseResult.success("用户[" + user.getName() + "]已建立连接")));
    }

    @OnClose
    public void onClose(Session session) {
        logger.info("[Websocket] sessionId:{} 断开连接", session.getId());
        removeSession(session);
    }

    @OnError
    public void onError(Session session, Throwable error) {
        logger.error("[Websocket] 消息发生错误：{}", error.getMessage());
        if (session.isOpen()) {
            sendMessage(session, new SystemMessage(ResponseResult.error(error.getMessage())));
        }
    }

    @OnMessage
    public void onMessage(InputStream in, Session session) {
        try {
            Assert.notNull(in, "消息不能为空");
            logger.debug("[Websocket] 收到session:{} 发送的二进制消息", session.getId());

            User user = sessionUserMap.get(session);
            Assert.notNull(user, "未绑定用户, 请重新连接");

            WsMessageDispatcher ds = SpringContextUtil.getBean("wsMessageDispatcher");
            Assert.notNull(ds, "未获取到调度器");

            ds.dispatch(this, new UserSession(session, user.getId(), user.getUserName(), user.getUserName()), in);
        } catch (Exception e) {
            logger.error("[Websocket] session:{} 处理消息出错:{}", session.getId(), e.getMessage());
            sendMessage(session, new SystemMessage(ResponseResult.error(e.getMessage())));
        }
    }

    /**
     * 发送消息
     *
     * @param session
     * @param msg
     */
    public static void sendMessage(Session session, WsMessage<?> msg) {
        if (session != null) {
            try {
                String text = JSON.toJSONString(msg);
                logger.debug("[Websocket] 发送消息给sessionId:{}, category={}", session.getId(), msg.getCategory());
                session.getBasicRemote().sendText(text);
            } catch (IOException e) {
                throw new ServiceException(e);
            }
        }
    }

    /**
     * 添加session连接
     */
    private void addSession(User user, Session session) {
        sessionUserMap.put(session, user);
        logger.info("[Websocket] userId={}, username={}, sessionId={} 创建连接, 该用户共{}个连接", user.getId(), user.getUserName(), session.getId(), sessionUserMap.size());
    }

    /**
     * 移除session连接
     */
    private void removeSession(Session session) {
        //记得移除相对应的session
        sessionUserMap.remove(session);
    }

    /**
     * 替换 指定业务的用户
     * @return
     */
    private User getUser(Long userId) {
//        BrowserUserService userService = ApplicationContextUtil.getBean("browserUserService");
//        if (userService == null) {
//            throw new EntityCheckException("发生了意外情况，请联系管理员");
//        }

        return new User();
    }

}




