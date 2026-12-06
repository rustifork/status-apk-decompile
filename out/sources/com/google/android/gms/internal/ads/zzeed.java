package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public class zzeed extends Exception {
    private final int zza;

    public zzeed(int i) {
        this.zza = i;
    }

    public final int zza() {
        return this.zza;
    }

    public zzeed(int i, String str) {
        super(str);
        this.zza = i;
    }

    public zzeed(int i, String str, Throwable th) {
        super(str, th);
        this.zza = 1;
    }
}
