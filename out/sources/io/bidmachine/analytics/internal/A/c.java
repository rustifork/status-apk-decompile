package io.bidmachine.analytics.internal.A;

import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes4.dex */
public enum c {
    Get("GET"),
    Post("POST");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10091a;

    c(String str) {
        this.f10091a = str;
    }

    public final void a(URLConnection uRLConnection) throws ProtocolException {
        if (uRLConnection instanceof HttpURLConnection) {
            ((HttpURLConnection) uRLConnection).setRequestMethod(this.f10091a);
        }
    }
}
