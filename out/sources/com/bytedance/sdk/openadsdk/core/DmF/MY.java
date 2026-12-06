package com.bytedance.sdk.openadsdk.core.DmF;

import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    private static com.bytedance.sdk.openadsdk.core.DmF.IlO IlO;
    private String MY;

    private MY() {
        this.MY = null;
        IlO = new com.bytedance.sdk.openadsdk.core.DmF.IlO();
    }

    public void IlO(String str) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO;
        if (TextUtils.isEmpty(str) || (ilO = IlO) == null) {
            return;
        }
        ilO.IlO(str);
    }

    public void MY(String str) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO;
        if (TextUtils.isEmpty(str) || (ilO = IlO) == null) {
            return;
        }
        ilO.MY(str);
    }

    public void IlO(Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            ilO.IlO(map);
        }
    }

    public void IlO() {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            ilO.EO();
        }
    }

    public static MY MY() {
        return IlO.IlO;
    }

    public void IlO(String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            ilO.IlO(str, map);
        }
    }

    public boolean EO() {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO == null) {
            return false;
        }
        return ilO.MY();
    }

    public String tV() {
        String strTV;
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        return (ilO == null || (strTV = ilO.tV()) == null) ? "" : strTV;
    }

    public Map<String, String> IlO(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            return ilO.IlO(str, bArr);
        }
        return new HashMap();
    }

    public String Cc() {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            return ilO.Cc();
        }
        return "";
    }

    public long vCE() {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            return ilO.vCE();
        }
        return 0L;
    }

    public int Bc() {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            return ilO.Bc();
        }
        return 1;
    }

    public void IlO(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.DmF.IlO ilO = IlO;
        if (ilO != null) {
            ilO.IlO(motionEvent);
        }
    }

    private static class IlO {
        private static final MY IlO = new MY();
    }
}
