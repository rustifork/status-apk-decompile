package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import com.google.android.gms.internal.ads.zzbhv;
import java.util.ArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzejl extends zzejm {
    private static final SparseArray zzg;
    private final Context zzb;
    private final zzdbw zzc;
    private final TelephonyManager zzd;
    private final zzejd zze;
    private zzbhv.zzq zzf;

    static {
        SparseArray sparseArray = new SparseArray();
        zzg = sparseArray;
        sparseArray.put(NetworkInfo.DetailedState.CONNECTED.ordinal(), zzbhv.zzaf.zzd.CONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.AUTHENTICATING.ordinal(), zzbhv.zzaf.zzd.CONNECTING);
        sparseArray.put(NetworkInfo.DetailedState.CONNECTING.ordinal(), zzbhv.zzaf.zzd.CONNECTING);
        sparseArray.put(NetworkInfo.DetailedState.OBTAINING_IPADDR.ordinal(), zzbhv.zzaf.zzd.CONNECTING);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTING.ordinal(), zzbhv.zzaf.zzd.DISCONNECTING);
        sparseArray.put(NetworkInfo.DetailedState.BLOCKED.ordinal(), zzbhv.zzaf.zzd.DISCONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.DISCONNECTED.ordinal(), zzbhv.zzaf.zzd.DISCONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.FAILED.ordinal(), zzbhv.zzaf.zzd.DISCONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.IDLE.ordinal(), zzbhv.zzaf.zzd.DISCONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.SCANNING.ordinal(), zzbhv.zzaf.zzd.DISCONNECTED);
        sparseArray.put(NetworkInfo.DetailedState.SUSPENDED.ordinal(), zzbhv.zzaf.zzd.SUSPENDED);
        sparseArray.put(NetworkInfo.DetailedState.CAPTIVE_PORTAL_CHECK.ordinal(), zzbhv.zzaf.zzd.CONNECTING);
        sparseArray.put(NetworkInfo.DetailedState.VERIFYING_POOR_LINK.ordinal(), zzbhv.zzaf.zzd.CONNECTING);
    }

    zzejl(Context context, zzdbw zzdbwVar, zzejd zzejdVar, zzeiz zzeizVar, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        super(zzeizVar, zzgVar);
        this.zzb = context;
        this.zzc = zzdbwVar;
        this.zze = zzejdVar;
        this.zzd = (TelephonyManager) context.getSystemService("phone");
    }

    static final /* synthetic */ zzbhv.zzaf.zzd zze(Bundle bundle) {
        return (zzbhv.zzaf.zzd) zzg.get(zzfln.zza(zzfln.zza(bundle, DeviceRequestsHelper.DEVICE_INFO_DEVICE), "network").getInt("active_network_state", -1), zzbhv.zzaf.zzd.UNSPECIFIED);
    }

    private static final zzbhv.zzq zzg(boolean z) {
        return z ? zzbhv.zzq.ENUM_TRUE : zzbhv.zzq.ENUM_FALSE;
    }

    public final void zza(boolean z) {
        zzhbw.zzr(this.zzc.zza(new Bundle()), new zzejk(this, z), zzcfr.zzh);
    }

    final /* synthetic */ zzbhv.zzab zzb(Bundle bundle) {
        zzbhv.zzab.zzb zzbVar;
        zzbhv.zzab.zza zzaVarZzq = zzbhv.zzab.zzq();
        int i = bundle.getInt("cnt", -2);
        int i2 = bundle.getInt("gnt", 0);
        if (i == -1) {
            this.zzf = zzbhv.zzq.ENUM_TRUE;
        } else {
            this.zzf = zzbhv.zzq.ENUM_FALSE;
            if (i == 0) {
                zzaVarZzq.zzc(zzbhv.zzab.zzc.CELL);
            } else if (i != 1) {
                zzaVarZzq.zzc(zzbhv.zzab.zzc.NETWORKTYPE_UNSPECIFIED);
            } else {
                zzaVarZzq.zzc(zzbhv.zzab.zzc.WIFI);
            }
            switch (i2) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    zzbVar = zzbhv.zzab.zzb.TWO_G;
                    break;
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    zzbVar = zzbhv.zzab.zzb.THREE_G;
                    break;
                case 13:
                    zzbVar = zzbhv.zzab.zzb.LTE;
                    break;
                default:
                    zzbVar = zzbhv.zzab.zzb.CELLULAR_NETWORK_TYPE_UNSPECIFIED;
                    break;
            }
            zzaVarZzq.zzg(zzbVar);
        }
        return zzaVarZzq.zzbu();
    }

    final /* synthetic */ byte[] zzc(boolean z, ArrayList arrayList, zzbhv.zzab zzabVar, zzbhv.zzaf.zzd zzdVar) {
        zzbhv.zzaf.zza.C0322zza c0322zzaZzz = zzbhv.zzaf.zza.zzz();
        c0322zzaZzz.zzv(arrayList);
        Context context = this.zzb;
        c0322zzaZzz.zzJ(zzg(Settings.Global.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0));
        c0322zzaZzz.zzN(com.google.android.gms.ads.internal.zzt.zzf().zzf(context, this.zzd));
        zzejd zzejdVar = this.zze;
        c0322zzaZzz.zzk(zzejdVar.zzf());
        c0322zzaZzz.zzo(zzejdVar.zzj());
        c0322zzaZzz.zzR(zzejdVar.zzd());
        c0322zzaZzz.zzZ(zzdVar);
        c0322zzaZzz.zzz(zzabVar);
        c0322zzaZzz.zzV(this.zzf);
        c0322zzaZzz.zzg(zzg(z));
        c0322zzaZzz.zzad(zzejdVar.zzb());
        c0322zzaZzz.zzc(com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis());
        c0322zzaZzz.zzF(zzg(Settings.Global.getInt(context.getContentResolver(), "wifi_on", 0) != 0));
        return c0322zzaZzz.zzbu().zzaN();
    }

    final /* synthetic */ zzejd zzd() {
        return this.zze;
    }
}
