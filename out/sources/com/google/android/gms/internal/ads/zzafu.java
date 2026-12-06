package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzafu implements zzage {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {5, 4, 12, 8, 3, 10, 9, 11, 6, 2, 0, 1, 7, 16, 15, 14, 17, 18, 19, 20, 21};
    private static final zzaft zzc = new zzaft(zzafr.zza);
    private static final zzaft zzd = new zzaft(zzafq.zza);
    private zzgwm zze;
    private final zzanj zzf = new zzane();

    @Override // com.google.android.gms.internal.ads.zzage
    public final synchronized zzafy[] zza() {
        return zzb(Uri.EMPTY, new HashMap());
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fa A[Catch: all -> 0x03e0, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0017, B:9:0x001e, B:138:0x01fa, B:139:0x01fd, B:259:0x03c2, B:260:0x03c5, B:262:0x03ca, B:265:0x03d0, B:266:0x03d3, B:267:0x03d6, B:142:0x0206, B:144:0x020e, B:147:0x0218, B:150:0x0224, B:152:0x022c, B:155:0x0236, B:158:0x0241, B:161:0x024c, B:164:0x0257, B:166:0x025f, B:168:0x0267, B:171:0x0271, B:173:0x027f, B:176:0x0289, B:179:0x0294, B:181:0x029c, B:183:0x02aa, B:185:0x02b8, B:188:0x02c8, B:190:0x02d6, B:193:0x02e0, B:195:0x02e8, B:197:0x02f0, B:199:0x02f8, B:202:0x0302, B:204:0x030a, B:207:0x031a, B:209:0x0322, B:212:0x032c, B:214:0x0334, B:217:0x033e, B:219:0x0346, B:222:0x034f, B:225:0x035b, B:228:0x0367, B:231:0x0373, B:233:0x037b, B:236:0x0384, B:238:0x038c, B:241:0x0395, B:14:0x0047, B:15:0x004f, B:114:0x01c0, B:17:0x0054, B:20:0x0060, B:23:0x006b, B:26:0x0077, B:29:0x0083, B:32:0x008e, B:35:0x009a, B:38:0x00a5, B:41:0x00b1, B:44:0x00bd, B:47:0x00c8, B:50:0x00d4, B:53:0x00df, B:56:0x00ea, B:59:0x00f5, B:62:0x0101, B:65:0x010c, B:68:0x0118, B:71:0x0124, B:74:0x0130, B:77:0x013c, B:80:0x0148, B:83:0x0154, B:86:0x0160, B:89:0x016b, B:92:0x0176, B:95:0x0181, B:98:0x018c, B:101:0x0197, B:104:0x01a1, B:107:0x01ab, B:110:0x01b5), top: B:273:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0206 A[Catch: all -> 0x03e0, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x0017, B:9:0x001e, B:138:0x01fa, B:139:0x01fd, B:259:0x03c2, B:260:0x03c5, B:262:0x03ca, B:265:0x03d0, B:266:0x03d3, B:267:0x03d6, B:142:0x0206, B:144:0x020e, B:147:0x0218, B:150:0x0224, B:152:0x022c, B:155:0x0236, B:158:0x0241, B:161:0x024c, B:164:0x0257, B:166:0x025f, B:168:0x0267, B:171:0x0271, B:173:0x027f, B:176:0x0289, B:179:0x0294, B:181:0x029c, B:183:0x02aa, B:185:0x02b8, B:188:0x02c8, B:190:0x02d6, B:193:0x02e0, B:195:0x02e8, B:197:0x02f0, B:199:0x02f8, B:202:0x0302, B:204:0x030a, B:207:0x031a, B:209:0x0322, B:212:0x032c, B:214:0x0334, B:217:0x033e, B:219:0x0346, B:222:0x034f, B:225:0x035b, B:228:0x0367, B:231:0x0373, B:233:0x037b, B:236:0x0384, B:238:0x038c, B:241:0x0395, B:14:0x0047, B:15:0x004f, B:114:0x01c0, B:17:0x0054, B:20:0x0060, B:23:0x006b, B:26:0x0077, B:29:0x0083, B:32:0x008e, B:35:0x009a, B:38:0x00a5, B:41:0x00b1, B:44:0x00bd, B:47:0x00c8, B:50:0x00d4, B:53:0x00df, B:56:0x00ea, B:59:0x00f5, B:62:0x0101, B:65:0x010c, B:68:0x0118, B:71:0x0124, B:74:0x0130, B:77:0x013c, B:80:0x0148, B:83:0x0154, B:86:0x0160, B:89:0x016b, B:92:0x0176, B:95:0x0181, B:98:0x018c, B:101:0x0197, B:104:0x01a1, B:107:0x01ab, B:110:0x01b5), top: B:273:0x0003 }] */
    @Override // com.google.android.gms.internal.ads.zzage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized zzafy[] zzb(Uri uri, Map map) {
        ArrayList arrayList;
        byte b;
        int i;
        String lastPathSegment;
        arrayList = new ArrayList(21);
        List list = (List) map.get("Content-Type");
        String str = (list == null || list.isEmpty()) ? null : (String) list.get(0);
        if (str == null) {
            i = -1;
            if (i != -1) {
                zzc(i, arrayList);
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
                int i2 = (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) ? 0 : lastPathSegment.endsWith(".ac4") ? 1 : (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) ? 2 : lastPathSegment.endsWith(".amr") ? 3 : lastPathSegment.endsWith(".flac") ? 4 : lastPathSegment.endsWith(".flv") ? 5 : (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) ? 15 : (lastPathSegment.startsWith(".mk", lastPathSegment.length() + (-4)) || lastPathSegment.endsWith(".webm")) ? 6 : lastPathSegment.endsWith(".mp3") ? 7 : (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() + (-4)) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() + (-5)) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() + (-5))) ? 8 : (lastPathSegment.startsWith(".og", lastPathSegment.length() + (-4)) || lastPathSegment.endsWith(".opus")) ? 9 : (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) ? 10 : (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() + (-4))) ? 11 : (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) ? 12 : (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) ? 13 : (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : lastPathSegment.endsWith(".avi") ? 16 : lastPathSegment.endsWith(".png") ? 17 : lastPathSegment.endsWith(".webp") ? 18 : (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) ? 19 : (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) ? 20 : lastPathSegment.endsWith(".avif") ? 21 : -1;
                if (i2 != -1 && i2 != i) {
                    zzc(i2, arrayList);
                }
                int[] iArr = zzb;
                for (int i3 = 0; i3 < 21; i3++) {
                    int i4 = iArr[i3];
                    if (i4 != i && i4 != i2) {
                        zzc(i4, arrayList);
                    }
                }
            }
        } else {
            String strZzh = zzas.zzh(str);
            switch (strZzh.hashCode()) {
                case -2123537834:
                    b = strZzh.equals("audio/eac3-joc") ? (byte) 2 : (byte) -1;
                    break;
                case -1662384011:
                    if (strZzh.equals("video/mp2p")) {
                        b = 20;
                        break;
                    }
                    break;
                case -1662384007:
                    if (strZzh.equals("video/mp2t")) {
                        b = 21;
                        break;
                    }
                    break;
                case -1662095187:
                    if (strZzh.equals("video/webm")) {
                        b = 12;
                        break;
                    }
                    break;
                case -1606874997:
                    if (strZzh.equals("audio/amr-wb")) {
                        b = 6;
                        break;
                    }
                    break;
                case -1487656890:
                    if (strZzh.equals("image/avif")) {
                        b = Ascii.US;
                        break;
                    }
                    break;
                case -1487464693:
                    if (strZzh.equals("image/heic")) {
                        b = Ascii.RS;
                        break;
                    }
                    break;
                case -1487464690:
                    if (strZzh.equals("image/heif")) {
                        b = Ascii.GS;
                        break;
                    }
                    break;
                case -1487394660:
                    if (strZzh.equals("image/jpeg")) {
                        b = Ascii.CAN;
                        break;
                    }
                    break;
                case -1487018032:
                    if (strZzh.equals("image/webp")) {
                        b = Ascii.ESC;
                        break;
                    }
                    break;
                case -1248337486:
                    if (strZzh.equals("application/mp4")) {
                        b = Ascii.DC2;
                        break;
                    }
                    break;
                case -1079884372:
                    if (strZzh.equals("video/x-msvideo")) {
                        b = Ascii.EM;
                        break;
                    }
                    break;
                case -1004728940:
                    if (strZzh.equals("text/vtt")) {
                        b = Ascii.ETB;
                        break;
                    }
                    break;
                case -879272239:
                    if (strZzh.equals("image/bmp")) {
                        b = Ascii.FS;
                        break;
                    }
                    break;
                case -879258763:
                    if (strZzh.equals("image/png")) {
                        b = Ascii.SUB;
                        break;
                    }
                    break;
                case -387023398:
                    if (strZzh.equals("audio/x-matroska")) {
                        b = 11;
                        break;
                    }
                    break;
                case -43467528:
                    if (strZzh.equals("application/webm")) {
                        b = 14;
                        break;
                    }
                    break;
                case 13915911:
                    if (strZzh.equals("video/x-flv")) {
                        b = 8;
                        break;
                    }
                    break;
                case 187078296:
                    if (strZzh.equals("audio/ac3")) {
                        b = 0;
                        break;
                    }
                    break;
                case 187078297:
                    if (strZzh.equals("audio/ac4")) {
                        b = 3;
                        break;
                    }
                    break;
                case 187078669:
                    if (strZzh.equals("audio/amr")) {
                        b = 4;
                        break;
                    }
                    break;
                case 187090232:
                    if (strZzh.equals("audio/mp4")) {
                        b = 17;
                        break;
                    }
                    break;
                case 187091926:
                    if (strZzh.equals("audio/ogg")) {
                        b = 19;
                        break;
                    }
                    break;
                case 187099443:
                    if (strZzh.equals("audio/wav")) {
                        b = Ascii.SYN;
                        break;
                    }
                    break;
                case 1331848029:
                    if (strZzh.equals("video/mp4")) {
                        b = Ascii.DLE;
                        break;
                    }
                    break;
                case 1503095341:
                    if (strZzh.equals("audio/3gpp")) {
                        b = 5;
                        break;
                    }
                    break;
                case 1504578661:
                    if (strZzh.equals("audio/eac3")) {
                        b = 1;
                        break;
                    }
                    break;
                case 1504619009:
                    if (strZzh.equals("audio/flac")) {
                        b = 7;
                        break;
                    }
                    break;
                case 1504824762:
                    if (strZzh.equals("audio/midi")) {
                        b = 9;
                        break;
                    }
                    break;
                case 1504831518:
                    if (strZzh.equals("audio/mpeg")) {
                        b = 15;
                        break;
                    }
                    break;
                case 1505118770:
                    if (strZzh.equals("audio/webm")) {
                        b = 13;
                        break;
                    }
                    break;
                case 2039520277:
                    if (strZzh.equals("video/x-matroska")) {
                        b = 10;
                        break;
                    }
                    break;
                default:
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                case 2:
                    i = 0;
                    break;
                case 3:
                    i = 1;
                    break;
                case 4:
                case 5:
                case 6:
                    i = 3;
                    break;
                case 7:
                    i = 4;
                    break;
                case 8:
                    i = 5;
                    break;
                case 9:
                    i = 15;
                    break;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                    i = 6;
                    break;
                case 15:
                    i = 7;
                    break;
                case 16:
                case 17:
                case 18:
                    i = 8;
                    break;
                case 19:
                    i = 9;
                    break;
                case 20:
                    i = 10;
                    break;
                case 21:
                    i = 11;
                    break;
                case 22:
                    i = 12;
                    break;
                case 23:
                    i = 13;
                    break;
                case 24:
                    i = 14;
                    break;
                case 25:
                    i = 16;
                    break;
                case 26:
                    i = 17;
                    break;
                case 27:
                    i = 18;
                    break;
                case 28:
                    i = 19;
                    break;
                case 29:
                case 30:
                    i = 20;
                    break;
                case 31:
                    i = 21;
                    break;
                default:
                    i = -1;
                    break;
            }
            if (i != -1) {
            }
            lastPathSegment = uri.getLastPathSegment();
            if (lastPathSegment != null) {
            }
        }
        return (zzafy[]) arrayList.toArray(new zzafy[0]);
    }

    private final void zzc(int i, List list) {
        switch (i) {
            case 0:
                list.add(new zzapi());
                break;
            case 1:
                list.add(new zzapl());
                break;
            case 2:
                list.add(new zzapo(0));
                break;
            case 3:
                list.add(new zzahp(0));
                break;
            case 4:
                zzafy zzafyVarZza = zzc.zza(0);
                if (zzafyVarZza == null) {
                    list.add(new zzaig(0));
                } else {
                    list.add(zzafyVarZza);
                }
                break;
            case 5:
                list.add(new zzaij());
                break;
            case 6:
                list.add(new zzakh(this.zzf, 0));
                break;
            case 7:
                list.add(new zzakp(0));
                break;
            case 8:
                zzanj zzanjVar = this.zzf;
                list.add(new zzalr(zzanjVar, TypedValues.TransitionType.TYPE_AUTO_TRANSITION, null, null, zzgwm.zzi(), null));
                list.add(new zzamc(zzanjVar, 160));
                break;
            case 9:
                list.add(new zzams());
                break;
            case 10:
                list.add(new zzaqs());
                break;
            case 11:
                if (this.zze == null) {
                    this.zze = zzgwm.zzi();
                }
                list.add(new zzard(1, 0, this.zzf, new zzfi(0L), new zzapq(0, this.zze), 112800));
                break;
            case 12:
                list.add(new zzarq());
                break;
            case 14:
                list.add(new zzaiq(0));
                break;
            case 15:
                zzafy zzafyVarZza2 = zzd.zza(new Object[0]);
                if (zzafyVarZza2 != null) {
                    list.add(zzafyVarZza2);
                }
                break;
            case 16:
                list.add(new zzaht(0, this.zzf));
                break;
            case 17:
                list.add(new zzanc());
                break;
            case 18:
                list.add(new zzarv());
                break;
            case 19:
                list.add(new zzaib());
                break;
            case 20:
                list.add(new zzaip(0));
                break;
            case 21:
                list.add(new zzaia());
                break;
        }
    }
}
