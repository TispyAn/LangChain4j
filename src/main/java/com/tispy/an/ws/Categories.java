package com.tispy.an.ws;

import java.util.Objects;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/7 17:19
 */
public class Categories {
    private Categories() {
    }

    /**
     * 系统消息
     */
    public static final String SYSTEM = "system";

    /**
     * ai消息
     */
    public static final String AI_MESSAGE = "aiMessage";

    public static boolean contains(String category) {
        return Objects.equals(AI_MESSAGE, category);
    }
}
