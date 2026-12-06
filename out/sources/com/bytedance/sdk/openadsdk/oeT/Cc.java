package com.bytedance.sdk.openadsdk.oeT;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class Cc implements tV {
    Handler IlO = null;
    private tV MY;

    Cc(tV tVVar) {
        this.MY = tVVar;
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public ExecutorService IlO() {
        tV tVVar = this.MY;
        if (tVVar == null || tVVar.IlO() == null) {
            return Executors.newCachedThreadPool();
        }
        return this.MY.IlO();
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public Context MY() {
        tV tVVar = this.MY;
        if (tVVar == null || tVVar.MY() == null) {
            return lEW();
        }
        return this.MY.MY();
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public String EO() {
        tV tVVar = this.MY;
        if (tVVar == null || TextUtils.isEmpty(tVVar.EO())) {
            return "null";
        }
        return this.MY.EO();
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public Handler tV() {
        tV tVVar = this.MY;
        if (tVVar == null || tVVar.Bc() == null) {
            Handler handler = new Handler(IlO("pag_strategy", -1).getLooper());
            this.IlO = handler;
            return handler;
        }
        return this.MY.tV();
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public String Cc() {
        tV tVVar = this.MY;
        if (tVVar != null) {
            return tVVar.Cc();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public JSONObject vCE() {
        tV tVVar = this.MY;
        if (tVVar != null) {
            return tVVar.vCE();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public Map<String, String> Bc() {
        tV tVVar = this.MY;
        if (tVVar == null || tVVar.Bc() == null) {
            return new HashMap();
        }
        return this.MY.Bc();
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public JSONObject IlO(JSONObject jSONObject) {
        tV tVVar = this.MY;
        return tVVar != null ? tVVar.IlO(jSONObject) : jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.oeT.tV
    public HandlerThread IlO(String str, int i) {
        HandlerThread handlerThreadIlO;
        tV tVVar = this.MY;
        if (tVVar != null && (handlerThreadIlO = tVVar.IlO(str, i)) != null) {
            return handlerThreadIlO;
        }
        HandlerThread handlerThread = new HandlerThread("pag_strategy", -1);
        handlerThread.start();
        return handlerThread;
    }

    private Context lEW() {
        try {
            Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", new Class[0]);
            method.setAccessible(true);
            Object objInvoke = method.invoke(null, new Object[0]);
            return (Application) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }
}
