package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.android.ump:user-messaging-platform@@4.0.0 */
/* JADX INFO: loaded from: classes12.dex */
final class zzrt<T> implements zzsa<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzsw.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final zzrq zze;
    private final boolean zzf;
    private final int[] zzg;
    private final int zzh;
    private final zzsp zzi;
    private final zzqb zzj;

    private zzrt(int[] iArr, Object[] objArr, int i, int i2, zzrq zzrqVar, boolean z, int[] iArr2, int i3, int i4, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        boolean z2 = false;
        if (zzqbVar != null && (zzrqVar instanceof zzqk)) {
            z2 = true;
        }
        this.zzf = z2;
        this.zzg = iArr2;
        this.zzh = i3;
        this.zzi = zzspVar;
        this.zzj = zzqbVar;
        this.zze = zzrqVar;
    }

    private static boolean zzA(Object obj, int i, zzsa zzsaVar) {
        return zzsaVar.zzh(zzsw.zzf(obj, i & 1048575));
    }

    private static boolean zzB(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzqm) {
            return ((zzqm) obj).zzD();
        }
        return true;
    }

    private final boolean zzC(Object obj, int i, int i2) {
        return zzsw.zzc(obj, (long) (zzm(i2) & 1048575)) == i;
    }

    private static boolean zzD(Object obj, long j) {
        return ((Boolean) zzsw.zzf(obj, j)).booleanValue();
    }

    private static final void zzE(int i, Object obj, zztb zztbVar) throws IOException {
        if (obj instanceof String) {
            zztbVar.zzF(i, (String) obj);
        } else {
            zztbVar.zzd(i, (zzpm) obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static zzrt zzi(Class cls, zzrn zzrnVar, zzrv zzrvVar, zzrc zzrcVar, zzsp zzspVar, zzqb zzqbVar, zzrl zzrlVar) {
        int i;
        int iCharAt;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int[] iArr;
        int i7;
        int i8;
        char cCharAt;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        char cCharAt8;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        String str;
        int iObjectFieldOffset;
        char c;
        int iObjectFieldOffset2;
        int i21;
        int i22;
        int i23;
        Field fieldZzs;
        char cCharAt9;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldZzs2;
        Object obj2;
        Field fieldZzs3;
        int i29;
        char cCharAt10;
        int i30;
        char cCharAt11;
        int i31;
        char cCharAt12;
        int i32;
        char cCharAt13;
        if (!(zzrnVar instanceof zzrz)) {
            throw null;
        }
        zzrz zzrzVar = (zzrz) zzrnVar;
        String strZzd = zzrzVar.zzd();
        int length = strZzd.length();
        char c2 = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i33 = 1;
            while (true) {
                i = i33 + 1;
                if (strZzd.charAt(i33) < 55296) {
                    break;
                }
                i33 = i;
            }
        } else {
            i = 1;
        }
        int i34 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i35 = iCharAt2 & 8191;
            int i36 = 13;
            while (true) {
                i32 = i34 + 1;
                cCharAt13 = strZzd.charAt(i34);
                if (cCharAt13 < 55296) {
                    break;
                }
                i35 |= (cCharAt13 & 8191) << i36;
                i36 += 13;
                i34 = i32;
            }
            iCharAt2 = i35 | (cCharAt13 << i36);
            i34 = i32;
        }
        if (iCharAt2 == 0) {
            i3 = 0;
            i6 = 0;
            iCharAt = 0;
            i2 = 0;
            i4 = 0;
            i5 = 0;
            iArr = zza;
            i7 = 0;
        } else {
            int i37 = i34 + 1;
            int iCharAt3 = strZzd.charAt(i34);
            if (iCharAt3 >= 55296) {
                int i38 = iCharAt3 & 8191;
                int i39 = 13;
                while (true) {
                    i15 = i37 + 1;
                    cCharAt8 = strZzd.charAt(i37);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i38 |= (cCharAt8 & 8191) << i39;
                    i39 += 13;
                    i37 = i15;
                }
                iCharAt3 = i38 | (cCharAt8 << i39);
                i37 = i15;
            }
            int i40 = i37 + 1;
            int iCharAt4 = strZzd.charAt(i37);
            if (iCharAt4 >= 55296) {
                int i41 = iCharAt4 & 8191;
                int i42 = 13;
                while (true) {
                    i14 = i40 + 1;
                    cCharAt7 = strZzd.charAt(i40);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i41 |= (cCharAt7 & 8191) << i42;
                    i42 += 13;
                    i40 = i14;
                }
                iCharAt4 = i41 | (cCharAt7 << i42);
                i40 = i14;
            }
            int i43 = i40 + 1;
            int iCharAt5 = strZzd.charAt(i40);
            if (iCharAt5 >= 55296) {
                int i44 = iCharAt5 & 8191;
                int i45 = 13;
                while (true) {
                    i13 = i43 + 1;
                    cCharAt6 = strZzd.charAt(i43);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i44 |= (cCharAt6 & 8191) << i45;
                    i45 += 13;
                    i43 = i13;
                }
                iCharAt5 = i44 | (cCharAt6 << i45);
                i43 = i13;
            }
            int i46 = i43 + 1;
            int iCharAt6 = strZzd.charAt(i43);
            if (iCharAt6 >= 55296) {
                int i47 = iCharAt6 & 8191;
                int i48 = 13;
                while (true) {
                    i12 = i46 + 1;
                    cCharAt5 = strZzd.charAt(i46);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt5 & 8191) << i48;
                    i48 += 13;
                    i46 = i12;
                }
                iCharAt6 = i47 | (cCharAt5 << i48);
                i46 = i12;
            }
            int i49 = i46 + 1;
            iCharAt = strZzd.charAt(i46);
            if (iCharAt >= 55296) {
                int i50 = iCharAt & 8191;
                int i51 = 13;
                while (true) {
                    i11 = i49 + 1;
                    cCharAt4 = strZzd.charAt(i49);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt4 & 8191) << i51;
                    i51 += 13;
                    i49 = i11;
                }
                iCharAt = i50 | (cCharAt4 << i51);
                i49 = i11;
            }
            int i52 = i49 + 1;
            int iCharAt7 = strZzd.charAt(i49);
            if (iCharAt7 >= 55296) {
                int i53 = iCharAt7 & 8191;
                int i54 = 13;
                while (true) {
                    i10 = i52 + 1;
                    cCharAt3 = strZzd.charAt(i52);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt3 & 8191) << i54;
                    i54 += 13;
                    i52 = i10;
                }
                iCharAt7 = i53 | (cCharAt3 << i54);
                i52 = i10;
            }
            int i55 = i52 + 1;
            int iCharAt8 = strZzd.charAt(i52);
            if (iCharAt8 >= 55296) {
                int i56 = iCharAt8 & 8191;
                int i57 = 13;
                while (true) {
                    i9 = i55 + 1;
                    cCharAt2 = strZzd.charAt(i55);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt2 & 8191) << i57;
                    i57 += 13;
                    i55 = i9;
                }
                iCharAt8 = i56 | (cCharAt2 << i57);
                i55 = i9;
            }
            int i58 = i55 + 1;
            int iCharAt9 = strZzd.charAt(i55);
            if (iCharAt9 >= 55296) {
                int i59 = iCharAt9 & 8191;
                int i60 = 13;
                while (true) {
                    i8 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i8;
                }
                iCharAt9 = i59 | (cCharAt << i60);
                i58 = i8;
            }
            int i61 = iCharAt3 + iCharAt3 + iCharAt4;
            int[] iArr2 = new int[iCharAt9 + iCharAt7 + iCharAt8];
            int i62 = iCharAt7;
            i2 = iCharAt5;
            i3 = i62;
            i4 = iCharAt6;
            i5 = iCharAt9;
            i6 = i61;
            iArr = iArr2;
            i7 = iCharAt3;
            i34 = i58;
        }
        Unsafe unsafe = zzb;
        Object[] objArrZze = zzrzVar.zze();
        Class<?> cls2 = zzrzVar.zza().getClass();
        int i63 = i5 + i3;
        int i64 = iCharAt + iCharAt;
        int[] iArr3 = new int[iCharAt * 3];
        Object[] objArr = new Object[i64];
        int i65 = i5;
        int i66 = i63;
        int i67 = 0;
        int i68 = 0;
        while (i34 < length) {
            int i69 = i34 + 1;
            int iCharAt10 = strZzd.charAt(i34);
            if (iCharAt10 >= c2) {
                int i70 = iCharAt10 & 8191;
                int i71 = i69;
                int i72 = 13;
                while (true) {
                    i31 = i71 + 1;
                    cCharAt12 = strZzd.charAt(i71);
                    if (cCharAt12 < c2) {
                        break;
                    }
                    i70 |= (cCharAt12 & 8191) << i72;
                    i72 += 13;
                    i71 = i31;
                }
                iCharAt10 = i70 | (cCharAt12 << i72);
                i16 = i31;
            } else {
                i16 = i69;
            }
            int i73 = i16 + 1;
            int iCharAt11 = strZzd.charAt(i16);
            if (iCharAt11 >= c2) {
                int i74 = iCharAt11 & 8191;
                int i75 = i73;
                int i76 = 13;
                while (true) {
                    i30 = i75 + 1;
                    cCharAt11 = strZzd.charAt(i75);
                    if (cCharAt11 < c2) {
                        break;
                    }
                    i74 |= (cCharAt11 & 8191) << i76;
                    i76 += 13;
                    i75 = i30;
                }
                iCharAt11 = i74 | (cCharAt11 << i76);
                i17 = i30;
            } else {
                i17 = i73;
            }
            if ((iCharAt11 & 1024) != 0) {
                iArr[i67] = i68;
                i67++;
            }
            int i77 = iCharAt11 & 255;
            zzrz zzrzVar2 = zzrzVar;
            int i78 = iCharAt11 & 2048;
            if (i77 >= 51) {
                int i79 = i17 + 1;
                int iCharAt12 = strZzd.charAt(i17);
                char c3 = 55296;
                if (iCharAt12 >= 55296) {
                    int i80 = iCharAt12 & 8191;
                    int i81 = i79;
                    int i82 = 13;
                    while (true) {
                        i29 = i81 + 1;
                        cCharAt10 = strZzd.charAt(i81);
                        if (cCharAt10 < c3) {
                            break;
                        }
                        i80 |= (cCharAt10 & 8191) << i82;
                        i82 += 13;
                        i81 = i29;
                        c3 = 55296;
                    }
                    iCharAt12 = i80 | (cCharAt10 << i82);
                    i26 = i29;
                } else {
                    i26 = i79;
                }
                int i83 = i26;
                int i84 = i77 - 51;
                i18 = length;
                if (i84 == 9 || i84 == 17) {
                    i27 = i6 + 1;
                    int i85 = i68 / 3;
                    objArr[i85 + i85 + 1] = objArrZze[i6];
                } else {
                    if (i84 != 12) {
                        i28 = i78;
                    } else if (zzrzVar2.zzc() == 1 || i78 != 0) {
                        i27 = i6 + 1;
                        int i86 = i68 / 3;
                        objArr[i86 + i86 + 1] = objArrZze[i6];
                    } else {
                        i28 = 0;
                    }
                    int i87 = iCharAt12 + iCharAt12;
                    obj = objArrZze[i87];
                    int i88 = i28;
                    if (obj instanceof Field) {
                        fieldZzs2 = zzs(cls2, (String) obj);
                        objArrZze[i87] = fieldZzs2;
                    } else {
                        fieldZzs2 = (Field) obj;
                    }
                    int i89 = i7;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs2);
                    int i90 = i87 + 1;
                    obj2 = objArrZze[i90];
                    i19 = i89;
                    if (obj2 instanceof Field) {
                        fieldZzs3 = zzs(cls2, (String) obj2);
                        objArrZze[i90] = fieldZzs3;
                    } else {
                        fieldZzs3 = (Field) obj2;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzs3);
                    str = strZzd;
                    i22 = i88;
                    i17 = i83;
                    i21 = 0;
                    c = 55296;
                }
                i6 = i27;
                i28 = i78;
                int i872 = iCharAt12 + iCharAt12;
                obj = objArrZze[i872];
                int i882 = i28;
                if (obj instanceof Field) {
                }
                int i892 = i7;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs2);
                int i902 = i872 + 1;
                obj2 = objArrZze[i902];
                i19 = i892;
                if (obj2 instanceof Field) {
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzs3);
                str = strZzd;
                i22 = i882;
                i17 = i83;
                i21 = 0;
                c = 55296;
            } else {
                i18 = length;
                i19 = i7;
                int i91 = i6 + 1;
                Field fieldZzs4 = zzs(cls2, (String) objArrZze[i6]);
                if (i77 == 9 || i77 == 17) {
                    i20 = i91;
                    int i92 = i68 / 3;
                    objArr[i92 + i92 + 1] = fieldZzs4.getType();
                } else {
                    if (i77 == 27) {
                        i24 = i91;
                        i25 = 1;
                        i6 += 2;
                    } else if (i77 == 49) {
                        i6 += 2;
                        i24 = i91;
                        i25 = 1;
                    } else if (i77 == 12 || i77 == 30 || i77 == 44) {
                        if (zzrzVar2.zzc() == 1 || i78 != 0) {
                            i6 += 2;
                            int i93 = i68 / 3;
                            objArr[i93 + i93 + 1] = objArrZze[i91];
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                            if ((iCharAt11 & 4096) != 0 || i77 > 17) {
                                c = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i21 = 0;
                            } else {
                                int i94 = i17 + 1;
                                int iCharAt13 = str.charAt(i17);
                                if (iCharAt13 >= 55296) {
                                    int i95 = iCharAt13 & 8191;
                                    int i96 = 13;
                                    while (true) {
                                        i23 = i94 + 1;
                                        cCharAt9 = str.charAt(i94);
                                        if (cCharAt9 < 55296) {
                                            break;
                                        }
                                        i95 |= (cCharAt9 & 8191) << i96;
                                        i96 += 13;
                                        i94 = i23;
                                    }
                                    iCharAt13 = i95 | (cCharAt9 << i96);
                                } else {
                                    i23 = i94;
                                }
                                int i97 = i19 + i19 + (iCharAt13 / 32);
                                Object obj3 = objArrZze[i97];
                                if (obj3 instanceof Field) {
                                    fieldZzs = (Field) obj3;
                                } else {
                                    fieldZzs = zzs(cls2, (String) obj3);
                                    objArrZze[i97] = fieldZzs;
                                }
                                int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzs);
                                i21 = iCharAt13 % 32;
                                i17 = i23;
                                c = 55296;
                                iObjectFieldOffset2 = iObjectFieldOffset3;
                            }
                            if (i77 >= 18 && i77 <= 49) {
                                iArr[i66] = iObjectFieldOffset;
                                i66++;
                            }
                            i22 = i78;
                        } else {
                            str = strZzd;
                            i6 = i91;
                            i78 = 0;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                            if ((iCharAt11 & 4096) != 0) {
                                c = 55296;
                                iObjectFieldOffset2 = 1048575;
                                i21 = 0;
                                if (i77 >= 18) {
                                    iArr[i66] = iObjectFieldOffset;
                                    i66++;
                                }
                                i22 = i78;
                            }
                        }
                    } else if (i77 == 50) {
                        int i98 = i6 + 2;
                        int i99 = i65 + 1;
                        iArr[i65] = i68;
                        int i100 = i68 / 3;
                        int i101 = i100 + i100;
                        objArr[i101] = objArrZze[i91];
                        if (i78 != 0) {
                            objArr[i101 + 1] = objArrZze[i98];
                            i6 += 3;
                            str = strZzd;
                            i65 = i99;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        } else {
                            i6 = i98;
                            i65 = i99;
                            i78 = 0;
                            str = strZzd;
                            iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                            if ((iCharAt11 & 4096) != 0) {
                            }
                        }
                    } else {
                        i20 = i91;
                    }
                    int i102 = i68 / 3;
                    objArr[i102 + i102 + i25] = objArrZze[i24];
                    str = strZzd;
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                    if ((iCharAt11 & 4096) != 0) {
                    }
                }
                str = strZzd;
                i6 = i20;
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzs4);
                if ((iCharAt11 & 4096) != 0) {
                }
            }
            int i103 = i68 + 1;
            iArr3[i68] = iCharAt10;
            int i104 = i68 + 2;
            iArr3[i103] = ((iCharAt11 & 512) != 0 ? 536870912 : 0) | ((iCharAt11 & 256) != 0 ? 268435456 : 0) | (i22 != 0 ? Integer.MIN_VALUE : 0) | (i77 << 20) | iObjectFieldOffset;
            i68 += 3;
            iArr3[i104] = (i21 << 20) | iObjectFieldOffset2;
            i34 = i17;
            strZzd = str;
            c2 = c;
            zzrzVar = zzrzVar2;
            length = i18;
            i7 = i19;
        }
        return new zzrt(iArr3, objArr, i2, i4, zzrzVar.zza(), false, iArr, i5, i63, zzrvVar, zzrcVar, zzspVar, zzqbVar, zzrlVar);
    }

    private static double zzj(Object obj, long j) {
        return ((Double) zzsw.zzf(obj, j)).doubleValue();
    }

    private static float zzk(Object obj, long j) {
        return ((Float) zzsw.zzf(obj, j)).floatValue();
    }

    private static int zzl(Object obj, long j) {
        return ((Integer) zzsw.zzf(obj, j)).intValue();
    }

    private final int zzm(int i) {
        return this.zzc[i + 2];
    }

    private static int zzn(int i) {
        return (i >>> 20) & 255;
    }

    private final int zzo(int i) {
        return this.zzc[i + 1];
    }

    private static long zzp(Object obj, long j) {
        return ((Long) zzsw.zzf(obj, j)).longValue();
    }

    private final zzsa zzq(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzsa zzsaVar = (zzsa) objArr[i3];
        if (zzsaVar != null) {
            return zzsaVar;
        }
        zzsa zzsaVarZzb = zzrx.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzsaVarZzb;
        return zzsaVarZzb;
    }

    private final Object zzr(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private static Field zzs(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    private final void zzt(Object obj, Object obj2, int i) {
        if (zzy(obj2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzsa zzsaVarZzq = zzq(i);
            if (!zzy(obj, i)) {
                if (zzB(object)) {
                    Object objZzc = zzsaVarZzq.zzc();
                    zzsaVarZzq.zze(objZzc, object);
                    unsafe.putObject(obj, j, objZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzv(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object objZzc2 = zzsaVarZzq.zzc();
                zzsaVarZzq.zze(objZzc2, object2);
                unsafe.putObject(obj, j, objZzc2);
                object2 = objZzc2;
            }
            zzsaVarZzq.zze(object2, object);
        }
    }

    private final void zzu(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzC(obj2, i2, i)) {
            int iZzo = zzo(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzo;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzsa zzsaVarZzq = zzq(i);
            if (!zzC(obj, i2, i)) {
                if (zzB(object)) {
                    Object objZzc = zzsaVarZzq.zzc();
                    zzsaVarZzq.zze(objZzc, object);
                    unsafe.putObject(obj, j, objZzc);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzw(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzB(object2)) {
                Object objZzc2 = zzsaVarZzq.zzc();
                zzsaVarZzq.zze(objZzc2, object2);
                unsafe.putObject(obj, j, objZzc2);
                object2 = objZzc2;
            }
            zzsaVarZzq.zze(object2, object);
        }
    }

    private final void zzv(Object obj, int i) {
        int iZzm = zzm(i);
        long j = 1048575 & iZzm;
        if (j == 1048575) {
            return;
        }
        zzsw.zzq(obj, j, (1 << (iZzm >>> 20)) | zzsw.zzc(obj, j));
    }

    private final void zzw(Object obj, int i, int i2) {
        zzsw.zzq(obj, zzm(i2) & 1048575, i);
    }

    private final boolean zzx(Object obj, Object obj2, int i) {
        return zzy(obj, i) == zzy(obj2, i);
    }

    private final boolean zzy(Object obj, int i) {
        int iZzm = zzm(i);
        long j = iZzm & 1048575;
        if (j != 1048575) {
            return (zzsw.zzc(obj, j) & (1 << (iZzm >>> 20))) != 0;
        }
        int iZzo = zzo(i);
        long j2 = iZzo & 1048575;
        switch (zzn(iZzo)) {
            case 0:
                return Double.doubleToRawLongBits(zzsw.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzsw.zzb(obj, j2)) != 0;
            case 2:
                return zzsw.zzd(obj, j2) != 0;
            case 3:
                return zzsw.zzd(obj, j2) != 0;
            case 4:
                return zzsw.zzc(obj, j2) != 0;
            case 5:
                return zzsw.zzd(obj, j2) != 0;
            case 6:
                return zzsw.zzc(obj, j2) != 0;
            case 7:
                return zzsw.zzw(obj, j2);
            case 8:
                Object objZzf = zzsw.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzpm) {
                    return !zzpm.zzb.equals(objZzf);
                }
                throw new IllegalArgumentException();
            case 9:
                return zzsw.zzf(obj, j2) != null;
            case 10:
                return !zzpm.zzb.equals(zzsw.zzf(obj, j2));
            case 11:
                return zzsw.zzc(obj, j2) != 0;
            case 12:
                return zzsw.zzc(obj, j2) != 0;
            case 13:
                return zzsw.zzc(obj, j2) != 0;
            case 14:
                return zzsw.zzd(obj, j2) != 0;
            case 15:
                return zzsw.zzc(obj, j2) != 0;
            case 16:
                return zzsw.zzd(obj, j2) != 0;
            case 17:
                return zzsw.zzf(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    private final boolean zzz(Object obj, int i, int i2, int i3, int i4) {
        return i2 == 1048575 ? zzy(obj, i) : (i3 & i4) != 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x0550  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int zza(Object obj) {
        int i;
        int iZzC;
        int iZzC2;
        int iZzD;
        int iZzC3;
        int iZzC4;
        int iZzC5;
        int iZzd;
        int iZzC6;
        int iZzi;
        int size;
        int iZzm;
        int iZzC7;
        int iZzC8;
        int iZzC9;
        int iZzj;
        int iZzC10;
        int iZzC11;
        int iZzD2;
        int iZzf;
        int iZzC12;
        int iZzC13;
        int iZza;
        int iZzC14;
        int iZzC15;
        int iZzC16;
        int iZzd2;
        int iZzC17;
        zzrt<T> zzrtVar = this;
        Object obj2 = obj;
        Unsafe unsafe = zzb;
        int i2 = 0;
        int i3 = 0;
        int iZzC18 = 0;
        int i4 = 1048575;
        while (true) {
            int[] iArr = zzrtVar.zzc;
            if (i2 >= iArr.length) {
                int iZza2 = iZzC18 + ((zzqm) obj).zzc.zza();
                if (!zzrtVar.zzf) {
                    return iZza2;
                }
                zzsi zzsiVar = ((zzqk) obj).zzb.zza;
                int iZzc = zzsiVar.zzc();
                int iZzc2 = 0;
                for (int i5 = 0; i5 < iZzc; i5++) {
                    Map.Entry entryZzg = zzsiVar.zzg(i5);
                    iZzc2 += zzqf.zzc((zzqe) ((zzse) entryZzg).zza(), entryZzg.getValue());
                }
                for (Map.Entry entry : zzsiVar.zzd()) {
                    iZzc2 += zzqf.zzc((zzqe) entry.getKey(), entry.getValue());
                }
                return iZza2 + iZzc2;
            }
            int iZzo = zzrtVar.zzo(i2);
            int iZzn = zzn(iZzo);
            int i6 = iArr[i2];
            int i7 = iArr[i2 + 2];
            int i8 = i7 & 1048575;
            if (iZzn <= 17) {
                if (i8 != i4) {
                    i3 = i8 == 1048575 ? 0 : unsafe.getInt(obj2, i8);
                    i4 = i8;
                }
                i = 1 << (i7 >>> 20);
            } else {
                i = 0;
            }
            int i9 = iZzo & 1048575;
            if (iZzn >= zzqg.DOUBLE_LIST_PACKED.zza()) {
                zzqg.SINT64_LIST_PACKED.zza();
            }
            long j = i9;
            switch (iZzn) {
                case 0:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC18 += zzpv.zzC(i6 << 3) + 8;
                    }
                    break;
                case 1:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC = zzpv.zzC(i6 << 3);
                        iZzC4 = iZzC + 4;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        long j2 = unsafe.getLong(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzD(j2);
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        long j3 = unsafe.getLong(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzD(j3);
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        long j4 = unsafe.getInt(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzD(j4);
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC3 = zzpv.zzC(i6 << 3);
                        iZzC4 = iZzC3 + 8;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC = zzpv.zzC(i6 << 3);
                        iZzC4 = iZzC + 4;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC4 = zzpv.zzC(i6 << 3) + 1;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        int i10 = i6 << 3;
                        Object object = unsafe.getObject(obj2, j);
                        if (object instanceof zzpm) {
                            iZzC5 = zzpv.zzC(i10);
                            iZzd = ((zzpm) object).zzd();
                            iZzC6 = zzpv.zzC(iZzd);
                            iZzC4 = iZzC5 + iZzC6 + iZzd;
                            iZzC18 += iZzC4;
                        } else {
                            iZzC2 = zzpv.zzC(i10);
                            iZzD = zzpv.zzB((String) object);
                            iZzC4 = iZzC2 + iZzD;
                            iZzC18 += iZzC4;
                        }
                    }
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzi = zzsc.zzi(i6, unsafe.getObject(obj2, j), zzrtVar.zzq(i2));
                        iZzC18 += iZzi;
                    }
                    break;
                case 10:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        zzpm zzpmVar = (zzpm) unsafe.getObject(obj2, j);
                        iZzC5 = zzpv.zzC(i6 << 3);
                        iZzd = zzpmVar.zzd();
                        iZzC6 = zzpv.zzC(iZzd);
                        iZzC4 = iZzC5 + iZzC6 + iZzd;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        int i11 = unsafe.getInt(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzC(i11);
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        long j5 = unsafe.getInt(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzD(j5);
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC = zzpv.zzC(i6 << 3);
                        iZzC4 = iZzC + 4;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzC3 = zzpv.zzC(i6 << 3);
                        iZzC4 = iZzC3 + 8;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        int i12 = unsafe.getInt(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzC((i12 >> 31) ^ (i12 + i12));
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        long j6 = unsafe.getLong(obj2, j);
                        iZzC2 = zzpv.zzC(i6 << 3);
                        iZzD = zzpv.zzD((j6 >> 63) ^ (j6 + j6));
                        iZzC4 = iZzC2 + iZzD;
                        iZzC18 += iZzC4;
                    }
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.zzz(obj2, i2, i4, i3, i)) {
                        iZzi = zzsc.zza(i6, (zzrq) unsafe.getObject(obj2, j), zzrtVar.zzq(i2));
                        iZzC18 += iZzi;
                    }
                    break;
                case 18:
                    iZzi = zzsc.zze(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 19:
                    iZzi = zzsc.zzc(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj2, j);
                    int i13 = zzsc.zza;
                    iZzC8 = list.size() == 0 ? 0 : zzsc.zzh(list) + (list.size() * zzpv.zzC(i6 << 3));
                    iZzC18 += iZzC8;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj2, j);
                    int i14 = zzsc.zza;
                    size = list2.size();
                    if (size != 0) {
                        iZzm = zzsc.zzm(list2);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj2, j);
                    int i15 = zzsc.zza;
                    size = list3.size();
                    if (size != 0) {
                        iZzm = zzsc.zzg(list3);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 23:
                    iZzi = zzsc.zze(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 24:
                    iZzi = zzsc.zzc(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj2, j);
                    int i16 = zzsc.zza;
                    int size2 = list4.size();
                    iZzi = size2 == 0 ? 0 : size2 * (zzpv.zzC(i6 << 3) + 1);
                    iZzC18 += iZzi;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj2, j);
                    int i17 = zzsc.zza;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        iZzC8 = zzpv.zzC(i6 << 3) * size3;
                        if (list5 instanceof zzrb) {
                            zzrb zzrbVar = (zzrb) list5;
                            for (int i18 = 0; i18 < size3; i18++) {
                                Object objZza = zzrbVar.zza();
                                if (objZza instanceof zzpm) {
                                    int iZzd3 = ((zzpm) objZza).zzd();
                                    iZzC8 += zzpv.zzC(iZzd3) + iZzd3;
                                } else {
                                    iZzC8 += zzpv.zzB((String) objZza);
                                }
                            }
                        } else {
                            for (int i19 = 0; i19 < size3; i19++) {
                                Object obj3 = list5.get(i19);
                                if (obj3 instanceof zzpm) {
                                    int iZzd4 = ((zzpm) obj3).zzd();
                                    iZzC8 += zzpv.zzC(iZzd4) + iZzd4;
                                } else {
                                    iZzC8 += zzpv.zzB((String) obj3);
                                }
                            }
                        }
                    }
                    iZzC18 += iZzC8;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj2, j);
                    zzsa zzsaVarZzq = zzrtVar.zzq(i2);
                    int i20 = zzsc.zza;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        iZzC9 = 0;
                    } else {
                        iZzC9 = zzpv.zzC(i6 << 3) * size4;
                        for (int i21 = 0; i21 < size4; i21++) {
                            Object obj4 = list6.get(i21);
                            if (obj4 instanceof zzra) {
                                iZzj = ((zzra) obj4).zza();
                                iZzC10 = zzpv.zzC(iZzj);
                            } else {
                                iZzj = ((zzpa) obj4).zzj(zzsaVarZzq);
                                iZzC10 = zzpv.zzC(iZzj);
                            }
                            iZzC9 += iZzC10 + iZzj;
                        }
                    }
                    iZzC18 += iZzC9;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj2, j);
                    int i22 = zzsc.zza;
                    int size5 = list7.size();
                    if (size5 == 0) {
                        iZzC11 = 0;
                    } else {
                        iZzC11 = size5 * zzpv.zzC(i6 << 3);
                        for (int i23 = 0; i23 < list7.size(); i23++) {
                            int iZzd5 = ((zzpm) list7.get(i23)).zzd();
                            iZzC11 += zzpv.zzC(iZzd5) + iZzd5;
                        }
                    }
                    iZzC18 += iZzC11;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj2, j);
                    int i24 = zzsc.zza;
                    size = list8.size();
                    if (size != 0) {
                        iZzm = zzsc.zzl(list8);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj2, j);
                    int i25 = zzsc.zza;
                    size = list9.size();
                    if (size != 0) {
                        iZzm = zzsc.zzb(list9);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 31:
                    iZzi = zzsc.zzc(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 32:
                    iZzi = zzsc.zze(i6, (List) unsafe.getObject(obj2, j), false);
                    iZzC18 += iZzi;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj2, j);
                    int i26 = zzsc.zza;
                    size = list10.size();
                    if (size != 0) {
                        iZzm = zzsc.zzj(list10);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj2, j);
                    int i27 = zzsc.zza;
                    size = list11.size();
                    if (size != 0) {
                        iZzm = zzsc.zzk(list11);
                        iZzC7 = zzpv.zzC(i6 << 3);
                        iZzD2 = size * iZzC7;
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    iZzC18 += iZzi;
                    break;
                case 35:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 36:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 37:
                    iZzf = zzsc.zzh((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 38:
                    iZzf = zzsc.zzm((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 39:
                    iZzf = zzsc.zzg((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 40:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 41:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 42:
                    List list12 = (List) unsafe.getObject(obj2, j);
                    int i28 = zzsc.zza;
                    iZzf = list12.size();
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 43:
                    iZzf = zzsc.zzl((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 44:
                    iZzf = zzsc.zzb((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 45:
                    iZzf = zzsc.zzd((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 46:
                    iZzf = zzsc.zzf((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 47:
                    iZzf = zzsc.zzj((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 48:
                    iZzf = zzsc.zzk((List) unsafe.getObject(obj2, j));
                    if (iZzf > 0) {
                        iZzC12 = zzpv.zzC(i6 << 3);
                        iZzC13 = zzpv.zzC(iZzf);
                        iZzC11 = iZzC12 + iZzC13 + iZzf;
                        iZzC18 += iZzC11;
                    }
                    break;
                case 49:
                    List list13 = (List) unsafe.getObject(obj2, j);
                    zzsa zzsaVarZzq2 = zzrtVar.zzq(i2);
                    int i29 = zzsc.zza;
                    int size6 = list13.size();
                    if (size6 == 0) {
                        iZza = 0;
                    } else {
                        iZza = 0;
                        for (int i30 = 0; i30 < size6; i30++) {
                            iZza += zzsc.zza(i6, (zzrq) list13.get(i30), zzsaVarZzq2);
                        }
                    }
                    iZzC18 += iZza;
                    break;
                case 50:
                    zzrk zzrkVar = (zzrk) unsafe.getObject(obj2, j);
                    zzrj zzrjVar = (zzrj) zzrtVar.zzr(i2);
                    if (!zzrkVar.isEmpty()) {
                        iZzC8 = 0;
                        for (Map.Entry entry2 : zzrkVar.entrySet()) {
                            iZzC8 += zzrjVar.zza(i6, entry2.getKey(), entry2.getValue());
                        }
                    }
                    iZzC18 += iZzC8;
                    break;
                case 51:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC14 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC14 + 8;
                        iZzC18 += iZzi;
                    }
                    break;
                case 52:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC15 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC15 + 4;
                        iZzC18 += iZzi;
                    }
                    break;
                case 53:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        long jZzp = zzp(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzD(jZzp);
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 54:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        long jZzp2 = zzp(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzD(jZzp2);
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 55:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        long jZzl = zzl(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzD(jZzl);
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 56:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC14 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC14 + 8;
                        iZzC18 += iZzi;
                    }
                    break;
                case 57:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC15 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC15 + 4;
                        iZzC18 += iZzi;
                    }
                    break;
                case 58:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzi = zzpv.zzC(i6 << 3) + 1;
                        iZzC18 += iZzi;
                    }
                    break;
                case 59:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        int i31 = i6 << 3;
                        Object object2 = unsafe.getObject(obj2, j);
                        if (object2 instanceof zzpm) {
                            iZzC16 = zzpv.zzC(i31);
                            iZzd2 = ((zzpm) object2).zzd();
                            iZzC17 = zzpv.zzC(iZzd2);
                            iZzi = iZzC16 + iZzC17 + iZzd2;
                            iZzC18 += iZzi;
                        } else {
                            iZzm = zzpv.zzC(i31);
                            iZzD2 = zzpv.zzB((String) object2);
                            iZzi = iZzm + iZzD2;
                            iZzC18 += iZzi;
                        }
                    }
                    break;
                case 60:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzi = zzsc.zzi(i6, unsafe.getObject(obj2, j), zzrtVar.zzq(i2));
                        iZzC18 += iZzi;
                    }
                    break;
                case 61:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        zzpm zzpmVar2 = (zzpm) unsafe.getObject(obj2, j);
                        iZzC16 = zzpv.zzC(i6 << 3);
                        iZzd2 = zzpmVar2.zzd();
                        iZzC17 = zzpv.zzC(iZzd2);
                        iZzi = iZzC16 + iZzC17 + iZzd2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 62:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        int iZzl = zzl(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzC(iZzl);
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 63:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        long jZzl2 = zzl(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzD(jZzl2);
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 64:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC15 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC15 + 4;
                        iZzC18 += iZzi;
                    }
                    break;
                case 65:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzC14 = zzpv.zzC(i6 << 3);
                        iZzi = iZzC14 + 8;
                        iZzC18 += iZzi;
                    }
                    break;
                case 66:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        int iZzl2 = zzl(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzC((iZzl2 >> 31) ^ (iZzl2 + iZzl2));
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 67:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        long jZzp3 = zzp(obj2, j);
                        iZzm = zzpv.zzC(i6 << 3);
                        iZzD2 = zzpv.zzD((jZzp3 >> 63) ^ (jZzp3 + jZzp3));
                        iZzi = iZzm + iZzD2;
                        iZzC18 += iZzi;
                    }
                    break;
                case 68:
                    if (zzrtVar.zzC(obj2, i6, i2)) {
                        iZzi = zzsc.zza(i6, (zzrq) unsafe.getObject(obj2, j), zzrtVar.zzq(i2));
                        iZzC18 += iZzi;
                    }
                    break;
            }
            i2 += 3;
            obj2 = obj;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i3 >= iArr.length) {
                int iHashCode = (i4 * 53) + ((zzqm) obj).zzc.hashCode();
                return this.zzf ? (iHashCode * 53) + ((zzqk) obj).zzb.zza.hashCode() : iHashCode;
            }
            int iZzo = zzo(i3);
            int i5 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i6 = iArr[i3];
            long j = i5;
            int iHashCode2 = 37;
            switch (iZzn) {
                case 0:
                    i = i4 * 53;
                    jDoubleToLongBits = Double.doubleToLongBits(zzsw.zza(obj, j));
                    byte[] bArr = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 1:
                    i = i4 * 53;
                    iFloatToIntBits = Float.floatToIntBits(zzsw.zzb(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 2:
                    i = i4 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr2 = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 3:
                    i = i4 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr3 = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 4:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 5:
                    i = i4 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr4 = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 6:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 7:
                    i = i4 * 53;
                    iFloatToIntBits = zzqs.zza(zzsw.zzw(obj, j));
                    i4 = i + iFloatToIntBits;
                    break;
                case 8:
                    i = i4 * 53;
                    iFloatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 9:
                    i2 = i4 * 53;
                    Object objZzf = zzsw.zzf(obj, j);
                    if (objZzf != null) {
                        iHashCode2 = objZzf.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 10:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 11:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 12:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 13:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 14:
                    i = i4 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr5 = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 15:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzc(obj, j);
                    i4 = i + iFloatToIntBits;
                    break;
                case 16:
                    i = i4 * 53;
                    jDoubleToLongBits = zzsw.zzd(obj, j);
                    byte[] bArr6 = zzqs.zzb;
                    iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                    i4 = i + iFloatToIntBits;
                    break;
                case 17:
                    i2 = i4 * 53;
                    Object objZzf2 = zzsw.zzf(obj, j);
                    if (objZzf2 != null) {
                        iHashCode2 = objZzf2.hashCode();
                    }
                    i4 = i2 + iHashCode2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 50:
                    i = i4 * 53;
                    iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                    i4 = i + iFloatToIntBits;
                    break;
                case 51:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzj(obj, j));
                        byte[] bArr7 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 52:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzk(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 53:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr8 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 54:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr9 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 55:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 56:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr10 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 57:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 58:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzqs.zza(zzD(obj, j));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 59:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = ((String) zzsw.zzf(obj, j)).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 60:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 61:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 62:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 63:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 64:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 65:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr11 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 66:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzl(obj, j);
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 67:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        jDoubleToLongBits = zzp(obj, j);
                        byte[] bArr12 = zzqs.zzb;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        i4 = i + iFloatToIntBits;
                    }
                    break;
                case 68:
                    if (zzC(obj, i6, i3)) {
                        i = i4 * 53;
                        iFloatToIntBits = zzsw.zzf(obj, j).hashCode();
                        i4 = i + iFloatToIntBits;
                    }
                    break;
            }
            i3 += 3;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object zzc() {
        return ((zzqm) this.zze).zzr();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzd(Object obj) {
        if (zzB(obj)) {
            if (obj instanceof zzqm) {
                zzqm zzqmVar = (zzqm) obj;
                zzqmVar.zzA(Integer.MAX_VALUE);
                zzqmVar.zza = 0;
                zzqmVar.zzy();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzo = zzo(i);
                int i2 = 1048575 & iZzo;
                int iZzn = zzn(iZzo);
                long j = i2;
                if (iZzn != 9) {
                    if (iZzn != 60 && iZzn != 68) {
                        switch (iZzn) {
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case 48:
                            case 49:
                                ((zzqr) zzsw.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzrk) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzC(obj, iArr[i], i)) {
                        zzq(i).zzd(zzb.getObject(obj, j));
                    }
                } else if (zzy(obj, i)) {
                    zzq(i).zzd(zzb.getObject(obj, j));
                }
            }
            this.zzi.zza(obj);
            if (this.zzf) {
                this.zzj.zza(obj);
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void zze(Object obj, Object obj2) {
        if (!zzB(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzsc.zzp(this.zzi, obj, obj2);
                if (this.zzf) {
                    zzsc.zzo(this.zzj, obj, obj2);
                    return;
                }
                return;
            }
            int iZzo = zzo(i);
            int i2 = 1048575 & iZzo;
            int iZzn = zzn(iZzo);
            int i3 = iArr[i];
            long j = i2;
            switch (iZzn) {
                case 0:
                    if (zzy(obj2, i)) {
                        zzsw.zzo(obj, j, zzsw.zza(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 1:
                    if (zzy(obj2, i)) {
                        zzsw.zzp(obj, j, zzsw.zzb(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 2:
                    if (zzy(obj2, i)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 3:
                    if (zzy(obj2, i)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 4:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 5:
                    if (zzy(obj2, i)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 6:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 7:
                    if (zzy(obj2, i)) {
                        zzsw.zzm(obj, j, zzsw.zzw(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 8:
                    if (zzy(obj2, i)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 9:
                    zzt(obj, obj2, i);
                    break;
                case 10:
                    if (zzy(obj2, i)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 11:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 12:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 13:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 14:
                    if (zzy(obj2, i)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 15:
                    if (zzy(obj2, i)) {
                        zzsw.zzq(obj, j, zzsw.zzc(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 16:
                    if (zzy(obj2, i)) {
                        zzsw.zzr(obj, j, zzsw.zzd(obj2, j));
                        zzv(obj, i);
                    }
                    break;
                case 17:
                    zzt(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zzqr zzqrVarZzd = (zzqr) zzsw.zzf(obj, j);
                    zzqr zzqrVar = (zzqr) zzsw.zzf(obj2, j);
                    int size = zzqrVarZzd.size();
                    int size2 = zzqrVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzqrVarZzd.zzc()) {
                            zzqrVarZzd = zzqrVarZzd.zzd(size2 + size);
                        }
                        zzqrVarZzd.addAll(zzqrVar);
                    }
                    if (size > 0) {
                        zzqrVar = zzqrVarZzd;
                    }
                    zzsw.zzs(obj, j, zzqrVar);
                    break;
                case 50:
                    int i4 = zzsc.zza;
                    zzrk zzrkVarZzb = (zzrk) zzsw.zzf(obj, j);
                    zzrk zzrkVar = (zzrk) zzsw.zzf(obj2, j);
                    if (!zzrkVar.isEmpty()) {
                        if (!zzrkVarZzb.zze()) {
                            zzrkVarZzb = zzrkVarZzb.zzb();
                        }
                        zzrkVarZzb.zzd(zzrkVar);
                    }
                    zzsw.zzs(obj, j, zzrkVarZzb);
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzC(obj2, i3, i)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i3, i);
                    }
                    break;
                case 60:
                    zzu(obj, obj2, i);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (zzC(obj2, i3, i)) {
                        zzsw.zzs(obj, j, zzsw.zzf(obj2, j));
                        zzw(obj, i3, i);
                    }
                    break;
                case 68:
                    zzu(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzf(Object obj, zztb zztbVar) throws IOException {
        Map.Entry entry;
        int i;
        int i2;
        zzrt<T> zzrtVar = this;
        if (zzrtVar.zzf) {
            zzqf zzqfVar = ((zzqk) obj).zzb;
            entry = !zzqfVar.zza.isEmpty() ? (Map.Entry) zzqfVar.zzf().next() : null;
        }
        int[] iArr = zzrtVar.zzc;
        Unsafe unsafe = zzb;
        int i3 = 1048575;
        int i4 = 1048575;
        int i5 = 0;
        int i6 = 0;
        while (i5 < iArr.length) {
            int iZzo = zzrtVar.zzo(i5);
            int iZzn = zzn(iZzo);
            int i7 = iArr[i5];
            if (iZzn <= 17) {
                int i8 = iArr[i5 + 2];
                int i9 = i8 & i3;
                if (i9 != i4) {
                    i6 = i9 == i3 ? 0 : unsafe.getInt(obj, i9);
                    i4 = i9;
                }
                i = iZzo;
                i2 = 1 << (i8 >>> 20);
            } else {
                i = iZzo;
                i2 = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = i & i3;
            switch (iZzn) {
                case 0:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzf(i7, zzsw.zza(obj, j));
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 1:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzn(i7, zzsw.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 2:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzs(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 3:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzJ(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 4:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzq(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 5:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzl(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 6:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzj(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 7:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzb(i7, zzsw.zzw(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 8:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zzE(i7, unsafe.getObject(obj, j), zztbVar);
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 9:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzv(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 10:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzd(i7, (zzpm) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 11:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzH(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 12:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzh(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 13:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzx(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 14:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzz(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 15:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzB(i7, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 16:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzD(i7, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 17:
                    if (zzrtVar.zzz(obj, i5, i4, i6, i2)) {
                        zztbVar.zzp(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    } else {
                        continue;
                    }
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 18:
                    zzsc.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 19:
                    zzsc.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 20:
                    zzsc.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 21:
                    zzsc.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 22:
                    zzsc.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 23:
                    zzsc.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 24:
                    zzsc.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 25:
                    zzsc.zzq(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 26:
                    int i10 = iArr[i5];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzsc.zza;
                    if (list != null && !list.isEmpty()) {
                        zztbVar.zzG(i10, list);
                    }
                    break;
                case 27:
                    int i12 = iArr[i5];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq = zzrtVar.zzq(i5);
                    int i13 = zzsc.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            ((zzpw) zztbVar).zzv(i12, list2.get(i14), zzsaVarZzq);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i5];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzsc.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zztbVar.zze(i15, list3);
                    }
                    break;
                case 29:
                    zzsc.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 30:
                    zzsc.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 31:
                    zzsc.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 32:
                    zzsc.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 33:
                    zzsc.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 34:
                    zzsc.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, false);
                    continue;
                    i5 += 3;
                    i3 = 1048575;
                    zzrtVar = this;
                    break;
                case 35:
                    zzsc.zzr(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 36:
                    zzsc.zzv(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 37:
                    zzsc.zzx(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 38:
                    zzsc.zzD(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 39:
                    zzsc.zzw(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 40:
                    zzsc.zzu(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 41:
                    zzsc.zzt(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 42:
                    zzsc.zzq(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 43:
                    zzsc.zzC(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 44:
                    zzsc.zzs(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 45:
                    zzsc.zzy(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 46:
                    zzsc.zzz(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 47:
                    zzsc.zzA(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 48:
                    zzsc.zzB(iArr[i5], (List) unsafe.getObject(obj, j), zztbVar, true);
                    break;
                case 49:
                    int i17 = iArr[i5];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzsa zzsaVarZzq2 = zzrtVar.zzq(i5);
                    int i18 = zzsc.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            ((zzpw) zztbVar).zzp(i17, list4.get(i19), zzsaVarZzq2);
                        }
                    }
                    break;
                case 50:
                    Object object = unsafe.getObject(obj, j);
                    if (object != null) {
                        zztbVar.zzu(i7, ((zzrj) zzrtVar.zzr(i5)).zzc(), (zzrk) object);
                    }
                    break;
                case 51:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzf(i7, zzj(obj, j));
                    }
                    break;
                case 52:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzn(i7, zzk(obj, j));
                    }
                    break;
                case 53:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzs(i7, zzp(obj, j));
                    }
                    break;
                case 54:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzJ(i7, zzp(obj, j));
                    }
                    break;
                case 55:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzq(i7, zzl(obj, j));
                    }
                    break;
                case 56:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzl(i7, zzp(obj, j));
                    }
                    break;
                case 57:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzj(i7, zzl(obj, j));
                    }
                    break;
                case 58:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzb(i7, zzD(obj, j));
                    }
                    break;
                case 59:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zzE(i7, unsafe.getObject(obj, j), zztbVar);
                    }
                    break;
                case 60:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzv(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    }
                    break;
                case 61:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzd(i7, (zzpm) unsafe.getObject(obj, j));
                    }
                    break;
                case 62:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzH(i7, zzl(obj, j));
                    }
                    break;
                case 63:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzh(i7, zzl(obj, j));
                    }
                    break;
                case 64:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzx(i7, zzl(obj, j));
                    }
                    break;
                case 65:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzz(i7, zzp(obj, j));
                    }
                    break;
                case 66:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzB(i7, zzl(obj, j));
                    }
                    break;
                case 67:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzD(i7, zzp(obj, j));
                    }
                    break;
                case 68:
                    if (zzrtVar.zzC(obj, i7, i5)) {
                        zztbVar.zzp(i7, unsafe.getObject(obj, j), zzrtVar.zzq(i5));
                    }
                    break;
            }
            i5 += 3;
            i3 = 1048575;
            zzrtVar = this;
        }
        if (entry != null) {
            throw null;
        }
        zzsq zzsqVar = ((zzqm) obj).zzc;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean zzg(Object obj, Object obj2) {
        boolean zZzE;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzo = zzo(i);
            long j = iZzo & 1048575;
            switch (zzn(iZzo)) {
                case 0:
                    if (!zzx(obj, obj2, i) || Double.doubleToLongBits(zzsw.zza(obj, j)) != Double.doubleToLongBits(zzsw.zza(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 1:
                    if (!zzx(obj, obj2, i) || Float.floatToIntBits(zzsw.zzb(obj, j)) != Float.floatToIntBits(zzsw.zzb(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 2:
                    if (!zzx(obj, obj2, i) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 3:
                    if (!zzx(obj, obj2, i) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 4:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 5:
                    if (!zzx(obj, obj2, i) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 6:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 7:
                    if (!zzx(obj, obj2, i) || zzsw.zzw(obj, j) != zzsw.zzw(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 8:
                    if (!zzx(obj, obj2, i) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 9:
                    if (!zzx(obj, obj2, i) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 10:
                    if (!zzx(obj, obj2, i) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 11:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 12:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 13:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 14:
                    if (!zzx(obj, obj2, i) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 15:
                    if (!zzx(obj, obj2, i) || zzsw.zzc(obj, j) != zzsw.zzc(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 16:
                    if (!zzx(obj, obj2, i) || zzsw.zzd(obj, j) != zzsw.zzd(obj2, j)) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 17:
                    if (!zzx(obj, obj2, i) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    zZzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
                    break;
                case 50:
                    zZzE = zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long jZzm = zzm(i) & 1048575;
                    if (zzsw.zzc(obj, jZzm) != zzsw.zzc(obj2, jZzm) || !zzsc.zzE(zzsw.zzf(obj, j), zzsw.zzf(obj2, j))) {
                        return false;
                    }
                    continue;
                    break;
                    break;
                default:
                    break;
            }
            if (!zZzE) {
                return false;
            }
        }
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.zzf) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00c1  */
    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean zzh(Object obj) {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i5 < this.zzh) {
            int[] iArr = this.zzg;
            int[] iArr2 = this.zzc;
            int i7 = iArr[i5];
            int i8 = iArr2[i7];
            int iZzo = zzo(i7);
            int i9 = iArr2[i7 + 2];
            int i10 = i9 & 1048575;
            int i11 = 1 << (i9 >>> 20);
            if (i10 != i6) {
                if (i10 != 1048575) {
                    i4 = zzb.getInt(obj, i10);
                }
                i2 = i7;
                i3 = i4;
                i = i10;
            } else {
                int i12 = i4;
                i = i6;
                i2 = i7;
                i3 = i12;
            }
            if ((268435456 & iZzo) != 0 && !zzz(obj, i2, i, i3, i11)) {
                return false;
            }
            int iZzn = zzn(iZzo);
            if (iZzn == 9 || iZzn == 17) {
                if (zzz(obj, i2, i, i3, i11) && !zzA(obj, iZzo, zzq(i2))) {
                    return false;
                }
            } else if (iZzn == 27) {
                List list = (List) zzsw.zzf(obj, iZzo & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzsa zzsaVarZzq = zzq(i2);
                    for (int i13 = 0; i13 < list.size(); i13++) {
                        if (!zzsaVarZzq.zzh(list.get(i13))) {
                            return false;
                        }
                    }
                }
            } else if (iZzn == 60 || iZzn == 68) {
                if (zzC(obj, i8, i2) && !zzA(obj, iZzo, zzq(i2))) {
                    return false;
                }
            } else if (iZzn != 49) {
                if (iZzn != 50) {
                    continue;
                } else {
                    zzrk zzrkVar = (zzrk) zzsw.zzf(obj, iZzo & 1048575);
                    if (!zzrkVar.isEmpty() && ((zzrj) zzr(i2)).zzc().zzb.zzb() == zzta.MESSAGE) {
                        zzsa zzsaVarZzb = null;
                        for (Object obj2 : zzrkVar.values()) {
                            if (zzsaVarZzb == null) {
                                zzsaVarZzb = zzrx.zza().zzb(obj2.getClass());
                            }
                            if (!zzsaVarZzb.zzh(obj2)) {
                                return false;
                            }
                        }
                    }
                }
            }
            i5++;
            i6 = i;
            i4 = i3;
        }
        return !this.zzf || ((zzqk) obj).zzb.zzj();
    }
}
