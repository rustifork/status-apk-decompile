package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import com.facebook.imagepipeline.transcoder.JpegTranscoderUtils;
import com.google.android.gms.common.Scopes;
import com.google.android.material.internal.ViewUtils;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.bidmachine.displays.NativePlacementBuilder;
import io.bidmachine.iab.vast.tags.VastAttributes;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;
import kotlin.io.encoding.Base64;
import org.bouncycastle.asn1.eac.EACTags;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzade extends zzvt implements zzadt {
    private static final int[] zzb = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};
    private static boolean zzc;
    private static boolean zzd;
    private int zzA;
    private long zzB;
    private int zzC;
    private int zzD;
    private int zzE;
    private zznh zzF;
    private long zzG;
    private boolean zzH;
    private long zzI;
    private int zzJ;
    private long zzK;
    private zzbv zzL;
    private zzbv zzM;
    private int zzN;
    private int zzO;
    private zzadr zzP;
    private long zzQ;
    private long zzR;
    private boolean zzS;
    private int zzT;
    private final Context zze;
    private final boolean zzf;
    private final zzaeo zzg;
    private final boolean zzh;
    private final zzadu zzi;
    private final zzads zzj;
    private final zzacn zzk;
    private final long zzl;
    private final zzadv zzm;
    private final PriorityQueue zzn;
    private zzadd zzo;
    private boolean zzp;
    private boolean zzq;
    private zzaeu zzr;
    private boolean zzs;
    private int zzt;
    private List zzu;
    private Surface zzv;
    private zzadg zzw;
    private zzeu zzx;
    private boolean zzy;
    private int zzz;

    protected zzade(zzadc zzadcVar) {
        super(zzadcVar.zze().getApplicationContext(), 2, zzadcVar.zzg(), zzadcVar.zzf(), false, 30.0f);
        Context applicationContext = zzadcVar.zze().getApplicationContext();
        this.zze = applicationContext;
        this.zzr = null;
        this.zzg = new zzaeo(zzadcVar.zzh(), zzadcVar.zzi());
        this.zzf = this.zzr == null;
        this.zzi = new zzadu(applicationContext, this, 0L);
        this.zzj = new zzads();
        this.zzh = "NVIDIA".equals(Build.MANUFACTURER);
        this.zzx = zzeu.zza;
        this.zzz = 1;
        this.zzA = 0;
        this.zzL = zzbv.zza;
        this.zzO = 0;
        this.zzM = null;
        this.zzN = -1000;
        this.zzQ = -9223372036854775807L;
        this.zzR = -9223372036854775807L;
        this.zzk = new zzacn();
        this.zzn = new PriorityQueue();
        this.zzl = -15000L;
        this.zzm = new zzadv(1.0f);
        this.zzF = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int zzaw(zzvm zzvmVar, zzv zzvVar) {
        int i;
        int i2 = zzvVar.zzw;
        int i3 = zzvVar.zzx;
        if (i2 != -1 && i3 != -1) {
            String str = zzvVar.zzp;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairZze = zzdq.zze(zzvVar);
                if (pairZze == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairZze.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    }
                }
            }
            i = 4;
            switch (str) {
                case "video/3gpp":
                case "video/mp4v-es":
                case "video/av01":
                case "video/x-vnd.on2.vp8":
                    return ((i2 * i3) * 3) / i;
                case "video/hevc":
                    return Math.max(2097152, ((i2 * i3) * 3) / 4);
                case "video/avc":
                    if (!"BRAVIA 4K 2015".equals(Build.MODEL) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(Build.MODEL) && (!"AFTS".equals(Build.MODEL) || !zzvmVar.zzf)))) {
                        String str2 = zzfl.zza;
                        return ((((i2 + 15) / 16) * ((i3 + 15) / 16)) * ViewUtils.EDGE_TO_EDGE_FLAGS) / 4;
                    }
                    break;
                case "video/x-vnd.on2.vp9":
                    i = 8;
                    return ((i2 * i3) * 3) / i;
            }
        }
        return -1;
    }

    private final void zzbA() {
        zzadg zzadgVar = this.zzw;
        if (zzadgVar != null) {
            zzadgVar.release();
            this.zzw = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @RequiresNonNull({"displaySurface"})
    /* JADX INFO: renamed from: zzbB, reason: merged with bridge method [inline-methods] */
    public final void zzbo() {
        this.zzg.zzg(this.zzv);
        this.zzy = true;
    }

    private final void zzbC() {
        zzbv zzbvVar = this.zzM;
        if (zzbvVar != null) {
            this.zzg.zzf(zzbvVar);
        }
    }

    protected static int zzbm(zzvm zzvmVar, zzv zzvVar) {
        int i = zzvVar.zzq;
        if (i == -1) {
            return zzaw(zzvmVar, zzvVar);
        }
        List list = zzvVar.zzs;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0083 A[Catch: all -> 0x07ac, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:516:0x07a8, B:10:0x0013, B:12:0x0021, B:515:0x07a4, B:43:0x0083, B:45:0x0089, B:48:0x0094, B:81:0x00ff, B:83:0x0105, B:508:0x078e), top: B:522:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected static final boolean zzbq(String str) {
        byte b;
        byte b2;
        boolean z = false;
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (zzade.class) {
            if (!zzc) {
                int i = Build.VERSION.SDK_INT;
                byte b3 = Ascii.FS;
                if (i <= 28) {
                    String str2 = Build.DEVICE;
                    switch (str2.hashCode()) {
                        case -1339091551:
                            b2 = !str2.equals("dangal") ? (byte) -1 : (byte) 1;
                            break;
                        case -1220081023:
                            b2 = !str2.equals("dangalFHD") ? (byte) -1 : (byte) 3;
                            break;
                        case -1220066608:
                            b2 = !str2.equals("dangalUHD") ? (byte) -1 : (byte) 2;
                            break;
                        case -1012436106:
                            b2 = !str2.equals("oneday") ? (byte) -1 : (byte) 7;
                            break;
                        case -760312546:
                            b2 = !str2.equals("aquaman") ? (byte) -1 : (byte) 0;
                            break;
                        case -64886864:
                            b2 = !str2.equals("magnolia") ? (byte) -1 : (byte) 4;
                            break;
                        case 3415681:
                            b2 = !str2.equals("once") ? (byte) -1 : (byte) 6;
                            break;
                        case 825323514:
                            b2 = !str2.equals("machuca") ? (byte) -1 : (byte) 5;
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    switch (b2) {
                        default:
                            if (Build.VERSION.SDK_INT > 27 || !"HWEML".equals(Build.DEVICE)) {
                                String str3 = Build.MODEL;
                                switch (str3.hashCode()) {
                                    case -349662828:
                                        b = !str3.equals("AFTJMST12") ? (byte) -1 : (byte) 6;
                                        break;
                                    case -321033677:
                                        b = !str3.equals("AFTKMST12") ? (byte) -1 : (byte) 7;
                                        break;
                                    case 2006354:
                                        b = !str3.equals("AFTA") ? (byte) -1 : (byte) 0;
                                        break;
                                    case 2006367:
                                        b = !str3.equals("AFTN") ? (byte) -1 : (byte) 1;
                                        break;
                                    case 2006371:
                                        b = !str3.equals("AFTR") ? (byte) -1 : (byte) 2;
                                        break;
                                    case 1785421873:
                                        b = !str3.equals("AFTEU011") ? (byte) -1 : (byte) 3;
                                        break;
                                    case 1785421876:
                                        b = !str3.equals("AFTEU014") ? (byte) -1 : (byte) 4;
                                        break;
                                    case 1798172390:
                                        b = !str3.equals("AFTSO001") ? (byte) -1 : (byte) 8;
                                        break;
                                    case 2119412532:
                                        b = !str3.equals("AFTEUFF014") ? (byte) -1 : (byte) 5;
                                        break;
                                    default:
                                        b = -1;
                                        break;
                                }
                                switch (b) {
                                    default:
                                        if (Build.VERSION.SDK_INT <= 26) {
                                            String str4 = Build.DEVICE;
                                            switch (str4.hashCode()) {
                                                case -2144781245:
                                                    b3 = !str4.equals("GIONEE_SWW1609") ? (byte) -1 : (byte) 54;
                                                    break;
                                                case -2144781185:
                                                    b3 = !str4.equals("GIONEE_SWW1627") ? (byte) -1 : (byte) 55;
                                                    break;
                                                case -2144781160:
                                                    b3 = !str4.equals("GIONEE_SWW1631") ? (byte) -1 : (byte) 56;
                                                    break;
                                                case -2097309513:
                                                    b3 = !str4.equals("K50a40") ? (byte) -1 : (byte) 74;
                                                    break;
                                                case -2022874474:
                                                    b3 = !str4.equals("CP8676_I02") ? (byte) -1 : Ascii.SYN;
                                                    break;
                                                case -1978993182:
                                                    b3 = !str4.equals("NX541J") ? (byte) -1 : (byte) 89;
                                                    break;
                                                case -1978990237:
                                                    b3 = !str4.equals("NX573J") ? (byte) -1 : (byte) 90;
                                                    break;
                                                case -1936688988:
                                                    b3 = !str4.equals("PGN528") ? (byte) -1 : (byte) 101;
                                                    break;
                                                case -1936688066:
                                                    b3 = !str4.equals("PGN610") ? (byte) -1 : (byte) 102;
                                                    break;
                                                case -1936688065:
                                                    b3 = !str4.equals("PGN611") ? (byte) -1 : (byte) 103;
                                                    break;
                                                case -1931988508:
                                                    b3 = !str4.equals("AquaPowerM") ? (byte) -1 : Ascii.CR;
                                                    break;
                                                case -1885099851:
                                                    b3 = !str4.equals("RAIJIN") ? (byte) -1 : (byte) 116;
                                                    break;
                                                case -1696512866:
                                                    b3 = !str4.equals("XT1663") ? (byte) -1 : (byte) 137;
                                                    break;
                                                case -1680025915:
                                                    b3 = !str4.equals("ComioS1") ? (byte) -1 : Ascii.NAK;
                                                    break;
                                                case -1615810839:
                                                    b3 = !str4.equals("Phantom6") ? (byte) -1 : (byte) 104;
                                                    break;
                                                case -1600724499:
                                                    b3 = !str4.equals("pacificrim") ? (byte) -1 : (byte) 95;
                                                    break;
                                                case -1554255044:
                                                    b3 = !str4.equals("vernee_M5") ? (byte) -1 : (byte) 130;
                                                    break;
                                                case -1481772737:
                                                    b3 = !str4.equals("panell_dl") ? (byte) -1 : (byte) 97;
                                                    break;
                                                case -1481772730:
                                                    b3 = !str4.equals("panell_ds") ? (byte) -1 : (byte) 98;
                                                    break;
                                                case -1481772729:
                                                    b3 = !str4.equals("panell_dt") ? (byte) -1 : (byte) 99;
                                                    break;
                                                case -1320080169:
                                                    b3 = !str4.equals("GiONEE_GBL7319") ? (byte) -1 : (byte) 52;
                                                    break;
                                                case -1217592143:
                                                    b3 = !str4.equals("BRAVIA_ATV2") ? (byte) -1 : Ascii.DC2;
                                                    break;
                                                case -1180384755:
                                                    b3 = !str4.equals("iris60") ? (byte) -1 : (byte) 70;
                                                    break;
                                                case -1139198265:
                                                    b3 = !str4.equals("Slate_Pro") ? (byte) -1 : (byte) 118;
                                                    break;
                                                case -1052835013:
                                                    b3 = !str4.equals("namath") ? (byte) -1 : (byte) 87;
                                                    break;
                                                case -993250464:
                                                    b3 = !str4.equals("A10-70F") ? (byte) -1 : (byte) 5;
                                                    break;
                                                case -993250458:
                                                    b3 = !str4.equals("A10-70L") ? (byte) -1 : (byte) 6;
                                                    break;
                                                case -965403638:
                                                    b3 = !str4.equals("s905x018") ? (byte) -1 : (byte) 120;
                                                    break;
                                                case -958336948:
                                                    b3 = !str4.equals("ELUGA_Ray_X") ? (byte) -1 : (byte) 34;
                                                    break;
                                                case -879245230:
                                                    b3 = !str4.equals("tcl_eu") ? (byte) -1 : (byte) 126;
                                                    break;
                                                case -842500323:
                                                    b3 = !str4.equals("nicklaus_f") ? (byte) -1 : (byte) 88;
                                                    break;
                                                case -821392978:
                                                    b3 = !str4.equals("A7000-a") ? (byte) -1 : (byte) 9;
                                                    break;
                                                case -797483286:
                                                    b3 = !str4.equals("SVP-DTV15") ? (byte) -1 : (byte) 119;
                                                    break;
                                                case -794946968:
                                                    b3 = !str4.equals("watson") ? (byte) -1 : (byte) 131;
                                                    break;
                                                case -788334647:
                                                    b3 = !str4.equals("whyred") ? (byte) -1 : (byte) 132;
                                                    break;
                                                case -782144577:
                                                    b3 = !str4.equals("OnePlus5T") ? (byte) -1 : (byte) 91;
                                                    break;
                                                case -575125681:
                                                    b3 = !str4.equals("GiONEE_CBL7513") ? (byte) -1 : (byte) 51;
                                                    break;
                                                case -521118391:
                                                    b3 = !str4.equals("GIONEE_GBL7360") ? (byte) -1 : (byte) 53;
                                                    break;
                                                case -430914369:
                                                    b3 = !str4.equals("Pixi4-7_3G") ? (byte) -1 : (byte) 105;
                                                    break;
                                                case -290434366:
                                                    b3 = !str4.equals("taido_row") ? (byte) -1 : (byte) 121;
                                                    break;
                                                case -282781963:
                                                    b3 = !str4.equals("BLACK-1X") ? (byte) -1 : (byte) 17;
                                                    break;
                                                case -277133239:
                                                    b3 = !str4.equals("Z12_PRO") ? (byte) -1 : (byte) 138;
                                                    break;
                                                case -173639913:
                                                    b3 = !str4.equals("ELUGA_A3_Pro") ? (byte) -1 : Ascii.US;
                                                    break;
                                                case -56598463:
                                                    b3 = !str4.equals("woods_fn") ? (byte) -1 : (byte) 134;
                                                    break;
                                                case 2126:
                                                    b3 = !str4.equals("C1") ? (byte) -1 : Ascii.DC4;
                                                    break;
                                                case 2564:
                                                    b3 = !str4.equals("Q5") ? (byte) -1 : (byte) 113;
                                                    break;
                                                case 2715:
                                                    b3 = !str4.equals("V1") ? (byte) -1 : (byte) 127;
                                                    break;
                                                case 2719:
                                                    b3 = !str4.equals("V5") ? (byte) -1 : (byte) 129;
                                                    break;
                                                case 3091:
                                                    b3 = !str4.equals("b5") ? (byte) -1 : Ascii.DLE;
                                                    break;
                                                case 3483:
                                                    b3 = !str4.equals("mh") ? (byte) -1 : (byte) 84;
                                                    break;
                                                case 73405:
                                                    b3 = !str4.equals("JGZ") ? (byte) -1 : (byte) 73;
                                                    break;
                                                case 75537:
                                                    b3 = !str4.equals("M04") ? (byte) -1 : (byte) 79;
                                                    break;
                                                case 75739:
                                                    b3 = !str4.equals("M5c") ? (byte) -1 : (byte) 80;
                                                    break;
                                                case 76779:
                                                    b3 = !str4.equals("MX6") ? (byte) -1 : (byte) 86;
                                                    break;
                                                case 78669:
                                                    b3 = !str4.equals("P85") ? (byte) -1 : (byte) 94;
                                                    break;
                                                case 79305:
                                                    b3 = !str4.equals("PLE") ? (byte) -1 : (byte) 107;
                                                    break;
                                                case 80618:
                                                    b3 = !str4.equals("QX1") ? (byte) -1 : (byte) 115;
                                                    break;
                                                case 88274:
                                                    b3 = !str4.equals("Z80") ? (byte) -1 : (byte) 139;
                                                    break;
                                                case 98846:
                                                    b3 = !str4.equals("cv1") ? (byte) -1 : (byte) 26;
                                                    break;
                                                case 98848:
                                                    b3 = !str4.equals("cv3") ? (byte) -1 : (byte) 27;
                                                    break;
                                                case 99329:
                                                    if (!str4.equals("deb")) {
                                                        b3 = -1;
                                                    }
                                                    break;
                                                case 101481:
                                                    b3 = !str4.equals("flo") ? (byte) -1 : (byte) 49;
                                                    break;
                                                case 1513190:
                                                    b3 = !str4.equals("1601") ? (byte) -1 : (byte) 0;
                                                    break;
                                                case 1514184:
                                                    b3 = !str4.equals("1713") ? (byte) -1 : (byte) 1;
                                                    break;
                                                case 1514185:
                                                    b3 = !str4.equals("1714") ? (byte) -1 : (byte) 2;
                                                    break;
                                                case 2133089:
                                                    b3 = !str4.equals("F01H") ? (byte) -1 : (byte) 36;
                                                    break;
                                                case 2133091:
                                                    b3 = !str4.equals("F01J") ? (byte) -1 : (byte) 37;
                                                    break;
                                                case 2133120:
                                                    b3 = !str4.equals("F02H") ? (byte) -1 : (byte) 38;
                                                    break;
                                                case 2133151:
                                                    b3 = !str4.equals("F03H") ? (byte) -1 : (byte) 39;
                                                    break;
                                                case 2133182:
                                                    b3 = !str4.equals("F04H") ? (byte) -1 : (byte) 40;
                                                    break;
                                                case 2133184:
                                                    b3 = !str4.equals("F04J") ? (byte) -1 : (byte) 41;
                                                    break;
                                                case 2436959:
                                                    b3 = !str4.equals("P681") ? (byte) -1 : (byte) 93;
                                                    break;
                                                case 2463773:
                                                    b3 = !str4.equals("Q350") ? (byte) -1 : (byte) 109;
                                                    break;
                                                case 2464648:
                                                    b3 = !str4.equals("Q427") ? (byte) -1 : (byte) 111;
                                                    break;
                                                case 2689555:
                                                    b3 = !str4.equals("XE2X") ? (byte) -1 : (byte) 136;
                                                    break;
                                                case 3154429:
                                                    b3 = !str4.equals("fugu") ? (byte) -1 : (byte) 50;
                                                    break;
                                                case 3284551:
                                                    b3 = !str4.equals("kate") ? (byte) -1 : (byte) 75;
                                                    break;
                                                case 3351335:
                                                    b3 = !str4.equals("mido") ? (byte) -1 : (byte) 85;
                                                    break;
                                                case 3386211:
                                                    b3 = !str4.equals("p212") ? (byte) -1 : (byte) 92;
                                                    break;
                                                case 41325051:
                                                    b3 = !str4.equals("MEIZU_M5") ? (byte) -1 : (byte) 83;
                                                    break;
                                                case 51349633:
                                                    b3 = !str4.equals("601LV") ? (byte) -1 : (byte) 3;
                                                    break;
                                                case 51350594:
                                                    b3 = !str4.equals("602LV") ? (byte) -1 : (byte) 4;
                                                    break;
                                                case 55178625:
                                                    b3 = !str4.equals("Aura_Note_2") ? (byte) -1 : Ascii.SI;
                                                    break;
                                                case 61542055:
                                                    b3 = !str4.equals("A1601") ? (byte) -1 : (byte) 7;
                                                    break;
                                                case 65355429:
                                                    b3 = !str4.equals("E5643") ? (byte) -1 : Ascii.RS;
                                                    break;
                                                case 66214468:
                                                    b3 = !str4.equals("F3111") ? (byte) -1 : (byte) 42;
                                                    break;
                                                case 66214470:
                                                    b3 = !str4.equals("F3113") ? (byte) -1 : (byte) 43;
                                                    break;
                                                case 66214473:
                                                    b3 = !str4.equals("F3116") ? (byte) -1 : (byte) 44;
                                                    break;
                                                case 66215429:
                                                    b3 = !str4.equals("F3211") ? (byte) -1 : (byte) 45;
                                                    break;
                                                case 66215431:
                                                    b3 = !str4.equals("F3213") ? (byte) -1 : (byte) 46;
                                                    break;
                                                case 66215433:
                                                    b3 = !str4.equals("F3215") ? (byte) -1 : (byte) 47;
                                                    break;
                                                case 66216390:
                                                    b3 = !str4.equals("F3311") ? (byte) -1 : (byte) 48;
                                                    break;
                                                case 76402249:
                                                    b3 = !str4.equals("PRO7S") ? (byte) -1 : (byte) 108;
                                                    break;
                                                case 76404105:
                                                    b3 = !str4.equals("Q4260") ? (byte) -1 : (byte) 110;
                                                    break;
                                                case 76404911:
                                                    b3 = !str4.equals("Q4310") ? (byte) -1 : (byte) 112;
                                                    break;
                                                case 80963634:
                                                    b3 = !str4.equals("V23GB") ? (byte) -1 : (byte) 128;
                                                    break;
                                                case 82882791:
                                                    b3 = !str4.equals("X3_HK") ? (byte) -1 : (byte) 135;
                                                    break;
                                                case 98715550:
                                                    b3 = !str4.equals("i9031") ? (byte) -1 : (byte) 67;
                                                    break;
                                                case 101370885:
                                                    b3 = !str4.equals("l5460") ? (byte) -1 : (byte) 76;
                                                    break;
                                                case 102844228:
                                                    b3 = !str4.equals("le_x6") ? (byte) -1 : (byte) 77;
                                                    break;
                                                case 165221241:
                                                    b3 = !str4.equals("A2016a40") ? (byte) -1 : (byte) 8;
                                                    break;
                                                case 182191441:
                                                    b3 = !str4.equals("CPY83_I00") ? (byte) -1 : Ascii.EM;
                                                    break;
                                                case 245388979:
                                                    b3 = !str4.equals("marino_f") ? (byte) -1 : (byte) 82;
                                                    break;
                                                case 287431619:
                                                    b3 = !str4.equals("griffin") ? (byte) -1 : (byte) 60;
                                                    break;
                                                case 307593612:
                                                    b3 = !str4.equals("A7010a48") ? (byte) -1 : Ascii.VT;
                                                    break;
                                                case 308517133:
                                                    b3 = !str4.equals("A7020a48") ? (byte) -1 : Ascii.FF;
                                                    break;
                                                case 316215098:
                                                    b3 = !str4.equals("TB3-730F") ? (byte) -1 : (byte) 122;
                                                    break;
                                                case 316215116:
                                                    b3 = !str4.equals("TB3-730X") ? (byte) -1 : (byte) 123;
                                                    break;
                                                case 316246811:
                                                    b3 = !str4.equals("TB3-850F") ? (byte) -1 : (byte) 124;
                                                    break;
                                                case 316246818:
                                                    b3 = !str4.equals("TB3-850M") ? (byte) -1 : (byte) 125;
                                                    break;
                                                case 407160593:
                                                    b3 = !str4.equals("Pixi5-10_4G") ? (byte) -1 : (byte) 106;
                                                    break;
                                                case 507412548:
                                                    b3 = !str4.equals("QM16XE_U") ? (byte) -1 : (byte) 114;
                                                    break;
                                                case 793982701:
                                                    b3 = !str4.equals("GIONEE_WBL5708") ? (byte) -1 : (byte) 57;
                                                    break;
                                                case 794038622:
                                                    b3 = !str4.equals("GIONEE_WBL7365") ? (byte) -1 : (byte) 58;
                                                    break;
                                                case 794040393:
                                                    b3 = !str4.equals("GIONEE_WBL7519") ? (byte) -1 : (byte) 59;
                                                    break;
                                                case 835649806:
                                                    b3 = !str4.equals("manning") ? (byte) -1 : (byte) 81;
                                                    break;
                                                case 917340916:
                                                    b3 = !str4.equals("A7000plus") ? (byte) -1 : (byte) 10;
                                                    break;
                                                case 958008161:
                                                    b3 = !str4.equals("j2xlteins") ? (byte) -1 : (byte) 72;
                                                    break;
                                                case 1060579533:
                                                    b3 = !str4.equals("panell_d") ? (byte) -1 : (byte) 96;
                                                    break;
                                                case 1150207623:
                                                    b3 = !str4.equals("LS-5017") ? (byte) -1 : (byte) 78;
                                                    break;
                                                case 1176899427:
                                                    b3 = !str4.equals("itel_S41") ? (byte) -1 : (byte) 71;
                                                    break;
                                                case 1280332038:
                                                    b3 = !str4.equals("hwALE-H") ? (byte) -1 : (byte) 62;
                                                    break;
                                                case 1306947716:
                                                    b3 = !str4.equals("EverStar_S") ? (byte) -1 : (byte) 35;
                                                    break;
                                                case 1349174697:
                                                    b3 = !str4.equals("htc_e56ml_dtul") ? (byte) -1 : Base64.padSymbol;
                                                    break;
                                                case 1522194893:
                                                    b3 = !str4.equals("woods_f") ? (byte) -1 : (byte) 133;
                                                    break;
                                                case 1691543273:
                                                    b3 = !str4.equals("CPH1609") ? (byte) -1 : Ascii.ETB;
                                                    break;
                                                case 1691544261:
                                                    b3 = !str4.equals("CPH1715") ? (byte) -1 : Ascii.CAN;
                                                    break;
                                                case 1709443163:
                                                    b3 = !str4.equals("iball8735_9806") ? (byte) -1 : (byte) 68;
                                                    break;
                                                case 1865889110:
                                                    b3 = !str4.equals("santoni") ? (byte) -1 : (byte) 117;
                                                    break;
                                                case 1906253259:
                                                    b3 = !str4.equals("PB2-670M") ? (byte) -1 : (byte) 100;
                                                    break;
                                                case 1977196784:
                                                    b3 = !str4.equals("Infinix-X572") ? (byte) -1 : (byte) 69;
                                                    break;
                                                case 2006372676:
                                                    b3 = !str4.equals("BRAVIA_ATV3_4K") ? (byte) -1 : (byte) 19;
                                                    break;
                                                case 2019281702:
                                                    b3 = !str4.equals("DM-01K") ? (byte) -1 : Ascii.GS;
                                                    break;
                                                case 2029784656:
                                                    b3 = !str4.equals("HWBLN-H") ? (byte) -1 : (byte) 63;
                                                    break;
                                                case 2030379515:
                                                    b3 = !str4.equals("HWCAM-H") ? (byte) -1 : SignedBytes.MAX_POWER_OF_TWO;
                                                    break;
                                                case 2033393791:
                                                    b3 = !str4.equals("ASUS_X00AD_2") ? (byte) -1 : Ascii.SO;
                                                    break;
                                                case 2047190025:
                                                    b3 = !str4.equals("ELUGA_Note") ? (byte) -1 : (byte) 32;
                                                    break;
                                                case 2047252157:
                                                    b3 = !str4.equals("ELUGA_Prim") ? (byte) -1 : (byte) 33;
                                                    break;
                                                case 2048319463:
                                                    b3 = !str4.equals("HWVNS-H") ? (byte) -1 : (byte) 65;
                                                    break;
                                                case 2048855701:
                                                    b3 = !str4.equals("HWWAS-H") ? (byte) -1 : (byte) 66;
                                                    break;
                                                default:
                                                    b3 = -1;
                                                    break;
                                            }
                                            switch (b3) {
                                                default:
                                                    String str5 = Build.MODEL;
                                                    if (str5.hashCode() == -594534941 && str5.equals("JSN-L21")) {
                                                    }
                                                case 0:
                                                case 1:
                                                case 2:
                                                case 3:
                                                case 4:
                                                case 5:
                                                case 6:
                                                case 7:
                                                case 8:
                                                case 9:
                                                case 10:
                                                case 11:
                                                case 12:
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 17:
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
                                                case 50:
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
                                                case 69:
                                                case 70:
                                                case 71:
                                                case 72:
                                                case 73:
                                                case EACTags.CERTIFICATION_AUTHORITY_PUBLIC_KEY /* 74 */:
                                                case 75:
                                                case 76:
                                                case EACTags.INTEGRATED_CIRCUIT_MANUFACTURER_ID /* 77 */:
                                                case 78:
                                                case 79:
                                                case 80:
                                                case 81:
                                                case EACTags.HISTORICAL_BYTES /* 82 */:
                                                case 83:
                                                case 84:
                                                case JpegTranscoderUtils.DEFAULT_JPEG_QUALITY /* 85 */:
                                                case 86:
                                                case 87:
                                                case 88:
                                                case 89:
                                                case 90:
                                                case 91:
                                                case 92:
                                                case 93:
                                                case MBSupportMuteAdType.REWARD_VIDEO /* 94 */:
                                                case 95:
                                                case 96:
                                                case 97:
                                                case 98:
                                                case 99:
                                                case 100:
                                                case 101:
                                                case 102:
                                                case 103:
                                                case 104:
                                                case 105:
                                                case 106:
                                                case 107:
                                                case 108:
                                                case 109:
                                                case 110:
                                                case 111:
                                                case 112:
                                                case 113:
                                                case 114:
                                                case CUSTOM_ACTION_15_VALUE:
                                                case 116:
                                                case 117:
                                                case 118:
                                                case 119:
                                                case 120:
                                                case 121:
                                                case 122:
                                                case NativePlacementBuilder.TITLE_ASSET_ID /* 123 */:
                                                case NativePlacementBuilder.ICON_ASSET_ID /* 124 */:
                                                case 125:
                                                case 126:
                                                case 127:
                                                case 128:
                                                case 129:
                                                case 130:
                                                case 131:
                                                case 132:
                                                case 133:
                                                case 134:
                                                case 135:
                                                case 136:
                                                case 137:
                                                case 138:
                                                case 139:
                                                    z = true;
                                                    break;
                                            }
                                        }
                                    case 0:
                                    case 1:
                                    case 2:
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                        break;
                                }
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                            break;
                    }
                    zzd = z;
                    zzc = true;
                }
            }
        }
        return zzd;
    }

    protected static final boolean zzbr(zzvm zzvmVar) {
        return Build.VERSION.SDK_INT >= 35 && zzvmVar.zzh;
    }

    private static List zzbs(Context context, zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) throws zzvx {
        String str = zzvVar.zzp;
        if (str == null) {
            return zzgwm.zzi();
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadb.zza(context)) {
            List listZzd = zzwf.zzd(zzvvVar, zzvVar, z, z2);
            if (!listZzd.isEmpty()) {
                return listZzd;
            }
        }
        return zzwf.zzc(zzvvVar, zzvVar, z, z2);
    }

    private final void zzbt(zzxk zzxkVar) {
        int iZze;
        zzbf zzbfVarZzN = zzN();
        if (zzbfVarZzN.zzg() || (iZze = zzbfVarZzN.zze(zzxkVar.zza)) == -1) {
            this.zzR = -9223372036854775807L;
        } else {
            this.zzR = zzbfVarZzN.zzd(iZze, new zzbd(), false).zzd;
        }
    }

    private final void zzbu(Object obj) throws zzjk {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.zzv == surface) {
            if (surface != null) {
                zzbC();
                Surface surface2 = this.zzv;
                if (surface2 == null || !this.zzy) {
                    return;
                }
                this.zzg.zzg(surface2);
                return;
            }
            return;
        }
        this.zzv = surface;
        if (this.zzr == null) {
            this.zzi.zzd(surface);
        }
        this.zzy = false;
        int iZze = zze();
        zzvj zzvjVarZzaI = zzaI();
        if (zzvjVarZzaI != null && this.zzr == null) {
            zzvm zzvmVarZzaL = zzaL();
            zzvmVarZzaL.getClass();
            if (!zzby(zzvmVarZzaL) || this.zzp) {
                zzaM();
                zzaE();
            } else {
                Surface surfaceZzbz = zzbz(zzvmVarZzaL);
                if (surfaceZzbz != null) {
                    zzvjVarZzaI.zzn(surfaceZzbz);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    zzvjVarZzaI.zzo();
                }
            }
        }
        if (surface != null) {
            zzbC();
        } else {
            this.zzM = null;
            zzaeu zzaeuVar = this.zzr;
            if (zzaeuVar != null) {
                zzaeuVar.zzq();
            }
        }
        if (iZze == 2) {
            zzaeu zzaeuVar2 = this.zzr;
            if (zzaeuVar2 != null) {
                zzaeuVar2.zzw(true);
            } else {
                this.zzi.zzj(true);
            }
        }
    }

    private final boolean zzbv(zziv zzivVar) {
        if (zzcW() || zzivVar.zzd() || this.zzR == -9223372036854775807L) {
            return true;
        }
        return this.zzR - (zzivVar.zze - zzbg()) <= 100000;
    }

    private final boolean zzbw(zziv zzivVar) {
        return zzivVar.zze < zzH();
    }

    private final void zzbx(long j, long j2, zzv zzvVar) {
        zzadr zzadrVar = this.zzP;
        if (zzadrVar != null) {
            zzadrVar.zzcS(j, j2, zzvVar, zzaK());
        }
    }

    private final boolean zzby(zzvm zzvmVar) {
        if (this.zzr != null) {
            return true;
        }
        Surface surface = this.zzv;
        return (surface != null && surface.isValid()) || zzbr(zzvmVar) || zzaC(zzvmVar);
    }

    private final Surface zzbz(zzvm zzvmVar) {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            return zzaeuVar.zzk();
        }
        Surface surface = this.zzv;
        if (surface != null) {
            return surface;
        }
        if (zzbr(zzvmVar)) {
            return null;
        }
        zzgtj.zzi(zzaC(zzvmVar));
        zzadg zzadgVar = this.zzw;
        if (zzadgVar != null) {
            if (zzadgVar.zza != zzvmVar.zzf) {
                zzbA();
            }
        }
        if (this.zzw == null) {
            this.zzw = zzadg.zzb(this.zze, zzvmVar.zzf);
        }
        return this.zzw;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    protected final void zzA(long j, boolean z, boolean z2) throws zzjk {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null && !z) {
            zzaeuVar.zzg(true);
        }
        if (z2) {
            this.zzG = j;
        }
        super.zzA(j, z, z2);
        if (this.zzr == null) {
            this.zzi.zzl();
        }
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            zzadvVar.zzd();
        }
        if (z) {
            zzaeu zzaeuVar2 = this.zzr;
            if (zzaeuVar2 != null) {
                zzaeuVar2.zzw(false);
            } else {
                this.zzi.zzj(false);
            }
        }
        this.zzD = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    protected final void zzB() {
        this.zzC = 0;
        this.zzB = zzM().zzb();
        this.zzI = 0L;
        this.zzJ = 0;
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zza();
        } else {
            this.zzi.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix
    protected final void zzC() {
        if (this.zzC > 0) {
            long jZzb = zzM().zzb();
            this.zzg.zzd(this.zzC, jZzb - this.zzB);
            this.zzC = 0;
            this.zzB = jZzb;
        }
        int i = this.zzJ;
        if (i != 0) {
            this.zzg.zze(this.zzI, i);
            this.zzI = 0L;
            this.zzJ = 0;
        }
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zzb();
        } else {
            this.zzi.zzc();
        }
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            zzadvVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    protected final void zzD() {
        this.zzM = null;
        this.zzR = -9223372036854775807L;
        this.zzy = false;
        this.zzH = true;
        try {
            super.zzD();
        } finally {
            zzaeo zzaeoVar = this.zzg;
            zzaeoVar.zzi(this.zza);
            zzaeoVar.zzf(zzbv.zza);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    protected final void zzE() {
        try {
            super.zzE();
        } finally {
            this.zzs = false;
            this.zzQ = -9223372036854775807L;
            zzbA();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix
    protected final void zzF() {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar == null || !this.zzf) {
            return;
        }
        zzaeuVar.zzx();
    }

    @Override // com.google.android.gms.internal.ads.zzix
    protected final void zzG(zzbf zzbfVar) {
        zzxk zzxkVarZzO = zzO();
        if (zzxkVarZzO != null) {
            zzbt(zzxkVarZzO);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzna, com.google.android.gms.internal.ads.zznc
    public final String zzU() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final boolean zzW(long j) {
        if (zzbf() == -9223372036854775807L || j < this.zzG) {
            return false;
        }
        long jZzaY = zzaY();
        return jZzaY == -9223372036854775807L || j > jZzaY;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    public final void zzX(float f, float f2) throws zzjk {
        super.zzX(f, f2);
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zzm(f);
        } else {
            this.zzi.zzn(f);
        }
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            zzadvVar.zzc(f);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzna
    public final void zzY() {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar == null) {
            this.zzi.zzh();
            return;
        }
        int i = this.zzt;
        if (i == 0 || i == 1) {
            this.zzt = 0;
        } else {
            zzaeuVar.zzt();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    public final void zzZ(long j, long j2) throws Throwable {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            try {
                zzaeuVar.zzv(j, j2);
            } catch (zzaet e) {
                throw zzP(e, e.zza, false, 7001);
            }
        }
        super.zzZ(j, j2);
    }

    protected final void zzaA(long j) {
        zzjb zzjbVar = this.zza;
        zzjbVar.zzk += j;
        zzjbVar.zzl++;
        this.zzI += j;
        this.zzJ++;
    }

    protected final void zzaB(zzvj zzvjVar, int i, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zzvjVar.zzd(i, j2);
        Trace.endSection();
        this.zza.zze++;
        this.zzD = 0;
        if (this.zzr == null) {
            zzbv zzbvVar = this.zzL;
            if (!zzbvVar.equals(zzbv.zza) && !zzbvVar.equals(this.zzM)) {
                this.zzM = zzbvVar;
                this.zzg.zzf(zzbvVar);
            }
            if (!this.zzi.zzf() || this.zzv == null) {
                return;
            }
            zzbo();
        }
    }

    protected final boolean zzaC(zzvm zzvmVar) {
        if (zzbq(zzvmVar.zza)) {
            return false;
        }
        return !zzvmVar.zzf || zzadg.zza(this.zze);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final boolean zzaG(zzvm zzvmVar) {
        return zzby(zzvmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final boolean zzaO() {
        zzvm zzvmVarZzaL = zzaL();
        if (this.zzr != null && zzvmVarZzaL != null) {
            String str = zzvmVarZzaL.zza;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.zzaO();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002d  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean zzaP() {
        boolean z;
        zzv zzvVarZzaJ = zzaJ();
        long j = this.zzR;
        if (j != -9223372036854775807L) {
            z = zzaQ() + (j + 1) > Long.MAX_VALUE - (zzbg() + this.zzR);
        }
        return this.zzF == null || this.zzH || (zzvVarZzaJ != null && zzvVarZzaJ.zzr > 0) || z || zzbe() != -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzaR() {
        super.zzaR();
        this.zzn.clear();
        this.zzE = 0;
        this.zzT = 0;
        this.zzH = false;
        zzacn zzacnVar = this.zzk;
        if (zzacnVar != null) {
            zzacnVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final zzvl zzaT(Throwable th, zzvm zzvmVar) {
        return new zzacy(th, zzvmVar, this.zzv);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final boolean zzaU(zzv zzvVar) throws zzjk {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar == null || zzaeuVar.zze()) {
            return true;
        }
        try {
            zzaeuVar.zzd(zzvVar);
            return true;
        } catch (zzaet e) {
            throw zzP(e, zzvVar, false, 7000);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzaV(zziv zzivVar) throws zzjk {
        ByteBuffer byteBuffer;
        zzacn zzacnVar = this.zzk;
        if (zzacnVar != null) {
            zzvm zzvmVarZzaL = zzaL();
            zzvmVarZzaL.getClass();
            if (zzvmVarZzaL.zzb.equals("video/av01") && zzivVar.zzc() && (byteBuffer = zzivVar.zzc) != null) {
                zzacnVar.zzb(byteBuffer);
            }
        }
        this.zzT = 0;
        int iZzaW = zzaW(zzivVar);
        if (Build.VERSION.SDK_INT < 34 || (iZzaW & 32) == 0) {
            this.zzE++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final int zzaW(zziv zzivVar) {
        return (Build.VERSION.SDK_INT < 34 || this.zzF == null || !zzbw(zzivVar) || zzbv(zzivVar)) ? 0 : 32;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a2  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean zzaX(zziv zzivVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (zzbv(zzivVar)) {
            return false;
        }
        boolean zZzbw = zzbw(zzivVar);
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            long jZzb = zzadvVar.zzb(zzivVar.zze);
            z = jZzb != -9223372036854775807L && jZzb < this.zzl;
        }
        if ((!zZzbw && !z) || zzivVar.zze()) {
            return false;
        }
        if (!zzivVar.zzf()) {
            zzacn zzacnVar = this.zzk;
            if (zzacnVar != null) {
                zzvm zzvmVarZzaL = zzaL();
                zzvmVarZzaL.getClass();
                if (zzvmVarZzaL.zzb.equals("video/av01") && (byteBuffer = zzivVar.zzc) != null) {
                    boolean z3 = zZzbw || this.zzT <= 0;
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.flip();
                    int iZza = zzacnVar.zza(byteBufferAsReadOnlyBuffer, z3);
                    if (iZza == 0) {
                        zzivVar.zza();
                    } else if (iZza != byteBufferAsReadOnlyBuffer.limit()) {
                        zzadd zzaddVar = this.zzo;
                        zzaddVar.getClass();
                        if (zzaddVar.zzc + iZza < byteBufferAsReadOnlyBuffer.capacity() && !zzivVar.zzk()) {
                            ByteBuffer byteBuffer2 = zzivVar.zzc;
                            byteBuffer2.getClass();
                            byteBuffer2.position(iZza);
                        }
                    }
                }
            }
            if (z2) {
                if (zZzbw) {
                    this.zza.zzd++;
                    return z2;
                }
                this.zzn.add(Long.valueOf(zzivVar.zze));
                this.zzT++;
            }
            return z2;
        }
        zzivVar.zza();
        z2 = true;
        if (z2) {
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzaZ(long j) {
        super.zzaZ(j);
        this.zzE--;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    public final boolean zzaa() {
        boolean zZzba = zzba();
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            return zzaeuVar.zzh(zZzba);
        }
        if (zZzba && zzaI() == null) {
            return true;
        }
        return this.zzi.zzi(zZzba);
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    public final boolean zzab() {
        if (!super.zzab()) {
            return false;
        }
        zzaeu zzaeuVar = this.zzr;
        return zzaeuVar == null || zzaeuVar.zzj();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final int zzae(zzvv zzvvVar, zzv zzvVar) throws zzvx {
        boolean z;
        String str = zzvVar.zzp;
        if (!zzas.zzb(str)) {
            return 128;
        }
        Context context = this.zze;
        int i = 0;
        boolean z2 = zzvVar.zzt != null;
        List listZzbs = zzbs(context, zzvvVar, zzvVar, z2, false);
        if (z2 && listZzbs.isEmpty()) {
            listZzbs = zzbs(context, zzvvVar, zzvVar, false, false);
        }
        if (listZzbs.isEmpty()) {
            return 129;
        }
        if (!zzbj(zzvVar)) {
            return 130;
        }
        zzvm zzvmVar = (zzvm) listZzbs.get(0);
        boolean zZzc = zzvmVar.zzc(context, zzvVar);
        if (zZzc) {
            z = true;
        } else {
            for (int i2 = 1; i2 < listZzbs.size(); i2++) {
                zzvm zzvmVar2 = (zzvm) listZzbs.get(i2);
                if (zzvmVar2.zzc(context, zzvVar)) {
                    zZzc = true;
                    z = false;
                    zzvmVar = zzvmVar2;
                    break;
                }
            }
            z = true;
        }
        int i3 = true != zZzc ? 3 : 4;
        int i4 = true != zzvmVar.zze(zzvVar) ? 8 : 16;
        int i5 = true != zzvmVar.zzg ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadb.zza(context)) {
            i6 = 256;
        }
        if (zZzc) {
            List listZzbs2 = zzbs(context, zzvvVar, zzvVar, z2, true);
            if (!listZzbs2.isEmpty()) {
                zzvm zzvmVar3 = (zzvm) zzwf.zze(context, listZzbs2, zzvVar).get(0);
                if (zzvmVar3.zzc(context, zzvVar) && zzvmVar3.zze(zzvVar)) {
                    i = 32;
                }
            }
        }
        return i3 | i4 | i | i5 | i6;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final List zzaf(zzvv zzvvVar, zzv zzvVar, boolean z) throws zzvx {
        Context context = this.zze;
        return zzwf.zze(context, zzbs(context, zzvvVar, zzvVar, false, false), zzvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final zzvg zzah(zzvm zzvmVar, zzv zzvVar, MediaCrypto mediaCrypto, float f) {
        int i;
        zzadd zzaddVar;
        Point pointZzi;
        int i2;
        int i3;
        int i4;
        boolean z;
        zzv[] zzvVarArr;
        byte b;
        boolean z2;
        Pair pairZze;
        int iZzaw;
        zzv[] zzvVarArrZzJ = zzJ();
        int length = zzvVarArrZzJ.length;
        int iZzbm = zzbm(zzvmVar, zzvVar);
        int i5 = zzvVar.zzx;
        int i6 = zzvVar.zzw;
        if (length == 1) {
            if (iZzbm != -1 && (iZzaw = zzaw(zzvmVar, zzvVar)) != -1) {
                iZzbm = Math.min((int) (iZzbm * 1.5f), iZzaw);
            }
            zzaddVar = new zzadd(i6, i5, iZzbm);
            i = 35;
        } else {
            int iMax = i5;
            int iMax2 = i6;
            int i7 = 0;
            boolean z3 = false;
            i = 35;
            while (i7 < length) {
                zzv zzvVarZzO = zzvVarArrZzJ[i7];
                zzi zziVar = zzvVar.zzF;
                if (zziVar != null && zzvVarZzO.zzF == null) {
                    zzt zztVarZza = zzvVarZzO.zza();
                    zztVarZza.zzE(zziVar);
                    zzvVarZzO = zztVarZza.zzO();
                }
                if (zzvmVar.zzf(zzvVar, zzvVarZzO).zzd != 0) {
                    int i8 = zzvVarZzO.zzw;
                    b = -1;
                    if (i8 != -1) {
                        zzvVarArr = zzvVarArrZzJ;
                        if (zzvVarZzO.zzx != -1) {
                            z2 = false;
                        }
                        z3 |= z2;
                        iMax2 = Math.max(iMax2, i8);
                        iMax = Math.max(iMax, zzvVarZzO.zzx);
                        iZzbm = Math.max(iZzbm, zzbm(zzvmVar, zzvVarZzO));
                    } else {
                        zzvVarArr = zzvVarArrZzJ;
                    }
                    z2 = true;
                    z3 |= z2;
                    iMax2 = Math.max(iMax2, i8);
                    iMax = Math.max(iMax, zzvVarZzO.zzx);
                    iZzbm = Math.max(iZzbm, zzbm(zzvmVar, zzvVarZzO));
                } else {
                    zzvVarArr = zzvVarArrZzJ;
                    b = -1;
                }
                i7++;
                zzvVarArrZzJ = zzvVarArr;
            }
            if (z3) {
                StringBuilder sb = new StringBuilder(String.valueOf(iMax2).length() + 44 + String.valueOf(iMax).length());
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax2);
                sb.append(VastAttributes.HORIZONTAL_POSITION);
                sb.append(iMax);
                zzeg.zzc("MediaCodecVideoRenderer", sb.toString());
                boolean z4 = i5 > i6;
                int i9 = z4 ? i5 : i6;
                int i10 = true != z4 ? i5 : i6;
                int[] iArr = zzb;
                int i11 = 0;
                while (i11 < 9) {
                    float f2 = i10;
                    float f3 = i9;
                    int i12 = iArr[i11];
                    int i13 = i11;
                    float f4 = i12;
                    if (i12 <= i9 || (i2 = (int) (f4 * (f2 / f3))) <= i10) {
                        break;
                    }
                    int i14 = i9;
                    if (true != z4) {
                        i3 = i10;
                        i4 = i12;
                    } else {
                        i3 = i10;
                        i4 = i2;
                    }
                    if (true != z4) {
                        i12 = i2;
                    }
                    pointZzi = zzvmVar.zzi(i4, i12);
                    float f5 = zzvVar.zzA;
                    if (pointZzi != null) {
                        z = z4;
                        if (zzvmVar.zzg(pointZzi.x, pointZzi.y, f5)) {
                            break;
                        }
                    } else {
                        z = z4;
                    }
                    i11 = i13 + 1;
                    i9 = i14;
                    i10 = i3;
                    z4 = z;
                }
                pointZzi = null;
                if (pointZzi != null) {
                    iMax2 = Math.max(iMax2, pointZzi.x);
                    iMax = Math.max(iMax, pointZzi.y);
                    zzt zztVarZza2 = zzvVar.zza();
                    zztVarZza2.zzv(iMax2);
                    zztVarZza2.zzw(iMax);
                    iZzbm = Math.max(iZzbm, zzaw(zzvmVar, zztVarZza2.zzO()));
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iMax2).length() + 35 + String.valueOf(iMax).length());
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(iMax2);
                    sb2.append(VastAttributes.HORIZONTAL_POSITION);
                    sb2.append(iMax);
                    zzeg.zzc("MediaCodecVideoRenderer", sb2.toString());
                }
            }
            zzaddVar = new zzadd(iMax2, iMax, iZzbm);
        }
        String str = zzvmVar.zzc;
        this.zzo = zzaddVar;
        boolean z5 = this.zzh;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i6);
        mediaFormat.setInteger("height", i5);
        zzej.zza(mediaFormat, zzvVar.zzs);
        float f6 = zzvVar.zzA;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        zzej.zzb(mediaFormat, "rotation-degrees", zzvVar.zzB);
        zzi zziVar2 = zzvVar.zzF;
        if (zziVar2 != null) {
            zzej.zzb(mediaFormat, "color-transfer", zziVar2.zzd);
            zzej.zzb(mediaFormat, "color-standard", zziVar2.zzb);
            zzej.zzb(mediaFormat, "color-range", zziVar2.zzc);
            byte[] bArr = zziVar2.zze;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzvVar.zzp) && (pairZze = zzdq.zze(zzvVar)) != null) {
            zzej.zzb(mediaFormat, Scopes.PROFILE, ((Integer) pairZze.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzaddVar.zza);
        mediaFormat.setInteger("max-height", zzaddVar.zzb);
        zzej.zzb(mediaFormat, "max-input-size", zzaddVar.zzc);
        mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z5) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= i) {
            mediaFormat.setInteger("importance", Math.max(0, -this.zzN));
        }
        zzbi(mediaFormat);
        Surface surfaceZzbz = zzbz(zzvmVar);
        if (this.zzr != null && !zzfl.zzU(this.zze)) {
            mediaFormat.setInteger("allow-frame-drop", 0);
        }
        return zzvg.zzb(zzvmVar, mediaFormat, zzvVar, surfaceZzbz, null);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final zzjc zzai(zzvm zzvmVar, zzv zzvVar, zzv zzvVar2) {
        int i;
        int i2;
        zzjc zzjcVarZzf = zzvmVar.zzf(zzvVar, zzvVar2);
        int i3 = zzjcVarZzf.zze;
        zzadd zzaddVar = this.zzo;
        zzaddVar.getClass();
        if (zzvVar2.zzw > zzaddVar.zza || zzvVar2.zzx > zzaddVar.zzb) {
            i3 |= 256;
        }
        if (zzbm(zzvmVar, zzvVar2) > zzaddVar.zzc) {
            i3 |= 64;
        }
        if (this.zzA != Integer.MIN_VALUE) {
            float f = zzvVar.zzA;
            if (f != -1.0f) {
                float f2 = zzvVar2.zzA;
                if (f2 != -1.0f && Math.abs(f2 - f) > 1.0f && (Build.VERSION.SDK_INT < 30 || (Build.VERSION.SDK_INT == 30 && Build.MODEL.startsWith("MiTV")))) {
                    i3 |= 65536;
                }
            }
        }
        String str = zzvmVar.zza;
        if (i3 != 0) {
            i2 = 0;
            i = i3;
        } else {
            i = 0;
            i2 = zzjcVarZzf.zzd;
        }
        return new zzjc(str, zzvVar, zzvVar2, i2, i);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final float zzak(float f, zzv zzvVar, zzv[] zzvVarArr) {
        zzvm zzvmVarZzaL;
        float fMax = -1.0f;
        for (zzv zzvVar2 : zzvVarArr) {
            float f2 = zzvVar2.zzA;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.zzF == null || (zzvmVarZzaL = zzaL()) == null) {
            return f3;
        }
        float fZzh = zzvmVarZzaL.zzh(zzvVar.zzw, zzvVar.zzx);
        return f3 != -1.0f ? Math.max(f3, fZzh) : fZzh;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzal(String str, zzvg zzvgVar, long j, long j2) {
        this.zzg.zzb(str, j, j2);
        this.zzp = zzbq(str);
        zzvm zzvmVarZzaL = zzaL();
        zzvmVarZzaL.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(zzvmVarZzaL.zzb)) {
            MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrZzb = zzvmVarZzaL.zzb();
            int length = codecProfileLevelArrZzb.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (codecProfileLevelArrZzb[i].profile == 16384) {
                    z = true;
                    break;
                }
                i++;
            }
        }
        this.zzq = z;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzam(String str) {
        this.zzg.zzh(str);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzan(Exception exc) {
        zzeg.zzf("MediaCodecVideoRenderer", "Video codec error", exc);
        this.zzg.zzj(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final zzjc zzao(zzlw zzlwVar) throws zzjk {
        zzjc zzjcVarZzao = super.zzao(zzlwVar);
        zzv zzvVar = zzlwVar.zzb;
        zzvVar.getClass();
        this.zzg.zzc(zzvVar, zzjcVarZzao);
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            zzadvVar.zzd();
        }
        return zzjcVarZzao;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzap(zzv zzvVar, MediaFormat mediaFormat) {
        zzvj zzvjVarZzaI = zzaI();
        if (zzvjVarZzaI != null) {
            zzvjVarZzaI.zzq(this.zzz);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = zzvVar.zzC;
        int i = zzvVar.zzB;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.zzL = new zzbv(integer, integer2, f);
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar == null || !this.zzS) {
            this.zzi.zze(zzvVar.zzA);
        } else {
            zzt zztVarZza = zzvVar.zza();
            zztVarZza.zzv(integer);
            zztVarZza.zzw(integer2);
            zztVarZza.zzB(f);
            zzv zzvVarZzO = zztVarZza.zzO();
            int i3 = this.zzt;
            List listZzi = this.zzu;
            if (listZzi == null) {
                listZzi = zzgwm.zzi();
            }
            zzaeuVar.zzs(1, zzvVarZzO, zzbh(), i3, listZzi);
            this.zzt = 2;
        }
        this.zzS = false;
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    public final boolean zzaq(long j, long j2, long j3, boolean z, boolean z2) throws zzjk {
        int iZzR;
        if (this.zzr != null && this.zzf) {
            j2 -= -this.zzQ;
        }
        if (j >= -500000 || z || (iZzR = zzR(j2)) == 0) {
            return false;
        }
        this.zzG = j2;
        if (z2) {
            zzjb zzjbVar = this.zza;
            int i = zzjbVar.zzd + iZzR;
            zzjbVar.zzd = i;
            zzjbVar.zzf += this.zzE;
            zzjbVar.zzd = i + this.zzn.size();
        } else {
            this.zza.zzj++;
            zzaz(iZzR + this.zzn.size(), this.zzE);
        }
        zzaN();
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zzg(false);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzar() {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zzi();
            long jZzbh = this.zzQ;
            if (jZzbh == -9223372036854775807L) {
                jZzbh = zzbh();
                this.zzQ = jZzbh;
            }
            this.zzr.zzo(-jZzbh);
        } else {
            this.zzi.zza(2);
        }
        this.zzS = true;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzat(zziz zzizVar) {
        this.zzg.zzk(zzizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzau() {
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            zzaeuVar.zzi();
        } else if (zzbe() != -9223372036854775807L) {
            zzbe();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    protected final void zzav(zziv zzivVar) throws zzjk {
        if (this.zzq) {
            ByteBuffer byteBuffer = zzivVar.zzf;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zzvj zzvjVarZzaI = zzaI();
                        zzvjVarZzaI.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray("hdr10-plus-info", bArr);
                        zzvjVarZzaI.zzp(bundle);
                    }
                }
            }
        }
    }

    protected final void zzax(zzvj zzvjVar, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        zzvjVar.zzc(i, false);
        Trace.endSection();
        this.zza.zzf++;
    }

    protected final void zzay(zzvj zzvjVar, int i, long j) {
        Trace.beginSection("dropVideoBuffer");
        zzvjVar.zzc(i, false);
        Trace.endSection();
        zzaz(0, 1);
    }

    protected final void zzaz(int i, int i2) {
        zzjb zzjbVar = this.zza;
        zzjbVar.zzh += i;
        int i3 = i + i2;
        zzjbVar.zzg += i3;
        this.zzC += i3;
        int i4 = this.zzD + i3;
        this.zzD = i4;
        zzjbVar.zzi = Math.max(i4, zzjbVar.zzi);
    }

    final /* synthetic */ Surface zzbp() {
        return this.zzv;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    protected final void zzy(boolean z, boolean z2) throws zzjk {
        super.zzy(z, z2);
        zzK();
        this.zzg.zza(this.zza);
        if (!this.zzs) {
            if (this.zzu != null && this.zzr == null) {
                zzadi zzadiVar = new zzadi(this.zze, this.zzi);
                zzadiVar.zza(true);
                zzadiVar.zzc(-this.zzl);
                zzadiVar.zzb(zzM());
                zzadq zzadqVarZzd = zzadiVar.zzd();
                zzadqVarZzd.zza(1);
                this.zzr = zzadqVarZzd.zzb(0);
            }
            this.zzs = true;
        }
        int i = !z2 ? 1 : 0;
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar == null) {
            zzadu zzaduVar = this.zzi;
            zzaduVar.zzg(zzM());
            zzaduVar.zza(i);
            return;
        }
        zzaeuVar.zzc(new zzacz(this), zzhcn.zza());
        zzadr zzadrVar = this.zzP;
        if (zzadrVar != null) {
            this.zzr.zzl(zzadrVar);
        }
        if (this.zzv != null && !this.zzx.equals(zzeu.zza)) {
            this.zzr.zzp(this.zzv, this.zzx);
        }
        this.zzr.zzr(this.zzA);
        this.zzr.zzm(zzbb());
        List list = this.zzu;
        if (list != null) {
            this.zzr.zzn(list);
        }
        this.zzt = i;
        zzaD();
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    protected final void zzz(zzv[] zzvVarArr, long j, long j2, zzxk zzxkVar) throws zzjk {
        super.zzz(zzvVarArr, j, j2, zzxkVar);
        zzbt(zzxkVar);
        zzadv zzadvVar = this.zzm;
        if (zzadvVar != null) {
            zzadvVar.zzd();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d3  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean zzas(long j, long j2, zzvj zzvjVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) throws zzjk {
        zzade zzadeVar;
        long j4;
        zzvjVar.getClass();
        long jZzbg = j3 - zzbg();
        int i4 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.zzn;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            i4++;
        }
        zzaz(i4, 0);
        zzaeu zzaeuVar = this.zzr;
        if (zzaeuVar != null) {
            if (!z || z2) {
                return zzaeuVar.zzu(j3, new zzada(this, zzvjVar, i, jZzbg));
            }
            zzax(zzvjVar, i, jZzbg);
            return true;
        }
        zzadu zzaduVar = this.zzi;
        long jZzbh = zzbh();
        zzads zzadsVar = this.zzj;
        int iZzk = zzaduVar.zzk(j3, j, j2, jZzbh, z, z2, zzadsVar);
        zzadv zzadvVar = this.zzm;
        if (zzadvVar == null) {
            if (iZzk != 0) {
                long jZzc = zzM().zzc();
                zzbx(jZzbg, jZzc, zzvVar);
                zzaB(zzvjVar, i, jZzbg, jZzc);
                zzaA(zzadsVar.zza());
                return true;
            }
            if (iZzk == 1) {
                long jZzb = zzadsVar.zzb();
                long jZza = zzadsVar.zza();
                if (jZzb == this.zzK) {
                    zzax(zzvjVar, i, jZzbg);
                    j4 = jZzb;
                    zzadeVar = this;
                } else {
                    zzbx(jZzbg, jZzb, zzvVar);
                    zzaB(zzvjVar, i, jZzbg, jZzb);
                    zzadeVar = this;
                    j4 = jZzb;
                }
                zzadeVar.zzaA(jZza);
                zzadeVar.zzK = j4;
                return true;
            }
            if (iZzk == 2) {
                zzay(zzvjVar, i, jZzbg);
                zzaA(zzadsVar.zza());
                return true;
            }
            if (iZzk == 3) {
                zzax(zzvjVar, i, jZzbg);
                zzaA(zzadsVar.zza());
                return true;
            }
        } else if (iZzk != 5 && iZzk != 4) {
            zzadvVar.zza(j3, zzadsVar.zza());
            if (iZzk != 0) {
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzmv
    public final void zzx(int i, Object obj) throws zzjk {
        if (i == 1) {
            zzbu(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            zzadr zzadrVar = (zzadr) obj;
            this.zzP = zzadrVar;
            zzaeu zzaeuVar = this.zzr;
            if (zzaeuVar != null) {
                zzaeuVar.zzl(zzadrVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.zzO != iIntValue) {
                this.zzO = iIntValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.zzz = iIntValue2;
            zzvj zzvjVarZzaI = zzaI();
            if (zzvjVarZzaI != null) {
                zzvjVarZzaI.zzq(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.zzA = iIntValue3;
            zzaeu zzaeuVar2 = this.zzr;
            if (zzaeuVar2 != null) {
                zzaeuVar2.zzr(iIntValue3);
                return;
            } else {
                this.zzi.zzm(iIntValue3);
                return;
            }
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbr.zza)) {
                zzaeu zzaeuVar3 = this.zzr;
                if (zzaeuVar3 == null || !zzaeuVar3.zze()) {
                    return;
                }
                zzaeuVar3.zzf();
                return;
            }
            this.zzu = list;
            zzaeu zzaeuVar4 = this.zzr;
            if (zzaeuVar4 != null) {
                zzaeuVar4.zzn(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            zzeu zzeuVar = (zzeu) obj;
            if (zzeuVar.zza() == 0 || zzeuVar.zzb() == 0) {
                return;
            }
            this.zzx = zzeuVar;
            zzaeu zzaeuVar5 = this.zzr;
            if (zzaeuVar5 != null) {
                Surface surface = this.zzv;
                surface.getClass();
                zzaeuVar5.zzp(surface, zzeuVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.zzN = ((Integer) obj).intValue();
                zzvj zzvjVarZzaI2 = zzaI();
                if (zzvjVarZzaI2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.zzN));
                    zzvjVarZzaI2.zzp(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.zzv;
                zzbu(null);
                obj.getClass();
                ((zzade) obj).zzx(1, surface2);
                break;
            case 18:
                boolean z = this.zzF != null;
                zznh zznhVar = (zznh) obj;
                this.zzF = zznhVar;
                if (z != (zznhVar != null)) {
                    zzbd();
                }
                break;
            default:
                super.zzx(i, obj);
                break;
        }
    }
}
