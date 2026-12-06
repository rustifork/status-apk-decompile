package com.applovin.impl.sdk;

import com.applovin.impl.j7;
import com.applovin.impl.sdk.a;
import com.applovin.impl.u1;
import com.applovin.impl.z4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes9.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final l f5024a;
    private final WeakReference b;
    private final WeakReference c;
    private j7 d;

    private b(u1 u1Var, a.InterfaceC0187a interfaceC0187a, l lVar) {
        this.b = new WeakReference(u1Var);
        this.c = new WeakReference(interfaceC0187a);
        this.f5024a = lVar;
    }

    public static b a(u1 u1Var, a.InterfaceC0187a interfaceC0187a, l lVar) {
        b bVar = new b(u1Var, interfaceC0187a, lVar);
        bVar.a(u1Var.getTimeToLiveMillis());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.f5024a.f().a(this);
    }

    public u1 b() {
        return (u1) this.b.get();
    }

    public void d() {
        a();
        u1 u1VarB = b();
        if (u1VarB == null) {
            return;
        }
        u1VarB.setExpired();
        a.InterfaceC0187a interfaceC0187a = (a.InterfaceC0187a) this.c.get();
        if (interfaceC0187a == null) {
            return;
        }
        interfaceC0187a.onAdExpired(u1VarB);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.f5024a.a(z4.d1)).booleanValue() || !this.f5024a.o0().isApplicationPaused()) {
            this.d = j7.a(j, this.f5024a, new Runnable() { // from class: com.applovin.impl.sdk.b$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.c();
                }
            });
        }
    }

    public void a() {
        j7 j7Var = this.d;
        if (j7Var != null) {
            j7Var.a();
            this.d = null;
        }
    }
}
