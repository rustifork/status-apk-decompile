package io.bidmachine.analytics.internal.t;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10481a;
    private final StringBuffer b;
    private Long c;

    public g(int i, int i2) {
        this.f10481a = i2;
        this.b = new StringBuffer(i);
    }

    public final Long a() {
        return this.c;
    }

    public String toString() {
        return this.b.toString();
    }

    public final void a(String str) throws IOException {
        if (this.b.length() + str.length() < this.f10481a) {
            this.b.append((CharSequence) str).append('\n');
            this.c = Long.valueOf(System.currentTimeMillis());
        }
    }
}
