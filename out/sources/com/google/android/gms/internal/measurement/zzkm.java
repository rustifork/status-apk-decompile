package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@23.0.0 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class zzkm {
    public static final /* synthetic */ int zzc = 0;
    private static final Object zzd = new Object();

    @Nullable
    private static volatile zzkh zze = null;
    private static volatile boolean zzf = false;
    private static final AtomicInteger zzh;
    final zzkg zza;
    final String zzb;
    private Object zzg;
    private volatile int zzi = -1;
    private volatile Object zzj;
    private volatile boolean zzk;

    static {
        new AtomicReference();
        Preconditions.checkNotNull(zzkk.zza, "BuildInfo must be non-null");
        zzh = new AtomicInteger();
    }

    /* synthetic */ zzkm(zzkg zzkgVar, String str, Object obj, boolean z, byte[] bArr) {
        if (zzkgVar.zza == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.zza = zzkgVar;
        this.zzb = str;
        this.zzg = obj;
        this.zzk = false;
    }

    public static void zzb(final Context context) {
        if (zze != null || context == null) {
            return;
        }
        Object obj = zzd;
        synchronized (obj) {
            if (zze == null) {
                synchronized (obj) {
                    zzkh zzkhVar = zze;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    if (zzkhVar == null || zzkhVar.zza() != context) {
                        if (zzkhVar != null) {
                            zzjr.zzd();
                            zzko.zzb();
                            zzjy.zzc();
                        }
                        zze = new zzjn(context, Suppliers.memoize(new Supplier() { // from class: com.google.android.gms.internal.measurement.zzkl
                            @Override // com.google.common.base.Supplier
                            public final /* synthetic */ Object get() {
                                int i = zzkm.zzc;
                                return zzjz.zza(context);
                            }
                        }));
                        zzh.incrementAndGet();
                    }
                }
            }
        }
    }

    public static void zzc() {
        zzh.incrementAndGet();
    }

    @Nullable
    abstract Object zza(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[Catch: all -> 0x00c9, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:18:0x004d, B:20:0x0058, B:22:0x0062, B:26:0x0085, B:28:0x008d, B:40:0x00b4, B:43:0x00bc, B:44:0x00bf, B:45:0x00c3, B:32:0x0096, B:34:0x009a, B:36:0x00aa, B:38:0x00b0, B:24:0x0073, B:46:0x00c7), top: B:53:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0073 A[Catch: all -> 0x00c9, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:18:0x004d, B:20:0x0058, B:22:0x0062, B:26:0x0085, B:28:0x008d, B:40:0x00b4, B:43:0x00bc, B:44:0x00bf, B:45:0x00c3, B:32:0x0096, B:34:0x009a, B:36:0x00aa, B:38:0x00b0, B:24:0x0073, B:46:0x00c7), top: B:53:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0096 A[Catch: all -> 0x00c9, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0018, B:11:0x001e, B:13:0x0034, B:18:0x004d, B:20:0x0058, B:22:0x0062, B:26:0x0085, B:28:0x008d, B:40:0x00b4, B:43:0x00bc, B:44:0x00bf, B:45:0x00c3, B:32:0x0096, B:34:0x009a, B:36:0x00aa, B:38:0x00b0, B:24:0x0073, B:46:0x00c7), top: B:53:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object zzd() {
        String strZza;
        Object objZza;
        String strZze;
        Object objZze;
        int i = zzh.get();
        if (this.zzi < i) {
            synchronized (this) {
                if (this.zzi < i) {
                    zzkh zzkhVar = zze;
                    Optional optionalAbsent = Optional.absent();
                    Object objZza2 = null;
                    if (zzkhVar != null && zzkhVar.zzb() != null) {
                        optionalAbsent = (Optional) ((Supplier) Preconditions.checkNotNull(zzkhVar.zzb())).get();
                        if (optionalAbsent.isPresent()) {
                            zzjt zzjtVar = (zzjt) optionalAbsent.get();
                            zzkg zzkgVar = this.zza;
                            strZza = zzjtVar.zza(zzkgVar.zza, null, zzkgVar.zzc, this.zzb);
                        }
                        Preconditions.checkState(zzkhVar == null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                        zzkg zzkgVar2 = this.zza;
                        Uri uri = zzkgVar2.zza;
                        zzjv zzjvVarZza = uri == null ? zzka.zza(zzkhVar.zza(), uri) ? zzjr.zza(zzkhVar.zza().getContentResolver(), uri, zzkj.zza) : null : zzko.zza(zzkhVar.zza(), (String) Preconditions.checkNotNull(null), zzki.zza);
                        objZza = (zzjvVarZza != null || (objZze = zzjvVarZza.zze(this.zzb)) == null) ? null : zza(objZze);
                        if (objZza == null) {
                            if (!zzkgVar2.zzd && (strZze = zzjy.zza(zzkhVar.zza()).zze(this.zzb)) != null) {
                                objZza2 = zza(strZze);
                            }
                            objZza = objZza2 == null ? this.zzg : objZza2;
                        }
                        if (optionalAbsent.isPresent()) {
                            objZza = strZza == null ? this.zzg : zza(strZza);
                        }
                        this.zzj = objZza;
                        this.zzi = i;
                    }
                    strZza = null;
                    Preconditions.checkState(zzkhVar == null, "Must call PhenotypeFlagInitializer.maybeInit() first");
                    zzkg zzkgVar22 = this.zza;
                    Uri uri2 = zzkgVar22.zza;
                    if (uri2 == null) {
                    }
                    if (zzjvVarZza != null) {
                    }
                    if (objZza == null) {
                    }
                    if (optionalAbsent.isPresent()) {
                    }
                    this.zzj = objZza;
                    this.zzi = i;
                }
            }
        }
        return this.zzj;
    }
}
