package com.bytedance.sdk.component.Bc;

import com.bytedance.sdk.component.MY.IlO.NV;
import java.io.File;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class MY {
    NV Bc;
    final long Cc;
    private final boolean DmF;
    final Map<String, String> EO;
    final int IlO;
    final String MY;
    final String tV;
    final long vCE;
    private File lEW = null;
    private byte[] NV = null;

    public MY(boolean z, int i, String str, Map<String, String> map, String str2, long j, long j2) {
        this.DmF = z;
        this.IlO = i;
        this.MY = str;
        this.EO = map;
        this.tV = str2;
        this.Cc = j;
        this.vCE = j2;
    }

    public int IlO() {
        return this.IlO;
    }

    public String MY() {
        return this.MY;
    }

    public Map<String, String> EO() {
        return this.EO;
    }

    public String tV() {
        return this.tV;
    }

    public File Cc() {
        return this.lEW;
    }

    public void IlO(File file) {
        this.lEW = file;
    }

    public boolean vCE() {
        return this.DmF;
    }

    public void IlO(byte[] bArr) {
        this.NV = bArr;
    }

    public NV Bc() {
        return this.Bc;
    }

    public void IlO(NV nv) {
        this.Bc = nv;
    }
}
