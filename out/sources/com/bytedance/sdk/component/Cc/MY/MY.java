package com.bytedance.sdk.component.Cc.MY;

import com.bytedance.sdk.component.Cc.Cc;
import com.bytedance.sdk.component.Cc.bWL;

/* JADX INFO: loaded from: classes9.dex */
public class MY implements Cc {
    private boolean EO;
    private String IlO;
    private boolean MY;
    private bWL tV;

    public MY(String str, boolean z, boolean z2, bWL bwl) {
        this.IlO = str;
        this.MY = z;
        this.EO = z2;
        this.tV = bwl;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc
    public String IlO() {
        return this.IlO;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc
    public boolean MY() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.Cc
    public boolean EO() {
        return this.EO;
    }
}
