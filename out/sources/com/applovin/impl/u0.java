package com.applovin.impl;

import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.w0;

/* JADX INFO: loaded from: classes9.dex */
public class u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StringBuilder f5088a = new StringBuilder();

    public void a(w0 w0Var, long j) {
        if (w0Var.d() == w0.b.DECISION) {
            return;
        }
        a(a(w0Var), j);
    }

    public void b() {
        a("Invalid Activity");
    }

    public String toString() {
        return this.f5088a.toString();
    }

    public void b(String str) {
        a("Invalid state: " + str);
    }

    public void a(w0 w0Var, boolean z, long j) {
        a(a(w0Var) + ": " + z, j);
    }

    public void a() {
        this.f5088a.setLength(0);
    }

    private void a(String str, long j) {
        a(str + " after " + j + "ms");
    }

    private void a(String str) {
        this.f5088a.append(str).append("\n");
    }

    private String a(w0 w0Var) {
        w0.b bVarD = w0Var.d();
        if (bVarD == w0.b.EVENT) {
            return ((z0) w0Var).g();
        }
        if (bVarD == w0.b.DECISION) {
            return StringUtils.emptyIfNull(w0Var.b());
        }
        return StringUtils.emptyIfNull(w0Var.e());
    }
}
