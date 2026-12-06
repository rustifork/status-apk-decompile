package io.bidmachine;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes4.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f10899a = Build.MANUFACTURER + Build.MODEL;

    q() {
    }

    String a(Context context, String str) {
        return n.a(context, str + f10899a);
    }

    void a(Context context, String str, String str2) {
        n.a(context, str + f10899a, str2);
    }
}
