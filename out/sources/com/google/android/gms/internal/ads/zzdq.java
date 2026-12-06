package com.google.android.gms.internal.ads;

import android.R;
import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import com.google.common.base.Ascii;
import io.bidmachine.displays.NativePlacementBuilder;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzdq {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = {0, 0, 0, 1};
    private static final String[] zzc = {"", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C"};
    private static final Pattern zzd = Pattern.compile("^\\D?(\\d+)$");

    public static zzgwm zza(byte b, byte b2, byte b3, byte b4) {
        return zzgwm.zzj(new byte[]{1, 1, b, 2, 1, b2, 3, 1, b3, 4, 1, b4});
    }

    public static String zzb(int i, int i2, int i3) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static String zzc(int i, boolean z, int i2, int i3, int[] iArr, int i4) {
        int i5;
        Object[] objArr = {zzc[i], Integer.valueOf(i2), Integer.valueOf(i3), Character.valueOf(true != z ? Matrix.MATRIX_TYPE_RANDOM_LT : 'H'), Integer.valueOf(i4)};
        String str = zzfl.zza;
        StringBuilder sb = new StringBuilder(String.format(Locale.US, "hvc1.%s%d.%X.%c%d", objArr));
        int i6 = 6;
        while (true) {
            if (i6 <= 0) {
                break;
            }
            int i7 = i6 - 1;
            if (iArr[i7] != 0) {
                break;
            }
            i6 = i7;
        }
        for (i5 = 0; i5 < i6; i5++) {
            sb.append(String.format(".%02X", Integer.valueOf(iArr[i5])));
        }
        return sb.toString();
    }

    public static String zzd(byte[] bArr) {
        int length = bArr.length;
        zzgtj.zzd(length >= 17, "Invalid APV CSD length: %s", length);
        byte b = bArr[0];
        zzgtj.zzd(b == 1, "Invalid APV CSD version: %s", b);
        Object[] objArr = {Integer.valueOf(bArr[5]), Integer.valueOf(bArr[6]), Integer.valueOf(bArr[7])};
        String str = zzfl.zza;
        return String.format(Locale.US, "apv1.apvf%d.apvl%d.apvb%d", objArr);
    }

    public static Pair zze(zzv zzvVar) {
        zzdp zzdpVarZzf = zzf(zzvVar);
        if (zzdpVarZzf == null || !zzdpVarZzf.zzc()) {
            return null;
        }
        return new Pair(Integer.valueOf(zzdpVarZzf.zza()), Integer.valueOf(zzdpVarZzf.zzb()));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0410  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzdp zzf(zzv zzvVar) {
        byte b;
        int i;
        int i2;
        int i3;
        int i4;
        Integer num;
        int i5;
        int i6;
        int i7;
        byte b2;
        int i8;
        Integer num2;
        Integer num3;
        String str = zzvVar.zzk;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        int i9 = 16;
        int i10 = 4;
        int i11 = 2;
        int i12 = 1;
        if ("video/dolby-vision".equals(zzvVar.zzp)) {
            if (strArrSplit.length < 3) {
                zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                return null;
            }
            Matcher matcher = zzd.matcher(strArrSplit[1]);
            if (!matcher.matches()) {
                zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed Dolby Vision codec string: ".concat(str));
                return null;
            }
            String strGroup = matcher.group(1);
            strGroup.getClass();
            int iHashCode = strGroup.hashCode();
            if (iHashCode != 1567) {
                switch (iHashCode) {
                    case 1536:
                        num2 = !strGroup.equals("00") ? null : 1;
                        break;
                    case 1537:
                        num2 = !strGroup.equals("01") ? null : 2;
                        break;
                    case 1538:
                        num2 = !strGroup.equals("02") ? null : 4;
                        break;
                    case 1539:
                        num2 = !strGroup.equals("03") ? null : 8;
                        break;
                    case 1540:
                        num2 = !strGroup.equals("04") ? null : 16;
                        break;
                    case 1541:
                        num2 = !strGroup.equals("05") ? null : 32;
                        break;
                    case 1542:
                        num2 = !strGroup.equals("06") ? null : 64;
                        break;
                    case 1543:
                        num2 = !strGroup.equals("07") ? null : 128;
                        break;
                    case 1544:
                        num2 = !strGroup.equals("08") ? null : 256;
                        break;
                    case 1545:
                        num2 = !strGroup.equals("09") ? null : 512;
                        break;
                    default:
                        num2 = null;
                        break;
                }
            } else {
                num2 = strGroup.equals("10") ? 1024 : null;
            }
            if (num2 == null) {
                zzeg.zzc("CodecSpecificDataUtil", "Unknown Dolby Vision profile string: ".concat(strGroup));
                return zzdp.zza;
            }
            String str2 = strArrSplit[2];
            int iHashCode2 = str2.hashCode();
            switch (iHashCode2) {
                case 1537:
                    num3 = !str2.equals("01") ? null : 1;
                    break;
                case 1538:
                    num3 = !str2.equals("02") ? null : 2;
                    break;
                case 1539:
                    num3 = !str2.equals("03") ? null : 4;
                    break;
                case 1540:
                    num3 = !str2.equals("04") ? null : 8;
                    break;
                case 1541:
                    num3 = !str2.equals("05") ? null : 16;
                    break;
                case 1542:
                    num3 = !str2.equals("06") ? null : 32;
                    break;
                case 1543:
                    num3 = !str2.equals("07") ? null : 64;
                    break;
                case 1544:
                    num3 = !str2.equals("08") ? null : 128;
                    break;
                case 1545:
                    num3 = !str2.equals("09") ? null : 256;
                    break;
                default:
                    switch (iHashCode2) {
                        case 1567:
                            num3 = !str2.equals("10") ? null : 512;
                            break;
                        case 1568:
                            num3 = !str2.equals("11") ? null : 1024;
                            break;
                        case 1569:
                            num3 = !str2.equals("12") ? null : 2048;
                            break;
                        case 1570:
                            num3 = !str2.equals("13") ? null : 4096;
                            break;
                        default:
                            num3 = null;
                            break;
                    }
                    break;
            }
            if (num3 != null) {
                return new zzdp(num2.intValue(), num3.intValue());
            }
            String.valueOf(str2);
            zzeg.zzc("CodecSpecificDataUtil", "Unknown Dolby Vision level string: ".concat(String.valueOf(str2)));
            return null;
        }
        String str3 = strArrSplit[0];
        switch (str3.hashCode()) {
            case 2986313:
                b = !str3.equals("ac-4") ? (byte) -1 : Ascii.VT;
                break;
            case 3001066:
                b = !str3.equals("apv1") ? (byte) -1 : (byte) 9;
                break;
            case 3004662:
                b = !str3.equals("av01") ? (byte) -1 : (byte) 8;
                break;
            case 3006243:
                b = !str3.equals("avc1") ? (byte) -1 : (byte) 1;
                break;
            case 3006244:
                b = !str3.equals("avc2") ? (byte) -1 : (byte) 2;
                break;
            case 3199032:
                b = !str3.equals("hev1") ? (byte) -1 : (byte) 4;
                break;
            case 3214780:
                b = !str3.equals("hvc1") ? (byte) -1 : (byte) 5;
                break;
            case 3224753:
                b = !str3.equals("iamf") ? (byte) -1 : Ascii.FF;
                break;
            case 3356560:
                b = !str3.equals("mp4a") ? (byte) -1 : (byte) 10;
                break;
            case 3475740:
                b = !str3.equals("s263") ? (byte) -1 : (byte) 0;
                break;
            case 3624515:
                b = !str3.equals("vp09") ? (byte) -1 : (byte) 3;
                break;
            case 3631854:
                b = !str3.equals("vvc1") ? (byte) -1 : (byte) 6;
                break;
            case 3632040:
                b = !str3.equals("vvi1") ? (byte) -1 : (byte) 7;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                String str4 = zzvVar.zzk;
                if (strArrSplit.length < 3) {
                    String.valueOf(str4);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str4)));
                    return null;
                }
                try {
                    int i13 = Integer.parseInt(strArrSplit[1]);
                    int i14 = Integer.parseInt(strArrSplit[2]);
                    switch (i13) {
                        case 0:
                            i = 1;
                            break;
                        case 1:
                            i = 2;
                            break;
                        case 2:
                            i = 4;
                            break;
                        case 3:
                            i = 8;
                            break;
                        case 4:
                            i = 16;
                            break;
                        case 5:
                            i = 32;
                            break;
                        case 6:
                            i = 64;
                            break;
                        case 7:
                            i = 128;
                            break;
                        case 8:
                            i = 256;
                            break;
                        default:
                            i = -1;
                            break;
                    }
                    if (i == -1) {
                        StringBuilder sb = new StringBuilder(String.valueOf(i13).length() + 22);
                        sb.append("Unknown H263 profile: ");
                        sb.append(i13);
                        zzeg.zzc("CodecSpecificDataUtil", sb.toString());
                        return zzdp.zza;
                    }
                    int i15 = i14 != 10 ? i14 != 20 ? i14 != 30 ? i14 != 40 ? i14 != 45 ? i14 != 50 ? i14 != 60 ? i14 != 70 ? -1 : 128 : 64 : 32 : 16 : 8 : 4 : 2 : 1;
                    if (i15 != -1) {
                        return new zzdp(i, i15);
                    }
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i14).length() + 20);
                    sb2.append("Unknown H263 level: ");
                    sb2.append(i14);
                    zzeg.zzc("CodecSpecificDataUtil", sb2.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused) {
                    String.valueOf(str4);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed H263 codec string: ".concat(String.valueOf(str4)));
                    return null;
                }
            case 1:
            case 2:
                String str5 = zzvVar.zzk;
                int length = strArrSplit.length;
                if (length < 2) {
                    String.valueOf(str5);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str5)));
                    return null;
                }
                try {
                    if (strArrSplit[1].length() == 6) {
                        i2 = Integer.parseInt(strArrSplit[1].substring(0, 2), 16);
                        i3 = Integer.parseInt(strArrSplit[1].substring(4), 16);
                    } else {
                        if (length < 3) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(str5).length() + 37);
                            sb3.append("Ignoring malformed AVC codec string: ");
                            sb3.append(str5);
                            zzeg.zzc("CodecSpecificDataUtil", sb3.toString());
                            return null;
                        }
                        i2 = Integer.parseInt(strArrSplit[1]);
                        i3 = Integer.parseInt(strArrSplit[2]);
                    }
                    if (i2 == 66) {
                        i11 = 1;
                    } else if (i2 != 77) {
                        i11 = i2 != 88 ? i2 != 100 ? i2 != 110 ? i2 != 122 ? i2 != 244 ? -1 : 64 : 32 : 16 : 8 : 4;
                    }
                    if (i11 == -1) {
                        StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 21);
                        sb4.append("Unknown AVC profile: ");
                        sb4.append(i2);
                        zzeg.zzc("CodecSpecificDataUtil", sb4.toString());
                        return zzdp.zza;
                    }
                    switch (i3) {
                        case 10:
                            i10 = 1;
                            break;
                        case 11:
                            break;
                        case 12:
                            i10 = 8;
                            break;
                        case 13:
                            i10 = 16;
                            break;
                        default:
                            switch (i3) {
                                case 20:
                                    i10 = 32;
                                    break;
                                case 21:
                                    i10 = 64;
                                    break;
                                case 22:
                                    i10 = 128;
                                    break;
                                default:
                                    switch (i3) {
                                        case 30:
                                            i10 = 256;
                                            break;
                                        case 31:
                                            i10 = 512;
                                            break;
                                        case 32:
                                            i10 = 1024;
                                            break;
                                        default:
                                            switch (i3) {
                                                case 40:
                                                    i10 = 2048;
                                                    break;
                                                case 41:
                                                    i10 = 4096;
                                                    break;
                                                case 42:
                                                    i10 = 8192;
                                                    break;
                                                default:
                                                    switch (i3) {
                                                        case 50:
                                                            i10 = 16384;
                                                            break;
                                                        case 51:
                                                            i10 = 32768;
                                                            break;
                                                        case 52:
                                                            i10 = 65536;
                                                            break;
                                                        default:
                                                            i10 = -1;
                                                            break;
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (i10 != -1) {
                        return new zzdp(i11, i10);
                    }
                    StringBuilder sb5 = new StringBuilder(String.valueOf(i3).length() + 19);
                    sb5.append("Unknown AVC level: ");
                    sb5.append(i3);
                    zzeg.zzc("CodecSpecificDataUtil", sb5.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused2) {
                    String.valueOf(str5);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AVC codec string: ".concat(String.valueOf(str5)));
                    return null;
                }
            case 3:
                String str6 = zzvVar.zzk;
                if (strArrSplit.length < 3) {
                    String.valueOf(str6);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str6)));
                    return null;
                }
                try {
                    int i16 = Integer.parseInt(strArrSplit[1]);
                    int i17 = Integer.parseInt(strArrSplit[2]);
                    int i18 = i16 != 0 ? i16 != 1 ? i16 != 2 ? i16 != 3 ? -1 : 8 : 4 : 2 : 1;
                    if (i18 == -1) {
                        StringBuilder sb6 = new StringBuilder(String.valueOf(i16).length() + 21);
                        sb6.append("Unknown VP9 profile: ");
                        sb6.append(i16);
                        zzeg.zzc("CodecSpecificDataUtil", sb6.toString());
                        return zzdp.zza;
                    }
                    if (i17 == 10) {
                        i10 = 1;
                    } else if (i17 == 11) {
                        i10 = 2;
                    } else if (i17 != 20) {
                        if (i17 == 21) {
                            i10 = 8;
                        } else if (i17 == 30) {
                            i10 = 16;
                        } else if (i17 == 31) {
                            i10 = 32;
                        } else if (i17 == 40) {
                            i10 = 64;
                        } else if (i17 == 41) {
                            i10 = 128;
                        } else if (i17 == 50) {
                            i10 = 256;
                        } else if (i17 != 51) {
                            switch (i17) {
                                case 60:
                                    i10 = 2048;
                                    break;
                                case 61:
                                    i10 = 4096;
                                    break;
                                case 62:
                                    i10 = 8192;
                                    break;
                                default:
                                    i10 = -1;
                                    break;
                            }
                        } else {
                            i10 = 512;
                        }
                    }
                    if (i10 != -1) {
                        return new zzdp(i18, i10);
                    }
                    StringBuilder sb7 = new StringBuilder(String.valueOf(i17).length() + 19);
                    sb7.append("Unknown VP9 level: ");
                    sb7.append(i17);
                    zzeg.zzc("CodecSpecificDataUtil", sb7.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused3) {
                    String.valueOf(str6);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed VP9 codec string: ".concat(String.valueOf(str6)));
                    return null;
                }
            case 4:
            case 5:
                return zzg(zzvVar.zzk, strArrSplit, zzvVar.zzF);
            case 6:
            case 7:
                String str7 = zzvVar.zzk;
                zzi zziVar = zzvVar.zzF;
                if (strArrSplit.length < 3) {
                    String.valueOf(str7);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed VVC codec string: ".concat(String.valueOf(str7)));
                    return null;
                }
                try {
                    int i19 = Integer.parseInt(strArrSplit[1]);
                    if (i19 == 1) {
                        i4 = (zziVar == null || zziVar.zzd != 6) ? (zziVar == null || zziVar.zzf != 8) ? 2 : 1 : 4096;
                    } else {
                        if (i19 != 65) {
                            String str8 = strArrSplit[1];
                            String.valueOf(str8);
                            zzeg.zzc("CodecSpecificDataUtil", "Unknown VVC profile IDC: ".concat(String.valueOf(str8)));
                            return zzdp.zza;
                        }
                        i4 = 4;
                    }
                    String str9 = strArrSplit[2];
                    switch (str9) {
                        case "L16":
                            num = 1;
                            break;
                        case "L32":
                            num = 2;
                            break;
                        case "L35":
                            num = 4;
                            break;
                        case "L48":
                            num = 8;
                            break;
                        case "L51":
                            num = 16;
                            break;
                        case "L64":
                            num = 32;
                            break;
                        case "H64":
                            num = 64;
                            break;
                        case "L67":
                            num = 128;
                            break;
                        case "H67":
                            num = 256;
                            break;
                        case "L80":
                            num = 512;
                            break;
                        case "H80":
                            num = 1024;
                            break;
                        case "L83":
                            num = 2048;
                            break;
                        case "H83":
                            num = 4096;
                            break;
                        case "L86":
                            num = 8192;
                            break;
                        case "H86":
                            num = 16384;
                            break;
                        case "L96":
                            num = 32768;
                            break;
                        case "H96":
                            num = 65536;
                            break;
                        case "L112":
                            num = 131072;
                            break;
                        case "H112":
                            num = 262144;
                            break;
                        case "L128":
                            num = 524288;
                            break;
                        case "H128":
                            num = 1048576;
                            break;
                        case "L144":
                            num = 2097152;
                            break;
                        case "H144":
                            num = 4194304;
                            break;
                        default:
                            num = null;
                            break;
                    }
                    if (num != null) {
                        return new zzdp(i4, num.intValue());
                    }
                    String.valueOf(str9);
                    zzeg.zzc("CodecSpecificDataUtil", "Unknown VVC level string: ".concat(String.valueOf(str9)));
                    return zzdp.zza;
                } catch (NumberFormatException unused4) {
                    String.valueOf(str7);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed VVC codec string: ".concat(String.valueOf(str7)));
                    return null;
                }
            case 8:
                String str10 = zzvVar.zzk;
                zzi zziVar2 = zzvVar.zzF;
                if (strArrSplit.length < 4) {
                    String.valueOf(str10);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str10)));
                    return null;
                }
                try {
                    int i20 = Integer.parseInt(strArrSplit[1]);
                    int i21 = Integer.parseInt(strArrSplit[2].substring(0, 2));
                    int i22 = Integer.parseInt(strArrSplit[3]);
                    if (i20 != 0) {
                        StringBuilder sb8 = new StringBuilder(String.valueOf(i20).length() + 21);
                        sb8.append("Unknown AV1 profile: ");
                        sb8.append(i20);
                        zzeg.zzc("CodecSpecificDataUtil", sb8.toString());
                        return zzdp.zza;
                    }
                    if (i22 == 8) {
                        i5 = 1;
                    } else {
                        if (i22 != 10) {
                            StringBuilder sb9 = new StringBuilder(String.valueOf(i22).length() + 23);
                            sb9.append("Unknown AV1 bit depth: ");
                            sb9.append(i22);
                            zzeg.zzc("CodecSpecificDataUtil", sb9.toString());
                            return zzdp.zza;
                        }
                        i5 = (zziVar2 == null || !(zziVar2.zze != null || (i6 = zziVar2.zzd) == 7 || i6 == 6)) ? 2 : 4096;
                    }
                    switch (i21) {
                        case 0:
                            i10 = 1;
                            break;
                        case 1:
                            i10 = 2;
                            break;
                        case 2:
                            break;
                        case 3:
                            i10 = 8;
                            break;
                        case 4:
                            i10 = 16;
                            break;
                        case 5:
                            i10 = 32;
                            break;
                        case 6:
                            i10 = 64;
                            break;
                        case 7:
                            i10 = 128;
                            break;
                        case 8:
                            i10 = 256;
                            break;
                        case 9:
                            i10 = 512;
                            break;
                        case 10:
                            i10 = 1024;
                            break;
                        case 11:
                            i10 = 2048;
                            break;
                        case 12:
                            i10 = 4096;
                            break;
                        case 13:
                            i10 = 8192;
                            break;
                        case 14:
                            i10 = 16384;
                            break;
                        case 15:
                            i10 = 32768;
                            break;
                        case 16:
                            i10 = 65536;
                            break;
                        case 17:
                            i10 = 131072;
                            break;
                        case 18:
                            i10 = 262144;
                            break;
                        case 19:
                            i10 = 524288;
                            break;
                        case 20:
                            i10 = 1048576;
                            break;
                        case 21:
                            i10 = 2097152;
                            break;
                        case 22:
                            i10 = 4194304;
                            break;
                        case 23:
                            i10 = 8388608;
                            break;
                        default:
                            i10 = -1;
                            break;
                    }
                    if (i10 != -1) {
                        return new zzdp(i5, i10);
                    }
                    StringBuilder sb10 = new StringBuilder(String.valueOf(i21).length() + 19);
                    sb10.append("Unknown AV1 level: ");
                    sb10.append(i21);
                    zzeg.zzc("CodecSpecificDataUtil", sb10.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused5) {
                    String.valueOf(str10);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AV1 codec string: ".concat(String.valueOf(str10)));
                    return null;
                }
            case 9:
                String str11 = zzvVar.zzk;
                if (strArrSplit.length < 4) {
                    String.valueOf(str11);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed APV codec string: ".concat(String.valueOf(str11)));
                    return null;
                }
                try {
                    int i23 = Integer.parseInt(strArrSplit[1].substring(4));
                    int i24 = Integer.parseInt(strArrSplit[2].substring(4));
                    int i25 = Integer.parseInt(strArrSplit[3].substring(4));
                    if (i23 != 33) {
                        if (i23 != 44) {
                            StringBuilder sb11 = new StringBuilder(String.valueOf(i23).length() + 26);
                            sb11.append("Unrecognized APV profile: ");
                            sb11.append(i23);
                            zzeg.zzc("CodecSpecificDataUtil", sb11.toString());
                            return zzdp.zza;
                        }
                        i12 = 8192;
                    }
                    int iZzi = zzi(i24, i25);
                    return iZzi == -1 ? zzdp.zza : new zzdp(i12, iZzi);
                } catch (NumberFormatException e) {
                    String.valueOf(str11);
                    zzeg.zzd("CodecSpecificDataUtil", "Ignoring malformed APV codec string: ".concat(String.valueOf(str11)), e);
                    return null;
                }
            case 10:
                String str12 = zzvVar.zzk;
                if (strArrSplit.length != 3) {
                    String.valueOf(str12);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str12)));
                    return null;
                }
                try {
                    if (!"audio/mp4a-latm".equals(zzas.zze(Integer.parseInt(strArrSplit[1], 16)))) {
                        return null;
                    }
                    int i26 = Integer.parseInt(strArrSplit[2]);
                    if (i26 != 17) {
                        if (i26 != 20) {
                            if (i26 != 23) {
                                if (i26 != 29) {
                                    if (i26 != 39) {
                                        if (i26 != 42) {
                                            switch (i26) {
                                                case 1:
                                                    break;
                                                case 2:
                                                    break;
                                                case 3:
                                                    break;
                                                case 4:
                                                    break;
                                                case 5:
                                                    break;
                                                case 6:
                                                    break;
                                                default:
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (r3 != -1) {
                        return new zzdp(r3, 0);
                    }
                    StringBuilder sb12 = new StringBuilder(29);
                    sb12.append("Unrecognized MP4A profile: -1");
                    zzeg.zzc("CodecSpecificDataUtil", sb12.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused6) {
                    String.valueOf(str12);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed MP4A codec string: ".concat(String.valueOf(str12)));
                    return null;
                }
            case 11:
                String str13 = zzvVar.zzk;
                if (strArrSplit.length != 4) {
                    String.valueOf(str13);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(String.valueOf(str13)));
                    return null;
                }
                try {
                    int i27 = Integer.parseInt(strArrSplit[1]);
                    int i28 = Integer.parseInt(strArrSplit[2]);
                    int i29 = Integer.parseInt(strArrSplit[3]);
                    if (i27 != 0) {
                        if (i27 != 1) {
                            if (i27 == 2) {
                                i7 = i28 == 1 ? 1026 : i28 == 2 ? 1028 : -1;
                            }
                        } else if (i28 == 0) {
                            i7 = 513;
                        } else if (i28 == 1) {
                            i7 = EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE;
                        }
                    } else if (i28 == 0) {
                        i7 = 257;
                    }
                    if (i7 == -1) {
                        StringBuilder sb13 = new StringBuilder(String.valueOf(i27).length() + 23 + String.valueOf(i28).length());
                        sb13.append("Unknown AC-4 profile: ");
                        sb13.append(i27);
                        sb13.append(".");
                        sb13.append(i28);
                        zzeg.zzc("CodecSpecificDataUtil", sb13.toString());
                        return zzdp.zza;
                    }
                    if (i29 == 0) {
                        i9 = 1;
                    } else if (i29 == 1) {
                        i9 = 2;
                    } else if (i29 == 2) {
                        i9 = 4;
                    } else if (i29 == 3) {
                        i9 = 8;
                    } else if (i29 != 4) {
                        i9 = -1;
                    }
                    if (i9 != -1) {
                        return new zzdp(i7, i9);
                    }
                    StringBuilder sb14 = new StringBuilder(String.valueOf(i29).length() + 20);
                    sb14.append("Unknown AC-4 level: ");
                    sb14.append(i29);
                    zzeg.zzc("CodecSpecificDataUtil", sb14.toString());
                    return zzdp.zza;
                } catch (NumberFormatException unused7) {
                    String.valueOf(str13);
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed AC-4 codec string: ".concat(String.valueOf(str13)));
                    return null;
                }
            case 12:
                if (strArrSplit.length < 4) {
                    zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed IAMF codec string: ".concat(str));
                    return null;
                }
                try {
                    int i30 = Integer.parseInt(strArrSplit[1]);
                    String str14 = strArrSplit[3];
                    switch (str14.hashCode()) {
                        case 2464863:
                            b2 = !str14.equals("Opus") ? (byte) -1 : (byte) 0;
                            break;
                        case 3114792:
                            b2 = !str14.equals("fLaC") ? (byte) -1 : (byte) 2;
                            break;
                        case 3238865:
                            b2 = !str14.equals("ipcm") ? (byte) -1 : (byte) 3;
                            break;
                        case 3356560:
                            b2 = !str14.equals("mp4a") ? (byte) -1 : (byte) 1;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 != 0) {
                        if (b2 != 1) {
                            if (b2 != 2) {
                                if (b2 != 3) {
                                    String.valueOf(str14);
                                    zzeg.zzc("CodecSpecificDataUtil", "Unrecognized codec identifier for IAMF auxiliary profile: ".concat(String.valueOf(str14)));
                                } else if (i30 == 0) {
                                    i8 = R.attr.writePermission;
                                } else if (i30 == 1) {
                                    i8 = R.id.icon2;
                                } else if (i30 != 2) {
                                    StringBuilder sb15 = new StringBuilder(String.valueOf(i30).length() + 31);
                                    sb15.append("Unrecognized IAMF PCM profile: ");
                                    sb15.append(i30);
                                    zzeg.zzc("CodecSpecificDataUtil", sb15.toString());
                                } else {
                                    i8 = R.string.httpErrorUnsupportedScheme;
                                }
                                i8 = -1;
                            } else if (i30 == 0) {
                                i8 = R.attr.manageSpaceActivity;
                            } else if (i30 == 1) {
                                i8 = R.id.empty;
                            } else if (i30 != 2) {
                                StringBuilder sb16 = new StringBuilder(String.valueOf(i30).length() + 32);
                                sb16.append("Unrecognized IAMF FLAC profile: ");
                                sb16.append(i30);
                                zzeg.zzc("CodecSpecificDataUtil", sb16.toString());
                                i8 = -1;
                            } else {
                                i8 = R.string.defaultVoiceMailAlphaTag;
                            }
                        } else if (i30 == 0) {
                            i8 = R.attr.icon;
                        } else if (i30 == 1) {
                            i8 = R.id.content;
                        } else if (i30 != 2) {
                            StringBuilder sb17 = new StringBuilder(String.valueOf(i30).length() + 31);
                            sb17.append("Unrecognized IAMF AAC profile: ");
                            sb17.append(i30);
                            zzeg.zzc("CodecSpecificDataUtil", sb17.toString());
                            i8 = -1;
                        } else {
                            i8 = R.string.copyUrl;
                        }
                    } else if (i30 == 0) {
                        i8 = R.attr.label;
                    } else if (i30 == 1) {
                        i8 = R.id.checkbox;
                    } else if (i30 != 2) {
                        StringBuilder sb18 = new StringBuilder(String.valueOf(i30).length() + 32);
                        sb18.append("Unrecognized IAMF Opus profile: ");
                        sb18.append(i30);
                        zzeg.zzc("CodecSpecificDataUtil", sb18.toString());
                        i8 = -1;
                    } else {
                        i8 = R.string.copy;
                    }
                    return i8 == -1 ? zzdp.zza : new zzdp(i8, 0);
                } catch (NumberFormatException e2) {
                    String str15 = strArrSplit[1];
                    String.valueOf(str15);
                    zzeg.zzd("CodecSpecificDataUtil", "Ignoring malformed primary profile in IAMF codec string: ".concat(String.valueOf(str15)), e2);
                    return null;
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:101:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zzdp zzg(String str, String[] strArr, zzi zziVar) {
        int i;
        Integer num = null;
        if (strArr.length < 4) {
            String.valueOf(str);
            zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        Matcher matcher = zzd.matcher(strArr[1]);
        if (!matcher.matches()) {
            String.valueOf(str);
            zzeg.zzc("CodecSpecificDataUtil", "Ignoring malformed HEVC codec string: ".concat(String.valueOf(str)));
            return null;
        }
        String strGroup = matcher.group(1);
        byte b = 6;
        if ("1".equals(strGroup)) {
            i = 1;
        } else {
            if (!"2".equals(strGroup)) {
                String.valueOf(strGroup);
                zzeg.zzc("CodecSpecificDataUtil", "Unknown HEVC profile string: ".concat(String.valueOf(strGroup)));
                return zzdp.zza;
            }
            i = (zziVar == null || zziVar.zzd != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        switch (str2.hashCode()) {
            case 70821:
                b = !str2.equals("H30") ? (byte) -1 : Ascii.CR;
                break;
            case 70914:
                if (str2.equals("H60")) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case 70917:
                if (str2.equals("H63")) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case 71007:
                if (str2.equals("H90")) {
                    b = 16;
                    break;
                }
                break;
            case 71010:
                if (str2.equals("H93")) {
                    b = 17;
                    break;
                }
                break;
            case 74665:
                if (str2.equals("L30")) {
                    b = 0;
                    break;
                }
                break;
            case 74758:
                if (str2.equals("L60")) {
                    b = 1;
                    break;
                }
                break;
            case 74761:
                if (str2.equals("L63")) {
                    b = 2;
                    break;
                }
                break;
            case 74851:
                if (str2.equals("L90")) {
                    b = 3;
                    break;
                }
                break;
            case 74854:
                if (str2.equals("L93")) {
                    b = 4;
                    break;
                }
                break;
            case 2193639:
                if (str2.equals("H120")) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case 2193642:
                if (str2.equals("H123")) {
                    b = 19;
                    break;
                }
                break;
            case 2193732:
                if (str2.equals("H150")) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 2193735:
                if (str2.equals("H153")) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 2193738:
                if (str2.equals("H156")) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 2193825:
                if (str2.equals("H180")) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case 2193828:
                if (str2.equals("H183")) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 2193831:
                if (str2.equals("H186")) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 2312803:
                if (str2.equals("L120")) {
                    b = 5;
                    break;
                }
                break;
            case 2312806:
                if (!str2.equals("L123")) {
                }
                break;
            case 2312896:
                if (str2.equals("L150")) {
                    b = 7;
                    break;
                }
                break;
            case 2312899:
                if (str2.equals("L153")) {
                    b = 8;
                    break;
                }
                break;
            case 2312902:
                if (str2.equals("L156")) {
                    b = 9;
                    break;
                }
                break;
            case 2312989:
                if (str2.equals("L180")) {
                    b = 10;
                    break;
                }
                break;
            case 2312992:
                if (str2.equals("L183")) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case 2312995:
                if (str2.equals("L186")) {
                    b = Ascii.FF;
                    break;
                }
                break;
        }
        switch (b) {
            case 0:
                num = 1;
                break;
            case 1:
                num = 4;
                break;
            case 2:
                num = 16;
                break;
            case 3:
                num = 64;
                break;
            case 4:
                num = 256;
                break;
            case 5:
                num = 1024;
                break;
            case 6:
                num = 4096;
                break;
            case 7:
                num = 16384;
                break;
            case 8:
                num = 65536;
                break;
            case 9:
                num = 262144;
                break;
            case 10:
                num = 1048576;
                break;
            case 11:
                num = 4194304;
                break;
            case 12:
                num = 16777216;
                break;
            case 13:
                num = 2;
                break;
            case 14:
                num = 8;
                break;
            case 15:
                num = 32;
                break;
            case 16:
                num = 128;
                break;
            case 17:
                num = 512;
                break;
            case 18:
                num = 2048;
                break;
            case 19:
                num = 8192;
                break;
            case 20:
                num = 32768;
                break;
            case 21:
                num = 131072;
                break;
            case 22:
                num = 524288;
                break;
            case 23:
                num = 2097152;
                break;
            case 24:
                num = 8388608;
                break;
            case 25:
                num = 33554432;
                break;
        }
        if (num != null) {
            return new zzdp(i, num.intValue());
        }
        String.valueOf(str2);
        zzeg.zzc("CodecSpecificDataUtil", "Unknown HEVC level string: ".concat(String.valueOf(str2)));
        return zzdp.zza;
    }

    public static byte[] zzh(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2 + 4];
        System.arraycopy(zzb, 0, bArr2, 0, 4);
        System.arraycopy(bArr, i, bArr2, 4, i2);
        return bArr2;
    }

    private static int zzi(int i, int i2) {
        switch (i) {
            case 30:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb.append("Unrecognized APV band: ");
                                sb.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb.toString());
                            }
                        }
                    }
                }
                break;
            case 33:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb2.append("Unrecognized APV band: ");
                                sb2.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb2.toString());
                            }
                        }
                    }
                }
                break;
            case 60:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb3 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb3.append("Unrecognized APV band: ");
                                sb3.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb3.toString());
                            }
                        }
                    }
                }
                break;
            case 63:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb4 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb4.append("Unrecognized APV band: ");
                                sb4.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb4.toString());
                            }
                        }
                    }
                }
                break;
            case 90:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb5 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb5.append("Unrecognized APV band: ");
                                sb5.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb5.toString());
                            }
                        }
                    }
                }
                break;
            case 93:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb6 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb6.append("Unrecognized APV band: ");
                                sb6.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb6.toString());
                            }
                        }
                    }
                }
                break;
            case 120:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb7 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb7.append("Unrecognized APV band: ");
                                sb7.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb7.toString());
                            }
                        }
                    }
                }
                break;
            case NativePlacementBuilder.TITLE_ASSET_ID /* 123 */:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb8 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb8.append("Unrecognized APV band: ");
                                sb8.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb8.toString());
                            }
                        }
                    }
                }
                break;
            case 150:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb9 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb9.append("Unrecognized APV band: ");
                                sb9.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb9.toString());
                            }
                        }
                    }
                }
                break;
            case 153:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb10 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb10.append("Unrecognized APV band: ");
                                sb10.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb10.toString());
                            }
                        }
                    }
                }
                break;
            case 180:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb11 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb11.append("Unrecognized APV band: ");
                                sb11.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb11.toString());
                            }
                        }
                    }
                }
                break;
            case 183:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb12 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb12.append("Unrecognized APV band: ");
                                sb12.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb12.toString());
                            }
                        }
                    }
                }
                break;
            case LOSS_REASON_CREATIVE_FILTERED_AD_TYPE_EXCLUSIONS_VALUE:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb13 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb13.append("Unrecognized APV band: ");
                                sb13.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb13.toString());
                            }
                        }
                    }
                }
                break;
            case 213:
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 != 3) {
                                StringBuilder sb14 = new StringBuilder(String.valueOf(i2).length() + 23);
                                sb14.append("Unrecognized APV band: ");
                                sb14.append(i2);
                                zzeg.zzc("CodecSpecificDataUtil", sb14.toString());
                            }
                        }
                    }
                }
                break;
            default:
                StringBuilder sb15 = new StringBuilder(String.valueOf(i).length() + 30);
                sb15.append("Unrecognized APV level index: ");
                sb15.append(i);
                zzeg.zzc("CodecSpecificDataUtil", sb15.toString());
                break;
        }
        return -1;
    }
}
