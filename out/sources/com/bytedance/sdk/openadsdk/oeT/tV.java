package com.bytedance.sdk.openadsdk.oeT;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public interface tV {
    Map<String, String> Bc();

    String Cc();

    String EO();

    HandlerThread IlO(String str, int i);

    ExecutorService IlO();

    JSONObject IlO(JSONObject jSONObject);

    Context MY();

    Handler tV();

    JSONObject vCE();
}
