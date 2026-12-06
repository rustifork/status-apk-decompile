package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.collection.SieveCacheKt;
import com.facebook.imagepipeline.common.RotationOptions;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzalj {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb;

    static {
        String str = zzfl.zza;
        zzb = "OpusHead".getBytes(StandardCharsets.UTF_8);
    }

    public static int zza(int i) {
        return (i >> 24) & 255;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:571:0x0beb  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0bed  */
    /* JADX WARN: Removed duplicated region for block: B:607:0x0d64  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0d68  */
    /* JADX WARN: Removed duplicated region for block: B:618:0x0dd1  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0e05  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0242 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0199  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List zzb(zzfx zzfxVar, zzagr zzagrVar, long j, zzq zzqVar, boolean z, boolean z2, zzgta zzgtaVar, boolean z3) throws zzat {
        int i;
        long jZzz;
        int i2;
        int i3;
        int i4;
        boolean z4;
        int i5;
        long j2;
        long j3;
        long jZzv;
        int i6;
        int iZza;
        int i7;
        zzfx zzfxVar2;
        long j4;
        long jZzv2;
        int i8;
        int i9;
        String str;
        zzfy zzfyVarZzc;
        ArrayList arrayList;
        zzfx zzfxVar3;
        long[] jArr;
        long[] jArr2;
        zzv zzvVarZzO;
        zzgta zzgtaVar2;
        zzami zzamiVar;
        Pair pairZzn;
        int i10;
        boolean z5;
        short s;
        int i11;
        short s2;
        int i12;
        long j5;
        zzet zzetVar;
        ArrayList arrayList2;
        String str2;
        zzq zzqVar2;
        int i13;
        String str3;
        long j6;
        int i14;
        int i15;
        char c;
        String str4;
        String str5;
        int i16;
        int i17;
        String str6;
        zzalf zzalfVar;
        int i18;
        int i19;
        int i20;
        boolean z6;
        String str7;
        String str8;
        zzalf zzalfVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        zzgm zzgmVar;
        int i25;
        boolean z7;
        int i26;
        String str9;
        boolean z8;
        boolean z9;
        boolean z10;
        zzq zzqVarZzb;
        int i27;
        zzgwm zzgwmVarZzj;
        String str10;
        String str11;
        String str12;
        long j7;
        zzgwm zzgwmVar;
        boolean z11;
        zzami zzamiVar2;
        ArrayList arrayList3;
        zzfx zzfxVar4 = zzfxVar;
        ArrayList arrayList4 = new ArrayList();
        int i28 = 0;
        while (true) {
            List list = zzfxVar4.zzc;
            if (i28 >= list.size()) {
                return arrayList4;
            }
            zzfx zzfxVar5 = (zzfx) list.get(i28);
            if (zzfxVar5.zzd != 1953653099) {
                arrayList3 = arrayList4;
                i = i28;
            } else {
                zzfy zzfyVarZzc2 = zzfxVar4.zzc(1836476516);
                zzfyVarZzc2.getClass();
                zzfx zzfxVarZzd = zzfxVar5.zzd(1835297121);
                zzfxVarZzd.getClass();
                zzfy zzfyVarZzc3 = zzfxVarZzd.zzc(1751411826);
                zzfyVarZzc3.getClass();
                int iZzj = zzj(zzfyVarZzc3.zza);
                int i29 = iZzj == 1936684398 ? 1 : iZzj == 1986618469 ? 2 : (iZzj == 1952807028 || iZzj == 1935832172 || iZzj == 1937072756 || iZzj == 1668047728 || iZzj == 1937072752) ? 3 : iZzj == 1835365473 ? 5 : -1;
                if (i29 == -1) {
                    zzgtaVar2 = zzgtaVar;
                    arrayList = arrayList4;
                    i = i28;
                    zzfxVar3 = zzfxVar5;
                } else {
                    zzfy zzfyVarZzc4 = zzfxVar5.zzc(1953196132);
                    zzfyVarZzc4.getClass();
                    zzet zzetVar2 = zzfyVarZzc4.zza;
                    int i30 = 8;
                    zzetVar2.zzh(8);
                    int iZza2 = zza(zzetVar2.zzB());
                    zzetVar2.zzk(iZza2 == 0 ? 8 : 16);
                    int iZzB = zzetVar2.zzB();
                    char c2 = 0;
                    int i31 = 4;
                    zzetVar2.zzk(4);
                    int iZzg = zzetVar2.zzg();
                    int i32 = 0;
                    while (true) {
                        if (iZza2 == 0) {
                            i30 = i31;
                        }
                        i = i28;
                        if (i32 >= i30) {
                            zzetVar2.zzk(i30);
                            break;
                        }
                        if (zzetVar2.zzi()[iZzg + i32] != -1) {
                            jZzz = iZza2 == 0 ? zzetVar2.zzz() : zzetVar2.zzJ();
                            if (jZzz == 0) {
                                break;
                            }
                        } else {
                            i32++;
                            i28 = i;
                            i30 = 8;
                            i31 = 4;
                        }
                    }
                    jZzz = -9223372036854775807L;
                    zzetVar2.zzk(10);
                    int iZzt = zzetVar2.zzt();
                    zzetVar2.zzk(4);
                    int iZzB2 = zzetVar2.zzB();
                    int iZzB3 = zzetVar2.zzB();
                    zzetVar2.zzk(4);
                    int iZzB4 = zzetVar2.zzB();
                    int iZzB5 = zzetVar2.zzB();
                    if (iZzB2 != 0) {
                        if (iZzB2 != 0) {
                            if (iZzB3 == -65536) {
                                if (iZzB4 != 65536) {
                                    if (iZzB4 == -65536) {
                                        z4 = iZzB5 != 0;
                                        iZzB4 = -65536;
                                    }
                                    iZzB3 = -65536;
                                } else {
                                    z4 = iZzB5 != 0;
                                }
                                if (true != z4) {
                                    i5 = RotationOptions.ROTATE_270;
                                    i4 = i5;
                                    i2 = 1;
                                    zzetVar2.zzk(16);
                                    short sZzv = zzetVar2.zzv();
                                    zzetVar2.zzk(2);
                                    short sZzv2 = zzetVar2.zzv();
                                    j2 = j == -9223372036854775807L ? jZzz : j;
                                    long j8 = zzd(zzfyVarZzc2.zza).zzc;
                                    if (j2 == -9223372036854775807L) {
                                        j3 = j8;
                                        jZzv = -9223372036854775807L;
                                    } else {
                                        j3 = j8;
                                        jZzv = zzfl.zzv(j2, 1000000L, j3, RoundingMode.DOWN);
                                    }
                                    zzfx zzfxVarZzd2 = zzfxVarZzd.zzd(1835626086);
                                    zzfxVarZzd2.getClass();
                                    zzfx zzfxVarZzd3 = zzfxVarZzd2.zzd(1937007212);
                                    zzfxVarZzd3.getClass();
                                    zzfy zzfyVarZzc5 = zzfxVarZzd.zzc(1835296868);
                                    zzfyVarZzc5.getClass();
                                    zzet zzetVar3 = zzfyVarZzc5.zza;
                                    i6 = 8;
                                    zzetVar3.zzh(8);
                                    iZza = zza(zzetVar3.zzB());
                                    zzetVar3.zzk(iZza == 0 ? 8 : 16);
                                    long jZzz2 = zzetVar3.zzz();
                                    int iZzg2 = zzetVar3.zzg();
                                    i7 = 0;
                                    while (true) {
                                        if (iZza == 0) {
                                            i6 = 4;
                                        }
                                        if (i7 >= i6) {
                                            zzfxVar2 = zzfxVar5;
                                            j4 = jZzz2;
                                            zzetVar3.zzk(i6);
                                            jZzv2 = -9223372036854775807L;
                                            break;
                                        }
                                        if (zzetVar3.zzi()[iZzg2 + i7] != -1) {
                                            long jZzz3 = iZza == 0 ? zzetVar3.zzz() : zzetVar3.zzJ();
                                            if (jZzz3 == 0) {
                                                zzfxVar2 = zzfxVar5;
                                                jZzv2 = -9223372036854775807L;
                                            } else {
                                                jZzv2 = zzfl.zzv(jZzz3, 1000000L, jZzz2, RoundingMode.DOWN);
                                                zzfxVar2 = zzfxVar5;
                                            }
                                            j4 = jZzz2;
                                        } else {
                                            i7++;
                                            zzfxVar5 = zzfxVar5;
                                            i6 = 8;
                                        }
                                    }
                                    int iZzt2 = zzetVar3.zzt();
                                    char c3 = (char) (((iZzt2 >> 10) & 31) + 96);
                                    char c4 = (char) (((iZzt2 >> 5) & 31) + 96);
                                    char c5 = (char) ((iZzt2 & 31) + 96);
                                    char[] cArr = new char[3];
                                    cArr[0] = c3;
                                    cArr[i2] = c4;
                                    char c6 = 2;
                                    cArr[2] = c5;
                                    i9 = 0;
                                    for (i8 = 3; i9 < i8; i8 = 3) {
                                        char c7 = cArr[i9];
                                        if (c7 < 'a' || c7 > 'z') {
                                            str = null;
                                            break;
                                        }
                                        i9++;
                                    }
                                    str = new String(cArr);
                                    zzfyVarZzc = zzfxVarZzd3.zzc(1937011556);
                                    if (zzfyVarZzc == null) {
                                        zzeg.zzc("BoxParsers", "Ignoring track where sample table (stbl) box is missing a sample description (stsd).");
                                        zzgtaVar2 = zzgtaVar;
                                        arrayList = arrayList4;
                                        zzfxVar3 = zzfxVar2;
                                    } else {
                                        String strZzc = zzalc.zzc(j4, jZzv2, str);
                                        zzet zzetVar4 = zzfyVarZzc.zza;
                                        zzetVar4.zzh(12);
                                        int iZzB6 = zzetVar4.zzB();
                                        zzalf zzalfVar3 = new zzalf(iZzB6);
                                        int i33 = i29;
                                        int i34 = 0;
                                        while (i34 < iZzB6) {
                                            int i35 = i34;
                                            int iZzg3 = zzetVar4.zzg();
                                            int iZzB7 = zzetVar4.zzB();
                                            if (iZzB7 > 0) {
                                                i10 = iZzg3;
                                                z5 = i2;
                                            } else {
                                                i10 = iZzg3;
                                                z5 = c2;
                                            }
                                            int i36 = iZzt;
                                            String str13 = "childAtomSize must be positive";
                                            zzagc.zza(z5, "childAtomSize must be positive");
                                            int iZzB8 = zzetVar4.zzB();
                                            long j9 = jZzv2;
                                            if (iZzB8 == 1635148593 || iZzB8 == 1635148595 || iZzB8 == 1701733238 || iZzB8 == 1831958048 || iZzB8 == 1836070006 || iZzB8 == 1752589105 || iZzB8 == 1751479857 || iZzB8 == 1987470129 || iZzB8 == 1987471665 || iZzB8 == 1932670515 || iZzB8 == 1211250227 || iZzB8 == 1748121139 || iZzB8 == 1987063864 || iZzB8 == 1987063865 || iZzB8 == 1635135537 || iZzB8 == 1685479798 || iZzB8 == 1685479729 || iZzB8 == 1685481573 || iZzB8 == 1685481521 || iZzB8 == 1634760241 || iZzB8 == 1684108849) {
                                                s = sZzv2;
                                                i11 = iZzB6;
                                                zzalf zzalfVar4 = zzalfVar3;
                                                s2 = sZzv;
                                                int i37 = iZzB7;
                                                i12 = i36;
                                                j5 = j9;
                                                String str14 = strZzc;
                                                int i38 = iZzB8;
                                                int i39 = iZzB;
                                                int i40 = i10;
                                                zzetVar = zzetVar4;
                                                zzetVar.zzh(i40 + 16);
                                                zzetVar.zzk(16);
                                                int iZzt3 = zzetVar.zzt();
                                                i35 = i35;
                                                int iZzt4 = zzetVar.zzt();
                                                arrayList2 = arrayList4;
                                                zzetVar.zzk(50);
                                                int iZzg4 = zzetVar.zzg();
                                                str2 = str;
                                                int i41 = 1701733238;
                                                if (i38 == 1701733238) {
                                                    Pair pairZzr = zzr(zzetVar, i40, i37);
                                                    if (pairZzr != null) {
                                                        int iIntValue = ((Integer) pairZzr.first).intValue();
                                                        if (zzqVar == null) {
                                                            i27 = iIntValue;
                                                            zzqVarZzb = null;
                                                        } else {
                                                            i27 = iIntValue;
                                                            zzqVarZzb = zzqVar.zzb(((zzamj) pairZzr.second).zzb);
                                                        }
                                                        zzalfVar4.zza[i35] = (zzamj) pairZzr.second;
                                                        i41 = i27;
                                                    } else {
                                                        zzqVarZzb = zzqVar;
                                                    }
                                                    zzetVar.zzh(iZzg4);
                                                    i38 = i41;
                                                    zzqVar2 = zzqVarZzb;
                                                } else {
                                                    zzqVar2 = zzqVar;
                                                }
                                                if (i38 == 1831958048) {
                                                    int i42 = i38;
                                                    str3 = "video/mpeg";
                                                    i13 = i42;
                                                } else {
                                                    i13 = 1211250227;
                                                    if (i38 == 1211250227) {
                                                        str3 = "video/3gpp";
                                                    } else {
                                                        i13 = i38;
                                                        str3 = null;
                                                    }
                                                }
                                                zzq zzqVar3 = zzqVar2;
                                                int i43 = iZzg4;
                                                int i44 = i4;
                                                String str15 = str3;
                                                j6 = j4;
                                                float fZzH = 1.0f;
                                                int i45 = 8;
                                                int iZzc = -1;
                                                int i46 = 8;
                                                List listZzj = null;
                                                int i47 = -1;
                                                zzgm zzgmVar2 = null;
                                                int i48 = -1;
                                                ByteBuffer byteBufferZzm = null;
                                                String str16 = null;
                                                zzaky zzakyVarZzq = null;
                                                zzala zzalaVar = null;
                                                int i49 = -1;
                                                int i50 = -1;
                                                byte[] bArrCopyOfRange = null;
                                                int i51 = -1;
                                                boolean z12 = false;
                                                int i52 = -1;
                                                zzfu zzfuVarZza = null;
                                                i14 = i40;
                                                int i53 = -1;
                                                while (i43 - i14 < i37) {
                                                    zzetVar.zzh(i43);
                                                    int iZzg5 = zzetVar.zzg();
                                                    int iZzB9 = zzetVar.zzB();
                                                    if (iZzB9 == 0) {
                                                        i18 = i43;
                                                        if (zzetVar.zzg() - i14 == i37) {
                                                            break;
                                                        }
                                                        i19 = 0;
                                                    } else {
                                                        i18 = i43;
                                                        i19 = iZzB9;
                                                    }
                                                    if (i19 > 0) {
                                                        i20 = i37;
                                                        z6 = true;
                                                    } else {
                                                        i20 = i37;
                                                        z6 = false;
                                                    }
                                                    zzagc.zza(z6, str13);
                                                    int iZzB10 = zzetVar.zzB();
                                                    if (iZzB10 == 1635148611) {
                                                        int i54 = iZzg5 + 8;
                                                        zzagc.zza(str15 == null, null);
                                                        zzetVar.zzh(i54);
                                                        zzafd zzafdVarZza = zzafd.zza(zzetVar);
                                                        List list2 = zzafdVarZza.zza;
                                                        zzalfVar4.zzc = zzafdVarZza.zzb;
                                                        if (z12) {
                                                            z10 = true;
                                                        } else {
                                                            fZzH = zzafdVarZza.zzk;
                                                            z10 = false;
                                                        }
                                                        String str17 = zzafdVarZza.zzl;
                                                        int i55 = zzafdVarZza.zzj;
                                                        int i56 = zzafdVarZza.zzg;
                                                        int i57 = zzafdVarZza.zzh;
                                                        int i58 = zzafdVarZza.zzi;
                                                        int i59 = zzafdVarZza.zze;
                                                        i22 = i13;
                                                        z12 = z10;
                                                        str8 = str13;
                                                        i50 = i55;
                                                        zzalfVar2 = zzalfVar4;
                                                        i53 = i56;
                                                        str7 = "video/avc";
                                                        i46 = zzafdVarZza.zzf;
                                                        str16 = str17;
                                                        iZzc = i58;
                                                        i45 = i59;
                                                        i47 = i57;
                                                        listZzj = list2;
                                                    } else if (iZzB10 == 1752589123) {
                                                        int i60 = iZzg5 + 8;
                                                        zzagc.zza(str15 == null, null);
                                                        zzetVar.zzh(i60);
                                                        zzags zzagsVarZza = zzags.zza(zzetVar);
                                                        List list3 = zzagsVarZza.zza;
                                                        zzalfVar4.zzc = zzagsVarZza.zzb;
                                                        if (z12) {
                                                            z9 = true;
                                                        } else {
                                                            fZzH = zzagsVarZza.zzl;
                                                            z9 = false;
                                                        }
                                                        int i61 = zzagsVarZza.zzm;
                                                        int i62 = zzagsVarZza.zzc;
                                                        String str18 = zzagsVarZza.zzn;
                                                        int i63 = zzagsVarZza.zzk;
                                                        if (i63 == -1) {
                                                            i63 = i48;
                                                        }
                                                        int i64 = zzagsVarZza.zzd;
                                                        int i65 = zzagsVarZza.zze;
                                                        int i66 = zzagsVarZza.zzh;
                                                        int i67 = zzagsVarZza.zzi;
                                                        int i68 = zzagsVarZza.zzj;
                                                        int i69 = zzagsVarZza.zzf;
                                                        int i70 = zzagsVarZza.zzg;
                                                        i22 = i13;
                                                        z12 = z9;
                                                        str8 = str13;
                                                        zzalfVar2 = zzalfVar4;
                                                        i52 = i64;
                                                        i47 = i67;
                                                        i53 = i66;
                                                        str7 = "video/hevc";
                                                        i48 = i63;
                                                        i51 = i65;
                                                        listZzj = list3;
                                                        zzgmVar2 = zzagsVarZza.zzo;
                                                        str16 = str18;
                                                        i45 = i69;
                                                        i46 = i70;
                                                        i50 = i61;
                                                        iZzc = i68;
                                                        i49 = i62;
                                                    } else if (iZzB10 == 1818785347) {
                                                        int i71 = iZzg5 + 8;
                                                        zzagc.zza("video/hevc".equals(str15), "lhvC must follow hvcC atom");
                                                        if (zzgmVar2 != null) {
                                                            z8 = zzgmVar2.zza.size() >= 2;
                                                        } else {
                                                            z8 = false;
                                                            zzgmVar2 = null;
                                                        }
                                                        zzagc.zza(z8, "must have at least two layers");
                                                        zzetVar.zzh(i71);
                                                        zzgmVar2.getClass();
                                                        zzags zzagsVarZzb = zzags.zzb(zzetVar, zzgmVar2);
                                                        zzagc.zza(zzalfVar4.zzc == zzagsVarZzb.zzb, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                        int i72 = zzagsVarZzb.zzh;
                                                        if (i72 != -1) {
                                                            zzagc.zza(i53 == i72, "colorSpace must be the same for both views");
                                                        }
                                                        int i73 = zzagsVarZzb.zzi;
                                                        if (i73 != -1) {
                                                            zzagc.zza(i47 == i73, "colorRange must be the same for both views");
                                                        }
                                                        int i74 = zzagsVarZzb.zzj;
                                                        if (i74 != -1) {
                                                            zzagc.zza(iZzc == i74, "colorTransfer must be the same for both views");
                                                        }
                                                        zzagc.zza(i45 == zzagsVarZzb.zzf, "bitdepthLuma must be the same for both views");
                                                        zzagc.zza(i46 == zzagsVarZzb.zzg, "bitdepthChroma must be the same for both views");
                                                        if (listZzj != null) {
                                                            int i75 = zzgwm.zzd;
                                                            zzgwj zzgwjVar = new zzgwj();
                                                            zzgwjVar.zzh(listZzj);
                                                            zzgwjVar.zzh(zzagsVarZzb.zza);
                                                            listZzj = zzgwjVar.zzi();
                                                        } else {
                                                            zzagc.zza(false, "initializationData must be already set from hvcC atom");
                                                        }
                                                        i22 = i13;
                                                        str16 = zzagsVarZzb.zzn;
                                                        str8 = str13;
                                                        str7 = "video/mv-hevc";
                                                        zzalfVar2 = zzalfVar4;
                                                    } else if (iZzB10 == 1987470147) {
                                                        int i76 = iZzg5 + 8;
                                                        zzagc.zza(str15 == null, null);
                                                        zzetVar.zzh(i76);
                                                        zzahn zzahnVarZza = zzahn.zza(zzetVar);
                                                        List list4 = zzahnVarZza.zza;
                                                        zzalfVar4.zzc = zzahnVarZza.zzb;
                                                        String str19 = zzahnVarZza.zzc;
                                                        i45 = zzahnVarZza.zzd;
                                                        i22 = i13;
                                                        listZzj = list4;
                                                        str8 = str13;
                                                        str16 = str19;
                                                        zzalfVar2 = zzalfVar4;
                                                        str7 = "video/vvc";
                                                        i50 = 16;
                                                        i46 = i45;
                                                    } else if (iZzB10 == 1986361461) {
                                                        zzetVar.zzh(iZzg5 + 8);
                                                        str7 = str15;
                                                        int iZzg6 = zzetVar.zzg();
                                                        zzalb zzalbVar = null;
                                                        while (iZzg6 - iZzg5 < i19) {
                                                            zzetVar.zzh(iZzg6);
                                                            int iZzB11 = zzetVar.zzB();
                                                            if (iZzB11 > 0) {
                                                                i25 = iZzg6;
                                                                z7 = true;
                                                            } else {
                                                                i25 = iZzg6;
                                                                z7 = false;
                                                            }
                                                            zzagc.zza(z7, str13);
                                                            zzalf zzalfVar5 = zzalfVar4;
                                                            if (zzetVar.zzB() == 1702454643) {
                                                                zzetVar.zzh(i25 + 8);
                                                                int iZzg7 = zzetVar.zzg();
                                                                while (true) {
                                                                    if (iZzg7 - i25 >= iZzB11) {
                                                                        i26 = iZzB11;
                                                                        str9 = str13;
                                                                        zzalbVar = null;
                                                                        break;
                                                                    }
                                                                    zzetVar.zzh(iZzg7);
                                                                    int iZzB12 = zzetVar.zzB();
                                                                    zzagc.zza(iZzB12 > 0, str13);
                                                                    i26 = iZzB11;
                                                                    if (zzetVar.zzB() == 1937011305) {
                                                                        zzetVar.zzk(4);
                                                                        int iZzs = zzetVar.zzs();
                                                                        str9 = str13;
                                                                        zzalbVar = new zzalb(new zzale(1 == (iZzs & 1), (iZzs & 2) == 2, (iZzs & 8) == 8));
                                                                    } else {
                                                                        iZzg7 += iZzB12;
                                                                        iZzB11 = i26;
                                                                    }
                                                                }
                                                            } else {
                                                                i26 = iZzB11;
                                                                str9 = str13;
                                                            }
                                                            iZzg6 = i25 + i26;
                                                            zzalfVar4 = zzalfVar5;
                                                            str13 = str9;
                                                        }
                                                        str8 = str13;
                                                        zzalfVar2 = zzalfVar4;
                                                        zzali zzaliVar = zzalbVar == null ? null : new zzali(zzalbVar);
                                                        if (zzaliVar != null) {
                                                            if (zzgmVar2 == null) {
                                                                zzgmVar2 = null;
                                                            } else if (zzgmVar2.zza.size() >= 2) {
                                                                zzagc.zza(zzaliVar.zza(), "both eye views must be marked as available");
                                                                zzagc.zza(!zzaliVar.zzb().zza().zzc(), "for MV-HEVC, eye_views_reversed must be set to false");
                                                            }
                                                            if (i48 == -1) {
                                                                i22 = i13;
                                                                i48 = true != zzaliVar.zzb().zza().zzc() ? 4 : 5;
                                                            } else {
                                                                i22 = i13;
                                                            }
                                                        }
                                                        i21 = i45;
                                                        i22 = i13;
                                                        i23 = i46;
                                                        i24 = i47;
                                                        zzgmVar = zzgmVar2;
                                                        zzgmVar2 = zzgmVar;
                                                        i46 = i23;
                                                        i45 = i21;
                                                        i47 = i24;
                                                    } else {
                                                        str7 = str15;
                                                        str8 = str13;
                                                        zzalfVar2 = zzalfVar4;
                                                        if (iZzB10 == 1685480259 || iZzB10 == 1685485123 || iZzB10 == 1685485379) {
                                                            i21 = i45;
                                                            i22 = i13;
                                                            i23 = i46;
                                                            i24 = i47;
                                                            zzgmVar = zzgmVar2;
                                                            zzfuVarZza = zzfu.zza(zzetVar);
                                                        } else if (iZzB10 == 1987076931) {
                                                            int i77 = iZzg5 + 12;
                                                            zzagc.zza(str7 == null, null);
                                                            zzetVar.zzh(i77);
                                                            byte bZzs = (byte) zzetVar.zzs();
                                                            byte bZzs2 = (byte) zzetVar.zzs();
                                                            int iZzs2 = zzetVar.zzs();
                                                            int i78 = iZzs2 >> 4;
                                                            int i79 = iZzs2 >> 1;
                                                            String str20 = i13 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                            if (str20.equals("video/x-vnd.on2.vp9")) {
                                                                listZzj = zzdq.zza(bZzs, bZzs2, (byte) i78, (byte) (i79 & 7));
                                                            }
                                                            int i80 = iZzs2 & 1;
                                                            int iZzs3 = zzetVar.zzs();
                                                            int iZzs4 = zzetVar.zzs();
                                                            int iZzb = zzi.zzb(iZzs3);
                                                            int i81 = 1 != i80 ? 2 : 1;
                                                            int iZzc2 = zzi.zzc(iZzs4);
                                                            i22 = i13;
                                                            i53 = iZzb;
                                                            i46 = i78;
                                                            i47 = i81;
                                                            str7 = str20;
                                                            iZzc = iZzc2;
                                                            i45 = i46;
                                                        } else if (iZzB10 == 1635135811) {
                                                            int i82 = i19 - 8;
                                                            byte[] bArr = new byte[i82];
                                                            zzetVar.zzm(bArr, 0, i82);
                                                            zzafc zzafcVarZza = zzafc.zza(bArr);
                                                            List list5 = zzafcVarZza.zza;
                                                            int i83 = zzafcVarZza.zzb;
                                                            int i84 = zzafcVarZza.zzc;
                                                            i22 = i13;
                                                            listZzj = list5;
                                                            i46 = i83;
                                                            i47 = zzafcVarZza.zzd;
                                                            str7 = "video/av01";
                                                            iZzc = zzafcVarZza.zze;
                                                            i45 = i46;
                                                            i53 = i84;
                                                        } else if (iZzB10 == 1668050025) {
                                                            if (byteBufferZzm == null) {
                                                                byteBufferZzm = zzm();
                                                            }
                                                            ByteBuffer byteBuffer = byteBufferZzm;
                                                            byteBuffer.position(21);
                                                            byteBuffer.putShort(zzetVar.zzv());
                                                            byteBuffer.putShort(zzetVar.zzv());
                                                            i22 = i13;
                                                            byteBufferZzm = byteBuffer;
                                                        } else if (iZzB10 == 1835295606) {
                                                            if (byteBufferZzm == null) {
                                                                byteBufferZzm = zzm();
                                                            }
                                                            ByteBuffer byteBuffer2 = byteBufferZzm;
                                                            short sZzv3 = zzetVar.zzv();
                                                            short sZzv4 = zzetVar.zzv();
                                                            short sZzv5 = zzetVar.zzv();
                                                            short sZzv6 = zzetVar.zzv();
                                                            i22 = i13;
                                                            short sZzv7 = zzetVar.zzv();
                                                            zzgm zzgmVar3 = zzgmVar2;
                                                            short sZzv8 = zzetVar.zzv();
                                                            int i85 = i46;
                                                            short sZzv9 = zzetVar.zzv();
                                                            int i86 = i45;
                                                            short sZzv10 = zzetVar.zzv();
                                                            long jZzz4 = zzetVar.zzz();
                                                            long jZzz5 = zzetVar.zzz();
                                                            byteBuffer2.position(1);
                                                            byteBuffer2.putShort(sZzv7);
                                                            byteBuffer2.putShort(sZzv8);
                                                            byteBuffer2.putShort(sZzv3);
                                                            byteBuffer2.putShort(sZzv4);
                                                            byteBuffer2.putShort(sZzv5);
                                                            byteBuffer2.putShort(sZzv6);
                                                            byteBuffer2.putShort(sZzv9);
                                                            byteBuffer2.putShort(sZzv10);
                                                            byteBuffer2.putShort((short) (jZzz4 / 10000));
                                                            byteBuffer2.putShort((short) (jZzz5 / 10000));
                                                            byteBufferZzm = byteBuffer2;
                                                            zzgmVar2 = zzgmVar3;
                                                            i46 = i85;
                                                            i45 = i86;
                                                            i47 = i47;
                                                        } else {
                                                            i21 = i45;
                                                            i22 = i13;
                                                            i23 = i46;
                                                            i24 = i47;
                                                            zzgmVar = zzgmVar2;
                                                            if (iZzB10 == 1681012275) {
                                                                zzagc.zza(str7 == null, null);
                                                                str7 = "video/3gpp";
                                                            } else if (iZzB10 == 1702061171) {
                                                                zzagc.zza(str7 == null, null);
                                                                zzala zzalaVarZzp = zzp(zzetVar, iZzg5);
                                                                String strZza = zzalaVarZzp.zza();
                                                                byte[] bArrZzb = zzalaVarZzp.zzb();
                                                                if (bArrZzb != null) {
                                                                    zzalaVar = zzalaVarZzp;
                                                                    str7 = strZza;
                                                                    listZzj = zzgwm.zzj(bArrZzb);
                                                                } else {
                                                                    zzalaVar = zzalaVarZzp;
                                                                    str7 = strZza;
                                                                }
                                                            } else if (iZzB10 == 1651798644) {
                                                                zzakyVarZzq = zzq(zzetVar, iZzg5);
                                                            } else if (iZzB10 == 1885434736) {
                                                                zzetVar.zzh(iZzg5 + 8);
                                                                fZzH = zzetVar.zzH() / zzetVar.zzH();
                                                                zzgmVar2 = zzgmVar;
                                                                i46 = i23;
                                                                i45 = i21;
                                                                i47 = i24;
                                                                z12 = true;
                                                            } else if (iZzB10 == 1937126244) {
                                                                int i87 = iZzg5 + 8;
                                                                while (true) {
                                                                    if (i87 - iZzg5 >= i19) {
                                                                        bArrCopyOfRange = null;
                                                                        break;
                                                                    }
                                                                    zzetVar.zzh(i87);
                                                                    int iZzB13 = zzetVar.zzB() + i87;
                                                                    if (zzetVar.zzB() == 1886547818) {
                                                                        bArrCopyOfRange = Arrays.copyOfRange(zzetVar.zzi(), i87, iZzB13);
                                                                        break;
                                                                    }
                                                                    i87 = iZzB13;
                                                                }
                                                            } else if (iZzB10 == 1936995172) {
                                                                int iZzs5 = zzetVar.zzs();
                                                                zzetVar.zzk(3);
                                                                if (iZzs5 == 0) {
                                                                    int iZzs6 = zzetVar.zzs();
                                                                    if (iZzs6 == 0) {
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        i45 = i21;
                                                                        i47 = i24;
                                                                        i48 = 0;
                                                                    } else if (iZzs6 == 1) {
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        i45 = i21;
                                                                        i47 = i24;
                                                                        i48 = 1;
                                                                    } else if (iZzs6 == 2) {
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        i45 = i21;
                                                                        i47 = i24;
                                                                        i48 = 2;
                                                                    } else if (iZzs6 == 3) {
                                                                        i48 = 3;
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        i45 = i21;
                                                                        i47 = i24;
                                                                    }
                                                                }
                                                            } else if (iZzB10 == 1634760259) {
                                                                int i88 = i19 - 12;
                                                                byte[] bArr2 = new byte[i88];
                                                                zzetVar.zzh(iZzg5 + 12);
                                                                zzetVar.zzm(bArr2, 0, i88);
                                                                String strZzd = zzdq.zzd(bArr2);
                                                                zzgwm zzgwmVarZzj2 = zzgwm.zzj(bArr2);
                                                                zzi zziVarZzl = zzl(new zzet(bArr2));
                                                                int i89 = zziVarZzl.zzf;
                                                                int i90 = zziVarZzl.zzg;
                                                                int i91 = zziVarZzl.zzb;
                                                                str16 = strZzd;
                                                                i45 = i89;
                                                                i47 = zziVarZzl.zzc;
                                                                str7 = "video/apv";
                                                                zzgmVar2 = zzgmVar;
                                                                iZzc = zziVarZzl.zzd;
                                                                listZzj = zzgwmVarZzj2;
                                                                i46 = i90;
                                                                i53 = i91;
                                                            } else if (iZzB10 == 1668246642 && i53 == -1) {
                                                                if (iZzc == -1) {
                                                                    int iZzB14 = zzetVar.zzB();
                                                                    if (iZzB14 == 1852009592 || iZzB14 == 1852009571) {
                                                                        int iZzt5 = zzetVar.zzt();
                                                                        int iZzt6 = zzetVar.zzt();
                                                                        zzetVar.zzk(2);
                                                                        int i92 = 19;
                                                                        if (i19 == 19) {
                                                                            boolean z13 = (zzetVar.zzs() & 128) != 0;
                                                                            int iZzb2 = zzi.zzb(iZzt5);
                                                                            int i93 = true == z13 ? 2 : 1;
                                                                            i19 = i92;
                                                                            i47 = i93;
                                                                            zzgmVar2 = zzgmVar;
                                                                            i46 = i23;
                                                                            iZzc = zzi.zzc(iZzt6);
                                                                            i53 = iZzb2;
                                                                            i45 = i21;
                                                                        } else {
                                                                            i92 = i19;
                                                                        }
                                                                        int iZzb22 = zzi.zzb(iZzt5);
                                                                        if (true == z13) {
                                                                        }
                                                                        i19 = i92;
                                                                        i47 = i93;
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        iZzc = zzi.zzc(iZzt6);
                                                                        i53 = iZzb22;
                                                                        i45 = i21;
                                                                    } else {
                                                                        zzeg.zzc("BoxParsers", "Unsupported color type: ".concat(zzfz.zze(iZzB14)));
                                                                        i53 = -1;
                                                                        iZzc = -1;
                                                                        zzgmVar2 = zzgmVar;
                                                                        i46 = i23;
                                                                        i45 = i21;
                                                                        i47 = i24;
                                                                    }
                                                                } else {
                                                                    i53 = -1;
                                                                }
                                                            }
                                                            zzgmVar2 = zzgmVar;
                                                            i46 = i23;
                                                            i45 = i21;
                                                            i47 = i24;
                                                        }
                                                        zzgmVar2 = zzgmVar;
                                                        i46 = i23;
                                                        i45 = i21;
                                                        i47 = i24;
                                                    }
                                                    i43 = i18 + i19;
                                                    i37 = i20;
                                                    str15 = str7;
                                                    i13 = i22;
                                                    zzalfVar4 = zzalfVar2;
                                                    str13 = str8;
                                                }
                                                int i94 = i45;
                                                String str21 = str15;
                                                i15 = i37;
                                                zzalf zzalfVar6 = zzalfVar4;
                                                int i95 = i46;
                                                int i96 = i47;
                                                c = 2;
                                                if (zzfuVarZza != null) {
                                                    str4 = zzfuVarZza.zza;
                                                    str5 = "video/dolby-vision";
                                                } else {
                                                    str4 = str16;
                                                    str5 = str21;
                                                }
                                                if (str5 == null) {
                                                    str6 = str14;
                                                    i17 = i44;
                                                    i16 = i39;
                                                    zzalfVar = zzalfVar6;
                                                } else {
                                                    zzt zztVar = new zzt();
                                                    i16 = i39;
                                                    zztVar.zzb(i16);
                                                    zztVar.zzo(str5);
                                                    zztVar.zzk(str4);
                                                    zztVar.zzv(iZzt3);
                                                    zztVar.zzw(iZzt4);
                                                    zztVar.zzx(i52);
                                                    zztVar.zzy(i51);
                                                    zztVar.zzB(fZzH);
                                                    i17 = i44;
                                                    zztVar.zzA(i17);
                                                    zztVar.zzC(bArrCopyOfRange);
                                                    zztVar.zzD(i48);
                                                    zztVar.zzr(listZzj);
                                                    zztVar.zzq(i50);
                                                    zztVar.zzF(i49);
                                                    zztVar.zzs(zzqVar3);
                                                    str6 = str14;
                                                    zztVar.zze(str6);
                                                    zzh zzhVar = new zzh();
                                                    zzhVar.zza(i53);
                                                    zzhVar.zzb(i96);
                                                    zzhVar.zzc(iZzc);
                                                    zzhVar.zzd(byteBufferZzm != null ? byteBufferZzm.array() : null);
                                                    zzhVar.zze(i94);
                                                    zzhVar.zzf(i95);
                                                    zztVar.zzE(zzhVar.zzg());
                                                    if (zzakyVarZzq != null) {
                                                        zztVar.zzi(zzhah.zzb(zzakyVarZzq.zza()));
                                                        zztVar.zzj(zzhah.zzb(zzakyVarZzq.zzb()));
                                                    } else if (zzalaVar != null) {
                                                        zztVar.zzi(zzhah.zzb(zzalaVar.zzc()));
                                                        zztVar.zzj(zzhah.zzb(zzalaVar.zzd()));
                                                    }
                                                    zzalfVar = zzalfVar6;
                                                    zzalfVar.zzb = zztVar.zzO();
                                                }
                                            } else if (iZzB8 == 1836069985 || iZzB8 == 1701733217 || iZzB8 == 1633889587 || iZzB8 == 1700998451 || iZzB8 == 1633889588 || iZzB8 == 1835823201 || iZzB8 == 1685353315 || iZzB8 == 1685353317 || iZzB8 == 1685353320 || iZzB8 == 1685353324 || iZzB8 == 1685353336 || iZzB8 == 1935764850 || iZzB8 == 1935767394 || iZzB8 == 1819304813 || iZzB8 == 1936684916 || iZzB8 == 1953984371 || iZzB8 == 778924082 || iZzB8 == 778924083 || iZzB8 == 1835557169 || iZzB8 == 1835560241 || iZzB8 == 1634492771 || iZzB8 == 1634492791 || iZzB8 == 1970037111 || iZzB8 == 1332770163 || iZzB8 == 1716281667 || iZzB8 == 1767992678 || iZzB8 == 1768973165 || iZzB8 == 1718641517) {
                                                int i97 = iZzB;
                                                s = sZzv2;
                                                i11 = iZzB6;
                                                zzalf zzalfVar7 = zzalfVar3;
                                                s2 = sZzv;
                                                i12 = i36;
                                                j5 = j9;
                                                String str22 = strZzc;
                                                int i98 = i10;
                                                zzo(zzetVar4, iZzB8, i98, iZzB7, i97, str22, z2, zzqVar, zzalfVar7, i35);
                                                zzetVar = zzetVar4;
                                                i16 = i97;
                                                str6 = str22;
                                                zzalfVar = zzalfVar7;
                                                str2 = str;
                                                i14 = i98;
                                                i15 = iZzB7;
                                                i35 = i35;
                                                arrayList2 = arrayList4;
                                                i17 = i4;
                                                j6 = j4;
                                                c = 2;
                                            } else {
                                                if (iZzB8 == 1414810956 || iZzB8 == 1954034535 || iZzB8 == 2004251764 || iZzB8 == 1937010800 || iZzB8 == 1664495672 || iZzB8 == 1836070003) {
                                                    zzetVar4.zzh(i10 + 16);
                                                    if (iZzB8 == 1414810956) {
                                                        str12 = "application/ttml+xml";
                                                    } else {
                                                        if (iZzB8 == 1954034535) {
                                                            int i99 = iZzB7 - 16;
                                                            byte[] bArr3 = new byte[i99];
                                                            zzetVar4.zzm(bArr3, 0, i99);
                                                            zzgwmVarZzj = zzgwm.zzj(bArr3);
                                                            str11 = "application/x-quicktime-tx3g";
                                                        } else if (iZzB8 == 2004251764) {
                                                            str12 = "application/x-mp4-vtt";
                                                        } else if (iZzB8 == 1937010800) {
                                                            str12 = "application/ttml+xml";
                                                            s = sZzv2;
                                                            j7 = 0;
                                                            zzgwmVar = null;
                                                            if (str12 != null) {
                                                                zzt zztVar2 = new zzt();
                                                                zztVar2.zzb(iZzB);
                                                                zztVar2.zzo(str12);
                                                                zztVar2.zze(strZzc);
                                                                zztVar2.zzt(j7);
                                                                zztVar2.zzr(zzgwmVar);
                                                                zzalfVar3.zzb = zztVar2.zzO();
                                                            }
                                                            str2 = str;
                                                            zzetVar = zzetVar4;
                                                            str6 = strZzc;
                                                            i11 = iZzB6;
                                                            zzalfVar = zzalfVar3;
                                                            i17 = i4;
                                                            s2 = sZzv;
                                                            j6 = j4;
                                                            c = c6;
                                                            i15 = iZzB7;
                                                            i14 = i10;
                                                            i12 = i36;
                                                            j5 = j9;
                                                            i16 = iZzB;
                                                            arrayList2 = arrayList4;
                                                        } else if (iZzB8 == 1664495672) {
                                                            zzalfVar3.zzd = i2;
                                                            str12 = "application/x-mp4-cea-608";
                                                        } else {
                                                            int iZzg8 = zzetVar4.zzg();
                                                            zzetVar4.zzk(4);
                                                            if (zzetVar4.zzB() == 1702061171) {
                                                                zzala zzalaVarZzp2 = zzp(zzetVar4, iZzg8);
                                                                if (zzalaVarZzp2.zzb() != null && zzalaVarZzp2.zzb().length == 64) {
                                                                    String strZzk = zzk(zzalaVarZzp2.zzb(), sZzv, sZzv2);
                                                                    String str23 = zzfl.zza;
                                                                    zzgwmVarZzj = zzgwm.zzj(strZzk.getBytes(StandardCharsets.UTF_8));
                                                                    str10 = "application/vobsub";
                                                                }
                                                            } else {
                                                                zzgwmVarZzj = null;
                                                                str10 = null;
                                                            }
                                                            str11 = str10;
                                                        }
                                                        zzgwmVar = zzgwmVarZzj;
                                                        str12 = str11;
                                                        s = sZzv2;
                                                        j7 = Long.MAX_VALUE;
                                                        if (str12 != null) {
                                                        }
                                                        str2 = str;
                                                        zzetVar = zzetVar4;
                                                        str6 = strZzc;
                                                        i11 = iZzB6;
                                                        zzalfVar = zzalfVar3;
                                                        i17 = i4;
                                                        s2 = sZzv;
                                                        j6 = j4;
                                                        c = c6;
                                                        i15 = iZzB7;
                                                        i14 = i10;
                                                        i12 = i36;
                                                        j5 = j9;
                                                        i16 = iZzB;
                                                        arrayList2 = arrayList4;
                                                    }
                                                    s = sZzv2;
                                                    j7 = Long.MAX_VALUE;
                                                    zzgwmVar = null;
                                                    if (str12 != null) {
                                                    }
                                                    str2 = str;
                                                    zzetVar = zzetVar4;
                                                    str6 = strZzc;
                                                    i11 = iZzB6;
                                                    zzalfVar = zzalfVar3;
                                                    i17 = i4;
                                                    s2 = sZzv;
                                                    j6 = j4;
                                                    c = c6;
                                                    i15 = iZzB7;
                                                    i14 = i10;
                                                    i12 = i36;
                                                    j5 = j9;
                                                    i16 = iZzB;
                                                    arrayList2 = arrayList4;
                                                } else if (iZzB8 == 1835365492) {
                                                    zzetVar4.zzh(i10 + 16);
                                                    char c8 = c2;
                                                    zzetVar4.zzM(c8);
                                                    String strZzM = zzetVar4.zzM(c8);
                                                    if (strZzM != null) {
                                                        zzt zztVar3 = new zzt();
                                                        zztVar3.zzb(iZzB);
                                                        zztVar3.zzo(strZzM);
                                                        zzalfVar3.zzb = zztVar3.zzO();
                                                    }
                                                } else if (iZzB8 == 1667329389) {
                                                    zzt zztVar4 = new zzt();
                                                    zztVar4.zzb(iZzB);
                                                    zztVar4.zzo("application/x-camera-motion");
                                                    zzalfVar3.zzb = zztVar4.zzO();
                                                }
                                                str2 = str;
                                                zzetVar = zzetVar4;
                                                str6 = strZzc;
                                                s = sZzv2;
                                                i11 = iZzB6;
                                                zzalfVar = zzalfVar3;
                                                i17 = i4;
                                                s2 = sZzv;
                                                j6 = j4;
                                                c = c6;
                                                i15 = iZzB7;
                                                i14 = i10;
                                                i12 = i36;
                                                j5 = j9;
                                                i16 = iZzB;
                                                arrayList2 = arrayList4;
                                            }
                                            zzetVar.zzh(i14 + i15);
                                            i4 = i17;
                                            zzetVar4 = zzetVar;
                                            i34 = i35 + 1;
                                            strZzc = str6;
                                            zzalfVar3 = zzalfVar;
                                            c6 = c;
                                            iZzB = i16;
                                            sZzv2 = s;
                                            iZzB6 = i11;
                                            str = str2;
                                            arrayList4 = arrayList2;
                                            sZzv = s2;
                                            j4 = j6;
                                            iZzt = i12;
                                            jZzv2 = j5;
                                            i2 = 1;
                                            c2 = 0;
                                        }
                                        String str24 = str;
                                        int i100 = iZzB;
                                        int i101 = iZzt;
                                        long j10 = jZzv2;
                                        zzalf zzalfVar8 = zzalfVar3;
                                        arrayList = arrayList4;
                                        long j11 = j4;
                                        if (z) {
                                            zzfxVar3 = zzfxVar2;
                                        } else {
                                            zzfxVar3 = zzfxVar2;
                                            zzfx zzfxVarZzd4 = zzfxVar3.zzd(1701082227);
                                            if (zzfxVarZzd4 != null && (pairZzn = zzn(zzfxVarZzd4)) != null) {
                                                long[] jArr3 = (long[]) pairZzn.first;
                                                jArr2 = (long[]) pairZzn.second;
                                                jArr = jArr3;
                                            }
                                            zzvVarZzO = zzalfVar8.zzb;
                                            if (zzvVarZzO != null) {
                                                zzgtaVar2 = zzgtaVar;
                                                zzamiVar = null;
                                            } else {
                                                if (i101 != 0) {
                                                    zzfw zzfwVar = new zzfw(i101);
                                                    zzt zztVarZza = zzvVarZzO.zza();
                                                    zzap zzapVar = zzvVarZzO.zzl;
                                                    zztVarZza.zzl(zzapVar != null ? zzapVar.zzg(zzfwVar) : new zzap(-9223372036854775807L, zzfwVar));
                                                    zzvVarZzO = zztVarZza.zzO();
                                                }
                                                zzami zzamiVar3 = new zzami(i100, i33, zzalc.zza(j11, j10, str24), j3, jZzv, zzalc.zzb(j11, j10, str24), zzvVarZzO, zzalfVar8.zzd, zzalfVar8.zza, zzalfVar8.zzc, jArr, jArr2);
                                                zzgtaVar2 = zzgtaVar;
                                                zzamiVar = zzamiVar3;
                                            }
                                            zzamiVar2 = (zzami) zzgtaVar2.apply(zzamiVar);
                                            if (zzamiVar2 != null) {
                                                zzfx zzfxVarZzd5 = zzfxVar3.zzd(1835297121);
                                                zzfxVarZzd5.getClass();
                                                zzfx zzfxVarZzd6 = zzfxVarZzd5.zzd(1835626086);
                                                zzfxVarZzd6.getClass();
                                                zzfx zzfxVarZzd7 = zzfxVarZzd6.zzd(1937007212);
                                                zzfxVarZzd7.getClass();
                                                zzaml zzamlVarZzg = zzg(zzamiVar2, zzfxVarZzd7, zzagrVar, false);
                                                arrayList3 = arrayList;
                                                arrayList3.add(zzamlVarZzg);
                                            } else {
                                                arrayList3 = arrayList;
                                            }
                                        }
                                        jArr = null;
                                        jArr2 = null;
                                        zzvVarZzO = zzalfVar8.zzb;
                                        if (zzvVarZzO != null) {
                                        }
                                        zzamiVar2 = (zzami) zzgtaVar2.apply(zzamiVar);
                                        if (zzamiVar2 != null) {
                                        }
                                    }
                                }
                                iZzB3 = -65536;
                            }
                            i2 = 1;
                            i3 = 0;
                        } else {
                            int i102 = iZzB2;
                            i2 = 1;
                            i3 = i102;
                        }
                        i4 = ((i3 != -65536 || i3 == 65536) && iZzB3 == 0 && iZzB4 == 0 && iZzB5 == -65536) ? 180 : 0;
                        zzetVar2.zzk(16);
                        short sZzv11 = zzetVar2.zzv();
                        zzetVar2.zzk(2);
                        short sZzv22 = zzetVar2.zzv();
                        if (j == -9223372036854775807L) {
                        }
                        long j82 = zzd(zzfyVarZzc2.zza).zzc;
                        if (j2 == -9223372036854775807L) {
                        }
                        zzfx zzfxVarZzd22 = zzfxVarZzd.zzd(1835626086);
                        zzfxVarZzd22.getClass();
                        zzfx zzfxVarZzd32 = zzfxVarZzd22.zzd(1937007212);
                        zzfxVarZzd32.getClass();
                        zzfy zzfyVarZzc52 = zzfxVarZzd.zzc(1835296868);
                        zzfyVarZzc52.getClass();
                        zzet zzetVar32 = zzfyVarZzc52.zza;
                        i6 = 8;
                        zzetVar32.zzh(8);
                        iZza = zza(zzetVar32.zzB());
                        zzetVar32.zzk(iZza == 0 ? 8 : 16);
                        long jZzz22 = zzetVar32.zzz();
                        int iZzg22 = zzetVar32.zzg();
                        i7 = 0;
                        while (true) {
                            if (iZza == 0) {
                            }
                            if (i7 >= i6) {
                            }
                            i7++;
                            zzfxVar5 = zzfxVar5;
                            i6 = 8;
                        }
                        int iZzt22 = zzetVar32.zzt();
                        char c32 = (char) (((iZzt22 >> 10) & 31) + 96);
                        char c42 = (char) (((iZzt22 >> 5) & 31) + 96);
                        char c52 = (char) ((iZzt22 & 31) + 96);
                        char[] cArr2 = new char[3];
                        cArr2[0] = c32;
                        cArr2[i2] = c42;
                        char c62 = 2;
                        cArr2[2] = c52;
                        i9 = 0;
                        while (i9 < i8) {
                        }
                        str = new String(cArr2);
                        zzfyVarZzc = zzfxVarZzd32.zzc(1937011556);
                        if (zzfyVarZzc == null) {
                        }
                    } else {
                        if (iZzB3 == 65536) {
                            if (iZzB4 != -65536) {
                                if (iZzB4 == 65536) {
                                    z11 = iZzB5 != 0;
                                    iZzB4 = 65536;
                                }
                                iZzB3 = 65536;
                            } else {
                                z11 = iZzB5 != 0;
                            }
                            if (true != z11) {
                                i5 = 90;
                                i4 = i5;
                                i2 = 1;
                                zzetVar2.zzk(16);
                                short sZzv112 = zzetVar2.zzv();
                                zzetVar2.zzk(2);
                                short sZzv222 = zzetVar2.zzv();
                                if (j == -9223372036854775807L) {
                                }
                                long j822 = zzd(zzfyVarZzc2.zza).zzc;
                                if (j2 == -9223372036854775807L) {
                                }
                                zzfx zzfxVarZzd222 = zzfxVarZzd.zzd(1835626086);
                                zzfxVarZzd222.getClass();
                                zzfx zzfxVarZzd322 = zzfxVarZzd222.zzd(1937007212);
                                zzfxVarZzd322.getClass();
                                zzfy zzfyVarZzc522 = zzfxVarZzd.zzc(1835296868);
                                zzfyVarZzc522.getClass();
                                zzet zzetVar322 = zzfyVarZzc522.zza;
                                i6 = 8;
                                zzetVar322.zzh(8);
                                iZza = zza(zzetVar322.zzB());
                                zzetVar322.zzk(iZza == 0 ? 8 : 16);
                                long jZzz222 = zzetVar322.zzz();
                                int iZzg222 = zzetVar322.zzg();
                                i7 = 0;
                                while (true) {
                                    if (iZza == 0) {
                                    }
                                    if (i7 >= i6) {
                                    }
                                    i7++;
                                    zzfxVar5 = zzfxVar5;
                                    i6 = 8;
                                }
                                int iZzt222 = zzetVar322.zzt();
                                char c322 = (char) (((iZzt222 >> 10) & 31) + 96);
                                char c422 = (char) (((iZzt222 >> 5) & 31) + 96);
                                char c522 = (char) ((iZzt222 & 31) + 96);
                                char[] cArr22 = new char[3];
                                cArr22[0] = c322;
                                cArr22[i2] = c422;
                                char c622 = 2;
                                cArr22[2] = c522;
                                i9 = 0;
                                while (i9 < i8) {
                                }
                                str = new String(cArr22);
                                zzfyVarZzc = zzfxVarZzd322.zzc(1937011556);
                                if (zzfyVarZzc == null) {
                                }
                            }
                            iZzB3 = 65536;
                        }
                        iZzB2 = 0;
                        if (iZzB2 != 0) {
                        }
                        if (i3 != -65536) {
                            zzetVar2.zzk(16);
                            short sZzv1122 = zzetVar2.zzv();
                            zzetVar2.zzk(2);
                            short sZzv2222 = zzetVar2.zzv();
                            if (j == -9223372036854775807L) {
                            }
                            long j8222 = zzd(zzfyVarZzc2.zza).zzc;
                            if (j2 == -9223372036854775807L) {
                            }
                            zzfx zzfxVarZzd2222 = zzfxVarZzd.zzd(1835626086);
                            zzfxVarZzd2222.getClass();
                            zzfx zzfxVarZzd3222 = zzfxVarZzd2222.zzd(1937007212);
                            zzfxVarZzd3222.getClass();
                            zzfy zzfyVarZzc5222 = zzfxVarZzd.zzc(1835296868);
                            zzfyVarZzc5222.getClass();
                            zzet zzetVar3222 = zzfyVarZzc5222.zza;
                            i6 = 8;
                            zzetVar3222.zzh(8);
                            iZza = zza(zzetVar3222.zzB());
                            zzetVar3222.zzk(iZza == 0 ? 8 : 16);
                            long jZzz2222 = zzetVar3222.zzz();
                            int iZzg2222 = zzetVar3222.zzg();
                            i7 = 0;
                            while (true) {
                                if (iZza == 0) {
                                }
                                if (i7 >= i6) {
                                }
                                i7++;
                                zzfxVar5 = zzfxVar5;
                                i6 = 8;
                            }
                            int iZzt2222 = zzetVar3222.zzt();
                            char c3222 = (char) (((iZzt2222 >> 10) & 31) + 96);
                            char c4222 = (char) (((iZzt2222 >> 5) & 31) + 96);
                            char c5222 = (char) ((iZzt2222 & 31) + 96);
                            char[] cArr222 = new char[3];
                            cArr222[0] = c3222;
                            cArr222[i2] = c4222;
                            char c6222 = 2;
                            cArr222[2] = c5222;
                            i9 = 0;
                            while (i9 < i8) {
                            }
                            str = new String(cArr222);
                            zzfyVarZzc = zzfxVarZzd3222.zzc(1937011556);
                            if (zzfyVarZzc == null) {
                            }
                        } else {
                            zzetVar2.zzk(16);
                            short sZzv11222 = zzetVar2.zzv();
                            zzetVar2.zzk(2);
                            short sZzv22222 = zzetVar2.zzv();
                            if (j == -9223372036854775807L) {
                            }
                            long j82222 = zzd(zzfyVarZzc2.zza).zzc;
                            if (j2 == -9223372036854775807L) {
                            }
                            zzfx zzfxVarZzd22222 = zzfxVarZzd.zzd(1835626086);
                            zzfxVarZzd22222.getClass();
                            zzfx zzfxVarZzd32222 = zzfxVarZzd22222.zzd(1937007212);
                            zzfxVarZzd32222.getClass();
                            zzfy zzfyVarZzc52222 = zzfxVarZzd.zzc(1835296868);
                            zzfyVarZzc52222.getClass();
                            zzet zzetVar32222 = zzfyVarZzc52222.zza;
                            i6 = 8;
                            zzetVar32222.zzh(8);
                            iZza = zza(zzetVar32222.zzB());
                            zzetVar32222.zzk(iZza == 0 ? 8 : 16);
                            long jZzz22222 = zzetVar32222.zzz();
                            int iZzg22222 = zzetVar32222.zzg();
                            i7 = 0;
                            while (true) {
                                if (iZza == 0) {
                                }
                                if (i7 >= i6) {
                                }
                                i7++;
                                zzfxVar5 = zzfxVar5;
                                i6 = 8;
                            }
                            int iZzt22222 = zzetVar32222.zzt();
                            char c32222 = (char) (((iZzt22222 >> 10) & 31) + 96);
                            char c42222 = (char) (((iZzt22222 >> 5) & 31) + 96);
                            char c52222 = (char) ((iZzt22222 & 31) + 96);
                            char[] cArr2222 = new char[3];
                            cArr2222[0] = c32222;
                            cArr2222[i2] = c42222;
                            char c62222 = 2;
                            cArr2222[2] = c52222;
                            i9 = 0;
                            while (i9 < i8) {
                            }
                            str = new String(cArr2222);
                            zzfyVarZzc = zzfxVarZzd32222.zzc(1937011556);
                            if (zzfyVarZzc == null) {
                            }
                        }
                    }
                    i28 = i + 1;
                    zzfxVar4 = zzfxVar;
                    arrayList4 = arrayList3;
                }
                zzamiVar = null;
                zzamiVar2 = (zzami) zzgtaVar2.apply(zzamiVar);
                if (zzamiVar2 != null) {
                }
            }
            i28 = i + 1;
            zzfxVar4 = zzfxVar;
            arrayList4 = arrayList3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzap zzc(zzfy zzfyVar) {
        int iZzF;
        zzet zzetVar = zzfyVar.zza;
        zzetVar.zzh(8);
        zzap zzapVar = new zzap(-9223372036854775807L, new zzao[0]);
        while (zzetVar.zzd() >= 8) {
            int iZzg = zzetVar.zzg();
            int iZzB = zzetVar.zzB() + iZzg;
            int iZzB2 = zzetVar.zzB();
            zzap zzapVar2 = null;
            if (iZzB2 == 1835365473) {
                zzetVar.zzh(iZzg);
                zzetVar.zzk(8);
                zzf(zzetVar);
                while (true) {
                    if (zzetVar.zzg() >= iZzB) {
                        break;
                    }
                    int iZzg2 = zzetVar.zzg();
                    int iZzB3 = zzetVar.zzB() + iZzg2;
                    if (zzetVar.zzB() == 1768715124) {
                        zzetVar.zzh(iZzg2);
                        zzetVar.zzk(8);
                        ArrayList arrayList = new ArrayList();
                        while (zzetVar.zzg() < iZzB3) {
                            zzao zzaoVarZzc = zzalt.zzc(zzetVar);
                            if (zzaoVarZzc != null) {
                                arrayList.add(zzaoVarZzc);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            zzapVar2 = new zzap(arrayList);
                        }
                    } else {
                        zzetVar.zzh(iZzB3);
                    }
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == 1936553057) {
                zzetVar.zzh(iZzg);
                zzetVar.zzk(12);
                while (true) {
                    if (zzetVar.zzg() >= iZzB) {
                        break;
                    }
                    int iZzg3 = zzetVar.zzg();
                    int iZzB4 = zzetVar.zzB();
                    if (zzetVar.zzB() != 1935766900) {
                        zzetVar.zzh(iZzg3 + iZzB4);
                    } else if (iZzB4 >= 16) {
                        zzetVar.zzk(4);
                        int i = -1;
                        int i2 = 0;
                        for (int i3 = 0; i3 < 2; i3++) {
                            int iZzs = zzetVar.zzs();
                            int iZzs2 = zzetVar.zzs();
                            if (iZzs == 0) {
                                i = iZzs2;
                            } else if (iZzs == 1) {
                                i2 = iZzs2;
                            }
                        }
                        if (i == 12) {
                            iZzF = 240;
                        } else if (i == 13) {
                            iZzF = 120;
                        } else if (i == 21 && zzetVar.zzd() >= 8 && zzetVar.zzg() + 8 <= iZzB) {
                            iZzF = (zzetVar.zzB() < 12 || zzetVar.zzB() != 1936877170) ? -2147483647 : zzetVar.zzF();
                        }
                        if (iZzF != -2147483647) {
                            zzapVar2 = new zzap(-9223372036854775807L, new zzajx(iZzF, i2));
                        }
                    }
                }
                zzapVar = zzapVar.zzf(zzapVar2);
            } else if (iZzB2 == -1451722374) {
                zzapVar = zzapVar.zzf(zzi(zzetVar));
            } else if (iZzB2 == 1667788908) {
                zzapVar = zzapVar.zzf(zzh(zzetVar));
            }
            zzetVar.zzh(iZzB);
        }
        return zzapVar;
    }

    public static zzgb zzd(zzet zzetVar) {
        long jZzD;
        long jZzD2;
        zzetVar.zzh(8);
        if (zza(zzetVar.zzB()) == 0) {
            jZzD = zzetVar.zzz();
            jZzD2 = zzetVar.zzz();
        } else {
            jZzD = zzetVar.zzD();
            jZzD2 = zzetVar.zzD();
        }
        return new zzgb(jZzD, jZzD2, zzetVar.zzz());
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        r8 = r12.zzB();
        r10 = r12.zzB();
        r9 = r9 - 16;
        r11 = new byte[r9];
        r12.zzm(r11, 0, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0098, code lost:
    
        r9 = new com.google.android.gms.internal.ads.zzfv(r7, r11, r10, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009e, code lost:
    
        java.lang.String.valueOf(r7);
        com.google.android.gms.internal.ads.zzeg.zzc("MetadataUtil", "Failed to parse metadata entry with key: ".concat(java.lang.String.valueOf(r7)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b6, code lost:
    
        r9 = null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzap zze(zzfx zzfxVar) {
        zzfv zzfvVar;
        zzfy zzfyVarZzc = zzfxVar.zzc(1751411826);
        zzfy zzfyVarZzc2 = zzfxVar.zzc(1801812339);
        zzfy zzfyVarZzc3 = zzfxVar.zzc(1768715124);
        if (zzfyVarZzc != null && zzfyVarZzc2 != null && zzfyVarZzc3 != null && zzj(zzfyVarZzc.zza) == 1835299937) {
            zzet zzetVar = zzfyVarZzc2.zza;
            zzetVar.zzh(12);
            int iZzB = zzetVar.zzB();
            String[] strArr = new String[iZzB];
            for (int i = 0; i < iZzB; i++) {
                int iZzB2 = zzetVar.zzB();
                zzetVar.zzk(4);
                strArr[i] = zzetVar.zzK(iZzB2 - 8, StandardCharsets.UTF_8);
            }
            zzet zzetVar2 = zzfyVarZzc3.zza;
            zzetVar2.zzh(8);
            ArrayList arrayList = new ArrayList();
            while (zzetVar2.zzd() > 8) {
                int iZzg = zzetVar2.zzg() + zzetVar2.zzB();
                int iZzB3 = zzetVar2.zzB() - 1;
                if (iZzB3 < 0 || iZzB3 >= iZzB) {
                    StringBuilder sb = new StringBuilder(String.valueOf(iZzB3).length() + 41);
                    sb.append("Skipped metadata with unknown key index: ");
                    sb.append(iZzB3);
                    zzeg.zzc("BoxParsers", sb.toString());
                } else {
                    String str = strArr[iZzB3];
                    while (true) {
                        int iZzg2 = zzetVar2.zzg();
                        if (iZzg2 >= iZzg) {
                            break;
                        }
                        int iZzB4 = zzetVar2.zzB();
                        if (zzetVar2.zzB() == 1684108385) {
                            break;
                        }
                        zzetVar2.zzh(iZzg2 + iZzB4);
                    }
                    if (zzfvVar != null) {
                        arrayList.add(zzfvVar);
                    }
                }
                zzetVar2.zzh(iZzg);
            }
            if (!arrayList.isEmpty()) {
                return new zzap(arrayList);
            }
        }
        return null;
    }

    public static void zzf(zzet zzetVar) {
        int iZzg = zzetVar.zzg();
        zzetVar.zzk(4);
        if (zzetVar.zzB() != 1751411826) {
            iZzg += 4;
        }
        zzetVar.zzh(iZzg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x03a1  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01eb  */
    /* JADX WARN: Type inference failed for: r15v10 */
    /* JADX WARN: Type inference failed for: r15v18 */
    /* JADX WARN: Type inference failed for: r15v19 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r15v9 */
    /* JADX WARN: Type inference failed for: r23v32 */
    /* JADX WARN: Type inference failed for: r23v33 */
    /* JADX WARN: Type inference failed for: r23v34 */
    /* JADX WARN: Type inference failed for: r23v7 */
    /* JADX WARN: Type inference failed for: r23v8 */
    /* JADX WARN: Type inference failed for: r23v9 */
    /* JADX WARN: Type inference failed for: r29v2, types: [int[], java.lang.Object] */
    /* JADX WARN: Type inference failed for: r29v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r31v0 */
    /* JADX WARN: Type inference failed for: r31v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r31v2 */
    /* JADX WARN: Type inference failed for: r38v0 */
    /* JADX WARN: Type inference failed for: r38v1 */
    /* JADX WARN: Type inference failed for: r42v0, types: [int[]] */
    /* JADX WARN: Type inference failed for: r42v1 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int[]] */
    /* JADX WARN: Type inference failed for: r4v75 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzaml zzg(zzami zzamiVar, zzfx zzfxVar, zzagr zzagrVar, boolean z) throws zzat {
        zzald zzalhVar;
        boolean z2;
        int iZzH;
        int iZzH2;
        int i;
        int iZzH3;
        int i2;
        int i3;
        zzv zzvVar;
        long[] jArr;
        ?? CopyOf;
        int i4;
        long[] jArr2;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long j;
        long[] jArr3;
        int i12;
        int[] iArr;
        long j2;
        long j3;
        int i13;
        int i14;
        ?? r23;
        ?? r15;
        long j4;
        long[] jArr4;
        long j5;
        int i15;
        boolean z3;
        long[] jArr5;
        int i16;
        int i17;
        boolean z4;
        int length;
        zzami zzamiVarZzb = zzamiVar;
        zzfy zzfyVarZzc = zzfxVar.zzc(1937011578);
        if (zzfyVarZzc != null) {
            zzalhVar = new zzalg(zzfyVarZzc, zzamiVarZzb.zzg);
        } else {
            zzfy zzfyVarZzc2 = zzfxVar.zzc(1937013298);
            if (zzfyVarZzc2 == null) {
                throw zzat.zzb("Track has no sample table size information", null);
            }
            zzalhVar = new zzalh(zzfyVarZzc2);
        }
        int iZza = zzalhVar.zza();
        if (iZza == 0) {
            return new zzaml(zzamiVarZzb, new long[0], new int[0], 0, new long[0], new int[0], new int[0], false, 0L, 0);
        }
        if (zzamiVarZzb.zzb == 2) {
            long j6 = zzamiVarZzb.zzf;
            if (j6 > 0) {
                zzt zztVarZza = zzamiVarZzb.zzg.zza();
                zztVarZza.zzz(iZza / (j6 / 1000000.0f));
                zzamiVarZzb = zzamiVarZzb.zzb(zztVarZza.zzO());
            }
        }
        zzfy zzfyVarZzc3 = zzfxVar.zzc(1937007471);
        if (zzfyVarZzc3 == null) {
            zzfyVarZzc3 = zzfxVar.zzc(1668232756);
            zzfyVarZzc3.getClass();
            z2 = true;
        } else {
            z2 = false;
        }
        zzfy zzfyVarZzc4 = zzfxVar.zzc(1937011555);
        zzfyVarZzc4.getClass();
        zzet zzetVar = zzfyVarZzc4.zza;
        zzfy zzfyVarZzc5 = zzfxVar.zzc(1937011827);
        zzfyVarZzc5.getClass();
        zzet zzetVar2 = zzfyVarZzc5.zza;
        zzfy zzfyVarZzc6 = zzfxVar.zzc(1937011571);
        zzet zzetVar3 = zzfyVarZzc6 != null ? zzfyVarZzc6.zza : null;
        zzfy zzfyVarZzc7 = zzfxVar.zzc(1668576371);
        zzet zzetVar4 = zzfyVarZzc7 != null ? zzfyVarZzc7.zza : null;
        zzakz zzakzVar = new zzakz(zzetVar, zzfyVarZzc3.zza, z2);
        zzetVar2.zzh(12);
        int iZzH4 = zzetVar2.zzH() - 1;
        int iZzH5 = zzetVar2.zzH();
        int iZzH6 = zzetVar2.zzH();
        if (zzetVar4 != null) {
            zzetVar4.zzh(12);
            iZzH = zzetVar4.zzH();
        } else {
            iZzH = 0;
        }
        if (zzetVar3 != null) {
            zzetVar3.zzh(12);
            iZzH2 = zzetVar3.zzH();
            if (iZzH2 > 0) {
                iZzH3 = zzetVar3.zzH() - 1;
                i = 0;
            } else {
                i = 0;
                iZzH3 = -1;
                zzetVar3 = null;
            }
        } else {
            iZzH2 = 0;
            i = 0;
            iZzH3 = -1;
        }
        int iZzb = zzalhVar.zzb();
        zzv zzvVar2 = zzamiVarZzb.zzg;
        if (iZzb != -1) {
            String str = zzvVar2.zzp;
            i2 = 1;
            if (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iZzH4 == 0) {
                if (iZzH == 0 && iZzH2 == 0) {
                    iZzH4 = i;
                    i3 = 1;
                } else {
                    i3 = i;
                    iZzH4 = i3;
                }
            }
            ArrayList arrayList = new ArrayList();
            ?? r31 = zzetVar3 != null ? i2 : i;
            if (i3 == 0) {
                int i18 = zzakzVar.zza;
                long[] jArr6 = new long[i18];
                int[] iArr2 = new int[i18];
                while (zzakzVar.zza()) {
                    int i19 = zzakzVar.zzb;
                    jArr6[i19] = zzakzVar.zzd;
                    iArr2[i19] = zzakzVar.zzc;
                }
                long j7 = iZzH6;
                int i20 = 8192 / iZzb;
                int i21 = i;
                int i22 = i21;
                while (i21 < i18) {
                    int i23 = iArr2[i21];
                    String str2 = zzfl.zza;
                    i22 += ((i23 + i20) - 1) / i20;
                    i21++;
                }
                jArr = new long[i22];
                int[] iArr3 = new int[i22];
                jArr3 = new long[i22];
                int[] iArr4 = new int[i22];
                int i24 = i;
                int i25 = i24;
                int i26 = i25;
                int i27 = i26;
                int i28 = i27;
                while (i24 < i18) {
                    int i29 = iArr2[i24];
                    long j8 = jArr6[i24];
                    int i30 = i28;
                    int i31 = i18;
                    int iMax = i27;
                    int i32 = i30;
                    int i33 = i24;
                    int i34 = i29;
                    while (i34 > 0) {
                        int iMin = Math.min(i20, i34);
                        jArr[i32] = j8;
                        int i35 = i34;
                        int i36 = iZzb * iMin;
                        iArr3[i32] = i36;
                        int i37 = i26 + i36;
                        iMax = Math.max(iMax, i36);
                        long j9 = j7;
                        jArr3[i32] = j9 * ((long) i25);
                        iArr4[i32] = i2;
                        j8 += (long) iArr3[i32];
                        i25 += iMin;
                        i34 = i35 - iMin;
                        i32++;
                        i26 = i37;
                        j7 = j9;
                    }
                    long j10 = j7;
                    i24 = i33 + 1;
                    int i38 = i32;
                    i27 = iMax;
                    i18 = i31;
                    i28 = i38;
                    j7 = j10;
                }
                j3 = i26;
                j2 = j7 * ((long) i25);
                zzvVar = zzvVar2;
                i12 = i22;
                iArr = iArr3;
                i13 = i27;
                r15 = iArr4;
            } else {
                long[] jArr7 = new long[iZza];
                int[] iArr5 = new int[iZza];
                zzet zzetVar5 = zzetVar4;
                long[] jArrCopyOf = new long[iZza];
                int i39 = iZzH2;
                int i40 = iZzH3;
                zzald zzaldVar = zzalhVar;
                int iZzH7 = i40;
                zzvVar = zzvVar2;
                int i41 = iZzH;
                int i42 = iZzH4;
                long j11 = 0;
                long j12 = 0;
                long j13 = 0;
                int i43 = i;
                int i44 = i43;
                int i45 = i44;
                int iZzH8 = i45;
                int iZzB = iZzH6;
                int iZzB2 = iZzH8;
                ?? r4 = new int[iZza];
                while (true) {
                    if (i43 >= iZza) {
                        jArr = jArr7;
                        CopyOf = r4;
                        break;
                    }
                    long j14 = j11;
                    ?? r232 = i2;
                    while (true) {
                        if (i45 != 0) {
                            i14 = i45;
                            r23 = r232;
                            break;
                        }
                        boolean zZza = zzakzVar.zza();
                        if (!zZza) {
                            i14 = i;
                            r23 = zZza;
                            break;
                        }
                        j14 = zzakzVar.zzd;
                        i45 = zzakzVar.zzc;
                        iZza = iZza;
                        r232 = zZza;
                    }
                    int i46 = iZza;
                    if (r23 == 0) {
                        zzeg.zzc("BoxParsers", "Unexpected end of chunk data");
                        long[] jArrCopyOf2 = Arrays.copyOf(jArr7, i43);
                        int[] iArrCopyOf = Arrays.copyOf(iArr5, i43);
                        jArrCopyOf = Arrays.copyOf(jArrCopyOf, i43);
                        jArr = jArrCopyOf2;
                        iArr5 = iArrCopyOf;
                        CopyOf = Arrays.copyOf((int[]) r4, i43);
                        iZza = i43;
                        break;
                    }
                    if (zzetVar5 != null) {
                        while (true) {
                            if (iZzH8 != 0) {
                                break;
                            }
                            if (i41 <= 0) {
                                iZzH8 = i;
                                break;
                            }
                            i41--;
                            iZzH8 = zzetVar5.zzH();
                            iZzB2 = zzetVar5.zzB();
                        }
                        iZzH8--;
                    }
                    int iZzc = zzaldVar.zzc();
                    ?? r38 = r4;
                    long[] jArr8 = jArr7;
                    long j15 = iZzc;
                    j13 += j15;
                    if (iZzc > i44) {
                        i44 = iZzc;
                    }
                    jArr8[i43] = j14;
                    iArr5[i43] = iZzc;
                    int i47 = i14;
                    jArrCopyOf[i43] = j12 + ((long) iZzB2);
                    r38[i43] = r31;
                    if (i43 == iZzH7) {
                        r38[i43] = i2;
                        arrayList.add(Integer.valueOf(i43));
                    }
                    if (zzetVar3 != null && i43 == iZzH7) {
                        int i48 = i39 - 1;
                        if (i48 > 0) {
                            i39 = i48;
                            iZzH7 = zzetVar3.zzH() - 1;
                        } else {
                            i39 = i48;
                        }
                    }
                    j12 += (long) iZzB;
                    iZzH5--;
                    if (iZzH5 == 0) {
                        if (i42 > 0) {
                            i42--;
                            iZzH5 = zzetVar2.zzH();
                            iZzB = zzetVar2.zzB();
                        } else {
                            iZzH5 = i;
                        }
                    }
                    long j16 = j14 + j15;
                    i45 = i47 - 1;
                    i43++;
                    jArr7 = jArr8;
                    r4 = r38;
                    iZza = i46;
                    j11 = j16;
                }
                long j17 = j12 + ((long) iZzB2);
                if (zzetVar5 != null) {
                    while (i41 > 0) {
                        if (zzetVar5.zzH() != 0) {
                            i4 = i;
                            break;
                        }
                        zzetVar5.zzB();
                        i41--;
                    }
                    i4 = i2;
                    if (i39 != 0) {
                        if (iZzH5 != 0) {
                            jArr2 = jArrCopyOf;
                            i5 = i4;
                            i6 = iZza;
                            i7 = iZzH5;
                            i11 = i;
                        } else if (i45 != 0) {
                            jArr2 = jArrCopyOf;
                            i5 = i4;
                            i6 = iZza;
                            i11 = i;
                            i7 = i11;
                        } else if (i42 != 0) {
                            jArr2 = jArrCopyOf;
                            i5 = i4;
                            i6 = iZza;
                            i11 = i;
                            i7 = i11;
                            i8 = i7;
                            i9 = i42;
                            i10 = iZzH8;
                        } else if (iZzH8 != 0) {
                            jArr2 = jArrCopyOf;
                            i5 = i4;
                            i6 = iZza;
                            i11 = i;
                            i7 = i11;
                            i8 = i7;
                            i9 = i8;
                            i10 = iZzH8;
                        } else if (i4 == 0) {
                            jArr2 = jArrCopyOf;
                            i6 = iZza;
                            i5 = i;
                            i11 = i5;
                            i7 = i11;
                            i8 = i7;
                            i9 = i8;
                            i10 = i9;
                        } else {
                            jArr2 = jArrCopyOf;
                            i6 = iZza;
                            j = j17;
                            jArr3 = jArr2;
                            i12 = i6;
                            iArr = iArr5;
                            j2 = j;
                            j3 = j13;
                            i13 = i44;
                            r15 = CopyOf;
                        }
                        i8 = i45;
                        i9 = i42;
                        i10 = iZzH8;
                    } else {
                        jArr2 = jArrCopyOf;
                        i5 = i4;
                        i6 = iZza;
                        i7 = iZzH5;
                        i8 = i45;
                        i9 = i42;
                        i10 = iZzH8;
                        i11 = i39;
                    }
                    int i49 = zzamiVarZzb.zza;
                    int length2 = String.valueOf(i49).length() + 66 + String.valueOf(i11).length() + 35 + String.valueOf(i7).length() + 26 + String.valueOf(i8).length() + 33 + String.valueOf(i9).length() + 36;
                    int length3 = String.valueOf(i10).length();
                    j = j17;
                    String str3 = i2 == i5 ? ", ctts invalid" : "";
                    StringBuilder sb = new StringBuilder(length2 + length3 + str3.length());
                    sb.append("Inconsistent stbl box for track ");
                    sb.append(i49);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i11);
                    sb.append(", remainingSamplesAtTimestampDelta ");
                    sb.append(i7);
                    sb.append(", remainingSamplesInChunk ");
                    sb.append(i8);
                    sb.append(", remainingTimestampDeltaChanges ");
                    sb.append(i9);
                    sb.append(", remainingSamplesAtTimestampOffset ");
                    sb.append(i10);
                    sb.append(str3);
                    zzeg.zzc("BoxParsers", sb.toString());
                    jArr3 = jArr2;
                    i12 = i6;
                    iArr = iArr5;
                    j2 = j;
                    j3 = j13;
                    i13 = i44;
                    r15 = CopyOf;
                } else {
                    i4 = i2;
                    if (i39 != 0) {
                    }
                    int i492 = zzamiVarZzb.zza;
                    int length22 = String.valueOf(i492).length() + 66 + String.valueOf(i11).length() + 35 + String.valueOf(i7).length() + 26 + String.valueOf(i8).length() + 33 + String.valueOf(i9).length() + 36;
                    int length32 = String.valueOf(i10).length();
                    j = j17;
                    if (i2 == i5) {
                    }
                    StringBuilder sb2 = new StringBuilder(length22 + length32 + str3.length());
                    sb2.append("Inconsistent stbl box for track ");
                    sb2.append(i492);
                    sb2.append(": remainingSynchronizationSamples ");
                    sb2.append(i11);
                    sb2.append(", remainingSamplesAtTimestampDelta ");
                    sb2.append(i7);
                    sb2.append(", remainingSamplesInChunk ");
                    sb2.append(i8);
                    sb2.append(", remainingTimestampDeltaChanges ");
                    sb2.append(i9);
                    sb2.append(", remainingSamplesAtTimestampOffset ");
                    sb2.append(i10);
                    sb2.append(str3);
                    zzeg.zzc("BoxParsers", sb2.toString());
                    jArr3 = jArr2;
                    i12 = i6;
                    iArr = iArr5;
                    j2 = j;
                    j3 = j13;
                    i13 = i44;
                    r15 = CopyOf;
                }
            }
            long[] jArr9 = jArr;
            j4 = zzamiVarZzb.zzf;
            if (j4 > 0) {
                long jZzv = zzfl.zzv(j3 * 8, 1000000L, j4, RoundingMode.HALF_DOWN);
                if (jZzv > 0 && jZzv < SieveCacheKt.NodeLinkMask) {
                    zzt zztVarZza2 = zzvVar.zza();
                    zztVarZza2.zzi((int) jZzv);
                    zzamiVarZzb = zzamiVarZzb.zzb(zztVarZza2.zzO());
                }
            }
            long j18 = zzamiVarZzb.zzc;
            long jZzv2 = zzfl.zzv(j2, 1000000L, j18, RoundingMode.DOWN);
            int[] iArrZzf = zzhah.zzf(arrayList);
            jArr4 = zzamiVarZzb.zzi;
            if (jArr4 != null) {
                zzfl.zzw(jArr3, 1000000L, j18);
                return new zzaml(zzamiVarZzb, jArr9, iArr, i13, jArr3, r15, iArrZzf, r31, jZzv2, i12);
            }
            ?? r29 = r15;
            int length4 = jArr4.length;
            if (length4 == 1) {
                if (zzamiVarZzb.zzb != 1 || (length = jArr3.length) < 2) {
                    j5 = j18;
                } else {
                    long[] jArr10 = zzamiVarZzb.zzj;
                    jArr10.getClass();
                    long j19 = jArr10[i];
                    long j20 = jArr4[i];
                    long j21 = zzamiVarZzb.zzd;
                    long jZzv3 = zzfl.zzv(j20, j18, j21, RoundingMode.DOWN) + j19;
                    int i50 = length - 1;
                    int i51 = i;
                    int iMax2 = Math.max(i51, Math.min(4, i50));
                    int iMax3 = Math.max(i51, Math.min(length - 4, i50));
                    if (jArr3[i51] > j19 || j19 >= jArr3[iMax2] || jArr3[iMax3] >= jZzv3 || jZzv3 > 2 + j2) {
                        j5 = j18;
                    } else {
                        long jMax = Math.max(0L, j2 - jZzv3);
                        long j22 = j19 - jArr3[0];
                        long j23 = zzamiVarZzb.zzg.zzI;
                        long jZzv4 = zzfl.zzv(j22, j23, j18, RoundingMode.DOWN);
                        long jZzv5 = zzfl.zzv(jMax, j23, j18, RoundingMode.DOWN);
                        j5 = j18;
                        if (jZzv4 != 0) {
                            if (jZzv4 <= SieveCacheKt.NodeLinkMask && jZzv5 <= SieveCacheKt.NodeLinkMask) {
                                zzagrVar.zza = (int) jZzv4;
                                zzagrVar.zzb = (int) jZzv5;
                                zzfl.zzw(jArr3, 1000000L, j5);
                                return new zzaml(zzamiVarZzb, jArr9, iArr, i13, jArr3, r29, iArrZzf, r31, zzfl.zzv(jArr4[0], 1000000L, j21, RoundingMode.DOWN), i12);
                            }
                        } else if (jZzv5 != 0) {
                            jZzv4 = 0;
                            if (jZzv4 <= SieveCacheKt.NodeLinkMask) {
                                zzagrVar.zza = (int) jZzv4;
                                zzagrVar.zzb = (int) jZzv5;
                                zzfl.zzw(jArr3, 1000000L, j5);
                                return new zzaml(zzamiVarZzb, jArr9, iArr, i13, jArr3, r29, iArrZzf, r31, zzfl.zzv(jArr4[0], 1000000L, j21, RoundingMode.DOWN), i12);
                            }
                        }
                    }
                }
                i15 = 1;
                length4 = 1;
            } else {
                j5 = j18;
                i15 = 1;
            }
            if (length4 == i15 && jArr4[0] == 0) {
                long[] jArr11 = zzamiVarZzb.zzj;
                jArr11.getClass();
                long j24 = jArr11[0];
                int i52 = 0;
                while (i52 < jArr3.length) {
                    long j25 = j5;
                    jArr3[i52] = zzfl.zzv(jArr3[i52] - j24, 1000000L, j25, RoundingMode.DOWN);
                    i52++;
                    j5 = j25;
                }
                return new zzaml(zzamiVarZzb, jArr9, iArr, i13, jArr3, r29, iArrZzf, r31, zzfl.zzv(j2 - j24, 1000000L, j5, RoundingMode.DOWN), i12);
            }
            long j26 = j5;
            int[] iArr6 = iArr;
            int i53 = i12;
            boolean z5 = zzamiVarZzb.zzb == 1;
            long[] jArr12 = zzamiVarZzb.zzj;
            int[] iArr7 = new int[length4];
            int[] iArr8 = new int[length4];
            jArr12.getClass();
            long[] jArr13 = jArr12;
            int i54 = 0;
            int i55 = 0;
            int i56 = 0;
            boolean z6 = false;
            while (i55 < jArr4.length) {
                int[] iArr9 = iArr7;
                long j27 = jArr13[i55];
                if (j27 != -1) {
                    jArr5 = jArr13;
                    i16 = i55;
                    long j28 = j26;
                    j26 = j28;
                    long jZzv6 = zzfl.zzv(jArr4[i55], j28, zzamiVarZzb.zzd, RoundingMode.DOWN) + j27;
                    boolean z7 = z6;
                    iArr9[i16] = zzfl.zzo(jArr3, j27, true, true);
                    int iZzq = zzfl.zzq(jArr3, jZzv6, z5, false);
                    z3 = z5;
                    int i57 = iZzq - 1;
                    int i58 = 0;
                    for (int i59 = iZzq; i59 < jArr3.length; i59++) {
                        if (jArr3[i59] >= jZzv6) {
                            i58++;
                            if (i58 > zzamiVarZzb.zzg.zzr) {
                                break;
                            }
                        } else {
                            i57 = i59;
                        }
                    }
                    iArr8[i16] = i57 + 1;
                    int i60 = iArr9[i16];
                    while (true) {
                        i17 = iArr9[i16];
                        if (i17 <= 0 || (r29[i17] & 1) != 0) {
                            break;
                        }
                        iArr9[i16] = i17 - 1;
                    }
                    if (i17 == 0) {
                        z4 = false;
                        if ((r29[0] & 1) == 0) {
                            iArr9[i16] = i60;
                            while (true) {
                                i17 = iArr9[i16];
                                if (i17 >= iArr8[i16] || (r29[i17] & 1) != 0) {
                                    break;
                                }
                                iArr9[i16] = i17 + 1;
                            }
                        }
                    } else {
                        z4 = false;
                    }
                    int i61 = iArr8[i16];
                    i56 += i61 - i17;
                    z6 = z7 | (i54 != i17 ? true : z4);
                    i54 = i61;
                } else {
                    z3 = z5;
                    jArr5 = jArr13;
                    i16 = i55;
                }
                i55 = i16 + 1;
                jArr13 = jArr5;
                iArr7 = iArr9;
                z5 = z3;
            }
            int[] iArr10 = iArr7;
            boolean z8 = z6 | (i56 != i53);
            long[] jArr14 = z8 ? new long[i56] : jArr9;
            int[] iArr11 = z8 ? new int[i56] : iArr6;
            if (true == z8) {
                i13 = 0;
            }
            ?? r5 = z8 ? new int[i56] : r29;
            if (z8) {
                arrayList = new ArrayList();
            }
            long[] jArr15 = new long[i56];
            int i62 = 0;
            boolean z9 = false;
            int i63 = 0;
            int i64 = i13;
            long j29 = 0;
            ?? r52 = r5;
            while (i62 < jArr4.length) {
                long j30 = jArr12[i62];
                int i65 = iArr10[i62];
                long[] jArr16 = jArr4;
                int i66 = iArr8[i62];
                long[] jArr17 = jArr15;
                if (z8) {
                    int i67 = i66 - i65;
                    System.arraycopy(jArr9, i65, jArr14, i63, i67);
                    System.arraycopy(iArr6, i65, iArr11, i63, i67);
                    System.arraycopy(r29, i65, r52, i63, i67);
                }
                while (i65 < i66) {
                    int[] iArr12 = iArr11;
                    ?? r42 = r52;
                    long jZzv7 = zzfl.zzv(j29, 1000000L, zzamiVarZzb.zzd, RoundingMode.DOWN);
                    long jZzv8 = zzfl.zzv(jArr3[i65] - j30, 1000000L, j26, RoundingMode.DOWN);
                    z9 = (!(jZzv8 >= 0)) | z9;
                    jArr17[i63] = jZzv7 + jZzv8;
                    if (z8 && iArr12[i63] > i64) {
                        i64 = iArr6[i65];
                    }
                    if (z8 && r31 == 0 && (r42[i63] & 1) != 0) {
                        arrayList.add(Integer.valueOf(i63));
                    }
                    i63++;
                    i65++;
                    iArr11 = iArr12;
                    r52 = r42;
                }
                j29 += jArr16[i62];
                i62++;
                iArr11 = iArr11;
                jArr4 = jArr16;
                jArr15 = jArr17;
                r52 = r52;
            }
            ?? r422 = r52;
            long[] jArr18 = jArr15;
            int[] iArr13 = iArr11;
            long jZzv9 = zzfl.zzv(j29, 1000000L, zzamiVarZzb.zzd, RoundingMode.DOWN);
            if (z9) {
                zzt zztVarZza3 = zzamiVarZzb.zzg.zza();
                zztVarZza3.zzu(true);
                zzamiVarZzb = zzamiVarZzb.zzb(zztVarZza3.zzO());
            }
            return new zzaml(zzamiVarZzb, jArr14, iArr13, i64, jArr18, r422, zzhah.zzf(arrayList), r31, jZzv9, jArr14.length);
        }
        i2 = 1;
        i3 = i;
        ArrayList arrayList2 = new ArrayList();
        if (zzetVar3 != null) {
        }
        if (i3 == 0) {
        }
        long[] jArr92 = jArr;
        j4 = zzamiVarZzb.zzf;
        if (j4 > 0) {
        }
        long j182 = zzamiVarZzb.zzc;
        long jZzv22 = zzfl.zzv(j2, 1000000L, j182, RoundingMode.DOWN);
        int[] iArrZzf2 = zzhah.zzf(arrayList2);
        jArr4 = zzamiVarZzb.zzi;
        if (jArr4 != null) {
        }
    }

    static zzap zzh(zzet zzetVar) {
        try {
            zzetVar.zzk(5);
            int iZzB = zzetVar.zzB();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < iZzB; i++) {
                long jZzD = zzetVar.zzD() / 10000;
                if (jZzD < 0) {
                    jZzD = -9223372036854775807L;
                }
                arrayList.add(zzaiv.zzb(jZzD, -9223372036854775807L, zzetVar.zzK(zzetVar.zzs(), StandardCharsets.UTF_8)));
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new zzap(arrayList);
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    private static zzap zzi(zzet zzetVar) {
        short sZzv = zzetVar.zzv();
        zzetVar.zzk(2);
        String strZzK = zzetVar.zzK(sZzv, StandardCharsets.UTF_8);
        int iMax = Math.max(strZzK.lastIndexOf(43), strZzK.lastIndexOf(45));
        try {
            return new zzap(-9223372036854775807L, new zzga(Float.parseFloat(strZzK.substring(0, iMax)), Float.parseFloat(strZzK.substring(iMax, strZzK.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    private static int zzj(zzet zzetVar) {
        zzetVar.zzh(16);
        return zzetVar.zzB();
    }

    private static String zzk(byte[] bArr, int i, int i2) {
        zzgtj.zzi(bArr.length == 64);
        ArrayList arrayList = new ArrayList(16);
        for (int i3 = 0; i3 < bArr.length - 3; i3 += 4) {
            int iZze = zzhah.zze(bArr[i3], bArr[i3 + 1], bArr[i3 + 2], bArr[i3 + 3]);
            String str = zzfl.zza;
            int i4 = ((iZze >> 8) & 255) - 128;
            int i5 = (iZze >> 16) & 255;
            int i6 = (iZze & 255) - 128;
            arrayList.add(String.format("%06x", Integer.valueOf(Math.max(0, Math.min(i5 + ((i6 * 17790) / 10000), 255)) | (Math.max(0, Math.min(((i4 * 14075) / 10000) + i5, 255)) << 16) | (Math.max(0, Math.min((i5 - ((i6 * 3455) / 10000)) - ((i4 * 7169) / 10000), 255)) << 8))));
        }
        String strZzd = zzgtd.zzd(arrayList, ", ");
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 7 + String.valueOf(i2).length() + 10 + strZzd.length() + 1);
        sb.append("size: ");
        sb.append(i);
        sb.append(VastAttributes.HORIZONTAL_POSITION);
        sb.append(i2);
        sb.append("\npalette: ");
        sb.append(strZzd);
        sb.append("\n");
        return sb.toString();
    }

    private static zzi zzl(zzet zzetVar) {
        zzh zzhVar = new zzh();
        byte[] bArrZzi = zzetVar.zzi();
        zzes zzesVar = new zzes(bArrZzi, bArrZzi.length);
        zzesVar.zzf(zzetVar.zzg() * 8);
        zzesVar.zzo(1);
        int iZzj = zzesVar.zzj(8);
        for (int i = 0; i < iZzj; i++) {
            zzesVar.zzo(1);
            int iZzj2 = zzesVar.zzj(8);
            for (int i2 = 0; i2 < iZzj2; i2++) {
                zzesVar.zzh(6);
                boolean zZzi = zzesVar.zzi();
                zzesVar.zzg();
                zzesVar.zzo(11);
                zzesVar.zzh(4);
                int iZzj3 = zzesVar.zzj(4) + 8;
                zzhVar.zze(iZzj3);
                zzhVar.zzf(iZzj3);
                zzesVar.zzo(1);
                if (zZzi) {
                    int iZzj4 = zzesVar.zzj(8);
                    int iZzj5 = zzesVar.zzj(8);
                    zzesVar.zzo(1);
                    boolean zZzi2 = zzesVar.zzi();
                    zzhVar.zza(zzi.zzb(iZzj4));
                    zzhVar.zzb(true != zZzi2 ? 2 : 1);
                    zzhVar.zzc(zzi.zzc(iZzj5));
                }
            }
        }
        return zzhVar.zzg();
    }

    private static ByteBuffer zzm() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    private static Pair zzn(zzfx zzfxVar) {
        zzfy zzfyVarZzc = zzfxVar.zzc(1701606260);
        if (zzfyVarZzc == null) {
            return null;
        }
        zzet zzetVar = zzfyVarZzc.zza;
        zzetVar.zzh(8);
        int iZza = zza(zzetVar.zzB());
        int iZzH = zzetVar.zzH();
        long[] jArr = new long[iZzH];
        long[] jArr2 = new long[iZzH];
        for (int i = 0; i < iZzH; i++) {
            jArr[i] = iZza == 1 ? zzetVar.zzJ() : zzetVar.zzz();
            jArr2[i] = iZza == 1 ? zzetVar.zzD() : zzetVar.zzB();
            if (zzetVar.zzv() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            zzetVar.zzk(2);
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void zzo(zzet zzetVar, int i, int i2, int i3, int i4, String str, boolean z, zzq zzqVar, zzalf zzalfVar, int i5) throws zzat {
        int iZzt;
        int i6;
        int iZzB;
        int iZzH;
        int iRound;
        int iZzC;
        String str2;
        int i7;
        int i8;
        String str3;
        int i9;
        int i10;
        int iZzB2;
        String str4;
        int i11;
        boolean z2;
        int i12 = i;
        int i13 = i3;
        zzq zzqVarZzb = zzqVar;
        zzetVar.zzh(i2 + 16);
        if (z) {
            iZzt = zzetVar.zzt();
            zzetVar.zzk(6);
        } else {
            zzetVar.zzk(8);
            iZzt = 0;
        }
        if (iZzt == 0 || iZzt == 1) {
            i6 = 2;
            int iZzt2 = zzetVar.zzt();
            zzetVar.zzk(6);
            int iZzF = zzetVar.zzF();
            zzetVar.zzh(zzetVar.zzg() - 4);
            iZzB = zzetVar.zzB();
            if (iZzt == 1) {
                zzetVar.zzk(16);
            }
            iZzH = iZzt2;
            iRound = iZzF;
            iZzC = -1;
        } else {
            if (iZzt != 2) {
                return;
            }
            zzetVar.zzk(16);
            iRound = (int) Math.round(Double.longBitsToDouble(zzetVar.zzD()));
            iZzH = zzetVar.zzH();
            zzetVar.zzk(4);
            i6 = 2;
            int iZzH2 = zzetVar.zzH();
            int iZzH3 = zzetVar.zzH();
            int i14 = iZzH3 & 1;
            int i15 = iZzH3 & 2;
            if (i14 == 0) {
                iZzC = zzfl.zzB(iZzH2, i15 != 0 ? ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
            } else {
                iZzC = i15 == 0 ? zzfl.zzC(iZzH2) : -1;
            }
            if (iZzC == 0) {
                iZzC = -1;
            }
            zzetVar.zzk(8);
            iZzB = 0;
        }
        if (i12 == 1767992678) {
            iRound = -1;
            iZzH = -1;
        } else {
            if (i12 == 1935764850) {
                iRound = 8000;
            } else if (i12 == 1935767394) {
                iRound = 16000;
                i12 = 1935767394;
            }
            iZzH = 1;
        }
        int iZzg = zzetVar.zzg();
        int iIntValue = 1701733217;
        if (i12 == 1701733217) {
            Pair pairZzr = zzr(zzetVar, i2, i13);
            if (pairZzr != null) {
                iIntValue = ((Integer) pairZzr.first).intValue();
                zzqVarZzb = zzqVarZzb == null ? null : zzqVarZzb.zzb(((zzamj) pairZzr.second).zzb);
                zzalfVar.zza[i5] = (zzamj) pairZzr.second;
            }
            i12 = iIntValue;
            zzetVar.zzh(iZzg);
        }
        String str5 = "audio/mhm1";
        if (i12 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i12 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i12 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i12 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i12 == 1685353320 || i12 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i12 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i12 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i12 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i12 == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (i12 != 1936684916) {
            if (i12 == 1953984371) {
                iZzC = 268435456;
            } else if (i12 == 1819304813) {
                if (iZzC == -1) {
                    iZzC = i6;
                }
            } else if (i12 == 778924082 || i12 == 778924083) {
                str2 = "audio/mpeg";
            } else if (i12 == 1835557169) {
                str2 = "audio/mha1";
            } else if (i12 == 1835560241) {
                str2 = "audio/mhm1";
            } else if (i12 == 1634492771) {
                str2 = "audio/alac";
            } else if (i12 == 1634492791) {
                str2 = "audio/g711-alaw";
            } else if (i12 == 1970037111) {
                str2 = "audio/g711-mlaw";
            } else if (i12 == 1332770163) {
                str2 = "audio/opus";
            } else if (i12 == 1716281667) {
                str2 = "audio/flac";
            } else if (i12 == 1835823201) {
                str2 = "audio/true-hd";
            } else if (i12 == 1767992678) {
                str2 = "audio/iamf";
                i12 = 1767992678;
            } else {
                str2 = null;
            }
            str2 = "audio/raw";
        }
        int i16 = iZzC;
        List listZzj = null;
        String string = null;
        zzala zzalaVarZzp = null;
        zzaky zzakyVarZzq = null;
        while (iZzg - i2 < i13) {
            zzetVar.zzh(iZzg);
            int iZzB3 = zzetVar.zzB();
            String str6 = string;
            String str7 = "childAtomSize must be positive";
            zzagc.zza(iZzB3 > 0, "childAtomSize must be positive");
            int iZzB4 = zzetVar.zzB();
            int i17 = iRound;
            if (iZzB4 == 1835557187) {
                zzetVar.zzh(iZzg + 8);
                zzetVar.zzk(1);
                int iZzs = zzetVar.zzs();
                zzetVar.zzk(1);
                String str8 = Objects.equals(str2, str5) ? String.format("mhm1.%02X", Integer.valueOf(iZzs)) : String.format("mha1.%02X", Integer.valueOf(iZzs));
                int iZzt3 = zzetVar.zzt();
                byte[] bArr = new byte[iZzt3];
                str6 = str8;
                zzetVar.zzm(bArr, 0, iZzt3);
                if (listZzj == null) {
                    listZzj = zzgwm.zzj(bArr);
                    iZzB2 = i16;
                    i7 = iZzB3;
                    i8 = iZzB;
                    str3 = str5;
                    iRound = i17;
                    string = str6;
                    iZzg += i7;
                    i16 = iZzB2;
                    iZzB = i8;
                    str5 = str3;
                    i6 = 2;
                    i13 = i3;
                } else {
                    listZzj = zzgwm.zzk(bArr, (byte[]) listZzj.get(0));
                    iZzB2 = i16;
                    i7 = iZzB3;
                    i8 = iZzB;
                    str3 = str5;
                    string = str6;
                    iRound = i17;
                }
            } else {
                if (iZzB4 == 1835557200) {
                    zzetVar.zzh(iZzg + 8);
                    int iZzs2 = zzetVar.zzs();
                    if (iZzs2 > 0) {
                        byte[] bArr2 = new byte[iZzs2];
                        zzetVar.zzm(bArr2, 0, iZzs2);
                        if (listZzj == null) {
                            listZzj = zzgwm.zzj(bArr2);
                            iZzB2 = i16;
                            i7 = iZzB3;
                            i8 = iZzB;
                            str3 = str5;
                            string = str6;
                            iRound = i17;
                        } else {
                            listZzj = zzgwm.zzk((byte[]) listZzj.get(0), bArr2);
                            iZzB2 = i16;
                            i7 = iZzB3;
                            i8 = iZzB;
                            str3 = str5;
                            string = str6;
                            iRound = i17;
                        }
                    }
                    i7 = iZzB3;
                    i8 = iZzB;
                    str3 = str5;
                    iRound = i17;
                    iZzB2 = i16;
                    string = str6;
                } else {
                    if (iZzB4 == 1702061171) {
                        i7 = iZzB3;
                        i8 = iZzB;
                        str3 = str5;
                        iRound = i17;
                        i9 = iZzg;
                        i10 = -1;
                    } else if (z && iZzB4 == 2002876005) {
                        int iZzg2 = zzetVar.zzg();
                        zzagc.zza(iZzg2 >= iZzg, null);
                        int i18 = iZzg2;
                        while (true) {
                            if (i18 - iZzg >= iZzB3) {
                                i7 = iZzB3;
                                i8 = iZzB;
                                str3 = str5;
                                iRound = i17;
                                i9 = -1;
                                i10 = -1;
                                break;
                            }
                            zzetVar.zzh(i18);
                            int iZzB5 = zzetVar.zzB();
                            if (iZzB5 > 0) {
                                i11 = i18;
                                z2 = true;
                            } else {
                                i11 = i18;
                                z2 = false;
                            }
                            zzagc.zza(z2, str7);
                            String str9 = str7;
                            if (zzetVar.zzB() == 1702061171) {
                                i7 = iZzB3;
                                str3 = str5;
                                iRound = i17;
                                i9 = i11;
                                i10 = -1;
                                i8 = iZzB;
                                break;
                            }
                            i18 = i11 + iZzB5;
                            str7 = str9;
                        }
                    } else if (iZzB4 == 1651798644) {
                        zzakyVarZzq = zzq(zzetVar, iZzg);
                        iZzB2 = i16;
                        i7 = iZzB3;
                        i8 = iZzB;
                        str3 = str5;
                        string = str6;
                        iRound = i17;
                    } else {
                        if (iZzB4 == 1684103987) {
                            zzetVar.zzh(iZzg + 8);
                            zzalfVar.zzb = zzaey.zza(zzetVar, Integer.toString(i4), str, zzqVarZzb);
                        } else if (iZzB4 == 1684366131) {
                            zzetVar.zzh(iZzg + 8);
                            zzalfVar.zzb = zzaey.zzb(zzetVar, Integer.toString(i4), str, zzqVarZzb);
                        } else if (iZzB4 == 1684103988) {
                            zzetVar.zzh(iZzg + 8);
                            zzalfVar.zzb = zzafb.zza(zzetVar, Integer.toString(i4), str, zzqVarZzb);
                        } else {
                            if (iZzB4 != 1684892784) {
                                if (iZzB4 == 1684305011 || iZzB4 == 1969517683) {
                                    i7 = iZzB3;
                                    i8 = iZzB;
                                    str3 = str5;
                                    zzt zztVar = new zzt();
                                    zztVar.zzb(i4);
                                    zztVar.zzo(str2);
                                    zztVar.zzG(iZzH);
                                    iRound = i17;
                                    zztVar.zzH(iRound);
                                    zztVar.zzs(zzqVarZzb);
                                    zztVar.zze(str);
                                    zzalfVar.zzb = zztVar.zzO();
                                } else {
                                    if (iZzB4 == 1682927731) {
                                        int i19 = iZzB3 - 8;
                                        byte[] bArr3 = zzb;
                                        int length = bArr3.length;
                                        i7 = iZzB3;
                                        byte[] bArrCopyOf = Arrays.copyOf(bArr3, length + i19);
                                        zzetVar.zzh(iZzg + 8);
                                        zzetVar.zzm(bArrCopyOf, length, i19);
                                        listZzj = zzgv.zza(bArrCopyOf);
                                    } else {
                                        i7 = iZzB3;
                                        if (iZzB4 == 1684425825) {
                                            byte[] bArr4 = new byte[i7 - 8];
                                            bArr4[0] = 102;
                                            bArr4[1] = 76;
                                            bArr4[i6] = 97;
                                            bArr4[3] = 67;
                                            zzetVar.zzh(iZzg + 12);
                                            zzetVar.zzm(bArr4, 4, i7 - 12);
                                            listZzj = zzgwm.zzj(bArr4);
                                        } else if (iZzB4 == 1634492771) {
                                            int i20 = i7 - 12;
                                            byte[] bArr5 = new byte[i20];
                                            zzetVar.zzh(iZzg + 12);
                                            zzetVar.zzm(bArr5, 0, i20);
                                            int i21 = zzdq.zza;
                                            zzet zzetVar2 = new zzet(bArr5);
                                            zzetVar2.zzh(5);
                                            int iZzs3 = zzetVar2.zzs();
                                            zzetVar2.zzh(9);
                                            int iZzs4 = zzetVar2.zzs();
                                            zzetVar2.zzh(20);
                                            int[] iArr = {zzetVar2.zzH(), iZzs4, iZzs3};
                                            int i22 = iArr[0];
                                            int i23 = iArr[1];
                                            int iZzB6 = zzfl.zzB(iZzs3, ByteOrder.LITTLE_ENDIAN);
                                            if (iZzB6 == 0) {
                                                iZzB6 = -1;
                                            }
                                            iZzH = i23;
                                            listZzj = zzgwm.zzj(bArr5);
                                            iZzB2 = iZzB6;
                                            iRound = i22;
                                            i8 = iZzB;
                                            str3 = str5;
                                        } else {
                                            if (iZzB4 == 1767990114) {
                                                zzetVar.zzh(iZzg + 9);
                                                int iZza = zzhah.zza(zzetVar.zzP());
                                                byte[] bArr6 = new byte[iZza];
                                                zzetVar.zzm(bArr6, 0, iZza);
                                                int i24 = zzdq.zza;
                                                zzet zzetVar3 = new zzet(bArr6);
                                                String str10 = null;
                                                String str11 = null;
                                                while (zzetVar3.zzd() > 0 && (str10 == null || str11 == null)) {
                                                    int iZzs5 = zzetVar3.zzs();
                                                    int i25 = iZzs5 >> 3;
                                                    int i26 = iZzs5 & 2;
                                                    int i27 = iZzs5 & 1;
                                                    int iZza2 = zzhah.zza(zzetVar3.zzP());
                                                    byte[] bArr7 = bArr6;
                                                    if (i25 > 4 && i25 < 24 && i26 != 0) {
                                                        zzetVar3.zzQ();
                                                        zzetVar3.zzQ();
                                                    }
                                                    if (i27 != 0) {
                                                        zzetVar3.zzk(zzhah.zza(zzetVar3.zzP()));
                                                    }
                                                    int iZzg3 = zzetVar3.zzg() + iZza2;
                                                    int i28 = iZzB;
                                                    if (i25 == 31) {
                                                        zzetVar3.zzk(4);
                                                        Object[] objArr = {Integer.valueOf(zzetVar3.zzs()), Integer.valueOf(zzetVar3.zzs())};
                                                        String str12 = zzfl.zza;
                                                        str10 = String.format(Locale.US, "iamf.%03X.%03X", objArr);
                                                    } else {
                                                        if (i25 == 0) {
                                                            zzetVar3.zzQ();
                                                            String strZzK = zzetVar3.zzK(4, StandardCharsets.UTF_8);
                                                            if (strZzK.equals("mp4a")) {
                                                                zzetVar3.zzQ();
                                                                zzetVar3.zzk(i6);
                                                                zzes zzesVar = new zzes();
                                                                zzesVar.zza(zzetVar3);
                                                                int iZzj = zzesVar.zzj(5);
                                                                str4 = str5;
                                                                if (iZzj == 31) {
                                                                    iZzj = zzesVar.zzj(6) + 32;
                                                                }
                                                                StringBuilder sb = new StringBuilder(strZzK.length() + 4 + String.valueOf(iZzj).length());
                                                                sb.append(strZzK);
                                                                sb.append(".40.");
                                                                sb.append(iZzj);
                                                                strZzK = sb.toString();
                                                            } else {
                                                                str4 = str5;
                                                            }
                                                            str11 = strZzK;
                                                        }
                                                        zzetVar3.zzh(iZzg3);
                                                        iZzB = i28;
                                                        str5 = str4;
                                                        bArr6 = bArr7;
                                                        i6 = 2;
                                                    }
                                                    str4 = str5;
                                                    zzetVar3.zzh(iZzg3);
                                                    iZzB = i28;
                                                    str5 = str4;
                                                    bArr6 = bArr7;
                                                    i6 = 2;
                                                }
                                                byte[] bArr8 = bArr6;
                                                i8 = iZzB;
                                                str3 = str5;
                                                if (str10 == null || str11 == null) {
                                                    string = null;
                                                } else {
                                                    StringBuilder sb2 = new StringBuilder(str10.length() + 1 + str11.length());
                                                    sb2.append(str10);
                                                    sb2.append(".");
                                                    sb2.append(str11);
                                                    string = sb2.toString();
                                                }
                                                listZzj = zzgwm.zzj(bArr8);
                                                iZzB2 = i16;
                                            } else {
                                                i8 = iZzB;
                                                str3 = str5;
                                                if (iZzB4 == 1885564227) {
                                                    zzetVar.zzh(iZzg + 12);
                                                    ByteOrder byteOrder = (zzetVar.zzs() & 1) != 0 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
                                                    int iZzs6 = zzetVar.zzs();
                                                    iZzB2 = i12 == 1768973165 ? zzfl.zzB(iZzs6, byteOrder) : (i12 == 1718641517 && byteOrder.equals(ByteOrder.LITTLE_ENDIAN)) ? zzfl.zzC(iZzs6) : i16;
                                                    if (iZzB2 == 0) {
                                                        iZzB2 = -1;
                                                    }
                                                    if (iZzB2 != -1) {
                                                        str2 = "audio/raw";
                                                    }
                                                    string = str6;
                                                } else {
                                                    iRound = i17;
                                                }
                                            }
                                            iRound = i17;
                                        }
                                    }
                                    iZzB2 = i16;
                                    i8 = iZzB;
                                    str3 = str5;
                                    string = str6;
                                    iRound = i17;
                                }
                                iZzB2 = i16;
                                string = str6;
                            } else {
                                if (iZzB <= 0) {
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(iZzB).length() + 49);
                                    sb3.append("Invalid sample rate for Dolby TrueHD MLP stream: ");
                                    sb3.append(iZzB);
                                    throw zzat.zzb(sb3.toString(), null);
                                }
                                iZzB2 = i16;
                                i7 = iZzB3;
                                iRound = iZzB;
                                i8 = iRound;
                                str3 = str5;
                                iZzH = i6;
                            }
                            string = str6;
                        }
                        i7 = iZzB3;
                        i8 = iZzB;
                        str3 = str5;
                        iRound = i17;
                        iZzB2 = i16;
                        string = str6;
                    }
                    if (i9 != i10) {
                        zzalaVarZzp = zzp(zzetVar, i9);
                        String strZza = zzalaVarZzp.zza();
                        byte[] bArrZzb = zzalaVarZzp.zzb();
                        if (bArrZzb != null) {
                            if ("audio/vorbis".equals(strZza)) {
                                int i29 = zzahm.zza;
                                zzet zzetVar4 = new zzet(bArrZzb);
                                int i30 = 1;
                                zzetVar4.zzk(1);
                                int i31 = 0;
                                while (zzetVar4.zzd() > 0 && zzetVar4.zzn() == 255) {
                                    zzetVar4.zzk(i30);
                                    i31 += 255;
                                    i30 = 1;
                                }
                                int iZzs7 = i31 + zzetVar4.zzs();
                                int i32 = 0;
                                while (zzetVar4.zzd() > 0 && zzetVar4.zzn() == 255) {
                                    zzetVar4.zzk(1);
                                    i32 += 255;
                                }
                                int iZzs8 = i32 + zzetVar4.zzs();
                                byte[] bArr9 = new byte[iZzs7];
                                int iZzg4 = zzetVar4.zzg();
                                System.arraycopy(bArrZzb, iZzg4, bArr9, 0, iZzs7);
                                int i33 = iZzg4 + iZzs7 + iZzs8;
                                int length2 = bArrZzb.length - i33;
                                byte[] bArr10 = new byte[length2];
                                System.arraycopy(bArrZzb, i33, bArr10, 0, length2);
                                listZzj = zzgwm.zzk(bArr9, bArr10);
                            } else {
                                if ("audio/mp4a-latm".equals(strZza)) {
                                    zzaev zzaevVarZza = zzaew.zza(bArrZzb);
                                    iRound = zzaevVarZza.zza;
                                    iZzH = zzaevVarZza.zzb;
                                    string = zzaevVarZza.zzc;
                                } else {
                                    string = str6;
                                }
                                listZzj = zzgwm.zzj(bArrZzb);
                                str2 = strZza;
                                iZzB2 = i16;
                            }
                        }
                        str2 = strZza;
                        string = str6;
                        iZzB2 = i16;
                    }
                    iZzB2 = i16;
                    string = str6;
                }
                iZzg += i7;
                i16 = iZzB2;
                iZzB = i8;
                str5 = str3;
                i6 = 2;
                i13 = i3;
            }
            iZzg += i7;
            i16 = iZzB2;
            iZzB = i8;
            str5 = str3;
            i6 = 2;
            i13 = i3;
        }
        String str13 = string;
        if (zzalfVar.zzb != null || str2 == null) {
            return;
        }
        zzt zztVar2 = new zzt();
        zztVar2.zzb(i4);
        zztVar2.zzo(str2);
        zztVar2.zzk(str13);
        zztVar2.zzG(iZzH);
        zztVar2.zzH(iRound);
        zztVar2.zzI(i16);
        zztVar2.zzr(listZzj);
        zztVar2.zzs(zzqVarZzb);
        zztVar2.zze(str);
        if (zzalaVarZzp != null) {
            zztVar2.zzi(zzhah.zzb(zzalaVarZzp.zzc()));
            zztVar2.zzj(zzhah.zzb(zzalaVarZzp.zzd()));
        } else if (zzakyVarZzq != null) {
            zztVar2.zzi(zzhah.zzb(zzakyVarZzq.zza()));
            zztVar2.zzj(zzhah.zzb(zzakyVarZzq.zzb()));
        }
        zzalfVar.zzb = zztVar2.zzO();
    }

    private static zzala zzp(zzet zzetVar, int i) {
        zzetVar.zzh(i + 12);
        zzetVar.zzk(1);
        zzs(zzetVar);
        zzetVar.zzk(2);
        int iZzs = zzetVar.zzs();
        if ((iZzs & 128) != 0) {
            zzetVar.zzk(2);
        }
        if ((iZzs & 64) != 0) {
            zzetVar.zzk(zzetVar.zzs());
        }
        if ((iZzs & 32) != 0) {
            zzetVar.zzk(2);
        }
        zzetVar.zzk(1);
        zzs(zzetVar);
        String strZze = zzas.zze(zzetVar.zzs());
        if ("audio/mpeg".equals(strZze) || "audio/vnd.dts".equals(strZze) || "audio/vnd.dts.hd".equals(strZze)) {
            return new zzala(strZze, null, -1L, -1L);
        }
        zzetVar.zzk(4);
        long jZzz = zzetVar.zzz();
        long jZzz2 = zzetVar.zzz();
        zzetVar.zzk(1);
        int iZzs2 = zzs(zzetVar);
        long j = jZzz2;
        byte[] bArr = new byte[iZzs2];
        zzetVar.zzm(bArr, 0, iZzs2);
        if (j <= 0) {
            j = -1;
        }
        return new zzala(strZze, bArr, j, jZzz > 0 ? jZzz : -1L);
    }

    private static zzaky zzq(zzet zzetVar, int i) {
        zzetVar.zzh(i + 8);
        zzetVar.zzk(4);
        return new zzaky(zzetVar.zzz(), zzetVar.zzz());
    }

    private static Pair zzr(zzet zzetVar, int i, int i2) throws zzat {
        Integer num;
        zzamj zzamjVar;
        Pair pairCreate;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int iZzg = zzetVar.zzg();
        while (iZzg - i < i2) {
            zzetVar.zzh(iZzg);
            int iZzB = zzetVar.zzB();
            zzagc.zza(iZzB > 0, "childAtomSize must be positive");
            if (zzetVar.zzB() == 1936289382) {
                int i5 = iZzg + 8;
                int i6 = 0;
                int i7 = -1;
                Integer numValueOf = null;
                String strZzK = null;
                while (i5 - iZzg < iZzB) {
                    zzetVar.zzh(i5);
                    int iZzB2 = zzetVar.zzB();
                    int iZzB3 = zzetVar.zzB();
                    if (iZzB3 == 1718775137) {
                        numValueOf = Integer.valueOf(zzetVar.zzB());
                    } else if (iZzB3 == 1935894637) {
                        zzetVar.zzk(4);
                        strZzK = zzetVar.zzK(4, StandardCharsets.UTF_8);
                    } else if (iZzB3 == 1935894633) {
                        i7 = i5;
                        i6 = iZzB2;
                    }
                    i5 += iZzB2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strZzK) || "cbc1".equals(strZzK) || "cens".equals(strZzK) || "cbcs".equals(strZzK)) {
                    zzagc.zza(numValueOf != null, "frma atom is mandatory");
                    zzagc.zza(i7 != -1, "schi atom is mandatory");
                    int i8 = i7 + 8;
                    while (true) {
                        if (i8 - i7 >= i6) {
                            num = numValueOf;
                            zzamjVar = null;
                            break;
                        }
                        zzetVar.zzh(i8);
                        int iZzB4 = zzetVar.zzB();
                        if (zzetVar.zzB() == 1952804451) {
                            int iZza = zza(zzetVar.zzB());
                            zzetVar.zzk(1);
                            if (iZza == 0) {
                                zzetVar.zzk(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iZzs = zzetVar.zzs();
                                i3 = iZzs & 15;
                                i4 = (iZzs & 240) >> 4;
                            }
                            if (zzetVar.zzs() == 1) {
                                num2 = numValueOf;
                                z = true;
                            } else {
                                num2 = numValueOf;
                                z = false;
                            }
                            int iZzs2 = zzetVar.zzs();
                            byte[] bArr2 = new byte[16];
                            zzetVar.zzm(bArr2, 0, 16);
                            if (z && iZzs2 == 0) {
                                int iZzs3 = zzetVar.zzs();
                                byte[] bArr3 = new byte[iZzs3];
                                zzetVar.zzm(bArr3, 0, iZzs3);
                                bArr = bArr3;
                            }
                            num = num2;
                            zzamjVar = new zzamj(z, strZzK, iZzs2, bArr2, i4, i3, bArr);
                        } else {
                            i8 += iZzB4;
                        }
                    }
                    zzagc.zza(zzamjVar != null, "tenc atom is mandatory");
                    String str = zzfl.zza;
                    pairCreate = Pair.create(num, zzamjVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            iZzg += iZzB;
        }
        return null;
    }

    private static int zzs(zzet zzetVar) {
        int iZzs = zzetVar.zzs();
        int i = iZzs & 127;
        while ((iZzs & 128) == 128) {
            iZzs = zzetVar.zzs();
            i = (i << 7) | (iZzs & 127);
        }
        return i;
    }
}
