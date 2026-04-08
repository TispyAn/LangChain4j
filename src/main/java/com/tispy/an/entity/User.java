package com.tispy.an.entity;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/8 9:41
 */
public class User {

    /**
     * 用户id
     */
    private long id;

    /**
     * 用户名称
     */
    private String userName;

    /**
     * 姓名
     */
    private String name;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
