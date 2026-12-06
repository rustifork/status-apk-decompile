package com.applovin.impl;

import androidx.credentials.CredentialManager$$ExternalSyntheticLambda0;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes9.dex */
public final class u4 {
    public static final Executor i = new Executor() { // from class: com.applovin.impl.u4$$ExternalSyntheticLambda2
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            AppLovinSdkUtils.runOnUiThread(runnable);
        }
    };
    public static final Executor j = new CredentialManager$$ExternalSyntheticLambda0();
    private final String b;
    private volatile Object g;
    private volatile Object h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f5092a = new Object();
    private final List c = new ArrayList();
    private volatile boolean d = false;
    private volatile boolean e = false;
    private volatile boolean f = false;

    public interface a {
        void a(Object obj);
    }

    public interface b {
        void a(boolean z, Object obj, Object obj2);
    }

    public u4(String str) {
        this.b = str;
    }

    public static u4 a(String str, Object obj) {
        return new u4(str).b(obj);
    }

    public u4 b(Object obj) {
        a(true, obj, (Object) null, false);
        return this;
    }

    public u4 c(Object obj) {
        a(false, (Object) null, obj, true);
        return this;
    }

    public boolean d() {
        return this.d;
    }

    public boolean e() {
        return this.d && !this.e;
    }

    public String toString() {
        return "Promise(" + c() + ": " + (!this.d ? "Waiting" : this.e ? "Success -> " + this.g : "Failed -> " + this.h) + ")";
    }

    public u4 a(Object obj) {
        a(false, (Object) null, obj, false);
        return this;
    }

    public Object b() {
        m1.a(e());
        return this.h;
    }

    public String c() {
        String str = this.b;
        return str != null ? str : super.toString();
    }

    private Runnable c(final Executor executor, final b bVar) {
        return new Runnable() { // from class: com.applovin.impl.u4$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(executor, bVar);
            }
        };
    }

    public void a(Executor executor, final Runnable runnable) {
        a(executor, new b() { // from class: com.applovin.impl.u4$$ExternalSyntheticLambda0
            @Override // com.applovin.impl.u4.b
            public final void a(boolean z, Object obj, Object obj2) {
                u4.a(runnable, z, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, boolean z, Object obj, Object obj2) {
        if (z) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Executor executor, final b bVar) {
        try {
            executor.execute(new Runnable() { // from class: com.applovin.impl.u4$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(bVar);
                }
            });
        } catch (Throwable th) {
            a(th);
        }
    }

    public void a(Executor executor, final a aVar) {
        a(executor, new b() { // from class: com.applovin.impl.u4$$ExternalSyntheticLambda1
            @Override // com.applovin.impl.u4.b
            public final void a(boolean z, Object obj, Object obj2) {
                u4.a(aVar, z, obj, obj2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, boolean z, Object obj, Object obj2) {
        if (z) {
            return;
        }
        aVar.a(obj2);
    }

    public void a(Executor executor, b bVar) {
        Runnable runnableC = c(executor, bVar);
        synchronized (this.f5092a) {
            if (!this.d) {
                this.c.add(runnableC);
            } else {
                runnableC.run();
            }
        }
    }

    public boolean a() {
        return this.d && this.f;
    }

    private void a(boolean z, Object obj, Object obj2, boolean z2) {
        synchronized (this.f5092a) {
            if (this.d) {
                return;
            }
            this.g = obj;
            this.h = obj2;
            this.e = z;
            this.f = z2;
            this.d = true;
            Iterator it = this.c.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            this.c.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        try {
            bVar.a(this.e, this.g, this.h);
        } catch (Throwable th) {
            a(th);
        }
    }

    private void a(Throwable th) {
        m1.a(th);
        com.applovin.impl.sdk.l lVar = com.applovin.impl.sdk.l.E0;
        if (lVar != null) {
            lVar.E().a("Promise", "PromiseCallback: " + c(), th);
        }
    }
}
