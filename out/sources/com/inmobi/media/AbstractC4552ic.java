package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4552ic extends AbstractC4455f0 implements Ok, InterfaceC4410db, InterfaceC4482g {
    public final byte[] h;
    public final C4768q1 i;
    public final AbstractC4880u1 j;
    public final Hd k;
    public final Ad l;
    public final Y m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CoroutineScope f6489n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC4552ic(byte[] bArr, C4768q1 adManagerComponent, AbstractC4880u1 adUnitTimeout, Hd publisherCallbacks, Ad stateMachine) {
        super(adManagerComponent);
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.h = bArr;
        this.i = adManagerComponent;
        this.j = adUnitTimeout;
        this.k = publisherCallbacks;
        this.l = stateMachine;
        this.m = new Y(this.f, this.g);
        this.f6489n = AbstractC4772q5.a(this.b);
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.a("AUM-LoadResponseState", "Initialize Called");
        }
        byte[] bArr = this.h;
        if (bArr != null && bArr.length != 0) {
            C4313a c4313a = new C4313a(bArr, this.d.f6357a, this.e);
            this.j.d();
            BuildersKt__Builders_commonKt.launch$default(this.f6489n, null, null, new C4523hc(c4313a, this, null), 3, null);
        } else {
            Z9 z92 = this.e;
            if (z92 != null) {
                z92.b("AUM-LoadResponseState", "Empty response on Load");
            }
            a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
        }
    }

    public abstract void a(AdResponse adResponse);

    @Override // com.inmobi.media.Ok
    public final void c() {
        AbstractC4487g4.a(this.f6489n);
    }

    @Override // com.inmobi.media.InterfaceC4410db
    public final void e() {
        a(MapsKt.mutableMapOf(TuplesKt.to("errorCode", (short) 2138)), new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
    }

    @Override // com.inmobi.media.InterfaceC4482g
    public final void j() {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.b("AUM-LoadResponseState", "onDestroy");
        }
        this.l.a(new S5(null, this.j, this.i), this);
    }

    public final void a(Map map, InMobiAdRequestStatus inMobiAdRequestStatus) {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.b("AUM-LoadResponseState", "transitionToLoadDroppedState " + map);
        }
        this.l.a(new C4689n7(map, inMobiAdRequestStatus, this.j, this.i, this.k, this.l), this);
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus) {
        Z9 z9 = this.e;
        if (z9 != null) {
            z9.b("AUM-LoadResponseState", "transitionToLoadDroppedState 2143");
        }
        this.l.a(new C4411dc((short) 2143, inMobiAdRequestStatus, this.i, this.k, this.l), this);
    }
}
