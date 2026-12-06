package com.google.android.gms.internal.ads;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public class zzhq extends IOException {
    public final int zza;

    public zzhq(int i) {
        this.zza = i;
    }

    public zzhq(String str, int i) {
        super(str);
        this.zza = i;
    }

    public zzhq(String str, Throwable th, int i) {
        super(str, th);
        this.zza = i;
    }

    public zzhq(Throwable th, int i) {
        super(th);
        this.zza = i;
    }
}
