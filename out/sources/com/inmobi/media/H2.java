package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class H2 implements Ok, InterfaceC4482g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC4880u1 f5906a;
    public final InterfaceC4380c9 b;
    public final Ad c;

    public H2(AbstractC4880u1 abstractC4880u1, InterfaceC4380c9 adManagerComponent, Ad stateMachine) {
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.f5906a = abstractC4880u1;
        this.b = adManagerComponent;
        this.c = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        this.c.a(new S5(this.b), this);
    }
}
