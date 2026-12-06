package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4880u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4695nd f6742a;

    public AbstractC4880u1(C4768q1 adManagerComponent) {
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        C4796r1 c4796r1 = adManagerComponent.f6648a;
        this.f6742a = AbstractC4667md.a(c4796r1.b.getTimeouts().a0(), c4796r1.f6672a.h, "native", AbstractC4702nk.b);
    }

    public abstract void a();

    public abstract void b();

    public void c() {
    }

    public abstract void d();

    public abstract void e();

    public void f() {
    }
}
