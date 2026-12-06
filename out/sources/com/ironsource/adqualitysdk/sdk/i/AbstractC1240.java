package com.ironsource.adqualitysdk.sdk.i;

import android.app.Activity;
import android.app.Application;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ﮞ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC1240 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static AbstractC1240 f3820;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public boolean f3822 = false;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final HashSet f3821 = new HashSet();

    static {
        StringFog.decrypt("Y4XrSC8ZeLZCjOdTLRlRk02a8E8gEEaMQZvyQy0Q\n", "JOmEKk51NN8=\n");
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static synchronized AbstractC1240 m11298() {
        if (f3820 == null) {
            f3820 = new C1292();
        }
        return f3820;
    }

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public abstract boolean mo11299();

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final synchronized ArrayList m11300() {
        return new ArrayList(this.f3821);
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract Activity mo11301();

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public abstract void mo11302(Application application, Activity activity);

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized void m11303(C0979 c0979) {
        this.f3821.add(c0979);
    }
}
