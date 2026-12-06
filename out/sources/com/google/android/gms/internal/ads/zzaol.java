package com.google.android.gms.internal.ads;

import android.text.Layout;
import com.facebook.appevents.UserDataStore;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzaol implements zzanl {
    private final XmlPullParserFactory zzi;
    private static final Pattern zzc = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern zzd = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern zze = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern zza = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern zzb = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern zzf = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern zzg = Pattern.compile("^(\\d+) (\\d+)$");
    private static final zzaoj zzh = new zzaoj(30.0f, 1, 1);

    private static String[] zzc(String str) {
        String strTrim = str.trim();
        if (strTrim.isEmpty()) {
            return new String[0];
        }
        String str2 = zzfl.zza;
        return strTrim.split("\\s+", -1);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0386 A[Catch: zzanh -> 0x03e1, TryCatch #3 {zzanh -> 0x03e1, blocks: (B:167:0x02ea, B:169:0x0305, B:172:0x031b, B:174:0x0321, B:176:0x0327, B:197:0x0360, B:202:0x0389, B:204:0x038f, B:205:0x039b, B:198:0x0364, B:199:0x0381, B:200:0x0382, B:201:0x0386, B:206:0x039c, B:207:0x039d, B:208:0x03be, B:171:0x030e, B:209:0x03bf, B:210:0x03e0), top: B:232:0x02ea }] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x038f A[Catch: zzanh -> 0x03e1, TryCatch #3 {zzanh -> 0x03e1, blocks: (B:167:0x02ea, B:169:0x0305, B:172:0x031b, B:174:0x0321, B:176:0x0327, B:197:0x0360, B:202:0x0389, B:204:0x038f, B:205:0x039b, B:198:0x0364, B:199:0x0381, B:200:0x0382, B:201:0x0386, B:206:0x039c, B:207:0x039d, B:208:0x03be, B:171:0x030e, B:209:0x03bf, B:210:0x03e0), top: B:232:0x02ea }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x039b A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v33 */
    /* JADX WARN: Type inference failed for: r10v34 */
    /* JADX WARN: Type inference failed for: r10v35 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v39 */
    /* JADX WARN: Type inference failed for: r10v40 */
    /* JADX WARN: Type inference failed for: r10v41 */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v89 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r6v90 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static zzaoo zzd(XmlPullParser xmlPullParser, zzaoo zzaooVar) {
        ?? r6;
        Matcher matcher;
        byte b;
        String strGroup;
        int attributeCount = xmlPullParser.getAttributeCount();
        boolean z = false;
        zzaoo zzaooVarZze = zzaooVar;
        int i = 0;
        while (i < attributeCount) {
            String attributeValue = xmlPullParser.getAttributeValue(i);
            String attributeName = xmlPullParser.getAttributeName(i);
            ?? r10 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r102 = -1;
             = -1;
             = -1;
            ?? r103 = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
             = -1;
            ?? r104 = -1;
            r10 = -1;
            r10 = -1;
            switch (attributeName.hashCode()) {
                case -1550943582:
                    r6 = !attributeName.equals("fontStyle") ? -1 : 6;
                    break;
                case -1289044182:
                    r6 = !attributeName.equals("extent") ? -1 : 16;
                    break;
                case -1224696685:
                    r6 = !attributeName.equals("fontFamily") ? -1 : 3;
                    break;
                case -1065511464:
                    r6 = !attributeName.equals("textAlign") ? -1 : 7;
                    break;
                case -1008619738:
                    r6 = !attributeName.equals("origin") ? -1 : 15;
                    break;
                case -879295043:
                    r6 = !attributeName.equals("textDecoration") ? -1 : 12;
                    break;
                case -734428249:
                    r6 = !attributeName.equals("fontWeight") ? -1 : 5;
                    break;
                case 3355:
                    r6 = !attributeName.equals("id") ? -1 : z;
                    break;
                case 3511770:
                    r6 = !attributeName.equals("ruby") ? -1 : 10;
                    break;
                case 94842723:
                    r6 = !attributeName.equals("color") ? -1 : 2;
                    break;
                case 109403361:
                    r6 = !attributeName.equals("shear") ? -1 : 14;
                    break;
                case 110138194:
                    r6 = !attributeName.equals("textCombine") ? -1 : 9;
                    break;
                case 365601008:
                    r6 = !attributeName.equals("fontSize") ? -1 : 4;
                    break;
                case 921125321:
                    r6 = !attributeName.equals("textEmphasis") ? -1 : 13;
                    break;
                case 1115953443:
                    r6 = !attributeName.equals("rubyPosition") ? -1 : 11;
                    break;
                case 1287124693:
                    r6 = !attributeName.equals("backgroundColor") ? -1 : 1;
                    break;
                case 1754920356:
                    r6 = !attributeName.equals("multiRowAlign") ? -1 : 8;
                    break;
                default:
                    r6 = -1;
                    break;
            }
            switch (r6) {
                case 0:
                    if ("style".equals(xmlPullParser.getName())) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzs(attributeValue);
                    }
                    break;
                case 1:
                    zzaooVarZze = zze(zzaooVarZze);
                    try {
                        zzaooVarZze.zzn(zzdr.zza(attributeValue));
                    } catch (IllegalArgumentException unused) {
                        String.valueOf(attributeValue);
                        zzeg.zzc("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 2:
                    zzaooVarZze = zze(zzaooVarZze);
                    try {
                        zzaooVarZze.zzk(zzdr.zza(attributeValue));
                    } catch (IllegalArgumentException unused2) {
                        String.valueOf(attributeValue);
                        zzeg.zzc("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                    }
                    break;
                case 3:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzi(attributeValue);
                    break;
                case 4:
                    try {
                        zzaooVarZze = zze(zzaooVarZze);
                        String str = zzfl.zza;
                        String[] strArrSplit = attributeValue.split("\\s+", -1);
                        int length = strArrSplit.length;
                        if (length == 1) {
                            matcher = zze.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 41);
                                sb.append("Invalid number of entries for fontSize: ");
                                sb.append(length);
                                sb.append(".");
                                throw new zzanh(sb.toString());
                            }
                            matcher = zze.matcher(strArrSplit[1]);
                            zzeg.zzc("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(attributeValue).length() + 36);
                            sb2.append("Invalid expression for fontSize: '");
                            sb2.append(attributeValue);
                            sb2.append("'.");
                            throw new zzanh(sb2.toString());
                        }
                        String strGroup2 = matcher.group(3);
                        if (strGroup2 == null) {
                            throw null;
                        }
                        String str2 = strGroup2;
                        int iHashCode = strGroup2.hashCode();
                        if (iHashCode == 37) {
                            if (strGroup2.equals("%")) {
                                b = 2;
                            }
                            if (b == 0) {
                            }
                            strGroup = matcher.group(1);
                            if (strGroup == null) {
                            }
                        } else if (iHashCode != 3240) {
                            b = (iHashCode == 3592 && strGroup2.equals("px")) ? (byte) 0 : (byte) -1;
                            if (b == 0) {
                                zzaooVarZze.zzH(1);
                            } else if (b == 1) {
                                zzaooVarZze.zzH(2);
                            } else {
                                if (b != 2) {
                                    StringBuilder sb3 = new StringBuilder(strGroup2.length() + 30);
                                    sb3.append("Invalid unit for fontSize: '");
                                    sb3.append(strGroup2);
                                    sb3.append("'.");
                                    throw new zzanh(sb3.toString());
                                }
                                zzaooVarZze.zzH(3);
                            }
                            strGroup = matcher.group(1);
                            if (strGroup == null) {
                                throw null;
                            }
                            String str3 = strGroup;
                            zzaooVarZze.zzG(Float.parseFloat(strGroup));
                            break;
                        } else {
                            if (strGroup2.equals(UserDataStore.EMAIL)) {
                                b = 1;
                            }
                            if (b == 0) {
                            }
                            strGroup = matcher.group(1);
                            if (strGroup == null) {
                            }
                        }
                    } catch (zzanh unused3) {
                        String.valueOf(attributeValue);
                        zzeg.zzc("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case 5:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzf("bold".equalsIgnoreCase(attributeValue));
                    break;
                case 6:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzg("italic".equalsIgnoreCase(attributeValue));
                    break;
                case 7:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzz(zzf(attributeValue));
                    break;
                case 8:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzB(zzf(attributeValue));
                    break;
                case 9:
                    String strZza = zzgss.zza(attributeValue);
                    int iHashCode2 = strZza.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strZza.equals("none")) {
                            r10 = z;
                        }
                    } else if (strZza.equals("all")) {
                        r10 = 1;
                    }
                    if (r10 == 0) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzD(z);
                    } else if (r10 == 1) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzD(true);
                    }
                    break;
                case 10:
                    String strZza2 = zzgss.zza(attributeValue);
                    switch (strZza2.hashCode()) {
                        case -618561360:
                            if (strZza2.equals("baseContainer")) {
                                r104 = 2;
                            }
                            break;
                        case -410956671:
                            if (strZza2.equals("container")) {
                                r104 = z;
                            }
                            break;
                        case -250518009:
                            if (strZza2.equals("delimiter")) {
                                r104 = 5;
                            }
                            break;
                        case -136074796:
                            if (strZza2.equals("textContainer")) {
                                r104 = 4;
                            }
                            break;
                        case 3016401:
                            if (strZza2.equals("base")) {
                                r104 = 1;
                            }
                            break;
                        case 3556653:
                            if (strZza2.equals("text")) {
                                r104 = 3;
                            }
                            break;
                    }
                    if (r104 == 0) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzu(1);
                    } else if (r104 == 1 || r104 == 2) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzu(2);
                    } else if (r104 == 3 || r104 == 4) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzu(3);
                    } else if (r104 == 5) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzu(4);
                    }
                    break;
                case 11:
                    String strZza3 = zzgss.zza(attributeValue);
                    int iHashCode3 = strZza3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strZza3.equals("after")) {
                            r103 = 1;
                        }
                    } else if (strZza3.equals("before")) {
                        r103 = z;
                    }
                    if (r103 == 0) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzw(1);
                    } else if (r103 == 1) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzw(2);
                    }
                    break;
                case 12:
                    String strZza4 = zzgss.zza(attributeValue);
                    switch (strZza4.hashCode()) {
                        case -1461280213:
                            if (strZza4.equals("nounderline")) {
                                r102 = 3;
                            }
                            break;
                        case -1026963764:
                            if (strZza4.equals("underline")) {
                                r102 = 2;
                            }
                            break;
                        case 913457136:
                            if (strZza4.equals("nolinethrough")) {
                                r102 = 1;
                            }
                            break;
                        case 1679736913:
                            if (strZza4.equals("linethrough")) {
                                r102 = z;
                            }
                            break;
                    }
                    if (r102 == 0) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzc(true);
                    } else if (r102 == 1) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zzc(z);
                    } else if (r102 == 2) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zze(true);
                    } else if (r102 == 3) {
                        zzaooVarZze = zze(zzaooVarZze);
                        zzaooVarZze.zze(z);
                    }
                    break;
                case 13:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzF(zzaoh.zza(attributeValue));
                    break;
                case 14:
                    zzaoo zzaooVarZze2 = zze(zzaooVarZze);
                    Matcher matcher2 = zza.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            if (strGroup3 == null) {
                                throw null;
                            }
                            String str4 = strGroup3;
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e) {
                            String.valueOf(attributeValue);
                            zzeg.zzd("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e);
                        }
                    } else {
                        String.valueOf(attributeValue);
                        zzeg.zzc("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    }
                    zzaooVarZze2.zzp(fMin);
                    zzaooVarZze = zzaooVarZze2;
                    break;
                case 15:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzK(attributeValue);
                    break;
                case 16:
                    zzaooVarZze = zze(zzaooVarZze);
                    zzaooVarZze.zzM(attributeValue);
                    break;
            }
            i++;
            z = false;
        }
        return zzaooVarZze;
    }

    private static zzaoo zze(zzaoo zzaooVar) {
        return zzaooVar == null ? new zzaoo() : zzaooVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Layout.Alignment zzf(String str) {
        byte b;
        String strZza = zzgss.zza(str);
        switch (strZza.hashCode()) {
            case -1364013995:
                b = !strZza.equals("center") ? (byte) -1 : (byte) 4;
                break;
            case 100571:
                if (strZza.equals("end")) {
                    b = 3;
                    break;
                }
                break;
            case 3317767:
                if (strZza.equals("left")) {
                    b = 0;
                    break;
                }
                break;
            case 108511772:
                if (strZza.equals("right")) {
                    b = 2;
                    break;
                }
                break;
            case 109757538:
                if (strZza.equals("start")) {
                    b = 1;
                    break;
                }
                break;
        }
        if (b == 0 || b == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (b == 2 || b == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (b != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long zzg(String str, zzaoj zzaojVar) throws zzanh {
        double d;
        double d2;
        Matcher matcher = zzc.matcher(str);
        byte b = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            double d3 = j + j2;
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d6 = d3 + d4;
            return (long) ((d6 + d5 + (matcher.group(5) != null ? Long.parseLong(r13) / zzaojVar.zza : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r13) / ((double) zzaojVar.zzb)) / ((double) zzaojVar.zza) : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = zzd.matcher(str);
        if (!matcher2.matches()) {
            String.valueOf(str);
            throw new zzanh("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup5 = matcher2.group(1);
        strGroup5.getClass();
        double d7 = Double.parseDouble(strGroup5);
        String strGroup6 = matcher2.group(2);
        strGroup6.getClass();
        int iHashCode = strGroup6.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            b = (iHashCode == 116 && strGroup6.equals("t")) ? (byte) 5 : (byte) -1;
                        } else if (!strGroup6.equals("s")) {
                        }
                    } else if (strGroup6.equals("ms")) {
                        b = 3;
                    }
                } else if (strGroup6.equals("m")) {
                    b = 1;
                }
            } else if (strGroup6.equals("h")) {
                b = 0;
            }
        } else if (strGroup6.equals("f")) {
            b = 4;
        }
        if (b == 0) {
            d = 3600.0d;
        } else {
            if (b != 1) {
                if (b == 3) {
                    d2 = 1000.0d;
                } else {
                    if (b != 4) {
                        if (b == 5) {
                            d2 = zzaojVar.zzc;
                        }
                        return (long) (d7 * 1000000.0d);
                    }
                    d2 = zzaojVar.zza;
                }
                d7 /= d2;
                return (long) (d7 * 1000000.0d);
            }
            d = 60.0d;
        }
        d7 *= d;
        return (long) (d7 * 1000000.0d);
    }

    @Override // com.google.android.gms.internal.ads.zzanl
    public final void zza(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzanf.zza(zzb(bArr, i, i2), zzankVar, zzdtVar);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:47|(1:(5:50|434|54|62|(0)(0))(1:51))(1:52)|53|434|54|62|(0)(0)) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0308 A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TRY_LEAVE, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03ae A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03c2 A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TRY_LEAVE, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0471  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x047d A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TRY_LEAVE, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x04cc A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TRY_LEAVE, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0505  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x06d0 A[Catch: zzanh -> 0x06db, IOException -> 0x077b, XmlPullParserException -> 0x0784, TRY_LEAVE, TryCatch #11 {zzanh -> 0x06db, blocks: (B:374:0x06cb, B:376:0x06d0), top: B:440:0x06cb }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x016f A[Catch: IOException -> 0x077b, XmlPullParserException -> 0x0784, TryCatch #16 {IOException -> 0x077b, XmlPullParserException -> 0x0784, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x006b, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x0098, B:24:0x00ae, B:26:0x00c9, B:28:0x00d3, B:29:0x00d7, B:31:0x00e3, B:32:0x00e7, B:62:0x0160, B:79:0x01b9, B:82:0x01d3, B:84:0x01d9, B:86:0x01e1, B:88:0x01e9, B:90:0x01f1, B:92:0x01f9, B:94:0x0201, B:96:0x0207, B:98:0x020f, B:100:0x0217, B:102:0x021d, B:104:0x0223, B:106:0x0229, B:108:0x0231, B:111:0x023a, B:409:0x075a, B:112:0x026a, B:114:0x0270, B:116:0x0279, B:118:0x0288, B:120:0x0295, B:122:0x02a9, B:124:0x02af, B:277:0x056f, B:126:0x02b9, B:129:0x02c5, B:261:0x0523, B:132:0x02e3, B:134:0x02eb, B:136:0x02f3, B:138:0x02fb, B:143:0x0308, B:146:0x0321, B:148:0x0327, B:150:0x0337, B:172:0x03a6, B:174:0x03ae, B:176:0x03b4, B:178:0x03bc, B:180:0x03c2, B:183:0x03d5, B:185:0x03db, B:187:0x03eb, B:207:0x0475, B:209:0x047d, B:230:0x04c4, B:232:0x04cc, B:259:0x0516, B:188:0x03fa, B:189:0x03fb, B:190:0x03fc, B:191:0x040b, B:194:0x0413, B:197:0x0424, B:199:0x042a, B:201:0x0438, B:202:0x044f, B:203:0x0450, B:204:0x0451, B:205:0x0461, B:151:0x0341, B:152:0x0342, B:153:0x0343, B:154:0x034b, B:157:0x0355, B:160:0x035e, B:162:0x0364, B:164:0x0372, B:165:0x0387, B:166:0x0388, B:167:0x0389, B:168:0x0391, B:263:0x0531, B:265:0x0540, B:267:0x054b, B:269:0x0551, B:271:0x055d, B:282:0x058d, B:285:0x05b0, B:339:0x0664, B:320:0x0620, B:323:0x0629, B:382:0x06e3, B:326:0x0633, B:329:0x063d, B:336:0x0651, B:337:0x0656, B:338:0x065d, B:345:0x067e, B:349:0x068a, B:353:0x0693, B:363:0x06a8, B:372:0x06bf, B:374:0x06cb, B:376:0x06d0, B:366:0x06af, B:65:0x016f, B:67:0x017b, B:70:0x0184, B:72:0x018a, B:74:0x0198, B:75:0x01a7, B:76:0x01a8, B:77:0x01a9, B:36:0x0100, B:38:0x010c, B:41:0x0116, B:43:0x011c, B:45:0x0127, B:47:0x012d, B:54:0x0144, B:61:0x0158, B:56:0x014e, B:58:0x0153, B:386:0x0703, B:388:0x0713, B:391:0x0717, B:393:0x0721, B:395:0x072b, B:399:0x0736, B:397:0x0733, B:402:0x074b, B:406:0x0753, B:412:0x0774, B:415:0x077a), top: B:446:0x0008 }] */
    /* JADX WARN: Type inference failed for: r0v39 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v75, types: [com.google.android.gms.internal.ads.zzaom, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2 */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v27 */
    /* JADX WARN: Type inference failed for: r17v28 */
    /* JADX WARN: Type inference failed for: r17v29 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r48v1, types: [com.google.android.gms.internal.ads.zzaoo, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.google.android.gms.internal.ads.zzaok] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzang zzb(byte[] bArr, int i, int i2) {
        String str;
        String str2;
        String str3;
        ArrayDeque arrayDeque;
        zzaoj zzaojVar;
        zzaop zzaopVar;
        int i3;
        HashMap map;
        ?? r17;
        ?? r172;
        ?? zzaokVar;
        zzaoj zzaojVar2;
        int i4;
        zzaoo zzaooVarZzd;
        String str4;
        long jZzg;
        long jZzg2;
        long jZzg3;
        String[] strArr;
        String strSubstring;
        zzaoi zzaoiVar;
        zzaoi zzaoiVar2;
        long j;
        long j2;
        long j3;
        Object obj;
        byte b;
        zzaoj zzaojVar3;
        String str5;
        String str6;
        String str7;
        String strZzc;
        String str8;
        String strZzL;
        String str9;
        HashMap map2;
        String str10;
        float f;
        float f2;
        ?? zzaomVar;
        float f3;
        String strZzc2;
        float f4;
        float f5;
        String strZzc3;
        int i5;
        float f6;
        String strZzc4;
        byte b2;
        byte b3;
        String strZzc5;
        zzaoo zzaooVar;
        zzaoo zzaooVar2;
        float f7;
        String strGroup;
        String strGroup2;
        boolean z;
        String strZzc6;
        String str11 = "";
        String str12 = "http://www.w3.org/ns/ttml#parameter";
        String str13 = "Ignoring unsupported tag: ";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.zzi.newPullParser();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            HashMap map5 = new HashMap();
            map4.put("", new zzaom("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            Object obj2 = null;
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque2 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            zzaoj zzaojVar4 = zzh;
            zzaop zzaopVar2 = null;
            ?? r173 = 0;
            zzaoj zzaojVar5 = zzaojVar4;
            int i6 = 0;
            int i7 = 15;
            while (eventType != 1) {
                zzaoi zzaoiVar3 = (zzaoi) arrayDeque2.peek();
                ?? r48 = obj2;
                if (i6 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str11;
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str12, "frameRate");
                            int i8 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str12, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                zzaopVar = zzaopVar2;
                                String str14 = zzfl.zza;
                                i3 = i6;
                                zzgtj.zzb(attributeValue2.split(ServerSentEventKt.SPACE, -1).length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f7 = Integer.parseInt(r4[0]) / Integer.parseInt(r4[1]);
                            } else {
                                zzaopVar = zzaopVar2;
                                i3 = i6;
                                f7 = 1.0f;
                            }
                            int i9 = zzaojVar4.zzb;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str12, "subFrameRate");
                            if (attributeValue3 != null) {
                                i9 = Integer.parseInt(attributeValue3);
                            }
                            int i10 = zzaojVar4.zzc;
                            zzaojVar = zzaojVar4;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str12, "tickRate");
                            if (attributeValue4 != null) {
                                i10 = Integer.parseInt(attributeValue4);
                            }
                            zzaoj zzaojVar6 = new zzaoj(i8 * f7, i9, i10);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str12, "cellResolution");
                            if (attributeValue5 == null) {
                                str2 = str12;
                                zzaojVar5 = zzaojVar6;
                                i7 = 15;
                                strZzc6 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                if (strZzc6 == null) {
                                    zzaokVar = r48;
                                } else {
                                    Matcher matcher = zzf.matcher(strZzc6);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup3 = matcher.group(1);
                                            if (strGroup3 == null) {
                                                throw r48;
                                            }
                                            String str15 = strGroup3;
                                            int i11 = Integer.parseInt(strGroup3);
                                            String strGroup4 = matcher.group(2);
                                            if (strGroup4 == null) {
                                                throw r48;
                                            }
                                            String str16 = strGroup4;
                                            zzaokVar = new zzaok(i11, Integer.parseInt(strGroup4));
                                        } catch (NumberFormatException unused) {
                                            zzeg.zzc("TtmlParser", "Ignoring malformed tts extent: ".concat(strZzc6));
                                            zzaokVar = r48;
                                        }
                                    } else {
                                        zzeg.zzc("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strZzc6));
                                    }
                                    zzaokVar = r48;
                                }
                            } else {
                                Matcher matcher2 = zzg.matcher(attributeValue5);
                                if (matcher2.matches()) {
                                    try {
                                        strGroup = matcher2.group(1);
                                    } catch (NumberFormatException unused2) {
                                        str2 = str12;
                                    }
                                    if (strGroup == null) {
                                        throw r48;
                                    }
                                    String str17 = strGroup;
                                    int i12 = Integer.parseInt(strGroup);
                                    str2 = str12;
                                    try {
                                        strGroup2 = matcher2.group(2);
                                    } catch (NumberFormatException unused3) {
                                        zzaojVar5 = zzaojVar6;
                                        zzeg.zzc("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                        i7 = 15;
                                        strZzc6 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                        if (strZzc6 == null) {
                                        }
                                        xmlPullParserNewPullParser.next();
                                        eventType = xmlPullParserNewPullParser.getEventType();
                                        map5 = map;
                                        str11 = str;
                                        zzaojVar4 = zzaojVar;
                                        str12 = str2;
                                        obj2 = null;
                                        arrayDeque2 = arrayDeque;
                                        str13 = str3;
                                        r173 = r17;
                                    }
                                    if (strGroup2 == null) {
                                        throw r48;
                                    }
                                    String str18 = strGroup2;
                                    int i13 = Integer.parseInt(strGroup2);
                                    if (i12 == 0) {
                                        z = false;
                                    } else if (i13 != 0) {
                                        zzaojVar5 = zzaojVar6;
                                        z = true;
                                        zzgtj.zzg(z, "Invalid cell resolution %s %s", i12, i13);
                                        i7 = i13;
                                        strZzc6 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                        if (strZzc6 == null) {
                                        }
                                    } else {
                                        i13 = 0;
                                        z = false;
                                    }
                                    zzaojVar5 = zzaojVar6;
                                    zzgtj.zzg(z, "Invalid cell resolution %s %s", i12, i13);
                                    i7 = i13;
                                    strZzc6 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                    if (strZzc6 == null) {
                                    }
                                } else {
                                    zzeg.zzc("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    str2 = str12;
                                    zzaojVar5 = zzaojVar6;
                                    i7 = 15;
                                    strZzc6 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                    if (strZzc6 == null) {
                                    }
                                }
                            }
                        } else {
                            str2 = str12;
                            zzaojVar = zzaojVar4;
                            zzaopVar = zzaopVar2;
                            i3 = i6;
                            zzaokVar = r173;
                        }
                        zzaoj zzaojVar7 = zzaojVar5;
                        ?? r4 = zzaokVar;
                        int i14 = i7;
                        String str19 = "image";
                        String str20 = "metadata";
                        String str21 = "region";
                        ArrayDeque arrayDeque3 = arrayDeque2;
                        String str22 = "head";
                        if (!name.equals("tt") && !name.equals("head") && !name.equals("body") && !name.equals("div") && !name.equals("p") && !name.equals("span") && !name.equals("br") && !name.equals("style") && !name.equals("styling") && !name.equals("layout") && !name.equals("region") && !name.equals("metadata") && !name.equals("image") && !name.equals("data") && !name.equals("information")) {
                            String name2 = xmlPullParserNewPullParser.getName();
                            StringBuilder sb = new StringBuilder(String.valueOf(name2).length() + 26);
                            sb.append(str13);
                            sb.append(name2);
                            zzeg.zzb("TtmlParser", sb.toString());
                            zzaojVar5 = zzaojVar7;
                            str3 = str13;
                            r17 = r4;
                            map = map5;
                            i7 = i14;
                            zzaopVar2 = zzaopVar;
                            arrayDeque = arrayDeque3;
                            i6 = 1;
                        }
                        if ("head".equals(name)) {
                            while (true) {
                                xmlPullParserNewPullParser.next();
                                if (zzft.zzb(xmlPullParserNewPullParser, "style")) {
                                    String strZzc7 = zzft.zzc(xmlPullParserNewPullParser, "style");
                                    zzaoo zzaooVarZzd2 = zzd(xmlPullParserNewPullParser, new zzaoo());
                                    if (strZzc7 != null) {
                                        String[] strArrZzc = zzc(strZzc7);
                                        str3 = str13;
                                        int length = strArrZzc.length;
                                        zzaojVar3 = zzaojVar7;
                                        int i15 = 0;
                                        while (i15 < length) {
                                            int i16 = i15;
                                            zzaooVarZzd2.zzr((zzaoo) map3.get(strArrZzc[i16]));
                                            i15 = i16 + 1;
                                        }
                                    } else {
                                        zzaojVar3 = zzaojVar7;
                                        str3 = str13;
                                    }
                                    String strZzt = zzaooVarZzd2.zzt();
                                    if (strZzt != null) {
                                        map3.put(strZzt, zzaooVarZzd2);
                                    }
                                    str7 = str22;
                                    str5 = str20;
                                    str6 = str21;
                                    map = map5;
                                } else {
                                    zzaojVar3 = zzaojVar7;
                                    str3 = str13;
                                    if (zzft.zzb(xmlPullParserNewPullParser, str21)) {
                                        str6 = str21;
                                        String str23 = str22;
                                        String strZzc8 = zzft.zzc(xmlPullParserNewPullParser, "id");
                                        if (strZzc8 == null) {
                                            zzaomVar = r48;
                                            str9 = str19;
                                            map2 = map5;
                                            str10 = str20;
                                        } else {
                                            String strZzc9 = zzft.zzc(xmlPullParserNewPullParser, "origin");
                                            if (strZzc9 == null) {
                                                str8 = strZzc9;
                                                String strZzc10 = zzft.zzc(xmlPullParserNewPullParser, "style");
                                                if (strZzc10 != null && (zzaooVar2 = (zzaoo) map3.get(strZzc10)) != null) {
                                                    strZzL = zzaooVar2.zzL();
                                                }
                                                if (strZzL == null) {
                                                    map2 = map5;
                                                    Matcher matcher3 = zzb.matcher(strZzL);
                                                    str9 = str19;
                                                    Matcher matcher4 = zzf.matcher(strZzL);
                                                    if (matcher3.matches()) {
                                                        str10 = str20;
                                                        try {
                                                            String strGroup5 = matcher3.group(1);
                                                            if (strGroup5 == null) {
                                                                throw r48;
                                                            }
                                                            String str24 = strGroup5;
                                                            f2 = Float.parseFloat(strGroup5) / 100.0f;
                                                            String strGroup6 = matcher3.group(2);
                                                            if (strGroup6 == null) {
                                                                throw r48;
                                                            }
                                                            String str25 = strGroup6;
                                                            f = Float.parseFloat(strGroup6) / 100.0f;
                                                        } catch (NumberFormatException unused4) {
                                                            zzeg.zzc("TtmlParser", "Ignoring region with malformed origin: ".concat(strZzL));
                                                        }
                                                    } else {
                                                        str10 = str20;
                                                        if (!matcher4.matches()) {
                                                            zzeg.zzc("TtmlParser", "Ignoring region with unsupported origin: ".concat(strZzL));
                                                        } else if (r4 == 0) {
                                                            zzeg.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strZzL));
                                                        } else {
                                                            try {
                                                                String strGroup7 = matcher4.group(1);
                                                                if (strGroup7 == null) {
                                                                    throw r48;
                                                                }
                                                                String str26 = strGroup7;
                                                                int i17 = Integer.parseInt(strGroup7);
                                                                String strGroup8 = matcher4.group(2);
                                                                if (strGroup8 == null) {
                                                                    throw r48;
                                                                }
                                                                String str27 = strGroup8;
                                                                f = Integer.parseInt(strGroup8) / r4.zzb;
                                                                f3 = i17 / r4.zza;
                                                                strZzc2 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                                                if (strZzc2 == null && (strZzc5 = zzft.zzc(xmlPullParserNewPullParser, "style")) != null && (zzaooVar = (zzaoo) map3.get(strZzc5)) != null) {
                                                                    strZzc2 = zzaooVar.zzN();
                                                                }
                                                                if (strZzc2 != null) {
                                                                    Matcher matcher5 = zzb.matcher(strZzc2);
                                                                    Matcher matcher6 = zzf.matcher(strZzc2);
                                                                    if (matcher5.matches()) {
                                                                        try {
                                                                            String strGroup9 = matcher5.group(1);
                                                                            if (strGroup9 == null) {
                                                                                throw r48;
                                                                            }
                                                                            String str28 = strGroup9;
                                                                            float f8 = Float.parseFloat(strGroup9) / 100.0f;
                                                                            String strGroup10 = matcher5.group(2);
                                                                            if (strGroup10 == null) {
                                                                                throw r48;
                                                                            }
                                                                            String str29 = strGroup10;
                                                                            f4 = f8;
                                                                            f5 = Float.parseFloat(strGroup10) / 100.0f;
                                                                        } catch (NumberFormatException unused5) {
                                                                            String.valueOf(strZzL);
                                                                            zzeg.zzc("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZzL)));
                                                                            zzaomVar = r48;
                                                                        }
                                                                    } else if (!matcher6.matches()) {
                                                                        String.valueOf(strZzL);
                                                                        zzeg.zzc("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strZzL)));
                                                                    } else if (r4 == 0) {
                                                                        String.valueOf(strZzL);
                                                                        zzeg.zzc("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strZzL)));
                                                                    } else {
                                                                        try {
                                                                            String strGroup11 = matcher6.group(1);
                                                                            if (strGroup11 == null) {
                                                                                throw r48;
                                                                            }
                                                                            String str30 = strGroup11;
                                                                            int i18 = Integer.parseInt(strGroup11);
                                                                            String strGroup12 = matcher6.group(2);
                                                                            if (strGroup12 == null) {
                                                                                throw r48;
                                                                            }
                                                                            String str31 = strGroup12;
                                                                            f5 = Integer.parseInt(strGroup12) / r4.zzb;
                                                                            f4 = i18 / r4.zza;
                                                                        } catch (NumberFormatException unused6) {
                                                                            String.valueOf(strZzL);
                                                                            zzeg.zzc("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strZzL)));
                                                                            zzaomVar = r48;
                                                                        }
                                                                    }
                                                                } else {
                                                                    f4 = 1.0f;
                                                                    f5 = 1.0f;
                                                                }
                                                                strZzc3 = zzft.zzc(xmlPullParserNewPullParser, "displayAlign");
                                                                if (strZzc3 != null) {
                                                                    String strZza = zzgss.zza(strZzc3);
                                                                    int iHashCode = strZza.hashCode();
                                                                    if (iHashCode != -1364013995) {
                                                                        b3 = (iHashCode == 92734940 && strZza.equals("after")) ? (byte) 1 : (byte) -1;
                                                                        if (b3 != 0) {
                                                                            f6 = f + (f5 / 2.0f);
                                                                            i5 = 1;
                                                                        } else if (b3 != 1) {
                                                                            i5 = 0;
                                                                            f6 = f;
                                                                        } else {
                                                                            f6 = f + f5;
                                                                            i5 = 2;
                                                                        }
                                                                        float f9 = 1.0f / i14;
                                                                        strZzc4 = zzft.zzc(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZzc4 == null) {
                                                                            String strZza2 = zzgss.zza(strZzc4);
                                                                            int iHashCode2 = strZza2.hashCode();
                                                                            if (iHashCode2 == 3694) {
                                                                                if (strZza2.equals("tb")) {
                                                                                    b2 = 0;
                                                                                }
                                                                                if (b2 == 0) {
                                                                                }
                                                                            } else if (iHashCode2 != 3553396) {
                                                                                b2 = (iHashCode2 == 3553576 && strZza2.equals("tbrl")) ? (byte) 2 : (byte) -1;
                                                                                int i19 = (b2 == 0 || b2 == 1) ? 2 : b2 != 2 ? Integer.MIN_VALUE : 1;
                                                                                zzaomVar = new zzaom(strZzc8, f3, f6, 0, i5, f4, f5, 1, f9, i19);
                                                                            } else {
                                                                                if (strZza2.equals("tblr")) {
                                                                                    b2 = 1;
                                                                                }
                                                                                if (b2 == 0) {
                                                                                    zzaomVar = new zzaom(strZzc8, f3, f6, 0, i5, f4, f5, 1, f9, i19);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (strZza.equals("center")) {
                                                                            b3 = 0;
                                                                        }
                                                                        if (b3 != 0) {
                                                                        }
                                                                        float f92 = 1.0f / i14;
                                                                        strZzc4 = zzft.zzc(xmlPullParserNewPullParser, "writingMode");
                                                                        if (strZzc4 == null) {
                                                                        }
                                                                    }
                                                                }
                                                            } catch (NumberFormatException unused7) {
                                                                zzeg.zzc("TtmlParser", "Ignoring region with malformed origin: ".concat(strZzL));
                                                            }
                                                        }
                                                    }
                                                    zzaomVar = r48;
                                                } else {
                                                    str9 = str19;
                                                    map2 = map5;
                                                    str10 = str20;
                                                    f = 0.0f;
                                                    f2 = 0.0f;
                                                }
                                                f3 = f2;
                                                strZzc2 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                                if (strZzc2 == null) {
                                                    strZzc2 = zzaooVar.zzN();
                                                }
                                                if (strZzc2 != null) {
                                                }
                                                strZzc3 = zzft.zzc(xmlPullParserNewPullParser, "displayAlign");
                                                if (strZzc3 != null) {
                                                }
                                            } else {
                                                str8 = strZzc9;
                                            }
                                            strZzL = str8;
                                            if (strZzL == null) {
                                            }
                                            f3 = f2;
                                            strZzc2 = zzft.zzc(xmlPullParserNewPullParser, "extent");
                                            if (strZzc2 == null) {
                                            }
                                            if (strZzc2 != null) {
                                            }
                                            strZzc3 = zzft.zzc(xmlPullParserNewPullParser, "displayAlign");
                                            if (strZzc3 != null) {
                                            }
                                        }
                                        if (zzaomVar != 0) {
                                            map4.put(zzaomVar.zza, zzaomVar);
                                        }
                                        str7 = str23;
                                        map = map2;
                                        str19 = str9;
                                        str5 = str10;
                                    } else {
                                        String str32 = str19;
                                        HashMap map6 = map5;
                                        String str33 = str22;
                                        str5 = str20;
                                        str6 = str21;
                                        if (zzft.zzb(xmlPullParserNewPullParser, str5)) {
                                            while (true) {
                                                xmlPullParserNewPullParser.next();
                                                str19 = str32;
                                                if (!zzft.zzb(xmlPullParserNewPullParser, str19) || (strZzc = zzft.zzc(xmlPullParserNewPullParser, "id")) == null) {
                                                    map = map6;
                                                } else {
                                                    map = map6;
                                                    map.put(strZzc, xmlPullParserNewPullParser.nextText());
                                                }
                                                if (!zzft.zza(xmlPullParserNewPullParser, str5)) {
                                                    str32 = str19;
                                                    map6 = map;
                                                }
                                            }
                                        } else {
                                            map = map6;
                                            str19 = str32;
                                        }
                                        str7 = str33;
                                    }
                                }
                                if (zzft.zza(xmlPullParserNewPullParser, str7)) {
                                    zzaojVar2 = zzaojVar3;
                                    arrayDeque = arrayDeque3;
                                } else {
                                    str20 = str5;
                                    map5 = map;
                                    str21 = str6;
                                    str13 = str3;
                                    str22 = str7;
                                    zzaojVar7 = zzaojVar3;
                                }
                            }
                        } else {
                            zzaoj zzaojVar8 = zzaojVar7;
                            str3 = str13;
                            map = map5;
                            Object obj3 = "region";
                            try {
                                int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                zzaooVarZzd = zzd(xmlPullParserNewPullParser, r48);
                                int i20 = 0;
                                str4 = str;
                                jZzg = -9223372036854775807L;
                                jZzg2 = -9223372036854775807L;
                                jZzg3 = -9223372036854775807L;
                                strArr = null;
                                strSubstring = null;
                                while (i20 < attributeCount) {
                                    try {
                                        String attributeName = xmlPullParserNewPullParser.getAttributeName(i20);
                                        String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i20);
                                        switch (attributeName.hashCode()) {
                                            case -934795532:
                                                obj = obj3;
                                                b = !attributeName.equals(obj) ? (byte) -1 : (byte) 4;
                                                break;
                                            case 99841:
                                                if (!attributeName.equals("dur")) {
                                                    obj = obj3;
                                                } else {
                                                    obj = obj3;
                                                    b = 2;
                                                }
                                                break;
                                            case 100571:
                                                if (!attributeName.equals("end")) {
                                                    obj = obj3;
                                                } else {
                                                    obj = obj3;
                                                    b = 1;
                                                }
                                                break;
                                            case 93616297:
                                                if (!attributeName.equals("begin")) {
                                                    obj = obj3;
                                                } else {
                                                    b = 0;
                                                    obj = obj3;
                                                }
                                                break;
                                            case 109780401:
                                                if (!attributeName.equals("style")) {
                                                    obj = obj3;
                                                } else {
                                                    obj = obj3;
                                                    b = 3;
                                                }
                                                break;
                                            case 1292595405:
                                                if (!attributeName.equals("backgroundImage")) {
                                                    obj = obj3;
                                                } else {
                                                    obj = obj3;
                                                    b = 5;
                                                }
                                                break;
                                            default:
                                                obj = obj3;
                                                break;
                                        }
                                        if (b != 0) {
                                            i4 = 1;
                                            if (b == 1) {
                                                zzaojVar2 = zzaojVar8;
                                                jZzg = zzg(attributeValue6, zzaojVar2);
                                            } else if (b != 2) {
                                                if (b == 3) {
                                                    i4 = 1;
                                                    String[] strArrZzc2 = zzc(attributeValue6);
                                                    if (strArrZzc2.length > 0) {
                                                        strArr = strArrZzc2;
                                                    }
                                                } else if (b == 4) {
                                                    i4 = 1;
                                                    if (map4.containsKey(attributeValue6)) {
                                                        str4 = attributeValue6;
                                                    }
                                                } else if (b != 5) {
                                                    i4 = 1;
                                                } else {
                                                    try {
                                                        if (attributeValue6.startsWith("#")) {
                                                            i4 = 1;
                                                            try {
                                                                strSubstring = attributeValue6.substring(1);
                                                            } catch (zzanh e) {
                                                                e = e;
                                                                zzaojVar2 = zzaojVar8;
                                                                arrayDeque = arrayDeque3;
                                                                zzeg.zzd("TtmlParser", "Suppressing parser error", e);
                                                                i6 = i4;
                                                                r17 = r4;
                                                                zzaojVar5 = zzaojVar2;
                                                                i7 = i14;
                                                                zzaopVar2 = zzaopVar;
                                                                xmlPullParserNewPullParser.next();
                                                                eventType = xmlPullParserNewPullParser.getEventType();
                                                                map5 = map;
                                                                str11 = str;
                                                                zzaojVar4 = zzaojVar;
                                                                str12 = str2;
                                                                obj2 = null;
                                                                arrayDeque2 = arrayDeque;
                                                                str13 = str3;
                                                                r173 = r17;
                                                            }
                                                        }
                                                    } catch (zzanh e2) {
                                                        e = e2;
                                                        i4 = 1;
                                                    }
                                                }
                                                zzaojVar2 = zzaojVar8;
                                            } else {
                                                zzaojVar2 = zzaojVar8;
                                                i4 = 1;
                                                try {
                                                    jZzg3 = zzg(attributeValue6, zzaojVar2);
                                                } catch (zzanh e3) {
                                                    e = e3;
                                                    arrayDeque = arrayDeque3;
                                                    zzeg.zzd("TtmlParser", "Suppressing parser error", e);
                                                    i6 = i4;
                                                    r17 = r4;
                                                    zzaojVar5 = zzaojVar2;
                                                    i7 = i14;
                                                    zzaopVar2 = zzaopVar;
                                                    xmlPullParserNewPullParser.next();
                                                    eventType = xmlPullParserNewPullParser.getEventType();
                                                    map5 = map;
                                                    str11 = str;
                                                    zzaojVar4 = zzaojVar;
                                                    str12 = str2;
                                                    obj2 = null;
                                                    arrayDeque2 = arrayDeque;
                                                    str13 = str3;
                                                    r173 = r17;
                                                }
                                            }
                                        } else {
                                            zzaojVar2 = zzaojVar8;
                                            i4 = 1;
                                            jZzg2 = zzg(attributeValue6, zzaojVar2);
                                        }
                                        i20++;
                                        obj3 = obj;
                                        zzaojVar8 = zzaojVar2;
                                    } catch (zzanh e4) {
                                        e = e4;
                                        zzaojVar2 = zzaojVar8;
                                        i4 = 1;
                                    }
                                }
                                zzaojVar2 = zzaojVar8;
                                i4 = 1;
                                if (zzaoiVar3 != null) {
                                    zzaoiVar = zzaoiVar3;
                                    long j4 = zzaoiVar.zzd;
                                    if (j4 == -9223372036854775807L) {
                                        zzaoiVar2 = zzaoiVar;
                                    } else {
                                        jZzg2 = jZzg2 != -9223372036854775807L ? jZzg2 + j4 : -9223372036854775807L;
                                        if (jZzg != -9223372036854775807L) {
                                            jZzg += j4;
                                            zzaoiVar2 = zzaoiVar;
                                        } else {
                                            zzaoiVar2 = zzaoiVar;
                                            jZzg = -9223372036854775807L;
                                        }
                                    }
                                } else {
                                    zzaoiVar = zzaoiVar3;
                                    zzaoiVar2 = null;
                                }
                            } catch (zzanh e5) {
                                e = e5;
                                zzaojVar2 = zzaojVar8;
                                arrayDeque = arrayDeque3;
                                i4 = 1;
                            }
                            try {
                                if (jZzg == -9223372036854775807L) {
                                    if (jZzg3 != -9223372036854775807L) {
                                        j3 = jZzg2 + jZzg3;
                                    } else {
                                        if (zzaoiVar2 != null) {
                                            j3 = zzaoiVar2.zze;
                                            if (j3 != -9223372036854775807L) {
                                            }
                                        }
                                        j2 = jZzg2;
                                        j = -9223372036854775807L;
                                        zzaoi zzaoiVarZzb = zzaoi.zzb(xmlPullParserNewPullParser.getName(), j2, j, zzaooVarZzd, strArr, str4, strSubstring, zzaoiVar2);
                                        arrayDeque = arrayDeque3;
                                        arrayDeque.push(zzaoiVarZzb);
                                        if (zzaoiVar != null) {
                                            zzaoiVar.zzd(zzaoiVarZzb);
                                        }
                                    }
                                    j = j3;
                                } else {
                                    j = jZzg;
                                }
                                arrayDeque.push(zzaoiVarZzb);
                                if (zzaoiVar != null) {
                                }
                            } catch (zzanh e6) {
                                e = e6;
                                zzeg.zzd("TtmlParser", "Suppressing parser error", e);
                                i6 = i4;
                                r17 = r4;
                                zzaojVar5 = zzaojVar2;
                                i7 = i14;
                                zzaopVar2 = zzaopVar;
                            }
                            j2 = jZzg2;
                            zzaoi zzaoiVarZzb2 = zzaoi.zzb(xmlPullParserNewPullParser.getName(), j2, j, zzaooVarZzd, strArr, str4, strSubstring, zzaoiVar2);
                            arrayDeque = arrayDeque3;
                        }
                        r172 = r4;
                        zzaojVar5 = zzaojVar2;
                        i7 = i14;
                    } else {
                        str2 = str12;
                        str3 = str13;
                        arrayDeque = arrayDeque2;
                        zzaojVar = zzaojVar4;
                        zzaopVar = zzaopVar2;
                        i3 = i6;
                        map = map5;
                        if (eventType != 4) {
                            r172 = r173;
                            if (eventType == 3) {
                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                    zzaoi zzaoiVar4 = (zzaoi) arrayDeque.peek();
                                    if (zzaoiVar4 == null) {
                                        throw null;
                                    }
                                    zzaopVar2 = new zzaop(zzaoiVar4, map3, map4, map);
                                } else {
                                    zzaopVar2 = zzaopVar;
                                }
                                arrayDeque.pop();
                                r17 = r173;
                            }
                            i6 = i3;
                        } else {
                            if (zzaoiVar3 == null) {
                                throw null;
                            }
                            zzaoiVar3.zzd(zzaoi.zza(xmlPullParserNewPullParser.getText()));
                            r172 = r173;
                        }
                    }
                    zzaopVar2 = zzaopVar;
                    r17 = r172;
                    i6 = i3;
                } else {
                    str = str11;
                    str2 = str12;
                    str3 = str13;
                    arrayDeque = arrayDeque2;
                    zzaojVar = zzaojVar4;
                    zzaopVar = zzaopVar2;
                    i3 = i6;
                    map = map5;
                    if (eventType == 2) {
                        i6 = i3 + 1;
                        r17 = r173;
                    } else {
                        r172 = r173;
                        if (eventType == 3) {
                            i6 = i3 - 1;
                            r17 = r173;
                        }
                        zzaopVar2 = zzaopVar;
                        r17 = r172;
                        i6 = i3;
                    }
                    zzaopVar2 = zzaopVar;
                }
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                map5 = map;
                str11 = str;
                zzaojVar4 = zzaojVar;
                str12 = str2;
                obj2 = null;
                arrayDeque2 = arrayDeque;
                str13 = str3;
                r173 = r17;
            }
            zzaop zzaopVar3 = zzaopVar2;
            if (zzaopVar3 != null) {
                return zzaopVar3;
            }
            throw null;
        } catch (IOException e7) {
            throw new IllegalStateException("Unexpected error when reading input.", e7);
        } catch (XmlPullParserException e8) {
            throw new IllegalStateException("Unable to decode source", e8);
        }
    }

    public zzaol() {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.zzi = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e);
        }
    }
}
