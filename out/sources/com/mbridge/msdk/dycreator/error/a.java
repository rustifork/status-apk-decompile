package com.mbridge.msdk.dycreator.error;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: DyError.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f7338a;
    private String b;

    public a(b bVar) {
        if (bVar != null) {
            this.f7338a = bVar.g();
            this.b = bVar.h();
        }
    }

    public String toString() {
        return "DyError{errorCode=" + this.f7338a + AbstractJsonLexerKt.END_OBJ;
    }

    public a(int i, String str) {
        this.f7338a = i;
        this.b = str;
    }
}
