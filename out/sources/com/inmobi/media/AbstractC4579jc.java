package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.jc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4579jc extends AbstractC5014z implements Ok, InterfaceC4410db, InterfaceC4482g {
    public final C4987y b;
    public final AbstractC4880u1 c;
    public final Hd d;
    public final Ad e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4579jc(C4987y adComponent, AbstractC4880u1 adUnitTimeout, Hd publisherCallbacks, Ad stateMachine) {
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
    public final void a() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadingState", "Initialize Called");
        }
        this.c.getClass();
        Ok ok = ((Ce) this).j.b.c;
        Ud ud = ok instanceof Ud ? (Ud) ok : null;
        if (ud != null) {
            Z9 z9 = ud.f6205a.f5846a.f6827a.c;
            if (z9 != null) {
                z9.a("NativeCreatedState", "Inflate Called");
            }
            ud.b.a(new De(ud.f6205a, ud.b), ud);
        }
    }

    @Override // com.inmobi.media.Ok
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC4410db
    public final void e() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadingState", "onInternalLoadTimeout");
        }
        a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), Sf.a() == null ? (short) 2139 : (short) 2203);
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadingState", "onDestroy");
        }
        this.e.a(new S5(((Ce) this).j, this.c, this.b), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        Y9 y9L = l();
        if (y9L != null) {
            ((Z9) y9L).a("AUM-LoadingState", "transitionToLoadFailedState " + ((int) s));
        }
        this.e.a(new C4467fc(MapsKt.mutableMapOf(TuplesKt.to("errorCode", Short.valueOf(s))), inMobiAdRequestStatus, this.c, this.b, this.d, this.e), this);
    }
}
