package com.tispy.an.ws;

import javax.websocket.Session;

/**
 * This is Description
 * 用户会话信息
 *
 * @author chenwei
 * @date: 2026/4/7 17:30
 */
public class UserSession {

    /**
     * ws session
     */
    private Session session;

    /**
     * 用户ID
     */
    private long userId;


    /**
     * 用户名
     */
    private String username;


    /**
     * 姓名
     */
    private String name;

    public UserSession() {
    }

    public UserSession(Session session, long userId, String username, String name) {
        this.session = session;
        this.userId = userId;
        this.username = username;
        this.name = name;
    }

    public Session getSession() {
        return session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
