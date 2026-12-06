package com.google.android.gms.internal.ads;

import android.content.pm.PackageInfo;
import android.os.Bundle;
import android.text.TextUtils;
import expo.modules.devlauncher.launcher.manifest.DevLauncherOrientation;
import java.util.ArrayList;
import org.apache.commons.codec.language.bm.Languages;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzfal implements zzfci {
    private final zzfky zza;
    private final PackageInfo zzb;
    private final com.google.android.gms.ads.internal.util.zzg zzc;

    public zzfal(zzfky zzfkyVar, PackageInfo packageInfo, com.google.android.gms.ads.internal.util.zzg zzgVar) {
        this.zza = zzfkyVar;
        this.zzb = packageInfo;
        this.zzc = zzgVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0114  */
    @Override // com.google.android.gms.internal.ads.zzfci
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        JSONArray jSONArrayOptJSONArray;
        zzfky zzfkyVar = this.zza;
        ArrayList<String> arrayList = zzfkyVar.zzh;
        Bundle bundle = (Bundle) obj;
        if (arrayList == null) {
            return;
        }
        if (arrayList.isEmpty()) {
            bundle.putInt("native_version", 0);
            return;
        }
        bundle.putInt("native_version", 3);
        bundle.putStringArrayList("native_templates", arrayList);
        bundle.putStringArrayList("native_custom_templates", zzfkyVar.zzi);
        zzblt zzbltVar = zzfkyVar.zzj;
        if (zzbltVar != null) {
            int i = zzbltVar.zza;
            String str = DevLauncherOrientation.LANDSCAPE;
            if (i > 3) {
                bundle.putBoolean("enable_native_media_orientation", true);
                int i2 = zzbltVar.zzh;
                String str2 = i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "unknown" : "square" : DevLauncherOrientation.PORTRAIT : DevLauncherOrientation.LANDSCAPE : Languages.ANY;
                if (!"unknown".equals(str2)) {
                    bundle.putString("native_media_orientation", str2);
                }
            }
            int i3 = zzbltVar.zzc;
            if (i3 == 0) {
                str = Languages.ANY;
            } else if (i3 == 1) {
                str = DevLauncherOrientation.PORTRAIT;
            } else if (i3 != 2) {
                str = "unknown";
            }
            if (!"unknown".equals(str)) {
                bundle.putString("native_image_orientation", str);
            }
            bundle.putBoolean("native_multiple_images", zzbltVar.zzd);
            bundle.putBoolean("use_custom_mute", zzbltVar.zzg);
            int i4 = zzbltVar.zzi;
            if (i4 != 0) {
                bundle.putBoolean("sccg_tap", zzbltVar.zzj);
                bundle.putInt("sccg_dir", i4);
            }
        }
        PackageInfo packageInfo = this.zzb;
        int i5 = packageInfo != null ? packageInfo.versionCode : 0;
        com.google.android.gms.ads.internal.util.zzg zzgVar = this.zzc;
        if (i5 > zzgVar.zzg()) {
            zzgVar.zzt();
            zzgVar.zzf(i5);
        }
        JSONObject jSONObjectZzs = zzgVar.zzs();
        String string = null;
        if (jSONObjectZzs != null && (jSONArrayOptJSONArray = jSONObjectZzs.optJSONArray(zzfkyVar.zzg)) != null) {
            string = jSONArrayOptJSONArray.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            bundle.putString("native_advanced_settings", string);
        }
        int i6 = zzfkyVar.zzl;
        if (i6 > 1) {
            bundle.putInt("max_num_ads", i6);
        }
        zzbsb zzbsbVar = zzfkyVar.zzb;
        if (zzbsbVar != null) {
            String str3 = zzbsbVar.zzc;
            if (TextUtils.isEmpty(str3)) {
                String str4 = "p";
                if (zzbsbVar.zza >= 2) {
                    int i7 = zzbsbVar.zzd;
                    if (i7 == 2 || i7 != 3) {
                        str4 = "l";
                    }
                    bundle.putString("ia_var", str4);
                } else {
                    int i8 = zzbsbVar.zzb;
                    if (i8 != 1) {
                        if (i8 != 2) {
                            StringBuilder sb = new StringBuilder(String.valueOf(i8).length() + 41);
                            sb.append("Instream ad video aspect ratio ");
                            sb.append(i8);
                            sb.append(" is wrong.");
                            com.google.android.gms.ads.internal.util.client.zzo.zzf(sb.toString());
                            str4 = "l";
                        }
                        bundle.putString("ia_var", str4);
                    }
                }
            } else {
                bundle.putString("ad_tag", str3);
            }
            bundle.putBoolean("instr", true);
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbiq.zznp)).booleanValue() || zzbltVar == null) {
            return;
        }
        com.google.android.gms.ads.internal.client.zzfw zzfwVar = zzbltVar.zzf;
        if (zzfwVar != null) {
            Bundle bundle2 = new Bundle();
            bundle2.putBoolean("startMuted", zzfwVar.zza);
            bundle2.putBoolean("clickToExpandRequested", zzfwVar.zzc);
            bundle2.putBoolean("customControlsRequested", zzfwVar.zzb);
            bundle.putBundle("video", bundle2);
        }
        bundle.putBoolean("disable_image_loading", zzbltVar.zzb);
        bundle.putInt("preferred_ad_choices_position", zzbltVar.zze);
    }
}
