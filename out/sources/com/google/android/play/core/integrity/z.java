package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.play:integrity@@1.4.0 */
/* JADX INFO: loaded from: classes12.dex */
final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static s f5478a;

    static synchronized s a(Context context) {
        if (f5478a == null) {
            q qVar = new q(null);
            qVar.a(com.google.android.play.integrity.internal.ag.a(context));
            f5478a = qVar.b();
        }
        return f5478a;
    }
}
