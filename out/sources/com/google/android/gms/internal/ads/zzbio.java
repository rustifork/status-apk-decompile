package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.ConditionVariable;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.common.wrappers.Wrappers;
import javax.annotation.ParametersAreNonnullByDefault;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-api@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
@ParametersAreNonnullByDefault
public final class zzbio implements SharedPreferences.OnSharedPreferenceChangeListener {
    private Context zzg;
    private final Object zzb = new Object();
    private final ConditionVariable zzc = new ConditionVariable();
    private volatile boolean zzd = false;
    volatile boolean zza = false;
    private SharedPreferences zze = null;
    private Bundle zzf = new Bundle();
    private JSONObject zzh = new JSONObject();
    private boolean zzi = false;
    private boolean zzj = false;

    private final void zzg(final SharedPreferences sharedPreferences) {
        if (sharedPreferences != null) {
            try {
                this.zzh = new JSONObject((String) zzbis.zza(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbil
                    @Override // com.google.android.gms.internal.ads.zzgub
                    public final /* synthetic */ Object zza() {
                        return sharedPreferences.getString("flag_configuration", "{}");
                    }
                }));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
        if ("flag_configuration".equals(str)) {
            zzg(sharedPreferences);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a8 A[Catch: all -> 0x0172, TRY_ENTER, TryCatch #0 {all -> 0x0172, blocks: (B:20:0x0043, B:33:0x005e, B:35:0x0067, B:36:0x006f, B:38:0x0075, B:40:0x0085, B:42:0x009a, B:46:0x00a8, B:48:0x00ac, B:50:0x00bc, B:52:0x00d1, B:55:0x00dd, B:65:0x011c, B:69:0x0129, B:71:0x0136, B:73:0x0144, B:74:0x014d, B:76:0x015b, B:78:0x015f, B:79:0x0162, B:58:0x00ee, B:60:0x00fc, B:62:0x0104, B:63:0x010f, B:24:0x004a, B:28:0x0054), top: B:91:0x0043, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dd A[Catch: all -> 0x0172, TRY_ENTER, TryCatch #0 {all -> 0x0172, blocks: (B:20:0x0043, B:33:0x005e, B:35:0x0067, B:36:0x006f, B:38:0x0075, B:40:0x0085, B:42:0x009a, B:46:0x00a8, B:48:0x00ac, B:50:0x00bc, B:52:0x00d1, B:55:0x00dd, B:65:0x011c, B:69:0x0129, B:71:0x0136, B:73:0x0144, B:74:0x014d, B:76:0x015b, B:78:0x015f, B:79:0x0162, B:58:0x00ee, B:60:0x00fc, B:62:0x0104, B:63:0x010f, B:24:0x004a, B:28:0x0054), top: B:91:0x0043, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0120 A[Catch: all -> 0x017b, TRY_ENTER, TRY_LEAVE, TryCatch #3 {, blocks: (B:7:0x0009, B:9:0x000d, B:11:0x000f, B:13:0x0014, B:14:0x0016, B:16:0x0028, B:17:0x002c, B:18:0x002e, B:43:0x009e, B:44:0x00a5, B:53:0x00d5, B:67:0x0120, B:80:0x0169, B:81:0x0170, B:84:0x0173, B:85:0x017a, B:20:0x0043, B:33:0x005e, B:35:0x0067, B:36:0x006f, B:38:0x0075, B:40:0x0085, B:42:0x009a, B:46:0x00a8, B:48:0x00ac, B:50:0x00bc, B:52:0x00d1, B:55:0x00dd, B:65:0x011c, B:69:0x0129, B:71:0x0136, B:73:0x0144, B:74:0x014d, B:76:0x015b, B:78:0x015f, B:79:0x0162, B:58:0x00ee, B:60:0x00fc, B:62:0x0104, B:63:0x010f, B:24:0x004a, B:28:0x0054), top: B:96:0x0009, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0129 A[Catch: all -> 0x0172, TRY_ENTER, TryCatch #0 {all -> 0x0172, blocks: (B:20:0x0043, B:33:0x005e, B:35:0x0067, B:36:0x006f, B:38:0x0075, B:40:0x0085, B:42:0x009a, B:46:0x00a8, B:48:0x00ac, B:50:0x00bc, B:52:0x00d1, B:55:0x00dd, B:65:0x011c, B:69:0x0129, B:71:0x0136, B:73:0x0144, B:74:0x014d, B:76:0x015b, B:78:0x015f, B:79:0x0162, B:58:0x00ee, B:60:0x00fc, B:62:0x0104, B:63:0x010f, B:24:0x004a, B:28:0x0054), top: B:91:0x0043, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(Context context) {
        Context applicationContext;
        final SharedPreferences sharedPreferences;
        SharedPreferences sharedPreferences2;
        if (this.zzd) {
            return;
        }
        synchronized (this.zzb) {
            if (this.zzd) {
                return;
            }
            if (!this.zza) {
                this.zza = true;
            }
            this.zzi = TextUtils.equals(context.getPackageName(), "com.google.android.gms");
            if (context.getApplicationContext() != null) {
                context = context.getApplicationContext();
            }
            this.zzg = context;
            try {
                this.zzf = Wrappers.packageManager(context).getApplicationInfo(this.zzg.getPackageName(), 128).metaData;
            } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            }
            try {
                Context context2 = this.zzg;
                SharedPreferences sharedPreferencesZzb = null;
                if (context2 == null) {
                    context2 = null;
                } else {
                    try {
                        applicationContext = context2.createPackageContext("com.google.android.gms", 0);
                    } catch (PackageManager.NameNotFoundException unused2) {
                        applicationContext = null;
                    }
                    if (applicationContext != null || (applicationContext = context2.getApplicationContext()) != null) {
                        context2 = applicationContext;
                    }
                }
                if (context2 != null) {
                    com.google.android.gms.ads.internal.client.zzba.zza();
                    sharedPreferencesZzb = zzbij.zzb(context2);
                }
                if (sharedPreferencesZzb != null) {
                    zzbli.zzc(new zzbik(this, sharedPreferencesZzb));
                }
                if (!this.zzi) {
                    zzbka zzbkaVar = zzbki.zzd;
                    if (((Long) zzbkaVar.zze()).longValue() > 0 && zzbib.zzd(this.zzg) >= ((Long) zzbkaVar.zze()).longValue()) {
                        this.zzj = true;
                        this.zzd = true;
                    } else if (!this.zzi) {
                        zzbka zzbkaVar2 = zzbki.zzf;
                        if (((Long) zzbkaVar2.zze()).longValue() <= 0 || zzbib.zzc(this.zzg) < ((Long) zzbkaVar2.zze()).longValue()) {
                            Context context3 = this.zzg;
                            if (!((Boolean) zzbkq.zzk.zze()).booleanValue()) {
                                if (((Boolean) zzbkq.zzl.zze()).booleanValue() && (sharedPreferences = context3.getSharedPreferences(AppLovinMediationProvider.ADMOB, 0)) != null) {
                                    try {
                                        if (new JSONObject((String) zzbis.zza(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbim
                                            @Override // com.google.android.gms.internal.ads.zzgub
                                            public final /* synthetic */ Object zza() {
                                                return sharedPreferences.getString("app_settings_json", "{}");
                                            }
                                        })).optBoolean("local_flags_enabled")) {
                                        }
                                    } catch (JSONException unused3) {
                                    }
                                }
                                if (context2 == null) {
                                    com.google.android.gms.ads.internal.client.zzba.zza();
                                    this.zze = zzbij.zzb(context2);
                                    if (!this.zzi && ((Boolean) zzbkq.zze.zze()).booleanValue()) {
                                        com.google.android.gms.ads.internal.client.zzba.zzd().zza(this.zzg);
                                    }
                                    if (!((Boolean) zzbkq.zzc.zze()).booleanValue() && (sharedPreferences2 = this.zze) != null) {
                                        sharedPreferences2.registerOnSharedPreferenceChangeListener(this);
                                    }
                                    zzg(this.zze);
                                    this.zzd = true;
                                    return;
                                }
                                this.zza = false;
                                this.zzc.open();
                            }
                            context2 = this.zzg;
                            if (context2 == null) {
                            }
                        } else {
                            this.zzj = true;
                            this.zzd = true;
                            this.zza = false;
                            this.zzc.open();
                        }
                    }
                }
            } finally {
                this.zza = false;
                this.zzc.open();
            }
        }
    }

    final boolean zzb() {
        return this.zzi;
    }

    public final boolean zzc() {
        return this.zzj;
    }

    public final Object zzd(final zzbih zzbihVar) {
        if (!this.zzc.block(5000L)) {
            synchronized (this.zzb) {
                if (!this.zza) {
                    throw new IllegalStateException("Flags.initialize() was not called!");
                }
            }
        }
        if (!this.zzd || this.zze == null || this.zzj) {
            synchronized (this.zzb) {
                if (this.zzd && this.zze != null && !this.zzj) {
                }
                return zzbihVar.zzf();
            }
        }
        if (zzbihVar.zzm() != 2) {
            return (zzbihVar.zzm() == 1 && this.zzh.has(zzbihVar.zze())) ? zzbihVar.zzc(this.zzh) : zzbis.zza(new zzgub() { // from class: com.google.android.gms.internal.ads.zzbin
                @Override // com.google.android.gms.internal.ads.zzgub
                public final /* synthetic */ Object zza() {
                    return this.zza.zzf(zzbihVar);
                }
            });
        }
        Bundle bundle = this.zzf;
        return bundle == null ? zzbihVar.zzf() : zzbihVar.zza(bundle);
    }

    public final Object zze(zzbih zzbihVar) {
        return (this.zzd || this.zza) ? zzd(zzbihVar) : zzbihVar.zzf();
    }

    final /* synthetic */ Object zzf(zzbih zzbihVar) {
        return zzbihVar.zzd(this.zze);
    }
}
