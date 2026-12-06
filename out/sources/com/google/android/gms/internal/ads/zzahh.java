package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzahh extends zzagn {
    final /* synthetic */ zzahb zza;
    final /* synthetic */ zzahi zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzahh(zzahi zzahiVar, zzahb zzahbVar, zzahb zzahbVar2) {
        super(zzahbVar);
        this.zza = zzahbVar2;
        Objects.requireNonNull(zzahiVar);
        this.zzb = zzahiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzagn, com.google.android.gms.internal.ads.zzahb
    public final zzagz zzc(long j) {
        zzagz zzagzVarZzc = this.zza.zzc(j);
        zzahc zzahcVar = zzagzVarZzc.zza;
        long j2 = zzahcVar.zzb;
        zzahi zzahiVar = this.zzb;
        zzahc zzahcVar2 = new zzahc(j2, zzahcVar.zzc + zzahiVar.zza());
        zzahc zzahcVar3 = zzagzVarZzc.zzb;
        return new zzagz(zzahcVar2, new zzahc(zzahcVar3.zzb, zzahcVar3.zzc + zzahiVar.zza()));
    }
}
