package com.inmobi.media;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: renamed from: com.inmobi.media.bc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4354bc extends AbstractC4880u1 {
    public final C4768q1 b;
    public final Ad c;
    public Job d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4354bc(C4768q1 adManagerComponent, Ad stateMachine) {
        super(adManagerComponent);
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = adManagerComponent;
        this.c = stateMachine;
    }

    public static final Unit a(C4354bc c4354bc) {
        c4354bc.c.e();
        return Unit.INSTANCE;
    }

    @Override // com.inmobi.media.AbstractC4880u1
    public final void b() {
        g();
    }

    @Override // com.inmobi.media.AbstractC4880u1
    public final void d() {
        g();
    }

    @Override // com.inmobi.media.AbstractC4880u1
    public final void e() {
        AbstractC4547i7.a(this.d);
        this.d = null;
    }

    public final void g() {
        long j = this.f6742a.c;
        String str = "[AdFlow] startLoadTimeoutJob called: " + j;
        CoroutineScope coroutineScope = this.b.e;
        Function0 timeOutCallback = new Function0() { // from class: com.inmobi.media.bc$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4354bc.a(this.f$0);
            }
        };
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(timeOutCallback, "timeOutCallback");
        this.d = BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new Fm(j, timeOutCallback, null), 3, null);
    }

    @Override // com.inmobi.media.AbstractC4880u1
    public final void a() {
        AbstractC4547i7.a(this.d);
        this.d = null;
    }
}
