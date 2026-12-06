package com.mbridge.msdk.thrid.okhttp.internal.connection;

import java.io.IOException;

/* JADX INFO: compiled from: RouteException.java */
/* JADX INFO: loaded from: classes14.dex */
public final class e extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOException f8052a;
    private IOException b;

    public e(IOException iOException) {
        super(iOException);
        this.f8052a = iOException;
        this.b = iOException;
    }

    public void a(IOException iOException) {
        com.mbridge.msdk.thrid.okhttp.internal.c.a((Throwable) this.f8052a, (Throwable) iOException);
        this.b = iOException;
    }

    public IOException d() {
        return this.f8052a;
    }

    public IOException g() {
        return this.b;
    }
}
