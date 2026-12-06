package com.bytedance.sdk.component.MY.IlO;

/* JADX INFO: loaded from: classes9.dex */
public class hp {
    public byte[] Cc;
    public DmF EO;
    public String tV;
    public IlO vCE;

    public enum IlO {
        STRING_TYPE,
        BYTE_ARRAY_TYPE
    }

    public hp() {
    }

    public hp(DmF dmF, String str, IlO ilO) {
        this.EO = dmF;
        this.tV = str;
        this.vCE = ilO;
    }

    public hp(DmF dmF, byte[] bArr, IlO ilO) {
        this.EO = dmF;
        this.Cc = bArr;
        this.vCE = ilO;
    }

    public static hp IlO(DmF dmF, String str) {
        return new hp(dmF, str, IlO.STRING_TYPE);
    }

    public static hp IlO(DmF dmF, byte[] bArr) {
        return new hp(dmF, bArr, IlO.BYTE_ARRAY_TYPE);
    }
}
