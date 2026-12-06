package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

/* JADX INFO: loaded from: classes9.dex */
public class ea {
    private final com.bytedance.sdk.openadsdk.utils.IlO IlO = new com.bytedance.sdk.openadsdk.utils.IlO();
    private boolean MY;

    public static ea IlO() {
        return IlO.IlO;
    }

    private static class IlO {
        private static final ea IlO = new ea();
    }

    public void MY() {
        try {
            Context contextIlO = cl.IlO();
            if (contextIlO instanceof Application) {
                ((Application) contextIlO).registerActivityLifecycleCallbacks(this.IlO);
                this.MY = true;
            } else {
                if (contextIlO == null || contextIlO.getApplicationContext() == null) {
                    return;
                }
                ((Application) contextIlO.getApplicationContext()).registerActivityLifecycleCallbacks(this.IlO);
                this.MY = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean EO() {
        return this.MY;
    }

    public boolean tV() {
        return this.IlO.IlO();
    }

    public boolean IlO(boolean z) {
        return this.IlO.IlO(z);
    }

    public com.bytedance.sdk.openadsdk.utils.IlO Cc() {
        return this.IlO;
    }
}
