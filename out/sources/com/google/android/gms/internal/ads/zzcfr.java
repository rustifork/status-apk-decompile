package com.google.android.gms.internal.ads;

import androidx.webkit.Profile;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.util.ClientLibraryUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzcfr {
    public static final zzhcg zza;
    public static final zzhcg zzb;
    public static final zzhcg zzc;
    public static final ScheduledExecutorService zzd;
    public static final zzhch zze;
    public static final zzhcg zzf;
    public static final ExecutorService zzg;
    public static final zzhcg zzh;

    /* JADX WARN: Removed duplicated region for block: B:14:0x009b  */
    static {
        ExecutorService threadPoolExecutor;
        ExecutorService executorServiceZza;
        ExecutorService executorServiceZzc;
        if (ClientLibraryUtils.isPackageSide()) {
            zzgal.zza();
            threadPoolExecutor = Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(new zzcfo(Profile.DEFAULT_PROFILE_NAME)));
        } else {
            if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmI) != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmI)).booleanValue()) {
                    if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmJ) != null) {
                        if (com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmK) != null) {
                            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmJ)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmJ)).intValue(), 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo(Profile.DEFAULT_PROFILE_NAME));
                            threadPoolExecutor2.allowCoreThreadTimeOut(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zze(zzbiq.zzmK)).booleanValue());
                            threadPoolExecutor = threadPoolExecutor2;
                        } else {
                            threadPoolExecutor = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, TimeUnit.SECONDS, new SynchronousQueue(), new zzcfo(Profile.DEFAULT_PROFILE_NAME));
                        }
                    }
                }
            }
        }
        zza = new zzcfq(threadPoolExecutor, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZza = zzgal.zza().zza(5, new zzcfo("Loader"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor3 = new ThreadPoolExecutor(5, 5, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo("Loader"));
            threadPoolExecutor3.allowCoreThreadTimeOut(true);
            executorServiceZza = threadPoolExecutor3;
        }
        zzb = new zzcfq(executorServiceZza, null);
        if (ClientLibraryUtils.isPackageSide()) {
            executorServiceZzc = zzgal.zza().zzc(new zzcfo("Activeview"), 1);
        } else {
            ThreadPoolExecutor threadPoolExecutor4 = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new zzcfo("Activeview"));
            threadPoolExecutor4.allowCoreThreadTimeOut(true);
            executorServiceZzc = threadPoolExecutor4;
        }
        zzc = new zzcfq(executorServiceZzc, null);
        zzcfn zzcfnVar = new zzcfn(3, new zzcfo(AppEventsConstants.EVENT_NAME_SCHEDULE));
        zzd = zzcfnVar;
        zze = zzhcn.zzc(zzcfnVar);
        zzf = new zzcfq(new zzcfp(), null);
        zzg = Executors.newSingleThreadExecutor(new zzcfo("AdQualityMetrics"));
        zzh = new zzcfq(zzhcn.zza(), null);
    }
}
