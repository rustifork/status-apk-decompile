package com.applovin.impl.mediation;

import com.applovin.impl.e3;
import com.applovin.impl.mediation.a;
import com.applovin.impl.mediation.c;
import com.applovin.impl.sdk.l;
import com.applovin.impl.v2;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: loaded from: classes9.dex */
public class b implements a.InterfaceC0181a, c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4876a;
    private final c b;

    public b(l lVar) {
        this.f4876a = new a(lVar);
        this.b = new c(lVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void c(e3 e3Var) {
        h hVarB;
        if (e3Var == null || (hVarB = e3Var.B()) == null || !e3Var.x().compareAndSet(false, true)) {
            return;
        }
        e3Var.w().set(true);
        v2.e(hVarB.c(), e3Var);
    }

    public void a() {
        this.b.a();
        this.f4876a.a();
    }

    @Override // com.applovin.impl.mediation.a.InterfaceC0181a
    public void b(final e3 e3Var) {
        AppLovinSdkUtils.runOnUiThreadDelayed(new Runnable() { // from class: com.applovin.impl.mediation.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(e3Var);
            }
        }, e3Var.p0());
    }

    public void e(e3 e3Var) {
        long jQ0 = e3Var.q0();
        if (jQ0 >= 0) {
            this.b.a(e3Var, jQ0);
        }
        if (e3Var.B0() || e3Var.C0()) {
            this.f4876a.a(e3Var, this);
        }
    }

    @Override // com.applovin.impl.mediation.c.a
    public void a(e3 e3Var) {
        c(e3Var);
    }
}
