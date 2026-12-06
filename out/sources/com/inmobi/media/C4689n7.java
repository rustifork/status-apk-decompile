package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import io.ktor.sse.ServerSentEventKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.n7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4689n7 extends H2 {
    public final Map d;
    public final InMobiAdRequestStatus e;
    public final Hd f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4689n7(Map payload, InMobiAdRequestStatus inMobiAdRequestStatus, AbstractC4880u1 adUnitTimeout, C4768q1 adManagerComponent, Hd publisherCallbacks, Ad stateMachine) {
        super(adUnitTimeout, adManagerComponent, stateMachine);
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(inMobiAdRequestStatus, "inMobiAdRequestStatus");
        Intrinsics.checkNotNullParameter(adUnitTimeout, "adUnitTimeout");
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.d = payload;
        this.e = inMobiAdRequestStatus;
        this.f = publisherCallbacks;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9C = this.b.c();
        if (y9C != null) {
            Z9 z9 = (Z9) y9C;
            z9.b("AUM-FetchFailedState", "Initialized Called : " + this.d + ServerSentEventKt.SPACE + this.e.getStatusCode() + ServerSentEventKt.SPACE + this.e.getMessage());
        }
        AbstractC4772q5.a(this.b.a(), new C4661m7(this, null));
        C4682n0 c4682n0B = this.b.b();
        Map payload = this.d;
        c4682n0B.getClass();
        Intrinsics.checkNotNullParameter(payload, "payload");
        BuildersKt__Builders_commonKt.launch$default(c4682n0B.f6585a, null, null, new C4595k0(c4682n0B, payload, null), 3, null);
        AbstractC4880u1 abstractC4880u1 = this.f5906a;
        if (abstractC4880u1 != null) {
            abstractC4880u1.a();
        }
        j();
    }
}
