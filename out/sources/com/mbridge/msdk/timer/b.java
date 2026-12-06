package com.mbridge.msdk.timer;

import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;

/* JADX INFO: compiled from: TimerController.java */
/* JADX INFO: loaded from: classes14.dex */
public class b {

    /* JADX INFO: renamed from: com.mbridge.msdk.timer.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: TimerController.java */
    static class C1472b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static b f8150a = new b();
    }

    public static b getInstance() {
        return C1472b.f8150a;
    }

    public void addInterstitialList(String str, String str2) {
        try {
            com.mbridge.msdk.timer.a.a().a(str, str2);
        } catch (Exception e) {
            q0.b("TimerController", "addInterstitialList error:" + e.getMessage());
        }
    }

    public void addRewardList(String str, String str2) {
        try {
            com.mbridge.msdk.timer.a.a().b(str, str2);
        } catch (Exception e) {
            q0.b("TimerController", "addRewardList error:" + e.getMessage());
        }
    }

    public void start() {
        g gVarF = i.b().f(c.n().b());
        if (gVarF == null) {
            gVarF = i.b().a();
        }
        if (gVarF.h() > 0) {
            com.mbridge.msdk.timer.a.a().b(r0 * 1000);
        }
    }

    private b() {
    }
}
