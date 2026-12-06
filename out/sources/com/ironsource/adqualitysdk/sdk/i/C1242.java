package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.List;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮣ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1242 extends AbstractC1240 {

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public Context f3824;

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﻛ */
    public final boolean mo11299() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f3824.getSystemService(StringFog.decrypt("qpnsmNbD5zw=\n", "y/qY8aCqk0U=\n"))).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        String packageName = this.f3824.getPackageName();
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && runningAppProcessInfo.processName.equals(packageName)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﾒ */
    public final Activity mo11301() {
        return null;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.AbstractC1240
    /* JADX INFO: renamed from: ﾒ */
    public final synchronized void mo11302(Application application, Activity activity) {
        try {
            if (application != null) {
                this.f3824 = application.getApplicationContext();
            } else if (activity != null) {
                this.f3824 = activity.getApplicationContext();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
