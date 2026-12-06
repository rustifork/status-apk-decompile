package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.98, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass98 extends AbstractC4068mS implements InterfaceC2724Cg {
    public long A00;
    public C5H A01;
    public InterfaceC3890jM<InterfaceExecutorC2795Ez> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C2Q A07;
    public final C4205oi A08;
    public final InterfaceC25484w A09;
    public final C9U A0A;
    public final InterfaceC2718Ca A0B;
    public final InterfaceC2773Ed A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.jM != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization("Allow for passing a new drmSessionManager")
    public AnonymousClass98(C4205oi c4205oi, InterfaceC25484w interfaceC25484w, InterfaceC2718Ca interfaceC2718Ca, C9U c9u, InterfaceC2773Ed interfaceC2773Ed, int i, InterfaceC3890jM<InterfaceExecutorC2795Ez> interfaceC3890jM) {
        this.A07 = (C2Q) C3M.A01(c4205oi.A03);
        this.A08 = c4205oi;
        this.A09 = interfaceC25484w;
        this.A0B = interfaceC2718Ca;
        this.A0A = c9u == null ? C9U.A00 : c9u;
        this.A0C = interfaceC2773Ed;
        this.A06 = i;
        this.A04 = true;
        this.A00 = -9223372036854775807L;
        this.A02 = interfaceC3890jM;
    }

    private void A00() {
        final Timeline anonymousClass97 = new AnonymousClass97(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C9C(anonymousClass97) { // from class: com.facebook.ads.redexgen.X.12
                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C4185oN A0I(int i, C4185oN c4185oN, boolean z) {
                    super.A0I(i, c4185oN, z);
                    c4185oN.A05 = true;
                    return c4185oN;
                }

                @Override // com.facebook.ads.redexgen.core.C9C, com.facebook.ads.androidx.media3.common.Timeline
                public final C4183oL A0L(int i, C4183oL c4183oL, long j) {
                    super.A0L(i, c4183oL, j);
                    c4183oL.A0F = true;
                    return c4183oL;
                }
            };
            anonymousClass97 = timeline;
        }
        A05(anonymousClass97);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4068mS
    public final void A09() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC4068mS
    public final void A0A(C5H c5h) {
        this.A01 = c5h;
        this.A0A.AGK();
        this.A0A.AIu((Looper) C3M.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    @MetaExoPlayerCustomization("PlayerId needs to be set")
    public final InterfaceC4062mM A5O(C4061mL c4061mL, EO eo, long j) {
        InterfaceExecutorC2795Ez interfaceExecutorC2795Ez;
        InterfaceC4149nl interfaceC4149nlA5A = this.A09.A5A();
        if (this.A01 != null) {
            interfaceC4149nlA5A.A3v(this.A01);
        }
        Uri uri = this.A07.A00;
        InterfaceC2719Cb interfaceC2719CbA5P = this.A0B.A5P(C26167m.A03);
        C9U c9u = this.A0A;
        C9P c9pA01 = A01(c4061mL);
        InterfaceC2773Ed interfaceC2773Ed = this.A0C;
        CW cwA02 = A02(c4061mL);
        String str = this.A07.A04;
        int i = this.A06;
        if (this.A02 != null) {
            interfaceExecutorC2795Ez = this.A02.get();
        } else {
            interfaceExecutorC2795Ez = null;
        }
        return new C9A(uri, interfaceC4149nlA5A, interfaceC2719CbA5P, c9u, c9pA01, interfaceC2773Ed, cwA02, this, eo, str, i, interfaceExecutorC2795Ez);
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void ABu() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2724Cg
    public final void AFH(long j, boolean z, boolean z2) {
        if (j == -9223372036854775807L) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z && this.A03 == z2) {
            return;
        }
        this.A00 = j;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = false;
        A00();
    }

    @Override // com.facebook.ads.redexgen.core.CL
    public final void AH0(InterfaceC4062mM interfaceC4062mM) {
        ((C9A) interfaceC4062mM).A0a();
    }
}
