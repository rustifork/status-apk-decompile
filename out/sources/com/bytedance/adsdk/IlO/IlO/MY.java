package com.bytedance.adsdk.IlO.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class MY extends RuntimeException {
    public MY(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
