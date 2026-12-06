package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzcin extends zzaul {
    static final zzcin zzb = new zzcin();

    zzcin() {
    }

    @Override // com.google.android.gms.internal.ads.zzaul
    public final zzaup zza(String str, byte[] bArr, String str2) {
        return "moov".equals(str) ? new zzaur() : "mvhd".equals(str) ? new zzaus() : new zzaut(str);
    }
}
