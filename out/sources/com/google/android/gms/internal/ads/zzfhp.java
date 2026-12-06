package com.google.android.gms.internal.ads;

import java.util.Objects;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzfhp implements zzgta {
    final /* synthetic */ zzfhs zza;

    zzfhp(zzfhs zzfhsVar) {
        Objects.requireNonNull(zzfhsVar);
        this.zza = zzfhsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgta
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzcbd zzcbdVar = (zzcbd) obj;
        zzfhq zzfhqVar = new zzfhq(zzcbdVar, new zzfmz(zzcbdVar.zzj), null);
        zzfhs zzfhsVar = this.zza;
        zzfhsVar.zzd(zzfhqVar);
        return zzfhsVar.zzc();
    }
}
