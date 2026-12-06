package com.amazon.a;

import android.app.Activity;

/* JADX INFO: compiled from: CrossPlatformPluginUtils.java */
/* JADX INFO: loaded from: classes7.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.amazon.a.a.o.c f4394a = new com.amazon.a.a.o.c("CrossPlatformPluginUtils");

    private static boolean a() {
        if (a.b() != null) {
            return a.b().h();
        }
        return false;
    }

    public static void a(Activity activity) {
        com.amazon.a.a.o.a.a.a(a.d(), "AppstoreSDK not initialized");
        if (a()) {
            return;
        }
        a.b().c(activity);
        com.amazon.a.a.o.c cVar = f4394a;
        if (com.amazon.a.a.o.c.f4370a) {
            cVar.a("Notified Visibility for activity:" + activity);
        }
    }
}
