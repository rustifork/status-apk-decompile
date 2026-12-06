package com.google.android.gms.internal.ads;

import com.google.common.base.Ascii;
import java.lang.reflect.Array;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzgp {
    public static final byte[] zza = {0, 0, 0, 1};
    public static final float[] zzb = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object zzc = new Object();
    private static int[] zzd = new int[10];

    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean zzb(zzv zzvVar, byte[] bArr, int i) {
        byte b;
        String strZzq = zzq(zzvVar);
        if (strZzq == null) {
            return false;
        }
        int iHashCode = strZzq.hashCode();
        if (iHashCode != -1662541442) {
            if (iHashCode != 1331836730) {
                b = (iHashCode == 1331856911 && strZzq.equals("video/vvc")) ? (byte) 2 : (byte) -1;
            } else if (strZzq.equals("video/avc")) {
                b = 0;
            }
        } else if (strZzq.equals("video/hevc")) {
            b = 1;
        }
        return b != 0 ? b != 1 ? b == 2 && ((bArr[5] & 248) >> 3) == 23 : ((bArr[4] & 126) >> 1) == 39 : (bArr[4] & Ascii.US) == 6;
    }

    public static int zzc(zzv zzvVar) {
        String strZzq = zzq(zzvVar);
        if (Objects.equals(strZzq, "video/avc")) {
            return 1;
        }
        return (Objects.equals(strZzq, "video/hevc") || Objects.equals(strZzq, "video/vvc")) ? 2 : 0;
    }

    public static boolean zzd(byte[] bArr, int i, int i2, zzv zzvVar) {
        String str = zzvVar.zzp;
        if (Objects.equals(str, "video/avc")) {
            byte b = bArr[4];
            if (((b & 96) >> 5) != 0) {
                return true;
            }
            int i3 = b & Ascii.US;
            return (i3 == 1 || i3 == 9 || i3 == 14) ? false : true;
        }
        if (Objects.equals(str, "video/hevc")) {
            zzgd zzgdVarZzl = zzl(new zzgw(bArr, 4, i2 + 4));
            int i4 = zzgdVarZzl.zza;
            if (i4 == 35) {
                return false;
            }
            return (i4 <= 14 && i4 % 2 == 0 && zzgdVarZzl.zzc == zzvVar.zzG + (-1)) ? false : true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016a A[PHI: r2
      0x016a: PHI (r2v4 int) = (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v3 int), (r2v7 int) binds: [B:73:0x0155, B:75:0x0159, B:77:0x015d, B:79:0x0161, B:81:0x0165, B:83:0x0169] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170 A[PHI: r2
      0x0170: PHI (r2v6 int) = (r2v4 int), (r2v3 int) binds: [B:85:0x016c, B:82:0x0167] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzgo zze(byte[] bArr, int i, int i2) {
        int iZzg;
        int i3;
        boolean zZze;
        int i4;
        int iZzg2;
        int i5;
        int i6;
        int iZzg3;
        boolean z;
        boolean zZze2;
        int iZzg4;
        int i7;
        float f;
        int i8;
        int i9;
        int iZzb;
        int iZzc;
        int i10;
        zzgw zzgwVar = new zzgw(bArr, i, i2);
        int iZzf = zzgwVar.zzf(8);
        int iZzf2 = zzgwVar.zzf(8);
        int iZzf3 = zzgwVar.zzf(8);
        int iZzg5 = zzgwVar.zzg();
        if (iZzf == 100 || iZzf == 110 || iZzf == 122 || iZzf == 244 || iZzf == 44 || iZzf == 83 || iZzf == 86 || iZzf == 118 || iZzf == 128) {
            iZzg = zzgwVar.zzg();
            if (iZzg != 3) {
                zZze = zzgwVar.zze();
                i3 = 3;
            } else {
                i3 = iZzg;
                zZze = false;
            }
            i4 = 16;
            int iZzg6 = zzgwVar.zzg();
            iZzg2 = zzgwVar.zzg();
            zzgwVar.zza();
            if (zzgwVar.zze()) {
                int i11 = i3 != 3 ? 8 : 12;
                int i12 = 0;
                while (i12 < i11) {
                    if (zzgwVar.zze()) {
                        int i13 = i12 < 6 ? 16 : 64;
                        int iZzh = 8;
                        int i14 = 8;
                        for (int i15 = 0; i15 < i13; i15++) {
                            if (iZzh != 0) {
                                iZzh = ((i14 + zzgwVar.zzh()) + 256) % 256;
                            }
                            if (iZzh != 0) {
                                i14 = iZzh;
                            }
                        }
                    }
                    i12++;
                }
            }
            i5 = iZzg6;
        } else if (iZzf == 138) {
            iZzf = 138;
            iZzg = zzgwVar.zzg();
            if (iZzg != 3) {
            }
            i4 = 16;
            int iZzg62 = zzgwVar.zzg();
            iZzg2 = zzgwVar.zzg();
            zzgwVar.zza();
            if (zzgwVar.zze()) {
            }
            i5 = iZzg62;
        } else {
            iZzg = 1;
            i4 = 16;
            i5 = 0;
            zZze = false;
            iZzg2 = 0;
        }
        int iZzg7 = zzgwVar.zzg() + 4;
        int iZzg8 = zzgwVar.zzg();
        if (iZzg8 == 0) {
            iZzg3 = zzgwVar.zzg() + 4;
            i6 = 244;
        } else {
            if (iZzg8 == 1) {
                boolean zZze3 = zzgwVar.zze();
                zzgwVar.zzh();
                zzgwVar.zzh();
                long jZzg = zzgwVar.zzg();
                for (int i16 = 0; i16 < jZzg; i16++) {
                    zzgwVar.zzg();
                }
                z = zZze3;
                iZzg8 = 1;
                i6 = 244;
                iZzg3 = 0;
                int iZzg9 = zzgwVar.zzg();
                zzgwVar.zza();
                int iZzg10 = zzgwVar.zzg() + 1;
                int iZzg11 = zzgwVar.zzg() + 1;
                zZze2 = zzgwVar.zze();
                int i17 = 2 - (zZze2 ? 1 : 0);
                if (!zZze2) {
                    zzgwVar.zza();
                }
                zzgwVar.zza();
                int i18 = iZzg10 * 16;
                int i19 = iZzg11 * i17 * 16;
                if (zzgwVar.zze()) {
                    int iZzg12 = zzgwVar.zzg();
                    int iZzg13 = zzgwVar.zzg();
                    int iZzg14 = zzgwVar.zzg();
                    int iZzg15 = zzgwVar.zzg();
                    if (iZzg == 0) {
                        i10 = 1;
                    } else {
                        i10 = iZzg == 3 ? 1 : 2;
                        i17 *= iZzg == 1 ? 2 : 1;
                    }
                    i18 -= (iZzg12 + iZzg13) * i10;
                    i19 -= (iZzg14 + iZzg15) * i17;
                }
                if (iZzf != 44 || iZzf == 86 || iZzf == 100 || iZzf == 110 || iZzf == 122) {
                    iZzg4 = (iZzf2 & 16) != 0 ? 0 : i4;
                } else if (iZzf == i6) {
                    iZzf = i6;
                    if ((iZzf2 & 16) != 0) {
                    }
                }
                float f2 = 1.0f;
                int i20 = -1;
                if (zzgwVar.zze()) {
                    i7 = iZzg4;
                    f = 1.0f;
                    i8 = -1;
                    i9 = -1;
                } else {
                    if (zzgwVar.zze()) {
                        int iZzf4 = zzgwVar.zzf(8);
                        if (iZzf4 == 255) {
                            int i21 = i4;
                            int iZzf5 = zzgwVar.zzf(i21);
                            int iZzf6 = zzgwVar.zzf(i21);
                            if (iZzf5 != 0 && iZzf6 != 0) {
                                f2 = iZzf5 / iZzf6;
                            }
                        } else if (iZzf4 < 17) {
                            f2 = zzb[iZzf4];
                        } else {
                            StringBuilder sb = new StringBuilder(String.valueOf(iZzf4).length() + 35);
                            sb.append("Unexpected aspect_ratio_idc value: ");
                            sb.append(iZzf4);
                            zzeg.zzc("NalUnitUtil", sb.toString());
                        }
                    }
                    if (zzgwVar.zze()) {
                        zzgwVar.zza();
                    }
                    if (zzgwVar.zze()) {
                        zzgwVar.zzb(3);
                        int i22 = true != zzgwVar.zze() ? 2 : 1;
                        if (zzgwVar.zze()) {
                            int iZzf7 = zzgwVar.zzf(8);
                            int iZzf8 = zzgwVar.zzf(8);
                            zzgwVar.zzb(8);
                            iZzb = zzi.zzb(iZzf7);
                            iZzc = zzi.zzc(iZzf8);
                        } else {
                            iZzb = -1;
                            iZzc = -1;
                        }
                        i20 = i22;
                    } else {
                        iZzb = -1;
                        iZzc = -1;
                    }
                    if (zzgwVar.zze()) {
                        zzgwVar.zzg();
                        zzgwVar.zzg();
                    }
                    if (zzgwVar.zze()) {
                        zzgwVar.zzb(65);
                    }
                    boolean zZze4 = zzgwVar.zze();
                    if (zZze4) {
                        zzp(zzgwVar);
                    }
                    boolean zZze5 = zzgwVar.zze();
                    if (zZze5) {
                        zzp(zzgwVar);
                    }
                    if (zZze4 || zZze5) {
                        zzgwVar.zza();
                    }
                    zzgwVar.zza();
                    if (zzgwVar.zze()) {
                        zzgwVar.zza();
                        zzgwVar.zzg();
                        zzgwVar.zzg();
                        zzgwVar.zzg();
                        zzgwVar.zzg();
                        iZzg4 = zzgwVar.zzg();
                        zzgwVar.zzg();
                    }
                    i9 = iZzc;
                    i7 = iZzg4;
                    f = f2;
                    i8 = i20;
                    i20 = iZzb;
                }
                return new zzgo(iZzf, iZzf2, iZzf3, iZzg5, iZzg9, i18, i19, f, i5, iZzg2, zZze, zZze2, iZzg7, iZzg8, iZzg3, z, i20, i8, i9, i7);
            }
            i6 = 244;
            iZzg3 = 0;
        }
        z = false;
        int iZzg92 = zzgwVar.zzg();
        zzgwVar.zza();
        int iZzg102 = zzgwVar.zzg() + 1;
        int iZzg112 = zzgwVar.zzg() + 1;
        zZze2 = zzgwVar.zze();
        int i172 = 2 - (zZze2 ? 1 : 0);
        if (!zZze2) {
        }
        zzgwVar.zza();
        int i182 = iZzg102 * 16;
        int i192 = iZzg112 * i172 * 16;
        if (zzgwVar.zze()) {
        }
        if (iZzf != 44) {
            if ((iZzf2 & 16) != 0) {
            }
        }
        float f22 = 1.0f;
        int i202 = -1;
        if (zzgwVar.zze()) {
        }
        return new zzgo(iZzf, iZzf2, iZzf3, iZzg5, iZzg92, i182, i192, f, i5, iZzg2, zZze, zZze2, iZzg7, iZzg8, iZzg3, z, i202, i8, i9, i7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:305:0x05d8  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x05ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzgm zzf(byte[] bArr, int i, int i2) {
        int i3;
        int[] iArr;
        zzgl zzglVar;
        boolean z;
        int iZzf;
        boolean[][] zArr;
        int iZzf2;
        int iZzf3;
        int iZzf4;
        zzgwm zzgwmVar;
        int i4;
        boolean[][] zArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int[] iArr2;
        int[] iArr3;
        int i10;
        int i11;
        boolean zZze;
        int i12;
        int i13;
        int i14;
        int i15;
        int iZzg;
        int i16;
        int i17;
        boolean z2;
        boolean z3;
        zzgw zzgwVar = new zzgw(bArr, i, i2);
        zzgd zzgdVarZzl = zzl(zzgwVar);
        zzgwVar.zzb(4);
        boolean zZze2 = zzgwVar.zze();
        boolean zZze3 = zzgwVar.zze();
        int iZzf5 = zzgwVar.zzf(6);
        int i18 = iZzf5 + 1;
        int iZzf6 = zzgwVar.zzf(3);
        zzgwVar.zzb(17);
        zzge zzgeVarZzm = zzm(zzgwVar, true, iZzf6, null);
        int i19 = 0;
        for (int i20 = true != zzgwVar.zze() ? iZzf6 : 0; i20 <= iZzf6; i20++) {
            zzgwVar.zzg();
            zzgwVar.zzg();
            zzgwVar.zzg();
        }
        int iZzf7 = zzgwVar.zzf(6);
        int iZzg2 = zzgwVar.zzg() + 1;
        int i21 = 6;
        zzgf zzgfVar = new zzgf(zzgwm.zzj(zzgeVarZzm), new int[1]);
        boolean z4 = i18 >= 2 && iZzg2 >= 2;
        boolean z5 = zZze2 && zZze3;
        int i22 = 1;
        int i23 = iZzf7 + 1;
        if (!z4 || !z5 || i23 < i18) {
            return new zzgm(zzgdVarZzl, null, zzgfVar, null, null);
        }
        int[][] iArr4 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, iZzg2, i23);
        int[] iArr5 = new int[iZzg2];
        int[] iArr6 = new int[iZzg2];
        iArr4[0][0] = 0;
        iArr5[0] = 1;
        iArr6[0] = 0;
        int i24 = 1;
        while (i24 < iZzg2) {
            int i25 = i19;
            while (i19 <= iZzf7) {
                if (zzgwVar.zze()) {
                    iArr4[i24][i25] = i19;
                    iArr6[i24] = i19;
                    i25++;
                }
                iArr5[i24] = i25;
                i19++;
            }
            i24++;
            i19 = 0;
        }
        if (zzgwVar.zze()) {
            zzgwVar.zzb(64);
            if (zzgwVar.zze()) {
                zzgwVar.zzg();
            }
            int iZzg3 = zzgwVar.zzg();
            int i26 = 0;
            while (i26 < iZzg3) {
                zzgwVar.zzg();
                if (i26 == 0 || zzgwVar.zze()) {
                    boolean zZze4 = zzgwVar.zze();
                    boolean zZze5 = zzgwVar.zze();
                    z3 = zZze4;
                    z2 = zZze5;
                    if (zZze4 || zZze5) {
                        zZze = zzgwVar.zze();
                        if (zZze) {
                            zzgwVar.zzb(19);
                        }
                        zzgwVar.zzb(8);
                        if (zZze) {
                            zzgwVar.zzb(4);
                        }
                        zzgwVar.zzb(15);
                        i13 = zZze4;
                        i12 = zZze5;
                    }
                    i14 = 0;
                    while (i14 <= iZzf6) {
                        if (zzgwVar.zze() || zzgwVar.zze()) {
                            zzgwVar.zzg();
                        } else {
                            if (zzgwVar.zze()) {
                                i15 = i26;
                                iZzg = 0;
                            }
                            zzgd zzgdVar = zzgdVarZzl;
                            i16 = i13 + i12;
                            int[][] iArr7 = iArr4;
                            i17 = 0;
                            while (i17 < i16) {
                                int i27 = i16;
                                for (int i28 = 0; i28 <= iZzg; i28++) {
                                    zzgwVar.zzg();
                                    zzgwVar.zzg();
                                    if (zZze) {
                                        zzgwVar.zzg();
                                        zzgwVar.zzg();
                                    }
                                    zzgwVar.zza();
                                }
                                i17++;
                                i16 = i27;
                            }
                            i14++;
                            zzgdVarZzl = zzgdVar;
                            i26 = i15;
                            iArr4 = iArr7;
                        }
                        i15 = i26;
                        iZzg = zzgwVar.zzg();
                        zzgd zzgdVar2 = zzgdVarZzl;
                        i16 = i13 + i12;
                        int[][] iArr72 = iArr4;
                        i17 = 0;
                        while (i17 < i16) {
                        }
                        i14++;
                        zzgdVarZzl = zzgdVar2;
                        i26 = i15;
                        iArr4 = iArr72;
                    }
                    i26++;
                } else {
                    z3 = false;
                    z2 = false;
                }
                zZze = false;
                i13 = z3;
                i12 = z2;
                i14 = 0;
                while (i14 <= iZzf6) {
                }
                i26++;
            }
        }
        zzgd zzgdVar3 = zzgdVarZzl;
        int[][] iArr8 = iArr4;
        if (!zzgwVar.zze()) {
            return new zzgm(zzgdVar3, null, zzgfVar, null, null);
        }
        zzgwVar.zzc();
        zzge zzgeVarZzm2 = zzm(zzgwVar, false, iZzf6, zzgeVarZzm);
        boolean zZze6 = zzgwVar.zze();
        boolean[] zArr3 = new boolean[16];
        int i29 = 0;
        for (int i30 = 0; i30 < 16; i30++) {
            boolean zZze7 = zzgwVar.zze();
            zArr3[i30] = zZze7;
            if (zZze7) {
                i29++;
            }
        }
        if (i29 == 0 || !zArr3[1]) {
            return new zzgm(zzgdVar3, null, zzgfVar, null, null);
        }
        int i31 = i29 + 1;
        int[] iArr9 = new int[i29];
        for (int i32 = 0; i32 < i29 - (zZze6 ? 1 : 0); i32++) {
            iArr9[i32] = zzgwVar.zzf(3);
        }
        int[] iArr10 = new int[i31];
        if (zZze6) {
            for (int i33 = 1; i33 < i29; i33++) {
                for (int i34 = 0; i34 < i33; i34++) {
                    iArr10[i33] = iArr10[i33] + iArr9[i34] + 1;
                }
            }
            iArr10[i29] = 6;
        }
        int[][] iArr11 = (int[][]) Array.newInstance((Class<?>) Integer.TYPE, i18, i29);
        int[] iArr12 = new int[i18];
        iArr12[0] = 0;
        boolean zZze8 = zzgwVar.zze();
        int i35 = 1;
        while (i35 < i18) {
            if (zZze8) {
                iArr12[i35] = zzgwVar.zzf(i21);
            } else {
                iArr12[i35] = i35;
            }
            if (zZze6) {
                i11 = i35;
                for (int i36 = 0; i36 < i29; i36++) {
                    iArr11[i11][i36] = (iArr12[i11] & ((1 << iArr10[r32]) - 1)) >> iArr10[i36];
                }
            } else {
                int i37 = 0;
                while (i37 < i29) {
                    iArr11[i35][i37] = zzgwVar.zzf(iArr9[i37] + 1);
                    i37++;
                    i35 = i35;
                }
                i11 = i35;
            }
            i35 = i11 + 1;
            i21 = 6;
        }
        int[] iArr13 = new int[i23];
        int i38 = 1;
        int i39 = 0;
        while (i39 < i18) {
            iArr13[iArr12[i39]] = -1;
            int[] iArr14 = iArr13;
            int i40 = 0;
            int i41 = 0;
            while (i40 < 16) {
                if (zArr3[i40]) {
                    i10 = i22;
                    if (i40 == i10) {
                        iArr14[iArr12[i39]] = iArr11[i39][i41];
                        i40 = i10;
                    }
                    i41++;
                } else {
                    i10 = i22;
                }
                i40 += i10;
                i22 = i10;
            }
            if (i39 > 0) {
                int i42 = 0;
                while (true) {
                    if (i42 >= i39) {
                        i38++;
                        break;
                    }
                    int i43 = i42;
                    if (iArr14[iArr12[i39]] == iArr14[iArr12[i42]]) {
                        break;
                    }
                    i42 = i43 + 1;
                }
            }
            i39++;
            iArr13 = iArr14;
            i22 = 1;
        }
        int[] iArr15 = iArr13;
        int iZzf8 = zzgwVar.zzf(4);
        if (i38 < 2 || iZzf8 == 0) {
            return new zzgm(zzgdVar3, null, zzgfVar, null, null);
        }
        int[] iArr16 = new int[i38];
        for (int i44 = 0; i44 < i38; i44++) {
            iArr16[i44] = zzgwVar.zzf(iZzf8);
        }
        int[] iArr17 = new int[i23];
        for (int i45 = 0; i45 < i18; i45++) {
            iArr17[Math.min(iArr12[i45], iZzf7)] = i45;
        }
        zzgwj zzgwjVar = new zzgwj();
        int i46 = 0;
        while (i46 <= iZzf7) {
            int[] iArr18 = iArr16;
            int i47 = i38;
            int iMin = Math.min(iArr15[i46], i47 - 1);
            int[] iArr19 = iArr17;
            zzgwjVar.zzf(new zzgc(iArr19[i46], iMin >= 0 ? iArr18[iMin] : -1));
            i46++;
            i38 = i47;
            iArr16 = iArr18;
            iArr17 = iArr19;
        }
        zzgwm zzgwmVarZzi = zzgwjVar.zzi();
        if (((zzgc) zzgwmVarZzi.get(0)).zzb == -1) {
            return new zzgm(zzgdVar3, null, zzgfVar, null, null);
        }
        zzgf zzgfVar2 = zzgfVar;
        int i48 = 1;
        while (true) {
            zzgd zzgdVar4 = zzgdVar3;
            if (i48 > iZzf7) {
                zzgdVar3 = zzgdVar4;
                i3 = -1;
                i48 = -1;
                break;
            }
            zzgdVar3 = zzgdVar4;
            i3 = -1;
            if (((zzgc) zzgwmVarZzi.get(i48)).zzb != -1) {
                break;
            }
            i48++;
        }
        if (i48 == i3) {
            return new zzgm(zzgdVar3, null, zzgfVar2, null, null);
        }
        boolean[][] zArr4 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i18, i18);
        boolean[][] zArr5 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, i18, i18);
        int i49 = 1;
        while (i49 < i18) {
            boolean[][] zArr6 = zArr5;
            for (int i50 = 0; i50 < i49; i50++) {
                boolean[] zArr7 = zArr4[i49];
                boolean[] zArr8 = zArr6[i49];
                boolean zZze9 = zzgwVar.zze();
                zArr8[i50] = zZze9;
                zArr7[i50] = zZze9;
            }
            i49++;
            zArr5 = zArr6;
        }
        boolean[][] zArr9 = zArr5;
        for (int i51 = 1; i51 < i18; i51++) {
            int i52 = 0;
            while (i52 < iZzf5) {
                zzgf zzgfVar3 = zzgfVar2;
                int i53 = 0;
                while (true) {
                    if (i53 < i51) {
                        boolean[] zArr10 = zArr9[i51];
                        if (zArr10[i53] && zArr9[i53][i52]) {
                            zArr10[i52] = true;
                            break;
                        }
                        i53++;
                    }
                }
                i52++;
                zzgfVar2 = zzgfVar3;
            }
        }
        zzgf zzgfVar4 = zzgfVar2;
        int[] iArr20 = new int[i23];
        for (int i54 = 0; i54 < i18; i54++) {
            int i55 = 0;
            for (int i56 = 0; i56 < i54; i56++) {
                i55 += zArr4[i54][i56] ? 1 : 0;
            }
            iArr20[iArr12[i54]] = i55;
        }
        int i57 = 0;
        for (int i58 = 0; i58 < i18; i58++) {
            if (iArr20[iArr12[i58]] == 0) {
                i57++;
            }
        }
        if (i57 > 1) {
            return new zzgm(zzgdVar3, null, zzgfVar4, null, null);
        }
        zzgf zzgfVar5 = zzgfVar4;
        int[] iArr21 = new int[i18];
        int[] iArr22 = new int[iZzg2];
        if (zzgwVar.zze()) {
            iArr = iArr22;
            int i59 = 0;
            while (i59 < i18) {
                int i60 = i59;
                iArr21[i60] = zzgwVar.zzf(3);
                i59 = i60 + 1;
            }
        } else {
            iArr = iArr22;
            Arrays.fill(iArr21, 0, i18, iZzf6);
        }
        int i61 = 0;
        while (i61 < iZzg2) {
            int i62 = i61;
            zzgf zzgfVar6 = zzgfVar5;
            int[] iArr23 = iArr12;
            int iMax = 0;
            for (int i63 = 0; i63 < iArr5[i62]; i63++) {
                iMax = Math.max(iMax, iArr21[((zzgc) zzgwmVarZzi.get(iArr8[i62][i63])).zza]);
            }
            iArr[i62] = iMax + 1;
            i61 = i62 + 1;
            zzgfVar5 = zzgfVar6;
            iArr12 = iArr23;
        }
        zzgf zzgfVar7 = zzgfVar5;
        int[] iArr24 = iArr12;
        if (zzgwVar.zze()) {
            int i64 = 0;
            while (i64 < iZzf5) {
                int i65 = i64 + 1;
                for (int i66 = i65; i66 < i18; i66++) {
                    if (zArr4[i66][i64]) {
                        zzgwVar.zzb(3);
                    }
                }
                i64 = i65;
            }
        }
        zzgwVar.zza();
        int iZzg4 = zzgwVar.zzg() + 1;
        zzgwj zzgwjVar2 = new zzgwj();
        zzgwjVar2.zzf(zzgeVarZzm);
        if (iZzg4 > 1) {
            zzgwjVar2.zzf(zzgeVarZzm2);
            for (int i67 = 2; i67 < iZzg4; i67++) {
                zzgeVarZzm2 = zzm(zzgwVar, zzgwVar.zze(), iZzf6, zzgeVarZzm2);
                zzgwjVar2.zzf(zzgeVarZzm2);
            }
        }
        zzgwm zzgwmVarZzi2 = zzgwjVar2.zzi();
        int iZzg5 = zzgwVar.zzg() + iZzg2;
        if (iZzg5 > iZzg2) {
            return new zzgm(zzgdVar3, null, zzgfVar7, null, null);
        }
        int iZzf9 = zzgwVar.zzf(2);
        int i68 = 0;
        boolean[][] zArr11 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iZzg5, i23);
        int[] iArr25 = new int[iZzg5];
        int[] iArr26 = new int[iZzg5];
        int i69 = 0;
        while (i68 < iZzg2) {
            iArr25[i68] = i69;
            boolean[][] zArr12 = zArr11;
            int i70 = iArr6[i68];
            iArr26[i68] = i70;
            if (iZzf9 == 0) {
                i9 = i68;
                iArr2 = iArr5;
                iArr3 = iArr25;
                Arrays.fill(zArr12[i68], i69, iArr5[i9], true);
                iArr3[i9] = iArr2[i9];
            } else {
                i9 = i68;
                iArr2 = iArr5;
                iArr3 = iArr25;
                if (iZzf9 == 1) {
                    for (int i71 = 0; i71 < iArr2[i9]; i71++) {
                        zArr12[i9][i71] = iArr8[i9][i71] == i70;
                    }
                    iArr3[i9] = 1;
                } else {
                    i69 = 0;
                    zArr12[0][0] = true;
                    iArr3[0] = 1;
                    i68 = i9 + 1;
                    zArr11 = zArr12;
                    iArr5 = iArr2;
                    iArr25 = iArr3;
                }
            }
            i69 = 0;
            i68 = i9 + 1;
            zArr11 = zArr12;
            iArr5 = iArr2;
            iArr25 = iArr3;
        }
        boolean[][] zArr13 = zArr11;
        int[] iArr27 = iArr5;
        int[] iArr28 = iArr25;
        int[] iArr29 = new int[i23];
        int i72 = 2;
        int[] iArr30 = new int[2];
        iArr30[1] = i23;
        iArr30[i69] = iZzg5;
        boolean[][] zArr14 = (boolean[][]) Array.newInstance((Class<?>) Boolean.TYPE, iArr30);
        int i73 = 1;
        int i74 = 0;
        while (i73 < iZzg5) {
            int i75 = iZzf9;
            if (iZzf9 == i72) {
                for (int i76 = 0; i76 < iArr27[i73]; i76++) {
                    zArr13[i73][i76] = zzgwVar.zze();
                    int i77 = iArr28[i73];
                    boolean z6 = zArr13[i73][i76];
                    iArr28[i73] = i77 + (z6 ? 1 : 0);
                    if (z6) {
                        iArr26[i73] = iArr8[i73][i76];
                    }
                }
            }
            if (i74 == 0) {
                i5 = 0;
                if (iArr8[i73][0] == 0 && zArr13[i73][0]) {
                    int i78 = 0;
                    for (int i79 = 1; i79 < iArr27[i73]; i79++) {
                        if (iArr8[i73][i79] == i48 && zArr13[i73][i48]) {
                            i78 = i73;
                        }
                    }
                    i74 = i78;
                } else {
                    i74 = 0;
                }
            } else {
                i5 = 0;
            }
            int i80 = i5;
            while (i80 < iArr27[i73]) {
                if (iZzg4 > 1) {
                    zArr14[i73][i80] = zArr13[i73][i80];
                    i8 = i48;
                    i6 = iZzg4;
                    int iZzc = zzgzw.zzc(iZzg4, RoundingMode.CEILING);
                    if (zArr14[i73][i80]) {
                        i7 = i80;
                        if (zArr14[i73][i7]) {
                        }
                    } else {
                        int i81 = ((zzgc) zzgwmVarZzi.get(iArr8[i73][i80])).zza;
                        int i82 = i5;
                        while (i82 < i80) {
                            i7 = i80;
                            if (zArr9[i81][((zzgc) zzgwmVarZzi.get(iArr8[i73][i82])).zza]) {
                                zArr14[i73][i7] = true;
                                break;
                            }
                            i82++;
                            i80 = i7;
                        }
                        i7 = i80;
                        if (zArr14[i73][i7]) {
                            if (i74 <= 0 || i73 != i74) {
                                zzgwVar.zzb(iZzc);
                            } else {
                                iArr29[i7] = zzgwVar.zzf(iZzc);
                            }
                        }
                    }
                } else {
                    i6 = iZzg4;
                    i7 = i80;
                    i8 = i48;
                }
                i80 = i7 + 1;
                i48 = i8;
                iZzg4 = i6;
            }
            int i83 = iZzg4;
            int i84 = i48;
            if (iArr28[i73] == 1 && iArr20[iArr26[i73]] > 0) {
                zzgwVar.zza();
            }
            i73++;
            iZzf9 = i75;
            i48 = i84;
            iZzg4 = i83;
            i72 = 2;
        }
        if (i74 == 0) {
            return new zzgm(zzgdVar3, null, zzgfVar7, null, null);
        }
        zzgd zzgdVar5 = zzgdVar3;
        int iZzg6 = zzgwVar.zzg();
        int i85 = iZzg6 + 1;
        zzgwj zzgwjVarZzv = zzgwm.zzv(i85);
        int[] iArr31 = new int[i18];
        int i86 = 0;
        while (i86 < i85) {
            zzgwm zzgwmVar2 = zzgwmVarZzi;
            int iZzf10 = zzgwVar.zzf(16);
            zzgd zzgdVar6 = zzgdVar5;
            int iZzf11 = zzgwVar.zzf(16);
            if (zzgwVar.zze()) {
                zArr = zArr14;
                iZzf2 = zzgwVar.zzf(2);
                if (iZzf2 == 3) {
                    zzgwVar.zza();
                }
                iZzf3 = zzgwVar.zzf(4);
                iZzf4 = zzgwVar.zzf(4);
            } else {
                zArr = zArr14;
                iZzf2 = 0;
                iZzf3 = 0;
                iZzf4 = 0;
            }
            if (zzgwVar.zze()) {
                int iZzg7 = zzgwVar.zzg();
                i4 = i86;
                int iZzg8 = zzgwVar.zzg();
                zArr2 = zArr4;
                int iZzg9 = zzgwVar.zzg();
                zzgwmVar = zzgwmVarZzi2;
                int iZzg10 = zzgwVar.zzg();
                iZzf10 = zzn(iZzf10, iZzf2, iZzg7, iZzg8);
                iZzf11 = zzo(iZzf11, iZzf2, iZzg9, iZzg10);
            } else {
                zzgwmVar = zzgwmVarZzi2;
                i4 = i86;
                zArr2 = zArr4;
            }
            zzgwjVarZzv.zzf(new zzgg(iZzf2, iZzf3, iZzf4, iZzf10, iZzf11));
            i86 = i4 + 1;
            zzgwmVarZzi = zzgwmVar2;
            zzgdVar5 = zzgdVar6;
            zArr14 = zArr;
            zArr4 = zArr2;
            zzgwmVarZzi2 = zzgwmVar;
        }
        zzgwm zzgwmVar3 = zzgwmVarZzi;
        zzgd zzgdVar7 = zzgdVar5;
        zzgwm zzgwmVar4 = zzgwmVarZzi2;
        boolean[][] zArr15 = zArr14;
        boolean[][] zArr16 = zArr4;
        if (i85 <= 1 || !zzgwVar.zze()) {
            for (int i87 = 1; i87 < i18; i87++) {
                iArr31[i87] = Math.min(i87, iZzg6);
            }
        } else {
            int iZzc2 = zzgzw.zzc(i85, RoundingMode.CEILING);
            for (int i88 = 1; i88 < i18; i88++) {
                iArr31[i88] = zzgwVar.zzf(iZzc2);
            }
        }
        zzgh zzghVar = new zzgh(zzgwjVarZzv.zzi(), iArr31);
        zzgwVar.zzb(2);
        for (int i89 = 1; i89 < i18; i89++) {
            if (iArr20[iArr24[i89]] == 0) {
                zzgwVar.zza();
            }
        }
        for (int i90 = 1; i90 < iZzg5; i90++) {
            boolean zZze10 = zzgwVar.zze();
            int i91 = 0;
            while (i91 < iArr[i90]) {
                if ((i91 <= 0 || !zZze10) ? i91 == 0 : zzgwVar.zze()) {
                    for (int i92 = 0; i92 < iArr27[i90]; i92++) {
                        if (zArr15[i90][i92]) {
                            zzgwVar.zzg();
                        }
                    }
                    zzgwVar.zzg();
                    zzgwVar.zzg();
                }
                i91++;
            }
        }
        int iZzg11 = zzgwVar.zzg() + 2;
        if (zzgwVar.zze()) {
            zzgwVar.zzb(iZzg11);
        } else {
            for (int i93 = 1; i93 < i18; i93++) {
                for (int i94 = 0; i94 < i93; i94++) {
                    if (zArr16[i93][i94]) {
                        zzgwVar.zzb(iZzg11);
                    }
                }
            }
        }
        int iZzg12 = zzgwVar.zzg();
        for (int i95 = 1; i95 <= iZzg12; i95++) {
            zzgwVar.zzb(8);
        }
        if (zzgwVar.zze()) {
            zzgwVar.zzc();
            if (zzgwVar.zze() || zzgwVar.zze()) {
                zzgwVar.zza();
            }
            boolean zZze11 = zzgwVar.zze();
            boolean zZze12 = zzgwVar.zze();
            if (zZze11 || zZze12) {
                for (int i96 = 0; i96 < iZzg2; i96++) {
                    for (int i97 = 0; i97 < iArr[i96]; i97++) {
                        boolean zZze13 = zZze11 ? zzgwVar.zze() : false;
                        boolean zZze14 = zZze12 ? zzgwVar.zze() : false;
                        if (zZze13) {
                            zzgwVar.zzb(32);
                        }
                        if (zZze14) {
                            zzgwVar.zzb(18);
                        }
                    }
                }
            }
            boolean zZze15 = zzgwVar.zze();
            if (zZze15) {
                z = true;
                iZzf = zzgwVar.zzf(4) + 1;
            } else {
                z = true;
                iZzf = i18;
            }
            zzgwj zzgwjVarZzv2 = zzgwm.zzv(iZzf);
            int[] iArr32 = new int[i18];
            int i98 = 0;
            while (i98 < iZzf) {
                zzgwVar.zzb(3);
                int i99 = z != zzgwVar.zze() ? 2 : 1;
                int iZzb = zzi.zzb(zzgwVar.zzf(8));
                int iZzc3 = zzi.zzc(zzgwVar.zzf(8));
                zzgwVar.zzb(8);
                zzgwjVarZzv2.zzf(new zzgk(iZzb, i99, iZzc3));
                i98++;
                z = true;
            }
            if (zZze15 && iZzf > 1) {
                for (int i100 = 0; i100 < i18; i100++) {
                    iArr32[i100] = zzgwVar.zzf(4);
                }
            }
            zzglVar = new zzgl(zzgwjVarZzv2.zzi(), iArr32);
        } else {
            zzglVar = null;
        }
        return new zzgm(zzgdVar7, zzgwmVar3, new zzgf(zzgwmVar4, iArr29), zzghVar, zzglVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ac  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzgj zzg(byte[] bArr, int i, int i2, zzgm zzgmVar) {
        boolean z;
        int i3;
        int i4;
        int iZzo;
        int iZzn;
        int iZzg;
        int i5;
        int i6;
        int i7;
        int i8;
        int iZzg2;
        int i9;
        int i10;
        int i11;
        int iMax;
        float f;
        zzge zzgeVar;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int iZzb;
        int iZzc;
        int i19;
        zzgl zzglVar;
        int i20;
        int i21;
        zzgd zzgdVar;
        int i22;
        int i23;
        int i24;
        zzgh zzghVar;
        zzgd zzgdVarZzl = zzl(new zzgw(bArr, i, i2));
        zzgw zzgwVar = new zzgw(bArr, i + 2, i2);
        zzgwVar.zzb(4);
        int iZzf = zzgwVar.zzf(3);
        int i25 = zzgdVarZzl.zzb;
        if (i25 == 0 || iZzf != 7) {
            z = false;
        } else {
            iZzf = 7;
            z = true;
        }
        if (zzgmVar != null) {
            zzgwm zzgwmVar = zzgmVar.zza;
            i3 = !zzgwmVar.isEmpty() ? ((zzgc) zzgwmVar.get(Math.min(i25, zzgwmVar.size() - 1))).zza : 0;
        }
        zzge zzgeVarZzm = null;
        if (!z) {
            zzgwVar.zza();
            zzgeVarZzm = zzm(zzgwVar, true, iZzf, null);
        } else if (zzgmVar != null) {
            zzgf zzgfVar = zzgmVar.zzb;
            int i26 = zzgfVar.zzb[i3];
            zzgwm zzgwmVar2 = zzgfVar.zza;
            if (zzgwmVar2.size() > i26) {
                zzgeVarZzm = (zzge) zzgwmVar2.get(i26);
            }
        }
        int iZzg3 = zzgwVar.zzg();
        if (z) {
            int iZzf2 = zzgwVar.zze() ? zzgwVar.zzf(8) : -1;
            if (zzgmVar == null || (zzghVar = zzgmVar.zzc) == null) {
                i6 = 0;
                i8 = 0;
                iZzg = 0;
                i9 = 0;
                iZzg2 = 0;
                i5 = 0;
                i7 = 0;
            } else {
                if (iZzf2 == -1) {
                    iZzf2 = zzghVar.zzb[i3];
                }
                if (iZzf2 != -1) {
                    zzgwm zzgwmVar3 = zzghVar.zza;
                    if (zzgwmVar3.size() > iZzf2) {
                        zzgg zzggVar = (zzgg) zzgwmVar3.get(iZzf2);
                        int i27 = zzggVar.zza;
                        i7 = zzggVar.zzd;
                        i5 = zzggVar.zze;
                        iZzg = zzggVar.zzb;
                        iZzg2 = zzggVar.zzc;
                        i9 = i27;
                        i6 = i5;
                        i8 = i7;
                    }
                }
            }
        } else {
            int iZzg4 = zzgwVar.zzg();
            if (iZzg4 == 3) {
                zzgwVar.zza();
                i4 = 3;
            } else {
                i4 = iZzg4;
            }
            int iZzg5 = zzgwVar.zzg();
            int iZzg6 = zzgwVar.zzg();
            if (zzgwVar.zze()) {
                int iZzg7 = zzgwVar.zzg();
                int iZzg8 = zzgwVar.zzg();
                int iZzg9 = zzgwVar.zzg();
                int iZzg10 = zzgwVar.zzg();
                iZzn = zzn(iZzg5, i4, iZzg7, iZzg8);
                iZzo = zzo(iZzg6, i4, iZzg9, iZzg10);
            } else {
                iZzo = iZzg6;
                iZzn = iZzg5;
            }
            iZzg = zzgwVar.zzg();
            i5 = iZzo;
            i6 = iZzg6;
            i7 = iZzn;
            i8 = iZzg5;
            iZzg2 = zzgwVar.zzg();
            i9 = iZzg4;
        }
        int iZzg11 = zzgwVar.zzg();
        if (z) {
            i10 = i6;
            i11 = i8;
            iMax = -1;
        } else {
            i10 = i6;
            i11 = i8;
            iMax = -1;
            for (int i28 = true != zzgwVar.zze() ? iZzf : 0; i28 <= iZzf; i28++) {
                zzgwVar.zzg();
                iMax = Math.max(zzgwVar.zzg(), iMax);
                zzgwVar.zzg();
            }
        }
        zzgwVar.zzg();
        zzgwVar.zzg();
        zzgwVar.zzg();
        zzgwVar.zzg();
        zzgwVar.zzg();
        zzgwVar.zzg();
        if (zzgwVar.zze()) {
            if (z && zzgwVar.zze()) {
                zzgwVar.zzb(6);
            } else if (zzgwVar.zze()) {
                int i29 = 4;
                int i30 = 0;
                while (i30 < i29) {
                    int i31 = i29;
                    int i32 = iMax;
                    for (int i33 = 0; i33 < 6; i33 = i24 + (i30 == 3 ? 3 : 1)) {
                        if (zzgwVar.zze()) {
                            i24 = i33;
                            int iMin = Math.min(64, 1 << ((i30 + i30) + 4));
                            if (i30 > 1) {
                                zzgwVar.zzh();
                            }
                            for (int i34 = 0; i34 < iMin; i34++) {
                                zzgwVar.zzh();
                            }
                        } else {
                            zzgwVar.zzg();
                            i24 = i33;
                        }
                    }
                    i30++;
                    iMax = i32;
                    i29 = i31;
                }
            }
        }
        int i35 = iMax;
        zzgwVar.zzb(2);
        if (zzgwVar.zze()) {
            zzgwVar.zzb(8);
            zzgwVar.zzg();
            zzgwVar.zzg();
            zzgwVar.zza();
        }
        int iZzg12 = zzgwVar.zzg();
        int i36 = 0;
        int[] iArr = new int[0];
        int i37 = iZzf;
        int[] iArrCopyOf = new int[0];
        int i38 = iZzg;
        int i39 = -1;
        int i40 = -1;
        while (i36 < iZzg12) {
            if (i36 == 0 || !zzgwVar.zze()) {
                i20 = iZzg12;
                i21 = i36;
                zzgdVar = zzgdVarZzl;
                i22 = i3;
                int iZzg13 = zzgwVar.zzg();
                int iZzg14 = zzgwVar.zzg();
                int[] iArr2 = new int[iZzg13];
                int i41 = 0;
                while (i41 < iZzg13) {
                    iArr2[i41] = (i41 > 0 ? iArr2[i41 - 1] : 0) - (zzgwVar.zzg() + 1);
                    zzgwVar.zza();
                    i41++;
                }
                int[] iArr3 = new int[iZzg14];
                int i42 = 0;
                while (i42 < iZzg14) {
                    iArr3[i42] = (i42 > 0 ? iArr3[i42 - 1] : 0) + zzgwVar.zzg() + 1;
                    zzgwVar.zza();
                    i42++;
                }
                iArr = iArr2;
                iArrCopyOf = iArr3;
                i39 = iZzg13;
                i40 = iZzg14;
            } else {
                i20 = iZzg12;
                int i43 = i39 + i40;
                boolean zZze = zzgwVar.zze();
                boolean z2 = true;
                int iZzg15 = zzgwVar.zzg() + 1;
                int i44 = 1 - ((zZze ? 1 : 0) + (zZze ? 1 : 0));
                i21 = i36;
                int i45 = i43 + 1;
                zzgdVar = zzgdVarZzl;
                boolean[] zArr = new boolean[i45];
                int i46 = 0;
                while (i46 <= i43) {
                    if (zzgwVar.zze()) {
                        zArr[i46] = z2;
                    } else {
                        zArr[i46] = zzgwVar.zze();
                    }
                    i46++;
                    z2 = true;
                }
                int i47 = i40 - 1;
                int[] iArr4 = new int[i45];
                int[] iArr5 = new int[i45];
                int i48 = 0;
                while (true) {
                    i23 = i44 * iZzg15;
                    if (i47 < 0) {
                        break;
                    }
                    int i49 = iArrCopyOf[i47] + i23;
                    if (i49 < 0 && zArr[i39 + i47]) {
                        iArr4[i48] = i49;
                        i48++;
                    }
                    i47--;
                }
                if (i23 < 0 && zArr[i43]) {
                    iArr4[i48] = i23;
                    i48++;
                }
                i22 = i3;
                int i50 = i48;
                for (int i51 = 0; i51 < i39; i51++) {
                    int i52 = iArr[i51] + i23;
                    if (i52 < 0 && zArr[i51]) {
                        iArr4[i50] = i52;
                        i50++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i50);
                int i53 = 0;
                for (int i54 = i39 - 1; i54 >= 0; i54--) {
                    int i55 = iArr[i54] + i23;
                    if (i55 > 0 && zArr[i54]) {
                        iArr5[i53] = i55;
                        i53++;
                    }
                }
                if (i23 > 0 && zArr[i43]) {
                    iArr5[i53] = i23;
                    i53++;
                }
                int i56 = i53;
                for (int i57 = 0; i57 < i40; i57++) {
                    int i58 = iArrCopyOf[i57] + i23;
                    if (i58 > 0 && zArr[i39 + i57]) {
                        iArr5[i56] = i58;
                        i56++;
                    }
                }
                iArr = iArrCopyOf2;
                iArrCopyOf = Arrays.copyOf(iArr5, i56);
                i39 = i50;
                i40 = i56;
            }
            i36 = i21 + 1;
            iZzg12 = i20;
            i3 = i22;
            zzgdVarZzl = zzgdVar;
        }
        zzgd zzgdVar2 = zzgdVarZzl;
        int i59 = i3;
        if (zzgwVar.zze()) {
            int iZzg16 = zzgwVar.zzg();
            for (int i60 = 0; i60 < iZzg16; i60++) {
                zzgwVar.zzb(iZzg11 + 5);
            }
        }
        zzgwVar.zzb(2);
        float f2 = 1.0f;
        if (zzgwVar.zze()) {
            if (zzgwVar.zze()) {
                int iZzf3 = zzgwVar.zzf(8);
                if (iZzf3 == 255) {
                    int iZzf4 = zzgwVar.zzf(16);
                    int iZzf5 = zzgwVar.zzf(16);
                    if (iZzf4 != 0 && iZzf5 != 0) {
                        f2 = iZzf4 / iZzf5;
                    }
                } else if (iZzf3 < 17) {
                    f2 = zzb[iZzf3];
                } else {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzf3).length() + 35);
                    sb.append("Unexpected aspect_ratio_idc value: ");
                    sb.append(iZzf3);
                    zzeg.zzc("NalUnitUtil", sb.toString());
                }
            }
            if (zzgwVar.zze()) {
                zzgwVar.zza();
            }
            if (zzgwVar.zze()) {
                zzgwVar.zzb(3);
                i19 = true != zzgwVar.zze() ? 2 : 1;
                if (zzgwVar.zze()) {
                    int iZzf6 = zzgwVar.zzf(8);
                    int iZzf7 = zzgwVar.zzf(8);
                    zzgwVar.zzb(8);
                    iZzb = zzi.zzb(iZzf6);
                    iZzc = zzi.zzc(iZzf7);
                } else {
                    iZzb = -1;
                    iZzc = -1;
                }
            } else if (zzgmVar == null || (zzglVar = zzgmVar.zzd) == null) {
                iZzb = -1;
                iZzc = -1;
                i19 = -1;
            } else {
                int i61 = zzglVar.zzb[i59];
                zzgwm zzgwmVar4 = zzglVar.zza;
                if (zzgwmVar4.size() > i61) {
                    zzgk zzgkVar = (zzgk) zzgwmVar4.get(i61);
                    int i62 = zzgkVar.zza;
                    int i63 = zzgkVar.zzb;
                    iZzc = zzgkVar.zzc;
                    iZzb = i62;
                    i19 = i63;
                }
            }
            if (zzgwVar.zze()) {
                zzgwVar.zzg();
                zzgwVar.zzg();
            }
            zzgwVar.zza();
            if (zzgwVar.zze()) {
                i5 += i5;
            }
            i16 = iZzb;
            f = f2;
            zzgeVar = zzgeVarZzm;
            i12 = iZzg3;
            i13 = i7;
            i14 = i10;
            i15 = i11;
            i18 = iZzc;
            i17 = i19;
        } else {
            f = 1.0f;
            zzgeVar = zzgeVarZzm;
            i12 = iZzg3;
            i13 = i7;
            i14 = i10;
            i15 = i11;
            i16 = -1;
            i17 = -1;
            i18 = -1;
        }
        return new zzgj(zzgdVar2, i37, zzgeVar, i9, i38, iZzg2, i12, i13, i5, i15, i14, f, i35, i16, i17, i18);
    }

    public static zzgn zzh(byte[] bArr, int i, int i2) {
        zzgw zzgwVar = new zzgw(bArr, 4, i2);
        int iZzg = zzgwVar.zzg();
        int iZzg2 = zzgwVar.zzg();
        zzgwVar.zza();
        return new zzgn(iZzg, iZzg2, zzgwVar.zze());
    }

    public static int zzi(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        zzgtj.zzi(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            zzj(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            zzj(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            zzj(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    zzj(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    public static void zzj(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static String zzk(List list) {
        for (int i = 0; i < list.size(); i++) {
            byte[] bArr = (byte[]) list.get(i);
            int length = bArr.length;
            if (length > 3) {
                boolean[] zArr = new boolean[3];
                int i2 = zzgwm.zzd;
                zzgwj zzgwjVar = new zzgwj();
                int i3 = 0;
                while (true) {
                    int length2 = bArr.length;
                    if (i3 >= length2) {
                        break;
                    }
                    int iZzi = zzi(bArr, i3, length2, zArr);
                    if (iZzi != length2) {
                        zzgwjVar.zzf(Integer.valueOf(iZzi));
                    }
                    i3 = iZzi + 3;
                }
                zzgwm zzgwmVarZzi = zzgwjVar.zzi();
                for (int i4 = 0; i4 < zzgwmVarZzi.size(); i4++) {
                    if (((Integer) zzgwmVarZzi.get(i4)).intValue() + 3 < length) {
                        zzgw zzgwVar = new zzgw(bArr, ((Integer) zzgwmVarZzi.get(i4)).intValue() + 3, length);
                        zzgd zzgdVarZzl = zzl(zzgwVar);
                        if (zzgdVarZzl.zza == 33 && zzgdVarZzl.zzb == 0) {
                            zzgwVar.zzb(4);
                            int iZzf = zzgwVar.zzf(3);
                            zzgwVar.zza();
                            zzge zzgeVarZzm = zzm(zzgwVar, true, iZzf, null);
                            return zzdq.zzc(zzgeVarZzm.zza, zzgeVarZzm.zzb, zzgeVarZzm.zzc, zzgeVarZzm.zzd, zzgeVarZzm.zze, zzgeVarZzm.zzf);
                        }
                    }
                }
            }
        }
        return null;
    }

    private static zzgd zzl(zzgw zzgwVar) {
        zzgwVar.zza();
        return new zzgd(zzgwVar.zzf(6), zzgwVar.zzf(6), zzgwVar.zzf(3) - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static zzge zzm(zzgw zzgwVar, boolean z, int i, zzge zzgeVar) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zZze;
        int iZzf;
        int i5;
        int[] iArr2 = new int[6];
        if (z) {
            int iZzf2 = zzgwVar.zzf(2);
            zZze = zzgwVar.zze();
            iZzf = zzgwVar.zzf(5);
            i5 = 0;
            for (int i6 = 0; i6 < 32; i6++) {
                if (zzgwVar.zze()) {
                    i5 |= 1 << i6;
                }
            }
            for (int i7 = 0; i7 < 6; i7++) {
                iArr2[i7] = zzgwVar.zzf(8);
            }
            i2 = iZzf2;
        } else {
            if (zzgeVar == null) {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
                int iZzf3 = zzgwVar.zzf(8);
                int i8 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    if (zzgwVar.zze()) {
                        i8 += 88;
                    }
                    if (zzgwVar.zze()) {
                        i8 += 8;
                    }
                }
                zzgwVar.zzb(i8);
                if (i > 0) {
                    int i10 = 8 - i;
                    zzgwVar.zzb(i10 + i10);
                }
                return new zzge(i2, z2, i3, i4, iArr, iZzf3);
            }
            int i11 = zzgeVar.zza;
            zZze = zzgeVar.zzb;
            iZzf = zzgeVar.zzc;
            i5 = zzgeVar.zzd;
            iArr2 = zzgeVar.zze;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = zZze;
        i3 = iZzf;
        i4 = i5;
        int iZzf32 = zzgwVar.zzf(8);
        int i82 = 0;
        while (i9 < i) {
        }
        zzgwVar.zzb(i82);
        if (i > 0) {
        }
        return new zzge(i2, z2, i3, i4, iArr, iZzf32);
    }

    private static int zzn(int i, int i2, int i3, int i4) {
        int i5 = 2;
        if (i2 != 1 && i2 != 2) {
            i5 = 1;
        }
        return i - (i5 * (i3 + i4));
    }

    private static int zzo(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    private static void zzp(zzgw zzgwVar) {
        int iZzg = zzgwVar.zzg() + 1;
        zzgwVar.zzb(8);
        for (int i = 0; i < iZzg; i++) {
            zzgwVar.zzg();
            zzgwVar.zzg();
            zzgwVar.zza();
        }
        zzgwVar.zzb(20);
    }

    private static String zzq(zzv zzvVar) {
        String str;
        String str2 = zzvVar.zzp;
        if (Objects.equals(str2, "video/dolby-vision") && (str = zzvVar.zzk) != null) {
            if (str.startsWith("dva1") || str.startsWith("dvav")) {
                return "video/avc";
            }
            if (str.startsWith("dvh1") || str.startsWith("dvhe")) {
                return "video/hevc";
            }
        }
        return str2;
    }

    public static int zza(byte[] bArr, int i) {
        int i2;
        synchronized (zzc) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    try {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = zzd;
                    int length = iArr.length;
                    if (length <= i4) {
                        zzd = Arrays.copyOf(iArr, length + length);
                    }
                    zzd[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = zzd[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }
}
