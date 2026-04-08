package com.tispy.an.ws.msg;


import com.tispy.an.controller.ResponseResult;
import com.tispy.an.ws.Categories;

/**
 * This is Description
 * ai消息
 *
 * @author chenwei
 * @date: 2026/4/7 17:20
 */
public class AiMessage extends WsMessage<String> {

    public AiMessage() {
        super(Categories.AI_MESSAGE);
    }

    public AiMessage(ResponseResult<String> response) {
        this();
        setData(response);
    }
}
