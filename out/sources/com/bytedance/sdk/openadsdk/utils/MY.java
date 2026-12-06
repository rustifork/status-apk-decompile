package com.bytedance.sdk.openadsdk.utils;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    public static SoftReference<com.bytedance.sdk.openadsdk.core.model.oeT> IlO;

    public static com.bytedance.sdk.openadsdk.core.model.oeT IlO() {
        SoftReference<com.bytedance.sdk.openadsdk.core.model.oeT> softReference = IlO;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void IlO(com.bytedance.sdk.openadsdk.core.model.oeT oet) {
        if (oet == null) {
            return;
        }
        IlO = new SoftReference<>(oet);
    }
}
