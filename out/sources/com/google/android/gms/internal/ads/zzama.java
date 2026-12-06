package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzama implements zzahb {
    private final long zza;
    private final zzamb[] zzb;
    private final int zzc;

    public zzama(long j, zzamb[] zzambVarArr, int i) {
        this.zza = j;
        this.zzb = zzambVarArr;
        this.zzc = i;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    public final long zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    public final boolean zzb() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    @Override // com.google.android.gms.internal.ads.zzahb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzagz zzc(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int i;
        int iZzb;
        zzamb[] zzambVarArr = this.zzb;
        if (zzambVarArr.length == 0) {
            zzahc zzahcVar = zzahc.zza;
            return new zzagz(zzahcVar, zzahcVar);
        }
        int i2 = this.zzc;
        if (i2 != -1) {
            zzaml zzamlVar = zzambVarArr[i2].zzb;
            int iZzl = zzamc.zzl(zzamlVar, j);
            if (iZzl == -1) {
                zzahc zzahcVar2 = zzahc.zza;
                return new zzagz(zzahcVar2, zzahcVar2);
            }
            long[] jArr = zzamlVar.zzf;
            j3 = jArr[iZzl];
            long[] jArr2 = zzamlVar.zzc;
            j2 = jArr2[iZzl];
            if (j3 < j && iZzl < zzamlVar.zzb - 1 && (iZzb = zzamlVar.zzb(j)) != -1 && iZzb != iZzl) {
                j4 = jArr[iZzb];
                j5 = jArr2[iZzb];
            }
            long jZzh = j2;
            long jZzh2 = j5;
            for (i = 0; i < zzambVarArr.length; i++) {
                if (i != i2) {
                    zzaml zzamlVar2 = zzambVarArr[i].zzb;
                    jZzh = zzamc.zzh(zzamlVar2, j3, jZzh);
                    if (j4 != -9223372036854775807L) {
                        jZzh2 = zzamc.zzh(zzamlVar2, j4, jZzh2);
                    }
                }
            }
            zzahc zzahcVar3 = new zzahc(j3, jZzh);
            return j4 != -9223372036854775807L ? new zzagz(zzahcVar3, zzahcVar3) : new zzagz(zzahcVar3, new zzahc(j4, jZzh2));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        j4 = -9223372036854775807L;
        j5 = -1;
        long jZzh3 = j2;
        long jZzh22 = j5;
        while (i < zzambVarArr.length) {
        }
        zzahc zzahcVar32 = new zzahc(j3, jZzh3);
        if (j4 != -9223372036854775807L) {
        }
    }
}
