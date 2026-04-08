package com.tispy.an.exception;

/**
 * This is Description
 * 业务异常
 *
 * @author chenwei
 * @date: 2026/4/8 9:47
 */
public class ServiceException extends RuntimeException {

    public ServiceException(String message) {
        super(message);
    }

    public ServiceException(Throwable cause) {
        super(cause);
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }

}
