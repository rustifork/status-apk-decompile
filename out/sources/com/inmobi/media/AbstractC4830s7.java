package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.unification.sdk.model.initialization.TimeoutConfigurations;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.s7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4830s7 extends AbstractC4455f0 implements Ok, InterfaceC4410db, InterfaceC4482g {
    public final C4768q1 h;
    public final Ad i;
    public final AbstractC4880u1 j;
    public final Hd k;
    public final CoroutineScope l;
    public final C4695nd m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C4314a0 f6702n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4830s7(C4768q1 adManagerComponent, AbstractC4880u1 adUnitTimeout, Ad stateMachine, Hd publisherCallbacks) {
        super(adManagerComponent);
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        this.h = adManagerComponent;
        this.i = stateMachine;
        this.j = adUnitTimeout;
        this.k = publisherCallbacks;
        this.l = AbstractC4772q5.a(this.b);
        TimeoutConfigurations.MediationConfig mediationConfigA0 = this.c.getTimeouts().a0();
        String str = this.d.h;
        this.f6422a.getClass();
        C4695nd c4695ndA = AbstractC4667md.a(mediationConfigA0, str, "native", AbstractC4702nk.b);
        this.m = c4695ndA;
        this.f6702n = new C4314a0(adManagerComponent, c4695ndA);
    }

    public final void a(Z z) {
        String str = "[AdFlow] Fetch Failure: " + z.b + " with status: " + z.f6303a;
        W w = z.b;
        if (w instanceof C5008yk) {
            C4682n0 c4682n0 = this.g;
            BuildersKt__Builders_commonKt.launch$default(c4682n0.f6585a, null, null, new C4654m0(c4682n0, null), 3, null);
            a(z.f6303a, ((C5008yk) z.b).f6845a);
            return;
        }
        if (w instanceof C4602k7) {
            a(z.f6303a, ((C4602k7) w).f6526a);
        } else if (w instanceof C4631l7) {
            a(z.f6303a, (short) ((C4631l7) w).f6547a);
        } else {
            if (!(w instanceof C4954wk)) {
                throw new NoWhenBranchMatchedException();
            }
            a(((C4954wk) w).f6800a, z.f6303a);
        }
    }

    public abstract void a(AdResponse adResponse);

    @Override // com.inmobi.media.Ok
    public final void c() {
        AbstractC4487g4.a(this.l);
    }

    @Override // com.inmobi.media.InterfaceC4410db
    public final void e() {
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), (short) 2138);
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        this.i.a(new S5(this.h), this);
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.a("AUM-FetchingState", "Initialize Called");
        }
        Mm.b();
        this.j.b();
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new C4802r7(this, null), 3, null);
    }

    public final void a(Map map, InMobiAdRequestStatus inMobiAdRequestStatus) {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.b("AUM-FetchingState", "transitionToFetchFailedState " + map);
        }
        this.i.a(new C4689n7(map, inMobiAdRequestStatus, this.j, this.h, this.k, this.i), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Short.valueOf(s))), inMobiAdRequestStatus);
    }
}
