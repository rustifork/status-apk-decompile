package io.bidmachine;

import io.bidmachine.core.NetworkRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class z {
    private static volatile z c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f11296a = new Object();
    final Map b = new HashMap();

    z() {
    }

    public static z a() {
        z zVar;
        z zVar2 = c;
        if (zVar2 != null) {
            return zVar2;
        }
        synchronized (z.class) {
            zVar = c;
            if (zVar == null) {
                zVar = new z();
                c = zVar;
            }
        }
        return zVar;
    }

    public void a(String str, NetworkRequest networkRequest) {
        synchronized (this.f11296a) {
            this.b.put(str, networkRequest);
        }
    }

    public NetworkRequest a(String str) {
        NetworkRequest networkRequest;
        synchronized (this.f11296a) {
            networkRequest = (NetworkRequest) this.b.remove(str);
        }
        return networkRequest;
    }
}
