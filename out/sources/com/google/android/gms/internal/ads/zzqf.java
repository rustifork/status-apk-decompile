package com.google.android.gms.internal.ads;

import android.media.metrics.LogSessionId;
import android.os.Build;
import io.ktor.http.LinkHeader;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzqf {
    public static final zzqf zza;
    public final String zzb;
    private final zzqe zzc;

    static {
        new zzqf("");
        zza = new zzqf(LinkHeader.Rel.PreLoad);
    }

    public zzqf(String str) {
        this.zzb = str;
        this.zzc = Build.VERSION.SDK_INT >= 31 ? new zzqe() : null;
    }

    public final synchronized LogSessionId zza() {
        zzqe zzqeVar;
        zzqeVar = this.zzc;
        if (zzqeVar == null) {
            throw null;
        }
        return zzqeVar.zza;
    }

    public final synchronized void zzb(LogSessionId logSessionId) {
        zzqe zzqeVar = this.zzc;
        if (zzqeVar == null) {
            throw null;
        }
        zzgtj.zzi(zzqeVar.zza.equals(LogSessionId.LOG_SESSION_ID_NONE));
        zzqeVar.zza = logSessionId;
    }
}
