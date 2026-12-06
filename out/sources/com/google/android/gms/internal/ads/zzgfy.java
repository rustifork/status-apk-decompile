package com.google.android.gms.internal.ads;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzgfy {
    private final zzimo zza;
    private final zzimo zzb;
    private final zzimo zzc;
    private final ExecutorService zzd;
    private final zzgqh zze;
    private final int zzf;

    zzgfy(zzimo zzimoVar, zzimo zzimoVar2, zzimo zzimoVar3, zzgdf zzgdfVar, ExecutorService executorService, zzgqh zzgqhVar) {
        this.zza = zzimoVar;
        this.zzb = zzimoVar2;
        this.zzc = zzimoVar3;
        this.zzd = executorService;
        this.zze = zzgqhVar;
        this.zzf = zzgdfVar.zzH();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] */
    public final ListenableFuture zzd(final int i) {
        return (zzhbo) zzhbw.zzj(zzhbo.zzw(zzhbw.zzd(new Callable() { // from class: com.google.android.gms.internal.ads.zzgfu
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc(i);
            }
        }, this.zzd)), zzgfv.zza, zzhcn.zza());
    }

    final /* synthetic */ zzgqh zza() {
        return this.zze;
    }

    final ListenableFuture zzb(int i, boolean z) {
        ListenableFuture listenableFutureZzd = zzd(i);
        return (!z || i == this.zzf) ? listenableFutureZzd : (zzhbo) zzhbw.zzj((zzhbo) zzhbw.zzg(zzhbo.zzw(listenableFutureZzd), Throwable.class, zzgfx.zza, zzhcn.zza()), new zzgft(this), zzhcn.zza());
    }

    final /* synthetic */ int zze() {
        return this.zzf;
    }

    final /* synthetic */ zzgfr zzc(int i) {
        int i2 = i - 1;
        if (i2 == 1) {
            return (zzgfr) this.zza.zzb();
        }
        if (i2 == 2) {
            return (zzgfr) this.zzb.zzb();
        }
        if (i2 == 3) {
            return (zzgfr) this.zzc.zzb();
        }
        throw new IllegalArgumentException();
    }
}
