package com.tispy.an.ws.msg;

import com.tispy.an.controller.ResponseResult;
import com.tispy.an.util.UuidUtil;
import lombok.Data;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/7 18:31
 */
@Data
public class WsMessage<T> {

    /**
     * 分类, {@link com.tispy.an.ws.Categories}
     */
    private String category;

    /**
     * 消息ID
     */
    private String msgId;

    /**
     * 消息体
     */
    private ResponseResult<T> data;

    public WsMessage() {
        this.msgId = UuidUtil.uuid();
    }

    public WsMessage(String category) {
        this();
        this.category = category;
    }

    public WsMessage(String category, ResponseResult<T> data) {
        this(category);
        this.data = data;
    }

}
