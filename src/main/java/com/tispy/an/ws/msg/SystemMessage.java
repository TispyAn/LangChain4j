package com.tispy.an.ws.msg;

import com.tispy.an.controller.ResponseResult;
import com.tispy.an.ws.Categories;

/**
 * This is Description
 * 系统消息
 *
 * @author chenwei
 * @date: 2026/4/7 17:20
 */
public class SystemMessage extends WsMessage<Void> {

    public SystemMessage() {
        super(Categories.SYSTEM);
    }

    public SystemMessage(ResponseResult<Void> data) {
        this();
        setData(data);
    }

}
