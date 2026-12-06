package com.mbridge.msdk.config.component.common.network;

import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: compiled from: NetworkRequest.java */
/* JADX INFO: loaded from: classes13.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.mbridge.msdk.config.component.common.network.a f7035a;
    private com.mbridge.msdk.config.component.common.network.result.a b;
    private com.mbridge.msdk.config.component.nori.model.a c;
    private com.mbridge.msdk.config.component.nori.monitor.b d;
    private String e;
    private String f = "HTTP";
    private com.mbridge.msdk.config.component.common.network.connect.socket.a g = null;
    private com.mbridge.msdk.config.component.common.network.connect.okhttp.a h = null;

    /* JADX INFO: compiled from: NetworkRequest.java */
    class a implements com.mbridge.msdk.config.component.common.network.b {
        a() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.b
        public void a() {
            if (c.this.g != null) {
                c.this.g.a();
            }
        }
    }

    /* JADX INFO: compiled from: NetworkRequest.java */
    class b implements com.mbridge.msdk.config.component.common.network.b {
        b() {
        }

        @Override // com.mbridge.msdk.config.component.common.network.b
        public void a() {
            if (c.this.h != null) {
                c.this.h.a();
            }
        }
    }

    public c(com.mbridge.msdk.config.component.nori.model.a aVar, com.mbridge.msdk.config.component.common.network.result.a aVar2) {
        this.c = aVar;
        this.b = aVar2;
        this.d = aVar2.a();
    }

    private void c() {
        try {
            com.mbridge.msdk.config.component.common.network.connect.socket.a aVar = new com.mbridge.msdk.config.component.common.network.connect.socket.a(this.c, this.b, this.f7035a);
            this.g = aVar;
            aVar.a(this.e);
            this.d.a(new a());
        } catch (Exception e) {
            q0.b("NetworkRequestTask", e.getMessage(), e);
        }
    }

    public void a(String str, com.mbridge.msdk.config.component.common.network.a aVar) {
        this.e = str;
        this.f7035a = aVar;
        this.f = this.c.i();
    }

    public void b() {
        com.mbridge.msdk.config.component.common.network.a aVar = this.f7035a;
        if (aVar != null) {
            aVar.a(this.b);
        }
        if (this.f.equals("TCP")) {
            c();
        } else {
            a();
        }
    }

    private void a() {
        try {
            com.mbridge.msdk.config.component.common.network.connect.okhttp.a aVar = new com.mbridge.msdk.config.component.common.network.connect.okhttp.a(this.c, this.b, this.f7035a);
            this.h = aVar;
            aVar.a(this.e);
            this.d.a(new b());
        } catch (Exception e) {
            q0.b("NetworkRequestTask", e.getMessage(), e);
        }
    }
}
