package com.google.android.gms.internal.ads;

import android.util.Pair;
import android.util.SparseArray;
import androidx.collection.SieveCacheKt;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzalr implements zzafy {
    private static final byte[] zza;
    private static final zzv zzb;
    private long zzA;
    private long zzB;
    private zzalq zzC;
    private int zzD;
    private int zzE;
    private int zzF;
    private boolean zzG;
    private boolean zzH;
    private zzagb zzI;
    private zzahk[] zzJ;
    private zzahk[] zzK;
    private boolean zzL;
    private boolean zzM;
    private long zzN;
    private long zzO;
    private final zzanj zzc;
    private final int zzd;
    private final List zze;
    private final SparseArray zzf;
    private final zzet zzg;
    private final zzet zzh;
    private final zzet zzi;
    private final byte[] zzj;
    private final zzet zzk;
    private final zzajb zzl;
    private final zzet zzm;
    private final ArrayDeque zzn;
    private final ArrayDeque zzo;
    private final zzgz zzp;
    private final zzafn zzq;
    private zzgwm zzr;
    private int zzs;
    private int zzt;
    private long zzu;
    private int zzv;
    private zzet zzw;
    private long zzx;
    private int zzy;
    private long zzz;

    static {
        int i = zzalm.zza;
        zza = new byte[]{-94, 57, 79, 82, 90, -101, 79, Ascii.DC4, -94, 68, 108, 66, 124, 100, -115, -12};
        zzt zztVar = new zzt();
        zztVar.zzo("application/x-emsg");
        zzb = zztVar.zzO();
    }

    @Deprecated
    public zzalr() {
        this(zzanj.zza, 32, null, null, zzgwm.zzi(), null);
    }

    private final void zzi() {
        this.zzs = 0;
        this.zzv = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x0781, code lost:
    
        zzi();
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x0784, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0492  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void zzj(long j) throws zzat {
        zzap zzapVar;
        int i;
        List list;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        byte[] bArr;
        int i8;
        boolean z2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z3;
        int iZzB;
        int i16;
        int iZzB2;
        int iZzB3;
        int i17;
        int iZzB4;
        boolean z4;
        long[] jArr;
        while (true) {
            ArrayDeque arrayDeque = this.zzn;
            if (arrayDeque.isEmpty() || ((zzfx) arrayDeque.peek()).zza != j) {
                break;
            }
            zzfx zzfxVar = (zzfx) arrayDeque.pop();
            int i18 = zzfxVar.zzd;
            int i19 = 12;
            int i20 = 8;
            char c = 1;
            if (i18 == 1836019574) {
                zzq zzqVarZzn = zzn(zzfxVar.zzb);
                zzfx zzfxVarZzd = zzfxVar.zzd(1836475768);
                zzfxVarZzd.getClass();
                SparseArray sparseArray = new SparseArray();
                List list2 = zzfxVarZzd.zzb;
                int size = list2.size();
                int i21 = 0;
                long jZzz = -9223372036854775807L;
                while (i21 < size) {
                    zzfy zzfyVar = (zzfy) list2.get(i21);
                    int i22 = zzfyVar.zzd;
                    if (i22 == 1953654136) {
                        zzet zzetVar = zzfyVar.zza;
                        zzetVar.zzh(i19);
                        Pair pairCreate = Pair.create(Integer.valueOf(zzetVar.zzB()), new zzalk(zzetVar.zzB() - 1, zzetVar.zzB(), zzetVar.zzB(), zzetVar.zzB()));
                        sparseArray.put(((Integer) pairCreate.first).intValue(), (zzalk) pairCreate.second);
                    } else if (i22 == 1835362404) {
                        zzet zzetVar2 = zzfyVar.zza;
                        zzetVar2.zzh(8);
                        jZzz = zzalj.zza(zzetVar2.zzB()) == 0 ? zzetVar2.zzz() : zzetVar2.zzJ();
                    }
                    i21++;
                    i19 = 12;
                }
                zzfx zzfxVarZzd2 = zzfxVar.zzd(1835365473);
                zzap zzapVarZze = zzfxVarZzd2 != null ? zzalj.zze(zzfxVarZzd2) : null;
                zzagr zzagrVar = new zzagr();
                zzfy zzfyVarZzc = zzfxVar.zzc(1969517665);
                if (zzfyVarZzc != null) {
                    zzap zzapVarZzc = zzalj.zzc(zzfyVarZzc);
                    zzagrVar.zza(zzapVarZzc);
                    zzapVar = zzapVarZzc;
                } else {
                    zzapVar = null;
                }
                zzfy zzfyVarZzc2 = zzfxVar.zzc(1836476516);
                zzfyVarZzc2.getClass();
                zzap zzapVar2 = new zzap(-9223372036854775807L, zzalj.zzd(zzfyVarZzc2.zza));
                List listZzb = zzalj.zzb(zzfxVar, zzagrVar, jZzz, zzqVarZzn, (this.zzd & 16) != 0, false, new zzgta(this) { // from class: com.google.android.gms.internal.ads.zzall
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        return (zzami) obj;
                    }
                }, false);
                int size2 = listZzb.size();
                SparseArray sparseArray2 = this.zzf;
                if (sparseArray2.size() == 0) {
                    String strZza = zzalu.zza(listZzb);
                    int i23 = 0;
                    while (i23 < size2) {
                        zzaml zzamlVar = (zzaml) listZzb.get(i23);
                        zzami zzamiVar = zzamlVar.zza;
                        zzagb zzagbVar = this.zzI;
                        int i24 = zzamiVar.zzb;
                        zzahk zzahkVarZzu = zzagbVar.zzu(i23, i24);
                        char c2 = c;
                        long j2 = zzamiVar.zze;
                        zzahkVarZzu.zzO(j2);
                        int i25 = i23;
                        zzv zzvVar = zzamiVar.zzg;
                        zzap zzapVar3 = zzapVar2;
                        zzt zztVarZza = zzvVar.zza();
                        zztVarZza.zzn(strZza);
                        zzalt.zzb(i24, zzagrVar, zztVarZza);
                        zzagr zzagrVar2 = zzagrVar;
                        String str = strZza;
                        zzap[] zzapVarArr = new zzap[2];
                        zzapVarArr[0] = zzapVar;
                        zzapVarArr[c2] = zzapVar3;
                        zzalt.zza(i24, zzapVarZze, zztVarZza, zzvVar.zzl, zzapVarArr);
                        int i26 = zzamiVar.zza;
                        sparseArray2.put(i26, new zzalq(zzahkVarZzu, zzamlVar, zzp(sparseArray, i26), zztVarZza.zzO()));
                        this.zzA = Math.max(this.zzA, j2);
                        i23 = i25 + 1;
                        c = c2;
                        zzagrVar = zzagrVar2;
                        zzapVar2 = zzapVar3;
                        strZza = str;
                    }
                    this.zzI.zzv();
                } else {
                    zzgtj.zzi(sparseArray2.size() == size2);
                    for (int i27 = 0; i27 < size2; i27++) {
                        zzaml zzamlVar2 = (zzaml) listZzb.get(i27);
                        int i28 = zzamlVar2.zza.zza;
                        ((zzalq) sparseArray2.get(i28)).zza(zzamlVar2, zzp(sparseArray, i28));
                    }
                }
            } else {
                boolean z5 = true;
                int i29 = 16;
                int i30 = 0;
                if (i18 == 1836019558) {
                    SparseArray sparseArray3 = this.zzf;
                    int i31 = this.zzd;
                    byte[] bArr2 = this.zzj;
                    List list3 = zzfxVar.zzc;
                    int size3 = list3.size();
                    int i32 = 0;
                    while (i32 < size3) {
                        zzfx zzfxVar2 = (zzfx) list3.get(i32);
                        if (zzfxVar2.zzd == 1953653094) {
                            zzfy zzfyVarZzc3 = zzfxVar2.zzc(1952868452);
                            zzfyVarZzc3.getClass();
                            zzet zzetVar3 = zzfyVarZzc3.zza;
                            zzetVar3.zzh(i20);
                            int iZzB5 = zzetVar3.zzB();
                            int i33 = zzalj.zza;
                            zzalq zzalqVar = (zzalq) sparseArray3.get(zzetVar3.zzB());
                            if (zzalqVar == null) {
                                zzalqVar = null;
                            } else {
                                if ((iZzB5 & 1) != 0) {
                                    long jZzJ = zzetVar3.zzJ();
                                    zzamk zzamkVar = zzalqVar.zzb;
                                    zzamkVar.zzb = jZzJ;
                                    zzamkVar.zzc = jZzJ;
                                }
                                zzalk zzalkVar = zzalqVar.zze;
                                zzalqVar.zzb.zza = new zzalk((iZzB5 & 2) != 0 ? zzetVar3.zzB() - 1 : zzalkVar.zza, (iZzB5 & 8) != 0 ? zzetVar3.zzB() : zzalkVar.zzb, (iZzB5 & 16) != 0 ? zzetVar3.zzB() : zzalkVar.zzc, (iZzB5 & 32) != 0 ? zzetVar3.zzB() : zzalkVar.zzd);
                            }
                            if (zzalqVar == null) {
                                i = i31;
                                list = list3;
                                i2 = size3;
                                i3 = i32;
                                z = z5;
                                i5 = i29;
                                i6 = i30;
                                i4 = 8;
                            } else {
                                zzamk zzamkVar2 = zzalqVar.zzb;
                                long j3 = zzamkVar2.zzp;
                                boolean z6 = zzamkVar2.zzq;
                                zzalqVar.zzc();
                                boolean z7 = z5;
                                zzalqVar.zzl(z7);
                                zzfy zzfyVarZzc4 = zzfxVar2.zzc(1952867444);
                                if (zzfyVarZzc4 == null || (i31 & 2) != 0) {
                                    zzamkVar2.zzp = j3;
                                    zzamkVar2.zzq = z6;
                                } else {
                                    zzet zzetVar4 = zzfyVarZzc4.zza;
                                    zzetVar4.zzh(8);
                                    zzamkVar2.zzp = zzalj.zza(zzetVar4.zzB()) == z7 ? zzetVar4.zzJ() : zzetVar4.zzz();
                                    zzamkVar2.zzq = z7;
                                }
                                List list4 = zzfxVar2.zzb;
                                int size4 = list4.size();
                                i = i31;
                                int i34 = i30;
                                int i35 = i34;
                                int i36 = i35;
                                while (true) {
                                    i7 = 1953658222;
                                    if (i34 >= size4) {
                                        break;
                                    }
                                    List list5 = list3;
                                    zzfy zzfyVar2 = (zzfy) list4.get(i34);
                                    int i37 = size3;
                                    if (zzfyVar2.zzd == 1953658222) {
                                        zzet zzetVar5 = zzfyVar2.zza;
                                        zzetVar5.zzh(12);
                                        int iZzH = zzetVar5.zzH();
                                        if (iZzH > 0) {
                                            i36 += iZzH;
                                            i35++;
                                        }
                                    }
                                    i34++;
                                    size3 = i37;
                                    list3 = list5;
                                }
                                list = list3;
                                i2 = size3;
                                int i38 = i30;
                                zzalqVar.zzh = i38;
                                zzalqVar.zzg = i38;
                                zzalqVar.zzf = i38;
                                zzamkVar2.zzd = i35;
                                zzamkVar2.zze = i36;
                                if (zzamkVar2.zzg.length < i35) {
                                    zzamkVar2.zzf = new long[i35];
                                    zzamkVar2.zzg = new int[i35];
                                }
                                if (zzamkVar2.zzh.length < i36) {
                                    int i39 = (i36 * 125) / 100;
                                    zzamkVar2.zzh = new int[i39];
                                    zzamkVar2.zzi = new long[i39];
                                    zzamkVar2.zzj = new boolean[i39];
                                    zzamkVar2.zzl = new boolean[i39];
                                }
                                int i40 = 0;
                                int i41 = 0;
                                int i42 = 0;
                                while (i40 < size4) {
                                    long j4 = 0;
                                    zzfy zzfyVar3 = (zzfy) list4.get(i40);
                                    if (zzfyVar3.zzd == i7) {
                                        int i43 = i41 + 1;
                                        zzet zzetVar6 = zzfyVar3.zza;
                                        zzetVar6.zzh(8);
                                        int iZzB6 = zzetVar6.zzB();
                                        i9 = i40;
                                        zzami zzamiVar2 = zzalqVar.zzd.zza;
                                        int i44 = i41;
                                        zzalk zzalkVar2 = zzamkVar2.zza;
                                        String str2 = zzfl.zza;
                                        i10 = i32;
                                        zzamkVar2.zzg[i44] = zzetVar6.zzH();
                                        long[] jArr2 = zzamkVar2.zzf;
                                        int i45 = i42;
                                        long j5 = zzamkVar2.zzb;
                                        jArr2[i44] = j5;
                                        if ((iZzB6 & 1) != 0) {
                                            jArr2[i44] = j5 + ((long) zzetVar6.zzB());
                                        }
                                        boolean z8 = (iZzB6 & 4) != 0;
                                        int i46 = zzalkVar2.zzd;
                                        int iZzB7 = z8 ? zzetVar6.zzB() : i46;
                                        boolean z9 = z8;
                                        int i47 = iZzB6 & 256;
                                        int i48 = iZzB6 & 512;
                                        int i49 = iZzB6 & 1024;
                                        int i50 = iZzB6 & 2048;
                                        long[] jArr3 = zzamiVar2.zzi;
                                        if (jArr3 != null) {
                                            i11 = i49;
                                            if (jArr3.length == 1 && (jArr = zzamiVar2.zzj) != null) {
                                                long j6 = jArr3[0];
                                                if (j6 == 0) {
                                                    i12 = i46;
                                                    i13 = iZzB7;
                                                } else {
                                                    i12 = i46;
                                                    i13 = iZzB7;
                                                    if (zzfl.zzv(j6, 1000000L, zzamiVar2.zzd, RoundingMode.DOWN) + zzfl.zzv(jArr[0], 1000000L, zzamiVar2.zzc, RoundingMode.DOWN) >= zzamiVar2.zze) {
                                                    }
                                                }
                                                j4 = jArr[0];
                                            }
                                            int[] iArr = zzamkVar2.zzh;
                                            long[] jArr4 = zzamkVar2.zzi;
                                            boolean[] zArr = zzamkVar2.zzj;
                                            int i51 = i12;
                                            boolean z10 = (zzamiVar2.zzb == 2 || (i & 1) == 0) ? false : true;
                                            i14 = i45 + zzamkVar2.zzg[i44];
                                            long j7 = zzamiVar2.zzc;
                                            long j8 = zzamkVar2.zzp;
                                            i15 = i45;
                                            while (i15 < i14) {
                                                if (i47 != 0) {
                                                    z3 = z10;
                                                    iZzB = zzetVar6.zzB();
                                                } else {
                                                    z3 = z10;
                                                    iZzB = zzalkVar2.zzb;
                                                }
                                                zzk(iZzB);
                                                if (i48 != 0) {
                                                    i16 = i15;
                                                    iZzB2 = zzetVar6.zzB();
                                                } else {
                                                    i16 = i15;
                                                    iZzB2 = zzalkVar2.zzc;
                                                }
                                                zzk(iZzB2);
                                                if (i11 != 0) {
                                                    iZzB3 = zzetVar6.zzB();
                                                } else if (i16 != 0) {
                                                    iZzB3 = i51;
                                                } else if (z9) {
                                                    iZzB3 = i13;
                                                    i16 = 0;
                                                } else {
                                                    i16 = 0;
                                                    iZzB3 = i51;
                                                }
                                                if (i50 != 0) {
                                                    i17 = iZzB2;
                                                    iZzB4 = zzetVar6.zzB();
                                                } else {
                                                    i17 = iZzB2;
                                                    iZzB4 = 0;
                                                }
                                                zzalk zzalkVar3 = zzalkVar2;
                                                long jZzv = zzfl.zzv((((long) iZzB4) + j8) - j4, 1000000L, j7, RoundingMode.DOWN);
                                                jArr4[i16] = jZzv;
                                                if (!zzamkVar2.zzq) {
                                                    jArr4[i16] = jZzv + zzalqVar.zzd.zzi;
                                                }
                                                iArr[i16] = i17;
                                                if (((iZzB3 >> 16) & 1) != 0) {
                                                    z4 = false;
                                                } else if (!z3) {
                                                    z4 = true;
                                                } else if (i16 == 0) {
                                                    z4 = true;
                                                    i16 = 0;
                                                }
                                                zArr[i16] = z4;
                                                j8 += (long) iZzB;
                                                i15 = i16 + 1;
                                                z10 = z3;
                                                zzalkVar2 = zzalkVar3;
                                            }
                                            zzamkVar2.zzp = j8;
                                            i42 = i14;
                                            i41 = i43;
                                        } else {
                                            i11 = i49;
                                        }
                                        i12 = i46;
                                        i13 = iZzB7;
                                        int[] iArr2 = zzamkVar2.zzh;
                                        long[] jArr42 = zzamkVar2.zzi;
                                        boolean[] zArr2 = zzamkVar2.zzj;
                                        int i512 = i12;
                                        if (zzamiVar2.zzb == 2) {
                                            i14 = i45 + zzamkVar2.zzg[i44];
                                            long j72 = zzamiVar2.zzc;
                                            long j82 = zzamkVar2.zzp;
                                            i15 = i45;
                                            while (i15 < i14) {
                                            }
                                            zzamkVar2.zzp = j82;
                                            i42 = i14;
                                            i41 = i43;
                                        }
                                    } else {
                                        i9 = i40;
                                        i10 = i32;
                                    }
                                    i40 = i9 + 1;
                                    i32 = i10;
                                    i7 = 1953658222;
                                }
                                i3 = i32;
                                zzami zzamiVar3 = zzalqVar.zzd.zza;
                                zzalk zzalkVar4 = zzamkVar2.zza;
                                zzalkVar4.getClass();
                                zzamj zzamjVarZza = zzamiVar3.zza(zzalkVar4.zza);
                                zzfy zzfyVarZzc5 = zzfxVar2.zzc(1935763834);
                                if (zzfyVarZzc5 != null) {
                                    zzamjVarZza.getClass();
                                    int i52 = zzamjVarZza.zzd;
                                    zzet zzetVar7 = zzfyVarZzc5.zza;
                                    zzetVar7.zzh(8);
                                    if ((zzetVar7.zzB() & 1) == 1) {
                                        zzetVar7.zzk(8);
                                    }
                                    int iZzs = zzetVar7.zzs();
                                    int iZzH2 = zzetVar7.zzH();
                                    int i53 = zzamkVar2.zze;
                                    if (iZzH2 > i53) {
                                        StringBuilder sb = new StringBuilder(String.valueOf(iZzH2).length() + 56 + String.valueOf(i53).length());
                                        sb.append("Saiz sample count ");
                                        sb.append(iZzH2);
                                        sb.append(" is greater than fragment sample count");
                                        sb.append(i53);
                                        throw zzat.zzb(sb.toString(), null);
                                    }
                                    if (iZzs == 0) {
                                        boolean[] zArr3 = zzamkVar2.zzl;
                                        i8 = 0;
                                        for (int i54 = 0; i54 < iZzH2; i54++) {
                                            int iZzs2 = zzetVar7.zzs();
                                            i8 += iZzs2;
                                            zArr3[i54] = iZzs2 > i52;
                                        }
                                        z2 = false;
                                    } else {
                                        boolean z11 = iZzs > i52;
                                        i8 = iZzs * iZzH2;
                                        z2 = false;
                                        Arrays.fill(zzamkVar2.zzl, 0, iZzH2, z11);
                                    }
                                    Arrays.fill(zzamkVar2.zzl, iZzH2, zzamkVar2.zze, z2);
                                    if (i8 > 0) {
                                        zzamkVar2.zza(i8);
                                    }
                                }
                                zzfy zzfyVarZzc6 = zzfxVar2.zzc(1935763823);
                                if (zzfyVarZzc6 != null) {
                                    zzet zzetVar8 = zzfyVarZzc6.zza;
                                    zzetVar8.zzh(8);
                                    int iZzB8 = zzetVar8.zzB();
                                    if ((iZzB8 & 1) == 1) {
                                        zzetVar8.zzk(8);
                                    }
                                    int iZzH3 = zzetVar8.zzH();
                                    if (iZzH3 != 1) {
                                        StringBuilder sb2 = new StringBuilder(String.valueOf(iZzH3).length() + 29);
                                        sb2.append("Unexpected saio entry count: ");
                                        sb2.append(iZzH3);
                                        throw zzat.zzb(sb2.toString(), null);
                                    }
                                    zzamkVar2.zzc += zzalj.zza(iZzB8) == 0 ? zzetVar8.zzz() : zzetVar8.zzJ();
                                }
                                zzfy zzfyVarZzc7 = zzfxVar2.zzc(1936027235);
                                if (zzfyVarZzc7 != null) {
                                    zzl(zzfyVarZzc7.zza, 0, zzamkVar2);
                                }
                                String str3 = zzamjVarZza != null ? zzamjVarZza.zzb : null;
                                zzet zzetVar9 = null;
                                zzet zzetVar10 = null;
                                for (int i55 = 0; i55 < list4.size(); i55++) {
                                    zzfy zzfyVar4 = (zzfy) list4.get(i55);
                                    zzet zzetVar11 = zzfyVar4.zza;
                                    int i56 = zzfyVar4.zzd;
                                    if (i56 == 1935828848) {
                                        zzetVar11.zzh(12);
                                        if (zzetVar11.zzB() == 1936025959) {
                                            zzetVar9 = zzetVar11;
                                        }
                                    } else if (i56 == 1936158820) {
                                        zzetVar11.zzh(12);
                                        if (zzetVar11.zzB() == 1936025959) {
                                            zzetVar10 = zzetVar11;
                                        }
                                    }
                                }
                                if (zzetVar9 == null || zzetVar10 == null) {
                                    z = true;
                                } else {
                                    zzetVar9.zzh(8);
                                    int iZza = zzalj.zza(zzetVar9.zzB());
                                    zzetVar9.zzk(4);
                                    if (iZza == 1) {
                                        zzetVar9.zzk(4);
                                    }
                                    if (zzetVar9.zzB() != 1) {
                                        throw zzat.zzc("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    zzetVar10.zzh(8);
                                    int iZza2 = zzalj.zza(zzetVar10.zzB());
                                    zzetVar10.zzk(4);
                                    if (iZza2 == 1) {
                                        if (zzetVar10.zzz() == 0) {
                                            throw zzat.zzc("Variable length description in sgpd found (unsupported)");
                                        }
                                    } else if (iZza2 >= 2) {
                                        zzetVar10.zzk(4);
                                    }
                                    if (zzetVar10.zzz() != 1) {
                                        throw zzat.zzc("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    z = true;
                                    zzetVar10.zzk(1);
                                    int iZzs3 = zzetVar10.zzs();
                                    int i57 = (iZzs3 & 240) >> 4;
                                    int i58 = iZzs3 & 15;
                                    if (zzetVar10.zzs() == 1) {
                                        int iZzs4 = zzetVar10.zzs();
                                        int i59 = i29;
                                        byte[] bArr3 = new byte[i59];
                                        zzetVar10.zzm(bArr3, 0, i59);
                                        if (iZzs4 == 0) {
                                            int iZzs5 = zzetVar10.zzs();
                                            byte[] bArr4 = new byte[iZzs5];
                                            zzetVar10.zzm(bArr4, 0, iZzs5);
                                            bArr = bArr4;
                                        } else {
                                            bArr = null;
                                        }
                                        zzamkVar2.zzk = true;
                                        zzamkVar2.zzm = new zzamj(true, str3, iZzs4, bArr3, i57, i58, bArr);
                                    }
                                }
                                int size5 = list4.size();
                                for (int i60 = 0; i60 < size5; i60++) {
                                    zzfy zzfyVar5 = (zzfy) list4.get(i60);
                                    if (zzfyVar5.zzd == 1970628964) {
                                        zzet zzetVar12 = zzfyVar5.zza;
                                        zzetVar12.zzh(8);
                                        zzetVar12.zzm(bArr2, 0, 16);
                                        if (Arrays.equals(bArr2, zza)) {
                                            zzl(zzetVar12, 16, zzamkVar2);
                                        }
                                    }
                                }
                                i4 = 8;
                                i6 = 0;
                                i5 = 16;
                                i32 = i3 + 1;
                                i20 = i4;
                                i30 = i6;
                                z5 = z;
                                i29 = i5;
                                i31 = i;
                                size3 = i2;
                                list3 = list;
                            }
                        } else {
                            i = i31;
                            list = list3;
                            i2 = size3;
                            i3 = i32;
                            i4 = i20;
                            z = z5;
                            i5 = i29;
                            i6 = i30;
                        }
                        i32 = i3 + 1;
                        i20 = i4;
                        i30 = i6;
                        z5 = z;
                        i29 = i5;
                        i31 = i;
                        size3 = i2;
                        list3 = list;
                    }
                    int i61 = i30;
                    zzq zzqVarZzn2 = zzn(zzfxVar.zzb);
                    if (zzqVarZzn2 != null) {
                        int size6 = sparseArray3.size();
                        for (int i62 = i61; i62 < size6; i62++) {
                            ((zzalq) sparseArray3.valueAt(i62)).zzb(zzqVarZzn2);
                        }
                    }
                    if (this.zzz != -9223372036854775807L) {
                        int size7 = sparseArray3.size();
                        for (int i63 = i61; i63 < size7; i63++) {
                            zzalq zzalqVar2 = (zzalq) sparseArray3.valueAt(i63);
                            long j9 = this.zzz;
                            int i64 = zzalqVar2.zzf;
                            while (true) {
                                zzamk zzamkVar3 = zzalqVar2.zzb;
                                if (i64 >= zzamkVar3.zze || zzamkVar3.zzi[i64] > j9) {
                                    break;
                                }
                                if (zzamkVar3.zzj[i64]) {
                                    zzalqVar2.zzi = i64;
                                }
                                i64++;
                            }
                        }
                        this.zzz = -9223372036854775807L;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    ((zzfx) arrayDeque.peek()).zzb(zzfxVar);
                }
            }
        }
    }

    private static int zzk(int i) throws zzat {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw zzat.zzb(sb.toString(), null);
    }

    private static void zzl(zzet zzetVar, int i, zzamk zzamkVar) throws zzat {
        zzetVar.zzh(i + 8);
        int iZzB = zzetVar.zzB();
        int i2 = zzalj.zza;
        if ((iZzB & 1) != 0) {
            throw zzat.zzc("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iZzB & 2) != 0;
        int iZzH = zzetVar.zzH();
        if (iZzH == 0) {
            Arrays.fill(zzamkVar.zzl, 0, zzamkVar.zze, false);
            return;
        }
        int i3 = zzamkVar.zze;
        if (iZzH != i3) {
            StringBuilder sb = new StringBuilder(String.valueOf(iZzH).length() + 58 + String.valueOf(i3).length());
            sb.append("Senc sample count ");
            sb.append(iZzH);
            sb.append(" is different from fragment sample count");
            sb.append(i3);
            throw zzat.zzb(sb.toString(), null);
        }
        Arrays.fill(zzamkVar.zzl, 0, iZzH, z);
        zzamkVar.zza(zzetVar.zzd());
        zzet zzetVar2 = zzamkVar.zzn;
        zzetVar.zzm(zzetVar2.zzi(), 0, zzetVar2.zze());
        zzetVar2.zzh(0);
        zzamkVar.zzo = false;
    }

    private static Pair zzm(zzet zzetVar, long j) throws zzat {
        long jZzJ;
        long jZzJ2;
        zzet zzetVar2 = zzetVar;
        zzetVar2.zzh(8);
        int iZza = zzalj.zza(zzetVar2.zzB());
        zzetVar2.zzk(4);
        long jZzz = zzetVar2.zzz();
        if (iZza == 0) {
            jZzJ = zzetVar2.zzz();
            jZzJ2 = zzetVar2.zzz();
        } else {
            jZzJ = zzetVar2.zzJ();
            jZzJ2 = zzetVar2.zzJ();
        }
        long j2 = j + jZzJ2;
        long jZzv = zzfl.zzv(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
        zzetVar2.zzk(2);
        int iZzt = zzetVar2.zzt();
        int[] iArr = new int[iZzt];
        long[] jArr = new long[iZzt];
        long[] jArr2 = new long[iZzt];
        long[] jArr3 = new long[iZzt];
        long j3 = j2;
        long j4 = jZzv;
        int i = 0;
        while (i < iZzt) {
            int iZzB = zzetVar2.zzB();
            if ((Integer.MIN_VALUE & iZzB) != 0) {
                throw zzat.zzb("Unhandled indirect reference", null);
            }
            long jZzz2 = zzetVar2.zzz();
            iArr[i] = iZzB & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jZzJ += jZzz2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jZzv2 = zzfl.zzv(jZzJ, 1000000L, jZzz, RoundingMode.DOWN);
            jArr4[i] = jZzv2 - jArr5[i];
            zzetVar2.zzk(4);
            j3 += (long) iArr[i];
            i++;
            zzetVar2 = zzetVar;
            iZzt = iZzt;
            j4 = jZzv2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jZzv), new zzafm(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static zzq zzn(List list) {
        int i;
        UUID[] uuidArr;
        zzame zzameVar;
        UUID uuid;
        int size = list.size();
        int i2 = 0;
        ArrayList arrayList = null;
        while (i2 < size) {
            zzfy zzfyVar = (zzfy) list.get(i2);
            if (zzfyVar.zzd == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrZzi = zzfyVar.zza.zzi();
                zzet zzetVar = new zzet(bArrZzi);
                if (zzetVar.zze() < 32) {
                    i = i2;
                    zzameVar = null;
                    uuid = zzameVar != null ? null : zzameVar.zza;
                    if (uuid != null) {
                        zzeg.zzc("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    } else {
                        arrayList.add(new zzp(uuid, null, "video/mp4", bArrZzi));
                    }
                } else {
                    zzetVar.zzh(0);
                    int iZzd = zzetVar.zzd();
                    int iZzB = zzetVar.zzB();
                    if (iZzB != iZzd) {
                        StringBuilder sb = new StringBuilder(String.valueOf(iZzB).length() + 52 + String.valueOf(iZzd).length());
                        sb.append("Advertised atom size (");
                        sb.append(iZzB);
                        sb.append(") does not match buffer size: ");
                        sb.append(iZzd);
                        zzeg.zzc("PsshAtomUtil", sb.toString());
                    } else {
                        int iZzB2 = zzetVar.zzB();
                        if (iZzB2 != 1886614376) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(iZzB2).length() + 23);
                            sb2.append("Atom type is not pssh: ");
                            sb2.append(iZzB2);
                            zzeg.zzc("PsshAtomUtil", sb2.toString());
                        } else {
                            int iZza = zzalj.zza(zzetVar.zzB());
                            if (iZza > 1) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(iZza).length() + 26);
                                sb3.append("Unsupported pssh version: ");
                                sb3.append(iZza);
                                zzeg.zzc("PsshAtomUtil", sb3.toString());
                            } else {
                                UUID uuid2 = new UUID(zzetVar.zzD(), zzetVar.zzD());
                                if (iZza == 1) {
                                    int iZzH = zzetVar.zzH();
                                    uuidArr = new UUID[iZzH];
                                    int i3 = 0;
                                    while (i3 < iZzH) {
                                        UUID[] uuidArr2 = uuidArr;
                                        int i4 = i3;
                                        uuidArr2[i4] = new UUID(zzetVar.zzD(), zzetVar.zzD());
                                        i3 = i4 + 1;
                                        i2 = i2;
                                        uuidArr = uuidArr2;
                                    }
                                } else {
                                    uuidArr = null;
                                }
                                i = i2;
                                int iZzH2 = zzetVar.zzH();
                                int iZzd2 = zzetVar.zzd();
                                if (iZzH2 != iZzd2) {
                                    StringBuilder sb4 = new StringBuilder(String.valueOf(iZzH2).length() + 49 + String.valueOf(iZzd2).length());
                                    sb4.append("Atom data size (");
                                    sb4.append(iZzH2);
                                    sb4.append(") does not match the bytes left: ");
                                    sb4.append(iZzd2);
                                    zzeg.zzc("PsshAtomUtil", sb4.toString());
                                    zzameVar = null;
                                    if (zzameVar != null) {
                                    }
                                    if (uuid != null) {
                                    }
                                } else {
                                    byte[] bArr = new byte[iZzH2];
                                    zzetVar.zzm(bArr, 0, iZzH2);
                                    zzameVar = new zzame(uuid2, iZza, bArr, uuidArr);
                                    if (zzameVar != null) {
                                    }
                                    if (uuid != null) {
                                    }
                                }
                            }
                        }
                    }
                    i = i2;
                    zzameVar = null;
                    if (zzameVar != null) {
                    }
                    if (uuid != null) {
                    }
                }
                i2 = i + 1;
            } else {
                i = i2;
            }
            i2 = i + 1;
        }
        if (arrayList == null) {
            return null;
        }
        return new zzq(arrayList);
    }

    private final void zzo(zzahb zzahbVar, zzagy zzagyVar) {
        this.zzI.zzw(zzahbVar);
        this.zzL = true;
        zzagyVar.zza = this.zzO;
        zzi();
    }

    private static final zzalk zzp(SparseArray sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return (zzalk) sparseArray.valueAt(0);
        }
        zzalk zzalkVar = (zzalk) sparseArray.get(i);
        zzalkVar.getClass();
        return zzalkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final boolean zza(zzafz zzafzVar) throws IOException {
        zzahf zzahfVarZza = zzamh.zza(zzafzVar);
        this.zzr = zzahfVarZza != null ? zzgwm.zzj(zzahfVarZza) : zzgwm.zzi();
        return zzahfVarZza == null;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final /* synthetic */ List zzb() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zzc(zzagb zzagbVar) {
        int i;
        int i2 = this.zzd;
        if ((i2 & 32) == 0) {
            zzagbVar = new zzanm(zzagbVar, this.zzc);
        }
        this.zzI = zzagbVar;
        zzi();
        zzahk[] zzahkVarArr = new zzahk[2];
        this.zzJ = zzahkVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            zzahkVarArr[0] = this.zzI.zzu(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        zzahk[] zzahkVarArr2 = (zzahk[]) zzfl.zzb(this.zzJ, i);
        this.zzJ = zzahkVarArr2;
        for (zzahk zzahkVar : zzahkVarArr2) {
            zzahkVar.zzA(zzb);
        }
        List list = this.zze;
        this.zzK = new zzahk[list.size()];
        while (i4 < this.zzK.length) {
            zzahk zzahkVarZzu = this.zzI.zzu(i3, 3);
            zzahkVarZzu.zzA((zzv) list.get(i4));
            this.zzK[i4] = zzahkVarZzu;
            i4++;
            i3++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01ef, code lost:
    
        if (com.google.android.gms.internal.ads.zzgp.zzb(r2.zzg, r12, 4) == false) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01f1, code lost:
    
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01f3, code lost:
    
        r6 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01f4, code lost:
    
        r41.zzH = r6;
        r8.zzc(r11, r4);
        r41.zzE += r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01fe, code lost:
    
        if (r4 <= 0) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0202, code lost:
    
        if (r41.zzG != false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x020b, code lost:
    
        if (com.google.android.gms.internal.ads.zzgp.zzd(r12, 4, r4, r2.zzg) == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x020d, code lost:
    
        r41.zzG = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x021f, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzb("Invalid NAL length", null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0222, code lost:
    
        if (r41.zzH == false) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0224, code lost:
    
        r6 = r41.zzi;
        r6.zza(r4);
        r42.zzc(r6.zzi(), r7, r41.zzF);
        r8.zzc(r6, r41.zzF);
        r4 = r41.zzF;
        r14 = com.google.android.gms.internal.ads.zzgp.zza(r6.zzi(), r6.zze());
        r6.zzh(r7);
        r6.zzf(r14);
        r14 = r2.zzg.zzr;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x0250, code lost:
    
        if (r14 != (-1)) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0252, code lost:
    
        r14 = r41.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0258, code lost:
    
        if (r14.zzb() == 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x025a, code lost:
    
        r14.zza(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x025e, code lost:
    
        r15 = r41.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x0264, code lost:
    
        if (r15.zzb() == r14) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0266, code lost:
    
        r15.zza(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0269, code lost:
    
        r7 = r41.zzp;
        r7.zzc(r9, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0276, code lost:
    
        if ((r3.zzg() & 4) == 0) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0278, code lost:
    
        r7.zze();
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x027c, code lost:
    
        r4 = r8.zza(r42, r4, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0281, code lost:
    
        r41.zzE += r4;
        r41.zzF -= r4;
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0291, code lost:
    
        r1 = r3.zzg();
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0297, code lost:
    
        if (r41.zzG != false) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0299, code lost:
    
        r1 = r1 | 67108864;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x029c, code lost:
    
        r11 = r1;
        r1 = r3.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02a1, code lost:
    
        if (r1 == null) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x02a3, code lost:
    
        r14 = r1.zzc;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x02a7, code lost:
    
        r14 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x02a8, code lost:
    
        r8.zze(r9, r11, r41.zzD, 0, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x02ae, code lost:
    
        r1 = r41.zzo;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x02b4, code lost:
    
        if (r1.isEmpty() != false) goto L554;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x02b6, code lost:
    
        r1 = (com.google.android.gms.internal.ads.zzalo) r1.removeFirst();
        r2 = r41.zzy;
        r15 = r1.zzc;
        r41.zzy = r2 - r15;
        r4 = r1.zza;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x02c7, code lost:
    
        if (r1.zzb == false) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02c9, code lost:
    
        r4 = r4 + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02ca, code lost:
    
        r12 = r4;
        r1 = r41.zzJ;
        r2 = r1.length;
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02cf, code lost:
    
        if (r4 >= r2) goto L557;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02d1, code lost:
    
        r1[r4].zze(r12, 1, r15, r41.zzy, null);
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02e4, code lost:
    
        if (r3.zzh() != false) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02e6, code lost:
    
        r41.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02e9, code lost:
    
        r41.zzs = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02ed, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x080d, code lost:
    
        throw com.google.android.gms.internal.ads.zzat.zzc("Atom size less than header length (unsupported).");
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b2, code lost:
    
        if (r41.zzs != 3) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b4, code lost:
    
        r41.zzD = r3.zzf();
        r2 = r3.zzd.zza.zzg.zzp;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c8, code lost:
    
        if (java.util.Objects.equals(r2, "video/avc") == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ce, code lost:
    
        if ((r41.zzd & 64) == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d0, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00d8, code lost:
    
        if (java.util.Objects.equals(r2, "video/hevc") == false) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00de, code lost:
    
        if ((r41.zzd & 128) == 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e1, code lost:
    
        r2 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        r41.zzG = !r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        if (r3.zzf >= r3.zzi) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:563:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00eb, code lost:
    
        r42.zzf(r41.zzD);
        r1 = r3.zzj();
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00f4, code lost:
    
        if (r1 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f7, code lost:
    
        r2 = r3.zzb;
        r5 = r2.zzn;
        r1 = r1.zzd;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
    
        if (r1 == 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ff, code lost:
    
        r5.zzk(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0108, code lost:
    
        if (r2.zzb(r3.zzf) == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x010a, code lost:
    
        r5.zzk(r5.zzt() * 6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0117, code lost:
    
        if (r3.zzh() != false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0119, code lost:
    
        r41.zzC = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011b, code lost:
    
        r41.zzs = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0126, code lost:
    
        if (r3.zzd.zza.zzh != 1) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0128, code lost:
    
        r41.zzD -= 8;
        r42.zzf(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013f, code lost:
    
        if ("audio/ac4".equals(r3.zzd.zza.zzg.zzp) == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0141, code lost:
    
        r41.zzE = r3.zzi(r41.zzD, 7);
        r2 = r41.zzD;
        r8 = r41.zzk;
        com.google.android.gms.internal.ads.zzafb.zzc(r2, r8);
        r3.zza.zzc(r8, 7);
        r2 = r41.zzE + 7;
        r41.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x015c, code lost:
    
        r2 = r3.zzi(r41.zzD, 0);
        r41.zzE = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0164, code lost:
    
        r41.zzD += r2;
        r41.zzs = 4;
        r41.zzF = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x016e, code lost:
    
        r2 = r3.zzd.zza;
        r8 = r3.zza;
        r9 = r3.zzd();
        r5 = r2.zzk;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x017a, code lost:
    
        if (r5 != 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x017c, code lost:
    
        r2 = r41.zzE;
        r5 = r41.zzD;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0180, code lost:
    
        if (r2 >= r5) goto L553;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0182, code lost:
    
        r41.zzE += r8.zza(r42, r5 - r2, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x018d, code lost:
    
        r11 = r41.zzh;
        r12 = r11.zzi();
        r12[0] = 0;
        r12[1] = 0;
        r12[r25] = 0;
        r13 = 4 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x019f, code lost:
    
        if (r41.zzE >= r41.zzD) goto L558;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01a1, code lost:
    
        r4 = r41.zzF;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01a3, code lost:
    
        if (r4 != 0) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a8, code lost:
    
        if (r41.zzK.length > 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01ac, code lost:
    
        if (r41.zzG != false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01ae, code lost:
    
        r4 = com.google.android.gms.internal.ads.zzgp.zzc(r2.zzg);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01bb, code lost:
    
        if ((r5 + r4) <= (r41.zzD - r41.zzE)) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01bd, code lost:
    
        r4 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01be, code lost:
    
        r42.zzc(r12, r13, r5 + r4);
        r11.zzh(r7);
        r6 = r11.zzB();
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01ca, code lost:
    
        if (r6 < 0) goto L559;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01cc, code lost:
    
        r41.zzF = r6 - r4;
        r6 = r41.zzg;
        r6.zzh(r7);
        r8.zzc(r6, 4);
        r41.zzE += 4;
        r41.zzD += r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01e5, code lost:
    
        if (r41.zzK.length <= 0) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01e7, code lost:
    
        if (r4 <= 0) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:378:0x08ab  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x08ca  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x08d7  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzafy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zzd(zzafz zzafzVar, zzagy zzagyVar) throws IOException {
        char c;
        int i;
        int i2;
        long j;
        long j2;
        long jZzz;
        int i3;
        long j3;
        long jZzv;
        long jZzz2;
        String str;
        String str2;
        long j4;
        int i4;
        while (true) {
            int i5 = this.zzs;
            char c2 = 2;
            int i6 = 0;
            if (i5 == 0) {
                if (this.zzv == 0) {
                    zzet zzetVar = this.zzm;
                    if (!zzafzVar.zzb(zzetVar.zzi(), 0, 8, true)) {
                        long j5 = this.zzN;
                        if (j5 == -1) {
                            this.zzp.zze();
                            return -1;
                        }
                        zzagyVar.zza = j5;
                        this.zzN = -1L;
                        this.zzI.zzw(this.zzq.zzb());
                        this.zzM = true;
                        return 1;
                    }
                    this.zzv = 8;
                    zzetVar.zzh(0);
                    this.zzu = zzetVar.zzz();
                    this.zzt = zzetVar.zzB();
                }
                long j6 = this.zzu;
                if (j6 == 1) {
                    zzet zzetVar2 = this.zzm;
                    zzafzVar.zzc(zzetVar2.zzi(), 8, 8);
                    this.zzv += 8;
                    this.zzu = zzetVar2.zzJ();
                } else if (j6 == 0) {
                    long jZzo = zzafzVar.zzo();
                    if (jZzo == -1) {
                        ArrayDeque arrayDeque = this.zzn;
                        jZzo = !arrayDeque.isEmpty() ? ((zzfx) arrayDeque.peek()).zza : -1L;
                    }
                    if (jZzo != -1) {
                        this.zzu = (jZzo - zzafzVar.zzn()) + ((long) this.zzv);
                    }
                }
                long j7 = this.zzu;
                int i7 = this.zzv;
                long j8 = i7;
                if (j7 < j8) {
                    if (this.zzt != 1718773093 || i7 != 8) {
                        break;
                    }
                    this.zzu = j8;
                    j7 = j8;
                }
                if (this.zzN != -1) {
                    if (this.zzt == 1936286840) {
                        zzet zzetVar3 = this.zzk;
                        zzetVar3.zza((int) j7);
                        System.arraycopy(this.zzm.zzi(), 0, zzetVar3.zzi(), 0, 8);
                        zzafzVar.zzc(zzetVar3.zzi(), 8, (int) (this.zzu - ((long) this.zzv)));
                        this.zzq.zza((zzafm) zzm(new zzfy(1936286840, zzetVar3).zza, zzafzVar.zzm()).second);
                    } else {
                        zzafzVar.zze((int) (j7 - j8), true);
                    }
                    zzi();
                } else {
                    long jZzn = zzafzVar.zzn() - j8;
                    int i8 = this.zzt;
                    if (!(i8 == 1836019558 || i8 == 1835295092) || this.zzL) {
                        if (this.zzt == 1836019558) {
                        }
                        i4 = this.zzt;
                        if (i4 != 1835295092) {
                        }
                    } else if (zzafzVar.zzo() == -1 || this.zzO != -1 || (this.zzd & 512) == 0) {
                        this.zzI.zzw(new zzaha(this.zzA, jZzn));
                        this.zzL = true;
                        if (this.zzt == 1836019558) {
                            SparseArray sparseArray = this.zzf;
                            int size = sparseArray.size();
                            for (int i9 = 0; i9 < size; i9++) {
                                zzamk zzamkVar = ((zzalq) sparseArray.valueAt(i9)).zzb;
                                zzamkVar.zzc = jZzn;
                                zzamkVar.zzb = jZzn;
                            }
                        }
                        i4 = this.zzt;
                        if (i4 != 1835295092) {
                            this.zzC = null;
                            this.zzx = jZzn + this.zzu;
                            this.zzs = 2;
                        } else if (i4 == 1836019574 || i4 == 1953653099 || i4 == 1835297121 || i4 == 1835626086 || i4 == 1937007212 || i4 == 1836019558 || i4 == 1953653094 || i4 == 1836475768 || i4 == 1701082227 || i4 == 1835365473) {
                            long jZzn2 = zzafzVar.zzn();
                            long j9 = this.zzu;
                            long j10 = jZzn2 + j9;
                            if (j9 != this.zzv && i4 == 1835365473) {
                                zzet zzetVar4 = this.zzk;
                                zzetVar4.zza(8);
                                zzafzVar.zzi(zzetVar4.zzi(), 0, 8);
                                zzalj.zzf(zzetVar4);
                                zzafzVar.zzf(zzetVar4.zzg());
                                zzafzVar.zzl();
                            }
                            long j11 = j10 - 8;
                            this.zzn.push(new zzfx(this.zzt, j11));
                            if (this.zzu == this.zzv) {
                                zzj(j11);
                            } else {
                                zzi();
                            }
                        } else if (i4 == 1751411826 || i4 == 1835296868 || i4 == 1836476516 || i4 == 1936286840 || i4 == 1937011556 || i4 == 1937011827 || i4 == 1668576371 || i4 == 1937011555 || i4 == 1937011578 || i4 == 1937013298 || i4 == 1937007471 || i4 == 1668232756 || i4 == 1937011571 || i4 == 1952867444 || i4 == 1952868452 || i4 == 1953196132 || i4 == 1953654136 || i4 == 1953658222 || i4 == 1886614376 || i4 == 1935763834 || i4 == 1935763823 || i4 == 1936027235 || i4 == 1970628964 || i4 == 1935828848 || i4 == 1936158820 || i4 == 1701606260 || i4 == 1835362404 || i4 == 1701671783 || i4 == 1969517665 || i4 == 1801812339 || i4 == 1768715124) {
                            if (this.zzv != 8) {
                                throw zzat.zzc("Leaf atom defines extended atom size (unsupported).");
                            }
                            if (this.zzu > SieveCacheKt.NodeLinkMask) {
                                throw zzat.zzc("Leaf atom with length > 2147483647 (unsupported).");
                            }
                            zzet zzetVar5 = new zzet((int) this.zzu);
                            System.arraycopy(this.zzm.zzi(), 0, zzetVar5.zzi(), 0, 8);
                            this.zzw = zzetVar5;
                            this.zzs = 1;
                        } else {
                            if (this.zzu > SieveCacheKt.NodeLinkMask) {
                                throw zzat.zzc("Skipping atom with length > 2147483647 (unsupported).");
                            }
                            this.zzw = null;
                            this.zzs = 1;
                        }
                    } else {
                        this.zzO = jZzn;
                        zzagyVar.zza = zzafzVar.zzo() - 16;
                        this.zzs = 5;
                    }
                }
                if (this.zzs == 5) {
                    return 1;
                }
            } else if (i5 != 1) {
                long j12 = Long.MAX_VALUE;
                if (i5 == 2) {
                    SparseArray sparseArray2 = this.zzf;
                    int size2 = sparseArray2.size();
                    zzalq zzalqVar = null;
                    for (int i10 = 0; i10 < size2; i10++) {
                        zzamk zzamkVar2 = ((zzalq) sparseArray2.valueAt(i10)).zzb;
                        if (zzamkVar2.zzo) {
                            long j13 = zzamkVar2.zzc;
                            if (j13 < j12) {
                                zzalqVar = (zzalq) sparseArray2.valueAt(i10);
                                j12 = j13;
                            }
                        }
                    }
                    if (zzalqVar == null) {
                        this.zzs = 3;
                    } else {
                        int iZzn = (int) (j12 - zzafzVar.zzn());
                        if (iZzn < 0) {
                            throw zzat.zzb("Offset to encryption data was negative.", null);
                        }
                        zzafzVar.zzf(iZzn);
                        zzamk zzamkVar3 = zzalqVar.zzb;
                        zzet zzetVar6 = zzamkVar3.zzn;
                        zzafzVar.zzc(zzetVar6.zzi(), 0, zzetVar6.zze());
                        zzetVar6.zzh(0);
                        zzamkVar3.zzo = false;
                    }
                } else if (i5 == 5) {
                    zzet zzetVar7 = this.zzk;
                    zzetVar7.zza(16);
                    if (zzafzVar.zzb(zzetVar7.zzi(), 0, 16, true)) {
                        zzetVar7.zzh(0);
                        int iZzB = zzetVar7.zzB();
                        int iZzB2 = zzetVar7.zzB();
                        if (iZzB == 16 && iZzB2 == 1835430511) {
                            zzetVar7.zzk(4);
                            long jZzz3 = zzetVar7.zzz();
                            long jZzo2 = zzafzVar.zzo() - jZzz3;
                            if (jZzz3 <= 0 || jZzz3 > SieveCacheKt.NodeLinkMask || jZzo2 < 0 || jZzo2 < this.zzO) {
                                zzo(new zzaha(this.zzA, this.zzO), zzagyVar);
                            } else {
                                zzagyVar.zza = jZzo2;
                                this.zzs = 6;
                            }
                        } else {
                            zzo(new zzaha(this.zzA, this.zzO), zzagyVar);
                        }
                    } else {
                        zzo(new zzaha(this.zzA, this.zzO), zzagyVar);
                    }
                    int i11 = this.zzs;
                    if (i11 == 6 || i11 == 0) {
                        return 1;
                    }
                } else if (i5 != 6) {
                    zzalq zzalqVar2 = this.zzC;
                    if (zzalqVar2 != null) {
                        c = 2;
                        break;
                    }
                    SparseArray sparseArray3 = this.zzf;
                    int size3 = sparseArray3.size();
                    zzalq zzalqVar3 = null;
                    int i12 = 0;
                    while (i12 < size3) {
                        char c3 = c2;
                        zzalq zzalqVar4 = (zzalq) sparseArray3.valueAt(i12);
                        if ((zzalqVar4.zzk() || zzalqVar4.zzf != zzalqVar4.zzd.zzb) && (!zzalqVar4.zzk() || zzalqVar4.zzh != zzalqVar4.zzb.zzd)) {
                            long jZze = zzalqVar4.zze();
                            if (jZze < j12) {
                                zzalqVar3 = zzalqVar4;
                                j12 = jZze;
                            }
                        }
                        i12++;
                        c2 = c3;
                    }
                    c = c2;
                    if (zzalqVar3 == null) {
                        int iZzn2 = (int) (this.zzx - zzafzVar.zzn());
                        if (iZzn2 < 0) {
                            throw zzat.zzb("Offset to end of mdat was negative.", null);
                        }
                        zzafzVar.zzf(iZzn2);
                        zzi();
                    } else {
                        int iZze = (int) (zzalqVar3.zze() - zzafzVar.zzn());
                        if (iZze < 0) {
                            zzeg.zzc("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            iZze = 0;
                        }
                        zzafzVar.zzf(iZze);
                        this.zzC = zzalqVar3;
                        zzalqVar2 = zzalqVar3;
                    }
                } else {
                    int i13 = 2;
                    int iZzo = (int) (zzafzVar.zzo() - zzafzVar.zzn());
                    zzet zzetVar8 = new zzet(iZzo);
                    zzafzVar.zzc(zzetVar8.zzi(), 0, iZzo);
                    zzetVar8.zzh(0);
                    zzetVar8.zzh(zzetVar8.zzB() == 1 ? 16 : 8);
                    SparseArray sparseArray4 = new SparseArray();
                    SparseArray sparseArray5 = new SparseArray();
                    for (int i14 = 8; zzetVar8.zzd() >= i14; i14 = 8) {
                        int iZzg = zzetVar8.zzg();
                        long jZzz4 = zzetVar8.zzz();
                        int iZzB3 = zzetVar8.zzB();
                        if (jZzz4 == 1) {
                            if (zzetVar8.zzd() < i14) {
                                break;
                            }
                            jZzz4 = zzetVar8.zzD();
                        } else if (jZzz4 == 0) {
                            jZzz4 = ((long) zzetVar8.zze()) - ((long) iZzg);
                        }
                        if (jZzz4 < (jZzz4 == 1 ? 16 : i14)) {
                            break;
                        }
                        long j14 = iZzg;
                        if (jZzz4 > ((long) zzetVar8.zze()) - j14) {
                            break;
                        }
                        if (iZzB3 == 1952871009) {
                            if (jZzz4 < r12 + 16) {
                                zzetVar8.zzh((int) (j14 + jZzz4));
                            } else {
                                int iZza = zzalj.zza(zzetVar8.zzB());
                                int iZzB4 = zzetVar8.zzB();
                                zzalq zzalqVar5 = (zzalq) this.zzf.get(iZzB4);
                                if (zzalqVar5 == null) {
                                    zzetVar8.zzh((int) (j14 + jZzz4));
                                } else {
                                    long j15 = zzalqVar5.zzd.zza.zzc;
                                    int iZzB5 = zzetVar8.zzB();
                                    int i15 = iZzB5 >> 4;
                                    int i16 = iZzB5 >> 2;
                                    int i17 = iZzB5 & 3;
                                    j = jZzz4;
                                    long jZzz5 = zzetVar8.zzz();
                                    int i18 = (i15 & 3) + 1;
                                    int i19 = (i16 & 3) + 1;
                                    int i20 = i17 + 1;
                                    j2 = j14;
                                    if (((iZza == 1 ? 16L : 8L) + ((long) i18) + ((long) i19) + ((long) i20)) * jZzz5 > zzetVar8.zzd()) {
                                        zzetVar8.zzh((int) (j2 + j));
                                    } else {
                                        int i21 = (int) jZzz5;
                                        long[] jArr = new long[i21];
                                        long[] jArr2 = new long[i21];
                                        int i22 = 0;
                                        while (i22 < i21) {
                                            if (iZza == 1) {
                                                jZzz = zzetVar8.zzJ();
                                                i3 = iZza;
                                                iZza = 1;
                                            } else {
                                                jZzz = zzetVar8.zzz();
                                                i3 = iZza;
                                            }
                                            long jZzJ = iZza == 1 ? zzetVar8.zzJ() : zzetVar8.zzz();
                                            zzetVar8.zzk(i18 + i19 + i20);
                                            jArr[i22] = zzfl.zzv(jZzz, 1000000L, j15, RoundingMode.DOWN);
                                            jArr2[i22] = jZzJ;
                                            i22++;
                                            iZza = i3;
                                        }
                                        sparseArray4.put(iZzB4, jArr);
                                        sparseArray5.put(iZzB4, jArr2);
                                    }
                                }
                            }
                        } else {
                            j = jZzz4;
                            j2 = j14;
                        }
                        zzetVar8.zzh((int) (j2 + j));
                    }
                    if (sparseArray4.size() == 0) {
                        zzo(new zzaha(this.zzA, this.zzO), zzagyVar);
                    } else {
                        int iKeyAt = -1;
                        int i23 = -1;
                        int i24 = 0;
                        while (i24 < sparseArray4.size()) {
                            int iKeyAt2 = sparseArray4.keyAt(i24);
                            zzalq zzalqVar6 = (zzalq) this.zzf.get(iKeyAt2);
                            if (zzalqVar6 != null) {
                                int i25 = zzalqVar6.zzd.zza.zzb;
                                if (iKeyAt != -1) {
                                    i2 = iKeyAt;
                                } else if (i25 == i13) {
                                    iKeyAt = iKeyAt2;
                                } else {
                                    i2 = -1;
                                }
                                if (i23 == -1) {
                                    i23 = i25 == 1 ? iKeyAt2 : -1;
                                }
                                iKeyAt = i2;
                            }
                            i24++;
                            i13 = 2;
                        }
                        if (iKeyAt != -1) {
                            i = iKeyAt;
                            zzo(new zzalp(sparseArray4, sparseArray5, this.zzA, this.zzO, i, null), zzagyVar);
                        } else if (i23 != -1) {
                            i = i23;
                            zzo(new zzalp(sparseArray4, sparseArray5, this.zzA, this.zzO, i, null), zzagyVar);
                        } else {
                            iKeyAt = sparseArray4.keyAt(0);
                            i = iKeyAt;
                            zzo(new zzalp(sparseArray4, sparseArray5, this.zzA, this.zzO, i, null), zzagyVar);
                        }
                    }
                    if (this.zzs == 0) {
                        return 1;
                    }
                }
            } else {
                long j16 = this.zzu - ((long) this.zzv);
                zzet zzetVar9 = this.zzw;
                int i26 = (int) j16;
                if (zzetVar9 != null) {
                    zzafzVar.zzc(zzetVar9.zzi(), 8, i26);
                    zzfy zzfyVar = new zzfy(this.zzt, zzetVar9);
                    ArrayDeque arrayDeque2 = this.zzn;
                    if (arrayDeque2.isEmpty()) {
                        int i27 = zzfyVar.zzd;
                        if (i27 == 1936286840) {
                            Pair pairZzm = zzm(zzfyVar.zza, zzafzVar.zzn());
                            zzafn zzafnVar = this.zzq;
                            zzafnVar.zza((zzafm) pairZzm.second);
                            this.zzB = ((Long) pairZzm.first).longValue();
                            if (!this.zzL) {
                                this.zzI.zzw((zzahb) pairZzm.second);
                                this.zzL = true;
                            } else if ((this.zzd & 256) != 0 && !this.zzM && zzafnVar.zzc() > 1) {
                                this.zzN = zzafzVar.zzn();
                            }
                        } else if (i27 == 1701671783) {
                            zzet zzetVar10 = zzfyVar.zza;
                            if (this.zzJ.length != 0) {
                                zzetVar10.zzh(8);
                                int iZza2 = zzalj.zza(zzetVar10.zzB());
                                if (iZza2 == 0) {
                                    String strZzM = zzetVar10.zzM((char) 0);
                                    strZzM.getClass();
                                    String strZzM2 = zzetVar10.zzM((char) 0);
                                    strZzM2.getClass();
                                    long jZzz6 = zzetVar10.zzz();
                                    long jZzv2 = zzfl.zzv(zzetVar10.zzz(), 1000000L, jZzz6, RoundingMode.DOWN);
                                    long j17 = this.zzB;
                                    long j18 = j17 != -9223372036854775807L ? j17 + jZzv2 : -9223372036854775807L;
                                    long jZzv3 = zzfl.zzv(zzetVar10.zzz(), 1000L, jZzz6, RoundingMode.DOWN);
                                    long j19 = j18;
                                    j3 = jZzv2;
                                    jZzv = j19;
                                    jZzz2 = zzetVar10.zzz();
                                    str = strZzM;
                                    str2 = strZzM2;
                                    j4 = jZzv3;
                                } else if (iZza2 != 1) {
                                    StringBuilder sb = new StringBuilder(String.valueOf(iZza2).length() + 35);
                                    sb.append("Skipping unsupported emsg version: ");
                                    sb.append(iZza2);
                                    zzeg.zzc("FragmentedMp4Extractor", sb.toString());
                                } else {
                                    long jZzz7 = zzetVar10.zzz();
                                    jZzv = zzfl.zzv(zzetVar10.zzJ(), 1000000L, jZzz7, RoundingMode.DOWN);
                                    long jZzv4 = zzfl.zzv(zzetVar10.zzz(), 1000L, jZzz7, RoundingMode.DOWN);
                                    long jZzz8 = zzetVar10.zzz();
                                    String strZzM3 = zzetVar10.zzM((char) 0);
                                    strZzM3.getClass();
                                    String strZzM4 = zzetVar10.zzM((char) 0);
                                    strZzM4.getClass();
                                    jZzz2 = jZzz8;
                                    str = strZzM3;
                                    str2 = strZzM4;
                                    j4 = jZzv4;
                                    j3 = -9223372036854775807L;
                                }
                                byte[] bArr = new byte[zzetVar10.zzd()];
                                zzetVar10.zzm(bArr, 0, zzetVar10.zzd());
                                zzet zzetVar11 = new zzet(this.zzl.zza(new zzaja(str, str2, j4, jZzz2, bArr)));
                                int iZzd = zzetVar11.zzd();
                                for (zzahk zzahkVar : this.zzJ) {
                                    zzetVar11.zzh(0);
                                    zzahkVar.zzc(zzetVar11, iZzd);
                                }
                                if (jZzv == -9223372036854775807L) {
                                    this.zzo.addLast(new zzalo(j3, true, iZzd));
                                    this.zzy += iZzd;
                                } else {
                                    ArrayDeque arrayDeque3 = this.zzo;
                                    if (arrayDeque3.isEmpty()) {
                                        for (zzahk zzahkVar2 : this.zzJ) {
                                            zzahkVar2.zze(jZzv, 1, iZzd, 0, null);
                                        }
                                    } else {
                                        arrayDeque3.addLast(new zzalo(jZzv, false, iZzd));
                                        this.zzy += iZzd;
                                    }
                                }
                            }
                        }
                    } else {
                        ((zzfx) arrayDeque2.peek()).zza(zzfyVar);
                    }
                } else {
                    zzafzVar.zzf(i26);
                }
                zzj(zzafzVar.zzn());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zze(long j, long j2) {
        SparseArray sparseArray = this.zzf;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((zzalq) sparseArray.valueAt(i)).zzc();
        }
        this.zzo.clear();
        this.zzy = 0;
        this.zzp.zzd();
        this.zzz = j2;
        this.zzn.clear();
        this.zzO = -1L;
        zzi();
    }

    @Override // com.google.android.gms.internal.ads.zzafy
    public final void zzf() {
    }

    final /* synthetic */ void zzh(long j, zzet zzetVar) {
        zzafl.zza(j, zzetVar, this.zzK);
    }

    public zzalr(zzanj zzanjVar, int i, zzfi zzfiVar, zzami zzamiVar, List list, zzahk zzahkVar) {
        this.zzc = zzanjVar;
        this.zzd = i;
        this.zze = Collections.unmodifiableList(list);
        this.zzl = new zzajb();
        this.zzm = new zzet(16);
        this.zzg = new zzet(zzgp.zza);
        this.zzh = new zzet(6);
        this.zzi = new zzet();
        byte[] bArr = new byte[16];
        this.zzj = bArr;
        this.zzk = new zzet(bArr);
        this.zzn = new ArrayDeque();
        this.zzo = new ArrayDeque();
        this.zzf = new SparseArray();
        this.zzr = zzgwm.zzi();
        this.zzA = -9223372036854775807L;
        this.zzz = -9223372036854775807L;
        this.zzB = -9223372036854775807L;
        this.zzI = zzagb.zza;
        this.zzJ = new zzahk[0];
        this.zzK = new zzahk[0];
        this.zzp = new zzgz(new zzgy() { // from class: com.google.android.gms.internal.ads.zzaln
            @Override // com.google.android.gms.internal.ads.zzgy
            public final /* synthetic */ void zza(long j, zzet zzetVar) {
                this.zza.zzh(j, zzetVar);
            }
        });
        this.zzq = new zzafn();
        this.zzN = -1L;
        this.zzO = -1L;
    }
}
