package com.applovin.impl;

import com.applovin.impl.f6;
import com.applovin.impl.r7;
import com.applovin.sdk.AppLovinAdLoadListener;
import java.util.HashSet;

/* JADX INFO: loaded from: classes9.dex */
class n6 extends k5 {
    private final v7 g;
    private final AppLovinAdLoadListener h;

    n6(v7 v7Var, AppLovinAdLoadListener appLovinAdLoadListener, com.applovin.impl.sdk.l lVar) {
        super("TaskRenderVastAd", lVar);
        this.h = appLovinAdLoadListener;
        this.g = v7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Rendering VAST ad...");
        }
        int size = this.g.a().size();
        HashSet hashSet = new HashSet(size);
        HashSet hashSet2 = new HashSet(size);
        String strA = "";
        a8 a8VarA = null;
        e8 e8VarA = null;
        u7 u7VarA = null;
        t7 t7VarA = null;
        String strA2 = "";
        for (q8 q8Var : this.g.a()) {
            q8 q8VarB = q8Var.b(d8.b(q8Var) ? "Wrapper" : "InLine");
            if (q8VarB != null) {
                q8 q8VarB2 = q8VarB.b("AdSystem");
                if (q8VarB2 != null) {
                    a8VarA = a8.a(q8VarB2, a8VarA, this.f4823a);
                }
                strA = d8.a(q8VarB, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k.i, strA);
                strA2 = d8.a(q8VarB, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.k.j, strA2);
                d8.a(q8VarB.a("Impression"), hashSet, this.g, this.f4823a);
                q8 q8VarC = q8VarB.c("ViewableImpression");
                if (q8VarC != null) {
                    d8.a(q8VarC.a("Viewable"), hashSet, this.g, this.f4823a);
                }
                q8 q8VarB3 = q8VarB.b("AdVerifications");
                if (q8VarB3 != null) {
                    t7VarA = t7.a(q8VarB3, t7VarA, this.g, this.f4823a);
                }
                d8.a(q8VarB.a("Error"), hashSet2, this.g, this.f4823a);
                q8 q8VarC2 = q8VarB.c("Creatives");
                if (q8VarC2 != null) {
                    for (q8 q8Var2 : q8VarC2.b()) {
                        q8 q8VarC3 = q8Var2.c("Linear");
                        if (q8VarC3 != null) {
                            e8VarA = e8.a(q8VarC3, e8VarA, this.g, this.f4823a);
                        } else {
                            q8 q8VarB4 = q8Var2.b("CompanionAds");
                            if (q8VarB4 != null) {
                                q8 q8VarB5 = q8VarB4.b("Companion");
                                if (q8VarB5 != null) {
                                    u7VarA = u7.a(q8VarB5, u7VarA, this.g, this.f4823a);
                                }
                            } else if (com.applovin.impl.sdk.p.a()) {
                                this.c.b(this.b, "Received and will skip rendering for an unidentified creative: " + q8Var2);
                            }
                        }
                    }
                }
            } else if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.b, "Did not find wrapper or inline response for node: " + q8Var);
            }
        }
        r7 r7VarA = new r7.b().a(this.f4823a).a(this.g.b()).b(this.g.e()).a(this.g.c()).b(strA).a(strA2).a(a8VarA).a(e8VarA).a(u7VarA).a(t7VarA).b(hashSet).a(t7VarA).a(hashSet2).a();
        w7 w7VarC = d8.c(r7VarA);
        if (w7VarC != null) {
            d8.a(this.g, this.h, w7VarC, -6, this.f4823a);
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            this.c.a(this.b, "Finished rendering VAST ad: " + r7VarA);
        }
        r7VarA.getAdEventTracker().e();
        this.f4823a.s0().a((k5) new p5(r7VarA, this.f4823a, this.h), f6.b.CACHING);
    }
}
