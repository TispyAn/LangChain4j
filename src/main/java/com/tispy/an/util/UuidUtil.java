package com.tispy.an.util;

import java.util.UUID;

/**
 * This is Description
 *
 * @author chenwei
 * @date: 2026/4/7 18:41
 */
public class UuidUtil {

    public static String uuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }
    
}
