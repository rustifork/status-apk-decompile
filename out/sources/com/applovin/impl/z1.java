package com.applovin.impl;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.applovin.impl.f6;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.iab.omid.library.applovin.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes9.dex */
public class z1 extends y1 {
    private final a2 M;
    private i0 N;
    private long O;
    private final AtomicBoolean P;

    public z1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, com.applovin.impl.sdk.l lVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        super(bVar, activity, map, lVar, appLovinAdClickListener, appLovinAdDisplayListener, appLovinAdVideoPlaybackListener);
        this.M = new a2(this.f5129a, this.d, this.b);
        this.P = new AtomicBoolean();
    }

    private long C() {
        com.applovin.impl.sdk.ad.b bVar = this.f5129a;
        if (!(bVar instanceof com.applovin.impl.sdk.ad.a)) {
            return 0L;
        }
        float fB1 = ((com.applovin.impl.sdk.ad.a) bVar).b1();
        if (fB1 <= 0.0f) {
            fB1 = this.f5129a.r();
        }
        return (long) (q7.c(fB1) * (((double) this.f5129a.y()) / 100.0d));
    }

    private int D() {
        i0 i0Var;
        int iMin = 100;
        if (h()) {
            if (((Boolean) this.b.a(z4.j1)).booleanValue() && !this.f5129a.hasShown()) {
                return 0;
            }
            if (!E() && (i0Var = this.N) != null) {
                iMin = (int) Math.min(100.0d, ((this.O - i0Var.b()) / this.O) * 100.0d);
            }
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a("AppLovinFullscreenActivity", "Ad engaged at " + iMin + "%");
            }
        }
        return iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void F() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a("AppLovinFullscreenActivity", "Marking ad as fully watched");
        }
        this.P.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void G() {
        this.q = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void H() {
        ArrayList arrayList = new ArrayList();
        com.applovin.impl.adview.g gVar = this.k;
        if (gVar != null) {
            arrayList.add(new j4(gVar, FriendlyObstructionPurpose.CLOSE_AD, "close button"));
        }
        com.applovin.impl.adview.k kVar = this.j;
        if (kVar != null && kVar.a()) {
            com.applovin.impl.adview.k kVar2 = this.j;
            arrayList.add(new j4(kVar2, FriendlyObstructionPurpose.NOT_VISIBLE, kVar2.getIdentifier()));
        }
        this.f5129a.getAdEventTracker().b(b(), arrayList);
    }

    @Override // com.applovin.impl.y1
    protected void A() {
        this.M.a(this.l);
        this.q = SystemClock.elapsedRealtime();
        this.P.set(true);
    }

    protected boolean E() {
        if (!(this.J && this.f5129a.U0()) && h()) {
            return this.P.get();
        }
        return true;
    }

    protected void I() {
        long jP;
        long millis = 0;
        if (this.f5129a.O() >= 0 || this.f5129a.P() >= 0) {
            if (this.f5129a.O() >= 0) {
                jP = this.f5129a.O();
            } else {
                if (this.f5129a.Q0()) {
                    int iB1 = (int) ((com.applovin.impl.sdk.ad.a) this.f5129a).b1();
                    if (iB1 > 0) {
                        millis = TimeUnit.SECONDS.toMillis(iB1);
                    } else {
                        int iR = (int) this.f5129a.r();
                        if (iR > 0) {
                            millis = TimeUnit.SECONDS.toMillis(iR);
                        }
                    }
                }
                jP = (long) (millis * (((double) this.f5129a.P()) / 100.0d));
            }
            c(jP);
        }
    }

    @Override // com.applovin.impl.y1
    public void a(ViewGroup viewGroup) {
        this.M.a(this.k, this.j, b(), viewGroup);
        if (((Boolean) this.b.a(z4.b6)).booleanValue() || !a(false)) {
            com.applovin.impl.adview.k kVar = this.j;
            if (kVar != null) {
                kVar.b();
            }
            b().renderAd(this.f5129a);
            a("javascript:al_onPoststitialShow();", this.f5129a.x());
            if (h()) {
                long jC = C();
                this.O = jC;
                if (jC > 0) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AppLovinFullscreenActivity", "Scheduling timer for ad fully watched in " + this.O + "ms...");
                    }
                    this.N = i0.a(this.O, this.b, new Runnable() { // from class: com.applovin.impl.z1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.F();
                        }
                    });
                }
            }
            if (this.k != null) {
                if (this.f5129a.r() >= 0) {
                    a(this.k, this.f5129a.r(), new Runnable() { // from class: com.applovin.impl.z1$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.G();
                        }
                    });
                } else {
                    this.k.setVisibility(0);
                }
            }
            I();
            this.b.s0().a(new u6(this.b, "updateMainViewOM", new Runnable() { // from class: com.applovin.impl.z1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.H();
                }
            }), f6.b.OTHER, TimeUnit.SECONDS.toMillis(1L));
            p();
            super.c(q7.e(this.b));
        }
    }

    @Override // com.applovin.impl.y1
    public void b(long j) {
    }

    @Override // com.applovin.impl.y1
    public void e() {
        super.e();
        A();
    }

    @Override // com.applovin.impl.y1
    public void f() {
        super.f();
        A();
    }

    @Override // com.applovin.impl.y1
    protected void m() {
        super.a(D(), false, E(), -2L);
    }

    @Override // com.applovin.impl.y1
    public void v() {
    }

    @Override // com.applovin.impl.y1
    public void w() {
        a((ViewGroup) null);
    }

    @Override // com.applovin.impl.y1
    protected void x() {
        super.x();
        this.P.set(true);
    }

    @Override // com.applovin.impl.y1
    public void a(String str) {
        if (!((Boolean) this.b.a(z4.R6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar = this.f5129a;
            if (bVar != null) {
                bVar.a(str);
            }
            m();
        }
        i0 i0Var = this.N;
        if (i0Var != null) {
            i0Var.a();
            this.N = null;
        }
        super.a(str);
    }
}
