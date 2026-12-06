package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class PAGRequest {
    private Bundle EO = null;
    private String IlO;
    private Map<String, Object> MY;

    public String getAdString() {
        return this.IlO;
    }

    public void setAdString(String str) {
        this.IlO = str;
    }

    public Map<String, Object> getExtraInfo() {
        return this.MY;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.MY = map;
    }

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.EO == null) {
            this.EO = new Bundle();
        }
        this.EO.putBundle(cls.getName(), bundle);
    }

    public Bundle getNetworkExtrasBundle() {
        return this.EO;
    }
}
