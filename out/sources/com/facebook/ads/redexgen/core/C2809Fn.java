package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.SystemClock;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C2809Fn {
    public final Handler A00;
    public final InterfaceC2810Fo A01;

    public C2809Fn(Handler handler, InterfaceC2810Fo interfaceC2810Fo) {
        this.A00 = interfaceC2810Fo != null ? (Handler) C3M.A01(handler) : null;
        this.A01 = interfaceC2810Fo;
    }

    public final void A00(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fj
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A02(i, j);
                }
            });
        }
    }

    public final void A01(final int i, final long j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fa
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A03(i, j);
                }
            });
        }
    }

    public final /* synthetic */ void A02(int i, long j) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).ACr(i, j);
    }

    public final /* synthetic */ void A03(int i, long j) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AD7(i, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A04(int i, C4214or c4214or) {
        if (this.A01 != null) {
            this.A00.post(new RunnableC2808Fm(this, i, c4214or));
        }
    }

    public final void A05(final C4214or c4214or, final C25615j c25615j) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fg
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A06(c4214or, c25615j);
                }
            });
        }
    }

    public final /* synthetic */ void A06(C4214or c4214or, C25615j c25615j) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFk(c4214or);
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFl(c4214or, c25615j);
    }

    public final void A07(final C4167o4 c4167o4) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fi
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A08(c4167o4);
                }
            });
        }
    }

    public final /* synthetic */ void A08(C4167o4 c4167o4) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFr(c4167o4);
    }

    public final void A09(final C25585g c25585g) {
        c25585g.A02();
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fk
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0B(c25585g);
                }
            });
        }
    }

    public final void A0A(final C25585g c25585g) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fe
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0C(c25585g);
                }
            });
        }
    }

    public final /* synthetic */ void A0B(C25585g c25585g) {
        c25585g.A02();
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFe(c25585g);
    }

    public final /* synthetic */ void A0C(C25585g c25585g) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFf(c25585g);
    }

    public final void A0D(final Object obj) {
        if (this.A00 != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Ff
                @Override // java.lang.Runnable
                public final void run() {
                    this.A01.A0E(obj, jElapsedRealtime);
                }
            });
        }
    }

    public final /* synthetic */ void A0E(Object obj, long j) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AEx(obj, j);
    }

    @MetaExoPlayerCustomization("New event handler")
    public final void A0F(final String str) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fh
                @Override // java.lang.Runnable
                public final void run() {
                }
            });
        }
    }

    public final void A0G(final String str, final long j, final long j2) {
        if (this.A00 != null) {
            this.A00.post(new Runnable() { // from class: com.facebook.ads.redexgen.X.Fd
                @Override // java.lang.Runnable
                public final void run() {
                    this.A02.A0H(str, j, j2);
                }
            });
        }
    }

    public final /* synthetic */ void A0H(String str, long j, long j2) {
        ((InterfaceC2810Fo) AbstractC25264a.A0f(this.A01)).AFd(str, j, j2);
    }
}
