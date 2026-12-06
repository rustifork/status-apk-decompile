package io.bidmachine;

import android.content.Context;
import io.bidmachine.SessionManager;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.t;
import io.bidmachine.u;
import io.bidmachine.utils.BMError;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11287a;
    private final String b;
    private final d c;
    final SessionManager.Observer d;
    t e;
    private final Object f;
    t.c g;

    static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final InitResponse f11288a;
        private final String b;

        public b(InitResponse initResponse, String str) {
            this.f11288a = initResponse;
            this.b = str;
        }

        public InitResponse a() {
            return this.f11288a;
        }

        public String b() {
            return this.b;
        }
    }

    private class c implements t.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f11289a;

        public c(String str) {
            this.f11289a = str;
        }

        @Override // io.bidmachine.core.NetworkRequest.Callback
        public void onFail(BMError bMError) {
            u uVar = u.this;
            final d dVar = uVar.c;
            Objects.requireNonNull(dVar);
            uVar.a(new Executable() { // from class: io.bidmachine.u$c$$ExternalSyntheticLambda0
                @Override // io.bidmachine.Executable
                public final void execute(Object obj) {
                    dVar.b((u.b) obj);
                }
            });
        }

        @Override // io.bidmachine.core.NetworkRequest.Callback
        public void onSuccess(InitResponse initResponse) {
            u.this.b();
            if (initResponse == null) {
                return;
            }
            n.a(u.this.f11287a, initResponse, this.f11289a);
            u.this.c.a(new b(initResponse, this.f11289a));
        }
    }

    interface d {
        void a(b bVar);

        void b(b bVar);

        void c(b bVar);
    }

    private class e implements SessionManager.Observer {
        private e() {
        }

        @Override // io.bidmachine.SessionManager.Observer
        public void onSessionEvent(SessionManager.Status status) {
            if (status != SessionManager.Status.START) {
                return;
            }
            u.this.c();
        }
    }

    u(Context context, String str, d dVar) {
        e eVar = new e();
        this.d = eVar;
        this.e = null;
        this.f = new Object();
        SessionManager sessionManager = SessionManager.get();
        this.f11287a = context;
        this.b = str;
        this.c = dVar;
        this.g = new c(sessionManager.getSessionId());
        sessionManager.addObserver(eVar);
    }

    void c() {
        synchronized (this.f) {
            b();
            t tVarA = a();
            this.e = tVarA;
            tVarA.a(this.g);
            this.e.e();
        }
    }

    void d() {
        final d dVar = this.c;
        Objects.requireNonNull(dVar);
        a(new Executable() { // from class: io.bidmachine.u$$ExternalSyntheticLambda0
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                dVar.c((u.b) obj);
            }
        });
    }

    void a(Executable executable) {
        InitResponse initResponseI = n.i(this.f11287a);
        String strJ = n.j(this.f11287a);
        if (initResponseI != null) {
            executable.execute(new b(initResponseI, strJ));
        }
    }

    void b() {
        synchronized (this.f) {
            t tVar = this.e;
            if (tVar == null) {
                return;
            }
            tVar.c();
            this.e = null;
        }
    }

    t a() {
        return new t(this.f11287a, this.b, UrlProvider.getInitUrlQueue());
    }
}
