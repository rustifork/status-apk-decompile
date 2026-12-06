package com.google.android.gms.internal.ads;

import androidx.camera.video.internal.workaround.DefaultEncoderProfilesProvider;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzaew {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {DefaultEncoderProfilesProvider.DEFAULT_AUDIO_BITRATE, 88200, 64000, 48000, DefaultEncoderProfilesProvider.DEFAULT_AUDIO_SAMPLE_RATE, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350};
    private static final int[] zzc = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    public static zzaev zza(byte[] bArr) throws zzat {
        return zzb(new zzes(bArr, bArr.length), false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x00c9, code lost:
    
        if (r11 != 3) goto L58;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzaev zzb(zzes zzesVar, boolean z) throws zzat {
        int i;
        int iZzc = zzc(zzesVar);
        int iZzd = zzd(zzesVar);
        int iZzj = zzesVar.zzj(4);
        StringBuilder sb = new StringBuilder(String.valueOf(iZzc).length() + 8);
        sb.append("mp4a.40.");
        sb.append(iZzc);
        String string = sb.toString();
        if (iZzc == 5 || iZzc == 29) {
            iZzd = zzd(zzesVar);
            iZzc = zzc(zzesVar);
            if (iZzc == 22) {
                iZzj = zzesVar.zzj(4);
            }
        }
        if (z) {
            int i2 = 3;
            if (iZzc != 1 && iZzc != 2 && iZzc != 3 && iZzc != 4 && iZzc != 6 && iZzc != 7 && iZzc != 17) {
                switch (iZzc) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzc).length() + 31);
                        sb2.append("Unsupported audio object type: ");
                        sb2.append(iZzc);
                        throw zzat.zzc(sb2.toString());
                }
            }
            if (zzesVar.zzi()) {
                zzeg.zzc("AacUtil", "Unexpected frameLengthFlag = 1");
            }
            if (zzesVar.zzi()) {
                zzesVar.zzh(14);
            }
            boolean zZzi = zzesVar.zzi();
            if (iZzj == 0) {
                throw new UnsupportedOperationException();
            }
            if (iZzc == 6) {
                zzesVar.zzh(3);
                if (zZzi) {
                    if (iZzc == 22) {
                        zzesVar.zzh(16);
                        i = 22;
                    } else {
                        i = iZzc;
                    }
                    if (i == 17 || i == 19 || i == 20 || i == 23) {
                        zzesVar.zzh(3);
                    }
                    zzesVar.zzh(1);
                }
                switch (iZzc) {
                    case 17:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        int iZzj2 = zzesVar.zzj(2);
                        if (iZzj2 == 2) {
                            i2 = iZzj2;
                        }
                        StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 22);
                        sb3.append("Unsupported epConfig: ");
                        sb3.append(i2);
                        throw zzat.zzc(sb3.toString());
                }
            }
            if (iZzc == 20) {
                iZzc = 20;
                zzesVar.zzh(3);
            }
            if (zZzi) {
            }
            switch (iZzc) {
            }
        }
        int i3 = zzc[iZzj];
        if (i3 != -1) {
            return new zzaev(iZzd, i3, string, null);
        }
        throw zzat.zzb(null, null);
    }

    private static int zzc(zzes zzesVar) {
        int iZzj = zzesVar.zzj(5);
        return iZzj == 31 ? zzesVar.zzj(6) + 32 : iZzj;
    }

    private static int zzd(zzes zzesVar) throws zzat {
        int iZzj = zzesVar.zzj(4);
        if (iZzj == 15) {
            if (zzesVar.zzc() >= 24) {
                return zzesVar.zzj(24);
            }
            throw zzat.zzb("AAC header insufficient data", null);
        }
        if (iZzj < 13) {
            return zzb[iZzj];
        }
        throw zzat.zzb("AAC header wrong Sampling Frequency Index", null);
    }
}
