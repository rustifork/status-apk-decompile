package com.bytedance.adsdk.MY.EO.MY;

import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class cl implements EO {
    private final com.bytedance.adsdk.MY.EO.IlO.lEW EO;
    private final String IlO;
    private final int MY;
    private final boolean tV;

    public cl(String str, int i, com.bytedance.adsdk.MY.EO.IlO.lEW lew, boolean z) {
        this.IlO = str;
        this.MY = i;
        this.EO = lew;
        this.tV = z;
    }

    public String IlO() {
        return this.IlO;
    }

    public com.bytedance.adsdk.MY.EO.IlO.lEW MY() {
        return this.EO;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.es(dmF, ilO, this);
    }

    public boolean EO() {
        return this.tV;
    }

    public String toString() {
        return "ShapePath{name=" + this.IlO + ", index=" + this.MY + AbstractJsonLexerKt.END_OBJ;
    }
}
