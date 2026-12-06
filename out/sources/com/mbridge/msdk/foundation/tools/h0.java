package com.mbridge.msdk.foundation.tools;

import android.net.ConnectivityManager;

/* JADX INFO: compiled from: NetManager.java */
/* JADX INFO: loaded from: classes13.dex */
public class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ConnectivityManager f7554a;

    public static synchronized ConnectivityManager a() {
        try {
        } catch (Exception e) {
            q0.b("NetManager", e.getMessage());
        }
        if (f7554a != null || com.mbridge.msdk.foundation.controller.c.n().d() == null) {
        } else {
            f7554a = (ConnectivityManager) com.mbridge.msdk.foundation.controller.c.n().d().getSystemService("connectivity");
        }
        return f7554a;
    }
}
