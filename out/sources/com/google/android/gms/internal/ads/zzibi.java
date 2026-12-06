package com.google.android.gms.internal.ads;

import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzibi extends zzibg {
    private final zzibw zza = new zzibw(false);

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof zzibi) && ((zzibi) obj).zza.equals(this.zza);
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final void zza(String str, zzibg zzibgVar) {
        this.zza.put(str, zzibgVar);
    }

    public final Set zzb() {
        return this.zza.entrySet();
    }

    public final boolean zzc(String str) {
        return this.zza.containsKey(str);
    }

    public final zzibg zzh(String str) {
        return (zzibg) this.zza.get(str);
    }
}
