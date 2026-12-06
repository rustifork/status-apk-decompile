package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.xj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4980xj implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ej f6819a;

    public C4980xj(Ej ej) {
        this.f6819a = ej;
    }

    public final void a() {
        Y9 y9 = this.f6819a.i;
        if (y9 != null) {
            String str = Ej.j1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((Z9) y9).a(str, "onAdScreenDisplayFailed");
        }
        this.f6819a.getListener().c();
    }

    public final void b() {
        Y9 y9 = this.f6819a.i;
        if (y9 != null) {
            String str = Ej.j1;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            ((Z9) y9).a(str, "onAdScreenDisplayed");
        }
        Ej ej = this.f6819a;
        if (ej.b == 0) {
            ej.R = false;
        }
        ej.getListener().f(this.f6819a);
    }
}
