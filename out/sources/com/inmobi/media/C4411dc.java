package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import io.ktor.sse.ServerSentEventKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4411dc extends H2 {
    public final short d;
    public final InMobiAdRequestStatus e;
    public final Hd f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4411dc(short s, InMobiAdRequestStatus status, C4768q1 adManagerComponent, Hd publisherCallbacks, Ad stateMachine) {
        super(null, adManagerComponent, stateMachine);
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullParameter(publisherCallbacks, "publisherCallbacks");
        Intrinsics.checkNotNullParameter(stateMachine, "stateMachine");
        this.d = s;
        this.e = status;
        this.f = publisherCallbacks;
    }

    @Override // com.inmobi.media.Ok
    public final void a() {
        Y9 y9C = this.b.c();
        if (y9C != null) {
            short s = this.d;
            Z9 z9 = (Z9) y9C;
            z9.b("AUM-LoadDroppedState", "Initialize Called " + ((int) s) + ServerSentEventKt.SPACE + this.e.getStatusCode() + ServerSentEventKt.SPACE + this.e.getMessage());
        }
        AbstractC4772q5.a(this.b.a(), new C4383cc(this, null));
        C4682n0 c4682n0B = this.b.b();
        BuildersKt__Builders_commonKt.launch$default(c4682n0B.f6585a, null, null, new C4511h0(c4682n0B, this.d, null), 3, null);
        AbstractC4880u1 abstractC4880u1 = this.f5906a;
        if (abstractC4880u1 != null) {
            abstractC4880u1.a();
        }
        j();
    }
}
