package com.bytedance.sdk.component.Cc.EO.IlO.MY;

import com.bytedance.sdk.component.Cc.es;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements es {
    private com.bytedance.sdk.component.Cc.EO.IlO.EO<String, byte[]> EO;
    private int IlO;
    private int MY;

    public EO(int i, int i2) {
        this.MY = i;
        this.IlO = i2;
        this.EO = new com.bytedance.sdk.component.Cc.EO.IlO.EO<String, byte[]>(i) { // from class: com.bytedance.sdk.component.Cc.EO.IlO.MY.EO.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // com.bytedance.sdk.component.Cc.EO.IlO.EO
            /* JADX INFO: renamed from: IlO, reason: merged with bridge method [inline-methods] */
            public int MY(String str, byte[] bArr) {
                if (bArr == null) {
                    return 0;
                }
                return bArr.length;
            }
        };
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean IlO(String str, byte[] bArr) {
        if (str == null || bArr == null) {
            return false;
        }
        this.EO.IlO(str, bArr);
        return true;
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public byte[] IlO(String str) {
        return this.EO.IlO(str);
    }

    @Override // com.bytedance.sdk.component.Cc.IlO
    public boolean MY(String str) {
        return this.EO.IlO(str) != null;
    }
}
