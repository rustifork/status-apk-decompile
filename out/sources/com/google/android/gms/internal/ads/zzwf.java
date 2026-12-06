package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaCodecInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzwf {
    public static final /* synthetic */ int zza = 0;
    private static final HashMap zzb = new HashMap();

    public static zzvm zza() throws zzvx {
        List listZzb = zzb("audio/raw", false, false);
        if (listZzb.isEmpty()) {
            return null;
        }
        return (zzvm) listZzb.get(0);
    }

    public static synchronized List zzb(String str, boolean z, boolean z2) throws zzvx {
        zzvw zzvwVar = new zzvw(str, z, z2);
        HashMap map = zzb;
        List list = (List) map.get(zzvwVar);
        if (list != null) {
            return list;
        }
        ArrayList arrayListZzh = zzh(zzvwVar, new zzwa(z, z2, str.equals("video/mv-hevc")));
        if (z) {
            arrayListZzh.isEmpty();
        }
        if ("audio/raw".equals(str)) {
            if (Build.VERSION.SDK_INT < 26 && Build.DEVICE.equals("R9") && arrayListZzh.size() == 1 && ((zzvm) arrayListZzh.get(0)).zza.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayListZzh.add(zzvm.zza("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
            }
            zzj(arrayListZzh, zzwb.zza);
        }
        if (Build.VERSION.SDK_INT < 32 && arrayListZzh.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((zzvm) arrayListZzh.get(0)).zza)) {
            arrayListZzh.add((zzvm) arrayListZzh.remove(0));
        }
        zzgwm zzgwmVarZzq = zzgwm.zzq(arrayListZzh);
        map.put(zzvwVar, zzgwmVarZzq);
        return zzgwmVarZzq;
    }

    @RequiresNonNull({"#2.sampleMimeType"})
    public static List zzc(zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) throws zzvx {
        List listZza = zzvvVar.zza(zzvVar.zzp, z, z2);
        List listZzd = zzd(zzvvVar, zzvVar, z, z2);
        int i = zzgwm.zzd;
        zzgwj zzgwjVar = new zzgwj();
        zzgwjVar.zzh(listZza);
        zzgwjVar.zzh(listZzd);
        return zzgwjVar.zzi();
    }

    public static List zzd(zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) throws zzvx {
        String strZzg = zzg(zzvVar);
        return strZzg == null ? zzgwm.zzi() : zzvvVar.zza(strZzg, z, z2);
    }

    public static List zze(final Context context, List list, final zzv zzvVar) {
        ArrayList arrayList = new ArrayList(list);
        zzj(arrayList, new zzwe() { // from class: com.google.android.gms.internal.ads.zzwd
            @Override // com.google.android.gms.internal.ads.zzwe
            public final /* synthetic */ int zza(Object obj) {
                int i = zzwf.zza;
                return ((zzvm) obj).zzd(context, zzvVar) ? 1 : 0;
            }
        });
        return arrayList;
    }

    public static MediaCodecInfo.CodecProfileLevel zzf(int i, int i2) {
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = i;
        codecProfileLevel.level = i2;
        return codecProfileLevel;
    }

    public static String zzg(zzv zzvVar) {
        zzdp zzdpVarZzf;
        String str = zzvVar.zzp;
        if ("audio/eac3-joc".equals(str)) {
            return "audio/eac3";
        }
        if ("video/dolby-vision".equals(str) && (zzdpVarZzf = zzdq.zzf(zzvVar)) != null && zzdpVarZzf.zzc()) {
            int iZza = zzdpVarZzf.zza();
            if (iZza == 16 || iZza == 256) {
                return "video/hevc";
            }
            if (iZza == 512) {
                return "video/avc";
            }
            if (iZza == 1024) {
                zzi zziVar = zzvVar.zzF;
                if (zziVar != null && zziVar.zzd == 6 && zziVar.zzc == 1) {
                    return null;
                }
                return "video/av01";
            }
        }
        if ("video/mv-hevc".equals(str)) {
            return "video/hevc";
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x019a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0123 A[Catch: Exception -> 0x01c2, TryCatch #3 {Exception -> 0x01c2, blocks: (B:58:0x00eb, B:65:0x0107, B:71:0x011b, B:73:0x0123, B:78:0x0135, B:80:0x0143, B:81:0x0148, B:83:0x0158, B:85:0x0160, B:74:0x0129), top: B:124:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0129 A[Catch: Exception -> 0x01c2, TryCatch #3 {Exception -> 0x01c2, blocks: (B:58:0x00eb, B:65:0x0107, B:71:0x011b, B:73:0x0123, B:78:0x0135, B:80:0x0143, B:81:0x0148, B:83:0x0158, B:85:0x0160, B:74:0x0129), top: B:124:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143 A[Catch: Exception -> 0x01c2, TryCatch #3 {Exception -> 0x01c2, blocks: (B:58:0x00eb, B:65:0x0107, B:71:0x011b, B:73:0x0123, B:78:0x0135, B:80:0x0143, B:81:0x0148, B:83:0x0158, B:85:0x0160, B:74:0x0129), top: B:124:0x00eb }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0148 A[Catch: Exception -> 0x01c2, TryCatch #3 {Exception -> 0x01c2, blocks: (B:58:0x00eb, B:65:0x0107, B:71:0x011b, B:73:0x0123, B:78:0x0135, B:80:0x0143, B:81:0x0148, B:83:0x0158, B:85:0x0160, B:74:0x0129), top: B:124:0x00eb }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static ArrayList zzh(zzvw zzvwVar, zzvy zzvyVar) throws zzvx {
        String str;
        String str2;
        int i;
        int i2;
        String str3;
        String str4;
        String str5;
        MediaCodecInfo.CodecCapabilities capabilitiesForType;
        boolean zZzd;
        boolean zZze;
        boolean z;
        MediaCodecInfo.CodecCapabilities codecCapabilities;
        boolean zIsHardwareAccelerated;
        boolean zIsVendor;
        zzvw zzvwVar2 = zzvwVar;
        zzvy zzvyVar2 = zzvyVar;
        String str6 = "secure-playback";
        String str7 = "tunneled-playback";
        try {
            ArrayList arrayList = new ArrayList();
            String str8 = zzvwVar2.zza;
            int iZza = zzvyVar2.zza();
            boolean zZzc = zzvyVar2.zzc();
            int i3 = 0;
            while (i3 < iZza) {
                MediaCodecInfo mediaCodecInfoZzb = zzvyVar2.zzb(i3);
                if (Build.VERSION.SDK_INT < 29 || !mediaCodecInfoZzb.isAlias()) {
                    int i4 = iZza;
                    String name = mediaCodecInfoZzb.getName();
                    if (mediaCodecInfoZzb.isEncoder() || (!zZzc && name.endsWith(".secure"))) {
                        str = str6;
                        str2 = str7;
                        i = i3;
                        i2 = i4;
                    } else {
                        String[] supportedTypes = mediaCodecInfoZzb.getSupportedTypes();
                        int length = supportedTypes.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length) {
                                int i6 = i5;
                                str3 = supportedTypes[i6];
                                if (str3.equalsIgnoreCase(str8)) {
                                    break;
                                }
                                i5 = i6 + 1;
                            } else if (str8.equals("video/dolby-vision")) {
                                str3 = "OMX.MS.HEVCDV.Decoder".equals(name) ? "video/hevcdv" : ("OMX.RTK.video.decoder".equals(name) || "OMX.realtek.video.decoder.tunneled".equals(name)) ? "video/dv_hevc" : null;
                            } else if (str8.equals("video/mv-hevc")) {
                                if ("c2.qti.mvhevc.decoder".equals(name) || "c2.qti.mvhevc.decoder.secure".equals(name)) {
                                    str3 = "video/x-mvhevc";
                                }
                            } else if (str8.equals("audio/alac") && "OMX.lge.alac.decoder".equals(name)) {
                                str3 = "audio/x-lg-alac";
                            } else if (str8.equals("audio/flac") && "OMX.lge.flac.decoder".equals(name)) {
                                str3 = "audio/x-lg-flac";
                            } else if (str8.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(name)) {
                                str3 = "audio/lg-ac3";
                            }
                        }
                        if (str3 != null) {
                            try {
                                capabilitiesForType = mediaCodecInfoZzb.getCapabilitiesForType(str3);
                                zZzd = zzvyVar2.zzd(str7, str3, capabilitiesForType);
                                zZze = zzvyVar2.zze(str7, str3, capabilitiesForType);
                                str2 = str7;
                            } catch (Exception e) {
                                e = e;
                                str4 = str3;
                            }
                            if (zzvwVar2.zzc) {
                                if (zZzd) {
                                    boolean zZzd2 = zzvyVar2.zzd(str6, str3, capabilitiesForType);
                                    boolean zZze2 = zzvyVar2.zze(str6, str3, capabilitiesForType);
                                    z = zzvwVar2.zzb;
                                    if (!z) {
                                        if (z) {
                                        }
                                        str = str6;
                                        if (Build.VERSION.SDK_INT < 29) {
                                        }
                                        boolean zZzi = zzi(mediaCodecInfoZzb, str8);
                                        boolean z2 = zIsHardwareAccelerated;
                                        MediaCodecInfo.CodecCapabilities codecCapabilities2 = codecCapabilities;
                                        if (Build.VERSION.SDK_INT < 29) {
                                        }
                                        if (zZzc) {
                                            boolean z3 = zIsVendor;
                                            i = i3;
                                            i2 = i4;
                                            str4 = str3;
                                            str5 = name;
                                            if (zZzc) {
                                                continue;
                                            }
                                        } else {
                                            boolean z32 = zIsVendor;
                                            i = i3;
                                            i2 = i4;
                                            str4 = str3;
                                            str5 = name;
                                            if (zZzc) {
                                            }
                                        }
                                        StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 24 + str4.length() + 1);
                                        sb.append("Failed to query codec ");
                                        sb.append(str5);
                                        sb.append(" (");
                                        sb.append(str4);
                                        sb.append(")");
                                        zzeg.zze("MediaCodecUtil", sb.toString());
                                        throw e;
                                    }
                                }
                                str = str6;
                            } else {
                                if (!zZze) {
                                    boolean zZzd22 = zzvyVar2.zzd(str6, str3, capabilitiesForType);
                                    boolean zZze22 = zzvyVar2.zze(str6, str3, capabilitiesForType);
                                    z = zzvwVar2.zzb;
                                    if (!z || !zZze22) {
                                        if (z) {
                                            if (zZzd22) {
                                                zZzd22 = true;
                                            }
                                        }
                                        str = str6;
                                        if (Build.VERSION.SDK_INT < 29) {
                                            zIsHardwareAccelerated = mediaCodecInfoZzb.isHardwareAccelerated();
                                            codecCapabilities = capabilitiesForType;
                                        } else {
                                            codecCapabilities = capabilitiesForType;
                                            zIsHardwareAccelerated = !zzi(mediaCodecInfoZzb, str8);
                                        }
                                        boolean zZzi2 = zzi(mediaCodecInfoZzb, str8);
                                        boolean z22 = zIsHardwareAccelerated;
                                        MediaCodecInfo.CodecCapabilities codecCapabilities22 = codecCapabilities;
                                        if (Build.VERSION.SDK_INT < 29) {
                                            zIsVendor = mediaCodecInfoZzb.isVendor();
                                        } else {
                                            String strZza = zzgss.zza(mediaCodecInfoZzb.getName());
                                            zIsVendor = (strZza.startsWith("omx.google.") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google.")) ? false : true;
                                        }
                                        if ((zZzc || z != zZzd22) && (zZzc || z)) {
                                            boolean z322 = zIsVendor;
                                            i = i3;
                                            i2 = i4;
                                            str4 = str3;
                                            str5 = name;
                                            if (zZzc && zZzd22) {
                                                StringBuilder sb2 = new StringBuilder(String.valueOf(str5).length() + 7);
                                                sb2.append(str5);
                                                sb2.append(".secure");
                                                arrayList.add(zzvm.zza(sb2.toString(), str8, str4, codecCapabilities22, z22, zZzi2, z322, false, true));
                                                return arrayList;
                                            }
                                        } else {
                                            i2 = i4;
                                            boolean z4 = zIsVendor;
                                            i = i3;
                                            str4 = str3;
                                            try {
                                                str5 = name;
                                                try {
                                                    arrayList.add(zzvm.zza(name, str8, str4, codecCapabilities22, z22, zZzi2, z4, false, false));
                                                } catch (Exception e2) {
                                                    e = e2;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                str5 = name;
                                                StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 24 + str4.length() + 1);
                                                sb3.append("Failed to query codec ");
                                                sb3.append(str5);
                                                sb3.append(" (");
                                                sb3.append(str4);
                                                sb3.append(")");
                                                zzeg.zze("MediaCodecUtil", sb3.toString());
                                                throw e;
                                            }
                                        }
                                    }
                                }
                                str = str6;
                            }
                        }
                        i = i3;
                        i2 = i4;
                    }
                } else {
                    str = str6;
                    str2 = str7;
                    i2 = iZza;
                    i = i3;
                }
                i3 = i + 1;
                zzvwVar2 = zzvwVar;
                iZza = i2;
                str6 = str;
                str7 = str2;
                zzvyVar2 = zzvyVar;
            }
            return arrayList;
        } catch (Exception e4) {
            throw new zzvx(e4, null);
        }
    }

    private static boolean zzi(MediaCodecInfo mediaCodecInfo, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return mediaCodecInfo.isSoftwareOnly();
        }
        if (zzas.zza(str)) {
            return true;
        }
        String strZza = zzgss.zza(mediaCodecInfo.getName());
        if (strZza.startsWith("arc.")) {
            return false;
        }
        if (strZza.startsWith("omx.google.") || strZza.startsWith("omx.ffmpeg.") || ((strZza.startsWith("omx.sec.") && strZza.contains(".sw.")) || strZza.equals("omx.qcom.video.decoder.hevcswvdec") || strZza.startsWith("c2.android.") || strZza.startsWith("c2.google."))) {
            return true;
        }
        return (strZza.startsWith("omx.") || strZza.startsWith("c2.")) ? false : true;
    }

    private static void zzj(List list, final zzwe zzweVar) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.gms.internal.ads.zzwc
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(Object obj, Object obj2) {
                int i = zzwf.zza;
                zzwe zzweVar2 = zzweVar;
                return zzweVar2.zza(obj2) - zzweVar2.zza(obj);
            }
        });
    }
}
