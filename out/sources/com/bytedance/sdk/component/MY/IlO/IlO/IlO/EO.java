package com.bytedance.sdk.component.MY.IlO.IlO.IlO;

import com.bytedance.sdk.component.MY.IlO.bWL;
import com.bytedance.sdk.component.MY.IlO.lEW;
import com.bytedance.sdk.component.MY.IlO.rp;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class EO implements lEW.IlO {
    int EO = 0;
    List<com.bytedance.sdk.component.MY.IlO.lEW> IlO;
    rp MY;

    EO(List<com.bytedance.sdk.component.MY.IlO.lEW> list, rp rpVar) {
        this.IlO = list;
        this.MY = rpVar;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.lEW.IlO
    public rp IlO() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.MY.IlO.lEW.IlO
    public bWL IlO(rp rpVar) throws IOException {
        this.MY = rpVar;
        int i = this.EO + 1;
        this.EO = i;
        if (i >= this.IlO.size()) {
            return null;
        }
        return this.IlO.get(this.EO).IlO(this);
    }
}
