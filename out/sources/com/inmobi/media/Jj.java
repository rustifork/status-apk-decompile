package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Jj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Ej f5967a;
    public final long b;

    public Jj(Ej view, long j) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.f5967a = view;
        this.b = j;
    }

    public final void a() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.inmobi.media.Jj$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Jj.a(this.f$0);
            }
        }, this.b);
    }

    public static final void a(Jj jj) {
        Ej ej = jj.f5967a;
        if (ej != null) {
            ej.k();
        }
        jj.f5967a = null;
    }
}
