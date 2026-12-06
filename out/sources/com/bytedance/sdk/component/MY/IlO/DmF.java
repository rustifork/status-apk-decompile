package com.bytedance.sdk.component.MY.IlO;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
public final class DmF {
    private String IlO;
    private String MY;

    private DmF(String str) {
        this.IlO = str;
    }

    public static DmF IlO(String str) {
        return new DmF(str);
    }

    public String IlO() {
        return this.IlO;
    }

    public Charset IlO(Charset charset) {
        try {
            String str = this.MY;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
