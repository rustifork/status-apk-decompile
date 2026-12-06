package com.bytedance.sdk.component.Cc.MY;

import com.bytedance.sdk.component.Cc.Bc;
import com.bytedance.sdk.component.Cc.vCE;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class EO<T> implements vCE {
    private Bc Cc;
    private T EO;
    Map<String, String> IlO;
    private int MY;
    private String tV;

    public EO(int i, T t, String str) {
        this.MY = i;
        this.EO = t;
        this.tV = str;
    }

    public EO(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.IlO = map;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public Bc IlO() {
        return this.Cc;
    }

    public void IlO(Bc bc) {
        this.Cc = bc;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public int MY() {
        return this.MY;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public T EO() {
        return this.EO;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public String tV() {
        return this.tV;
    }

    @Override // com.bytedance.sdk.component.Cc.vCE
    public Map<String, String> Cc() {
        return this.IlO;
    }
}
