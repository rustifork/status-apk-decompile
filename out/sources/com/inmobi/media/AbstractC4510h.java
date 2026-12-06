package com.inmobi.media;

import android.os.SystemClock;
import com.inmobi.ads.InMobiAdRequestStatus;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4510h extends Rk implements InterfaceC4711o1, InterfaceC4410db, InterfaceC4482g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4510h(CoroutineScope coroutineScope) {
        super(coroutineScope);
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
    }

    public final void a(byte[] bArr) {
        String str = "load() called with response: " + (bArr != null ? Integer.valueOf(bArr.length) : "null") + " bytes";
        Ok ok = ((Ad) this).c;
        AbstractC5021z5 abstractC5021z5 = ok instanceof AbstractC5021z5 ? (AbstractC5021z5) ok : null;
        if (abstractC5021z5 != null) {
            abstractC5021z5.a(bArr);
        }
    }

    @Override // com.inmobi.media.InterfaceC4410db
    public final void e() {
        Ok ok = ((Ad) this).c;
        InterfaceC4410db interfaceC4410db = ok instanceof InterfaceC4410db ? (InterfaceC4410db) ok : null;
        if (interfaceC4410db != null) {
            interfaceC4410db.e();
        }
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Ok ok = ((Ad) this).c;
        InterfaceC4482g interfaceC4482g = ok instanceof InterfaceC4482g ? (InterfaceC4482g) ok : null;
        if (interfaceC4482g != null) {
            interfaceC4482g.j();
        }
    }

    public final void c() {
        Ok ok = ((Ad) this).c;
        AbstractC5021z5 abstractC5021z5 = ok instanceof AbstractC5021z5 ? (AbstractC5021z5) ok : null;
        if (abstractC5021z5 == null) {
            Kc.a((byte) 1, "InMobi", "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            return;
        }
        Z9 z9 = abstractC5021z5.e;
        if (z9 != null) {
            z9.a("AUM-CreatedState", "fetch called");
        }
        C4399d0 c4399d0 = abstractC5021z5.f;
        c4399d0.getClass();
        c4399d0.f6385a = SystemClock.elapsedRealtime();
        C4682n0 c4682n0 = abstractC5021z5.g;
        BuildersKt__Builders_commonKt.launch$default(c4682n0.f6585a, null, null, new C4483g0(c4682n0, null), 3, null);
        if (abstractC5021z5.b()) {
            Z9 z92 = abstractC5021z5.e;
            if (z92 != null) {
                z92.b("AUM-CreatedState", "Missing Dependencies");
                return;
            }
            return;
        }
        C4768q1 adManagerComponent = abstractC5021z5.h;
        Ad stateMachine = abstractC5021z5.j;
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        C4354bc adUnitTimeout = new C4354bc(adManagerComponent, stateMachine);
        Td td = (Td) abstractC5021z5;
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Z9 z93 = td.e;
        if (z93 != null) {
            z93.a("AUM-NativeCreatedState", "transitionToFetchingState");
        }
        td.m.a(new C4356be(td.k, adUnitTimeout, td.m, td.l), td);
    }

    public final void g() {
        Ok ok = ((Ad) this).c;
        Tj tj = ok instanceof Tj ? (Tj) ok : null;
        if (tj != null) {
            Y9 y9L = tj.l();
            if (y9L != null) {
                ((Z9) y9L).a("AUM-RenderedState", "onAdImpression");
            }
            AbstractC4772q5.a(tj.k(), new Rj(tj, null));
        }
    }

    public final void a(InMobiAdRequestStatus status, short s) {
        Intrinsics.checkNotNullParameter(status, "status");
        String str = "onLoadFailure() called with errorCode: " + ((int) s) + ", status: " + status;
        Ok ok = ((Ad) this).c;
        AbstractC4579jc abstractC4579jc = ok instanceof AbstractC4579jc ? (AbstractC4579jc) ok : null;
        if (abstractC4579jc != null) {
            Intrinsics.checkNotNullParameter(status, "status");
            Y9 y9L = abstractC4579jc.l();
            if (y9L != null) {
                ((Z9) y9L).b("AUM-LoadingState", "onLoadFailure");
            }
            abstractC4579jc.a(status, s);
        }
    }

    public final void a(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        String str = "onAdClicked() called with params: " + params;
        Ok ok = ((Ad) this).c;
        Tj tj = ok instanceof Tj ? (Tj) ok : null;
        if (tj != null) {
            Intrinsics.checkNotNullParameter(params, "params");
            Y9 y9L = tj.l();
            if (y9L != null) {
                ((Z9) y9L).a("AUM-RenderedState", "onAdClicked");
            }
            AbstractC4772q5.a(tj.k(), new Qj(tj, params, null));
        }
    }
}
