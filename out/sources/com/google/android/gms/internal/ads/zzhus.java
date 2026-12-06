package com.google.android.gms.internal.ads;

import org.bouncycastle.asn1.ASN1Encoding;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzhus {
    public static final zzhus zza = new zzhus("IEEE_P1363");
    public static final zzhus zzb = new zzhus(ASN1Encoding.DER);
    private final String zzc;

    private zzhus(String str) {
        this.zzc = str;
    }

    public final String toString() {
        return this.zzc;
    }
}
