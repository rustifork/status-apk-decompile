package com.bytedance.sdk.component.Cc.tV.EO.IlO.MY;

import com.bytedance.sdk.component.Cc.es;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements es {
    private int EO;
    private long IlO = 1048576;
    private int MY;
    private com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<String, byte[]> tV;

    public MY(int i, int i2) {
        this.EO = i;
        this.MY = i2;
        this.tV = new com.bytedance.sdk.component.Cc.tV.EO.IlO.EO<>(this.MY);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, byte[] bArr) {
        if (str != null && bArr != null) {
            try {
                if (bArr.length > this.IlO) {
                    return false;
                }
                this.tV.IlO(str, bArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public byte[] IlO(String str) {
        try {
            return this.tV.IlO(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean MY(String str) {
        return this.tV.IlO(str) != null;
    }
}
