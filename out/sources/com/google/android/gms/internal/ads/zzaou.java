package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import com.facebook.appevents.UserDataStore;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
final class zzaou {
    private static final Pattern zza = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
    private static final Pattern zzb = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
    private final zzet zzc = new zzet();
    private final StringBuilder zzd = new StringBuilder();

    static void zzb(zzet zzetVar) {
        while (true) {
            for (boolean z = true; zzetVar.zzd() > 0 && z; z = false) {
                char c = (char) zzetVar.zzi()[zzetVar.zzg()];
                if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
                    zzetVar.zzk(1);
                } else {
                    int iZzg = zzetVar.zzg();
                    int iZze = zzetVar.zze();
                    byte[] bArrZzi = zzetVar.zzi();
                    if (iZzg + 2 <= iZze) {
                        int i = iZzg + 1;
                        if (bArrZzi[iZzg] == 47) {
                            int i2 = iZzg + 2;
                            if (bArrZzi[i] == 42) {
                                while (true) {
                                    int i3 = i2 + 1;
                                    if (i3 >= iZze) {
                                        break;
                                    }
                                    if (((char) bArrZzi[i2]) == '*' && ((char) bArrZzi[i3]) == '/') {
                                        iZze = i2 + 2;
                                        i2 = iZze;
                                    } else {
                                        i2 = i3;
                                    }
                                }
                                zzetVar.zzk(iZze - zzetVar.zzg());
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
            return;
        }
    }

    static String zzc(zzet zzetVar, StringBuilder sb) {
        zzb(zzetVar);
        if (zzetVar.zzd() == 0) {
            return null;
        }
        String strZzd = zzd(zzetVar, sb);
        if (!strZzd.isEmpty()) {
            return strZzd;
        }
        char cZzs = (char) zzetVar.zzs();
        StringBuilder sb2 = new StringBuilder(String.valueOf(cZzs).length());
        sb2.append(cZzs);
        return sb2.toString();
    }

    private static String zzd(zzet zzetVar, StringBuilder sb) {
        boolean z;
        char c;
        sb.setLength(0);
        int iZzg = zzetVar.zzg();
        int iZze = zzetVar.zze();
        loop0: while (true) {
            for (false; iZzg < iZze && !z; true) {
                c = (char) zzetVar.zzi()[iZzg];
                z = (c < 'A' || c > 'Z') && (c < 'a' || c > 'z') && !((c >= '0' && c <= '9') || c == '#' || c == '-' || c == '.' || c == '_');
            }
            sb.append(c);
            iZzg++;
        }
        zzetVar.zzk(iZzg - zzetVar.zzg());
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:172:0x0315, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:157:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List zza(zzet zzetVar) {
        String strTrim;
        String string;
        byte b;
        StringBuilder sb = this.zzd;
        int i = 0;
        sb.setLength(0);
        int iZzg = zzetVar.zzg();
        while (!TextUtils.isEmpty(zzetVar.zzN(StandardCharsets.UTF_8))) {
        }
        zzet zzetVar2 = this.zzc;
        zzetVar2.zzb(zzetVar.zzi(), zzetVar.zzg());
        zzetVar2.zzh(iZzg);
        ArrayList arrayList = new ArrayList();
        while (true) {
            zzb(zzetVar2);
            if (zzetVar2.zzd() >= 5 && "::cue".equals(zzetVar2.zzK(5, StandardCharsets.UTF_8))) {
                int iZzg2 = zzetVar2.zzg();
                String strZzc = zzc(zzetVar2, sb);
                if (strZzc != null) {
                    if ("{".equals(strZzc)) {
                        zzetVar2.zzh(iZzg2);
                        strTrim = "";
                    } else {
                        if ("(".equals(strZzc)) {
                            int iZzg3 = zzetVar2.zzg();
                            int iZze = zzetVar2.zze();
                            int i2 = i;
                            while (iZzg3 < iZze && i2 == 0) {
                                int i3 = iZzg3 + 1;
                                i2 = ((char) zzetVar2.zzi()[iZzg3]) == ')' ? 1 : i;
                                iZzg3 = i3;
                            }
                            strTrim = zzetVar2.zzK((iZzg3 - 1) - zzetVar2.zzg(), StandardCharsets.UTF_8).trim();
                        } else {
                            strTrim = null;
                        }
                        if (!")".equals(zzc(zzetVar2, sb))) {
                            strTrim = null;
                        }
                    }
                }
            }
            if (strTrim == null || !"{".equals(zzc(zzetVar2, sb))) {
                break;
            }
            zzaov zzaovVar = new zzaov();
            if (!strTrim.isEmpty()) {
                int iIndexOf = strTrim.indexOf(91);
                if (iIndexOf != -1) {
                    Matcher matcher = zza.matcher(strTrim.substring(iIndexOf));
                    if (matcher.matches()) {
                        String strGroup = matcher.group(1);
                        strGroup.getClass();
                        zzaovVar.zzd(strGroup);
                    }
                    strTrim = strTrim.substring(i, iIndexOf);
                }
                String str = zzfl.zza;
                String[] strArrSplit = strTrim.split("\\.", -1);
                String str2 = strArrSplit[i];
                int iIndexOf2 = str2.indexOf(35);
                if (iIndexOf2 != -1) {
                    zzaovVar.zzb(str2.substring(i, iIndexOf2));
                    zzaovVar.zza(str2.substring(iIndexOf2 + 1));
                } else {
                    zzaovVar.zzb(str2);
                }
                int length = strArrSplit.length;
                if (length > 1) {
                    zzaovVar.zzc((String[]) Arrays.copyOfRange(strArrSplit, 1, length));
                }
            }
            int i4 = i;
            String strZzc2 = null;
            while (i4 == 0) {
                int iZzg4 = zzetVar2.zzg();
                strZzc2 = zzc(zzetVar2, sb);
                int i5 = (strZzc2 == null || "}".equals(strZzc2)) ? 1 : i;
                if (i5 == 0) {
                    zzetVar2.zzh(iZzg4);
                    zzb(zzetVar2);
                    String strZzd = zzd(zzetVar2, sb);
                    if (!strZzd.isEmpty() && ":".equals(zzc(zzetVar2, sb))) {
                        zzb(zzetVar2);
                        StringBuilder sb2 = new StringBuilder();
                        int i6 = i;
                        while (true) {
                            if (i6 != 0) {
                                string = sb2.toString();
                                break;
                            }
                            int iZzg5 = zzetVar2.zzg();
                            String strZzc3 = zzc(zzetVar2, sb);
                            if (strZzc3 == null) {
                                string = null;
                                break;
                            }
                            if ("}".equals(strZzc3) || ";".equals(strZzc3)) {
                                zzetVar2.zzh(iZzg5);
                                i6 = 1;
                            } else {
                                sb2.append(strZzc3);
                            }
                        }
                        if (string != null && !string.isEmpty()) {
                            int iZzg6 = zzetVar2.zzg();
                            String strZzc4 = zzc(zzetVar2, sb);
                            if (";".equals(strZzc4)) {
                                if (!"color".equals(strZzd)) {
                                }
                            } else if ("}".equals(strZzc4)) {
                                zzetVar2.zzh(iZzg6);
                                if (!"color".equals(strZzd)) {
                                    zzaovVar.zzn(zzdr.zzb(string));
                                } else if ("background-color".equals(strZzd)) {
                                    zzaovVar.zzq(zzdr.zzb(string));
                                } else if ("ruby-position".equals(strZzd)) {
                                    if ("over".equals(string)) {
                                        zzaovVar.zzw(1);
                                    } else if ("under".equals(string)) {
                                        zzaovVar.zzw(2);
                                    }
                                } else if ("text-combine-upright".equals(strZzd)) {
                                    zzaovVar.zzy("all".equals(string) || string.startsWith("digits"));
                                } else if ("text-decoration".equals(strZzd)) {
                                    if ("underline".equals(string)) {
                                        zzaovVar.zzh(true);
                                    }
                                } else if ("font-family".equals(strZzd)) {
                                    zzaovVar.zzl(string);
                                } else if ("font-weight".equals(strZzd)) {
                                    if ("bold".equals(string)) {
                                        zzaovVar.zzi(true);
                                    }
                                } else if ("font-style".equals(strZzd)) {
                                    if ("italic".equals(string)) {
                                        zzaovVar.zzj(true);
                                    }
                                } else if ("font-size".equals(strZzd)) {
                                    Matcher matcher2 = zzb.matcher(zzgss.zza(string));
                                    if (matcher2.matches()) {
                                        String strGroup2 = matcher2.group(2);
                                        strGroup2.getClass();
                                        int iHashCode = strGroup2.hashCode();
                                        if (iHashCode == 37) {
                                            if (strGroup2.equals("%")) {
                                                b = 2;
                                            }
                                            if (b == 0) {
                                            }
                                            String strGroup3 = matcher2.group(1);
                                            strGroup3.getClass();
                                            zzaovVar.zzs(Float.parseFloat(strGroup3));
                                        } else if (iHashCode != 3240) {
                                            b = (iHashCode == 3592 && strGroup2.equals("px")) ? (byte) 0 : (byte) -1;
                                            if (b == 0) {
                                                zzaovVar.zzt(1);
                                            } else if (b == 1) {
                                                zzaovVar.zzt(2);
                                            } else {
                                                if (b != 2) {
                                                    throw new IllegalStateException();
                                                }
                                                zzaovVar.zzt(3);
                                            }
                                            String strGroup32 = matcher2.group(1);
                                            strGroup32.getClass();
                                            zzaovVar.zzs(Float.parseFloat(strGroup32));
                                        } else {
                                            if (strGroup2.equals(UserDataStore.EMAIL)) {
                                                b = 1;
                                            }
                                            if (b == 0) {
                                            }
                                            String strGroup322 = matcher2.group(1);
                                            strGroup322.getClass();
                                            zzaovVar.zzs(Float.parseFloat(strGroup322));
                                        }
                                    } else {
                                        StringBuilder sb3 = new StringBuilder(string.length() + 22);
                                        sb3.append("Invalid font-size: '");
                                        sb3.append(string);
                                        sb3.append("'.");
                                        zzeg.zzc("WebvttCssParser", sb3.toString());
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                i4 = i5;
                i = 0;
            }
            if ("}".equals(strZzc2)) {
                arrayList.add(zzaovVar);
            }
            i = 0;
        }
    }
}
