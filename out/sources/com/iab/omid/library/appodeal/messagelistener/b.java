package com.iab.omid.library.appodeal.messagelistener;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public interface b {
    String getListenerName();

    void onMessageReceived(String str, JSONObject jSONObject);

    void onWebMessageListenerUnsupported();
}
