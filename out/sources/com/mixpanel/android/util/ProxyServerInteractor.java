package com.mixpanel.android.util;

import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public interface ProxyServerInteractor {
    Map<String, String> getProxyRequestHeaders();

    void onProxyResponse(String str, int i);
}
