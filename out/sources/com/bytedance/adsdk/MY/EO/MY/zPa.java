package com.bytedance.adsdk.MY.EO.MY;

import java.util.Arrays;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes9.dex */
public class zPa implements EO {
    private final boolean EO;
    private final String IlO;
    private final List<EO> MY;

    public zPa(String str, List<EO> list, boolean z) {
        this.IlO = str;
        this.MY = list;
        this.EO = z;
    }

    public String IlO() {
        return this.IlO;
    }

    public List<EO> MY() {
        return this.MY;
    }

    public boolean EO() {
        return this.EO;
    }

    @Override // com.bytedance.adsdk.MY.EO.MY.EO
    public com.bytedance.adsdk.MY.IlO.IlO.EO IlO(com.bytedance.adsdk.MY.DmF dmF, com.bytedance.adsdk.MY.Bc bc, com.bytedance.adsdk.MY.EO.EO.IlO ilO) {
        return new com.bytedance.adsdk.MY.IlO.IlO.tV(dmF, ilO, this, bc);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.IlO + "' Shapes: " + Arrays.toString(this.MY.toArray()) + AbstractJsonLexerKt.END_OBJ;
    }
}
