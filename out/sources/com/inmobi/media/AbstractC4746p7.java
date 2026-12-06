package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4746p7 extends AbstractC5014z implements Ok, InterfaceC4410db, InterfaceC4482g {
    public final C4987y b;
    public final AbstractC4880u1 c;
    public final Hd d;
    public final Ad e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4746p7(C4987y adComponent, AbstractC4880u1 adUnitTimeout, Hd publisherCallbacks, Ad stateMachine) {
        super(adComponent);
        Intrinsics.checkNotNullParameter(adComponent, "adComponent");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.b = adComponent;
        this.c = adUnitTimeout;
        this.d = publisherCallbacks;
        this.e = stateMachine;
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC4410db
    public final void e() {
        InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-FetchedState", "transitionToLoadFailedState Called");
        }
        this.e.a(new C4467fc(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2138)), inMobiAdRequestStatus, this.c, this.b, this.d, this.e), this);
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-FetchedState", "onDestroy Called");
        }
        this.e.a(new S5(null, this.c, this.b), this);
    }
}
