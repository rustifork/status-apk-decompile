package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C4059mJ implements InterfaceC2735Cr, InterfaceC2736Cs {
    public final int A00;
    public final /* synthetic */ C9A A01;

    public C4059mJ(C9A c9a, int i) {
        this.A01 = c9a;
        this.A00 = i;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2736Cs
    @MetaExoPlayerCustomization("Added in D21840558 for FBVP")
    public final long A81() {
        return this.A01.A0L[this.A00].A0S();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final boolean AAV() {
        return this.A01.A0f(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final void ABs() throws IOException {
        this.A01.A0d(this.A00);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final int AGf(C6N c6n, C4136nY c4136nY, int i) {
        return this.A01.A0Y(this.A00, c6n, c4136nY, i);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2735Cr
    public final int AJI(long j) {
        return this.A01.A0X(this.A00, j);
    }
}
