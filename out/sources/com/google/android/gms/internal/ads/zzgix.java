package com.google.android.gms.internal.ads;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public abstract class zzgix implements zzgiw {
    private final String zza;
    private final String zzb;
    private final zzght zzc;
    private final zzaxm zzd;
    private final zzgqf zze;

    public zzgix(String str, String str2, zzaxm zzaxmVar, zzght zzghtVar, zzgqf zzgqfVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzd = zzaxmVar;
        this.zzc = zzghtVar;
        this.zze = zzgqfVar;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() throws Exception {
        try {
            this.zze.zza();
            Method methodZzc = this.zzc.zzc(this.zza, this.zzb);
            if (methodZzc != null) {
                zza(methodZzc, this.zzd);
            }
            this.zze.zzc();
            return null;
        } catch (Throwable th) {
            try {
                this.zze.zzb(th);
                throw th;
            } catch (Throwable th2) {
                this.zze.zzc();
                throw th2;
            }
        }
    }

    protected abstract void zza(Method method, zzaxm zzaxmVar) throws IllegalAccessException, InvocationTargetException;
}
