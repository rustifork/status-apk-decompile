package com.bytedance.sdk.openadsdk.EO;

import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.cl;
import com.bytedance.sdk.openadsdk.core.xF;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static volatile MY IlO;
    private final xF<com.bytedance.sdk.openadsdk.tV.IlO> MY = cl.EO();

    private MY() {
    }

    public static MY IlO() {
        if (IlO == null) {
            synchronized (MY.class) {
                if (IlO == null) {
                    IlO = new MY();
                }
            }
        }
        return IlO;
    }

    public void IlO(String str, List<FilterWord> list, String str2) {
        IlO(str, list, null, null, str2);
    }

    public void IlO(String str, List<FilterWord> list, String str2, String str3, String str4) {
        this.MY.IlO(str, list, str2, str3, str4);
    }
}
