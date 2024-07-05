/*
 * Ant Group
 * Copyright (c) 2004-2024 All Rights Reserved.
 */
package com.alipay.zmdepositdemo.util;

import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayResponse;

/**
 * @author zhangjian
 * @version AlipayApiCallback.java, v 0.1 2024年06月14日 11:16 zhangjian
 */
public interface AlipayApiCallback<T, R extends AlipayResponse> {

    R process() throws AlipayApiException;

    T getData(R response);

    String getApiName();
}