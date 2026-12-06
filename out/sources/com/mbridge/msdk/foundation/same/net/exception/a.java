package com.mbridge.msdk.foundation.same.net.exception;

/* JADX INFO: compiled from: CommonError.java */
/* JADX INFO: loaded from: classes13.dex */
public class a extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7469a;
    public String b;
    public com.mbridge.msdk.foundation.same.net.toolbox.a c;

    public a(int i, com.mbridge.msdk.foundation.same.net.toolbox.a aVar) {
        this.f7469a = i;
        this.c = aVar;
    }

    public a(int i, com.mbridge.msdk.foundation.same.net.toolbox.a aVar, String str) {
        this.f7469a = i;
        this.c = aVar;
        this.b = str;
    }
}
