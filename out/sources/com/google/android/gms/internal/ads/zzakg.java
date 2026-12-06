package com.google.android.gms.internal.ads;

import android.util.Pair;
import com.facebook.imagepipeline.common.RotationOptions;
import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzakg {
    public byte[] zzN;
    public zzahl zzT;
    public boolean zzV;
    public zzahk zzX;
    public zzv zzY;
    public int zzZ;
    public boolean zza;
    private int zzaa;
    public String zzb;
    public String zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public boolean zzh;
    public byte[] zzi;
    public zzahj zzj;
    public byte[] zzk;
    public zzq zzl;
    public int zzm = -1;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = 0;
    public int zzs = -1;
    public float zzt = 0.0f;
    public float zzu = 0.0f;
    public float zzv = 0.0f;
    public byte[] zzw = null;
    public int zzx = -1;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = 1000;
    public int zzC = 200;
    public float zzD = -1.0f;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public int zzO = 1;
    public int zzP = -1;
    public int zzQ = 8000;
    public long zzR = 0;
    public long zzS = 0;
    public boolean zzU = false;
    public boolean zzW = true;
    private String zzab = "eng";

    protected zzakg() {
    }

    private static Pair zzf(zzet zzetVar) throws zzat {
        try {
            zzetVar.zzk(16);
            long jZzA = zzetVar.zzA();
            if (jZzA == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jZzA == 859189832) {
                return new Pair("video/3gpp", null);
            }
            if (jZzA != 826496599) {
                zzeg.zzc("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair("video/x-unknown", null);
            }
            int iZzg = zzetVar.zzg() + 20;
            byte[] bArrZzi = zzetVar.zzi();
            while (true) {
                int length = bArrZzi.length;
                if (iZzg >= length - 4) {
                    throw zzat.zzb("Failed to find FourCC VC1 initialization data", null);
                }
                int i = iZzg + 1;
                if (bArrZzi[iZzg] == 0 && bArrZzi[i] == 0 && bArrZzi[iZzg + 2] == 1 && bArrZzi[iZzg + 3] == 15) {
                    return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrZzi, iZzg, length)));
                }
                iZzg = i;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing FourCC private data", null);
        }
    }

    private static List zzg(byte[] bArr) throws zzat {
        int i;
        int i2;
        try {
            if (bArr[0] != 2) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i3 = 0;
            int i4 = 1;
            while (true) {
                int i5 = bArr[i4];
                i4++;
                i = i5 & 255;
                if (i != 255) {
                    break;
                }
                i3 += 255;
            }
            int i6 = i3 + i;
            int i7 = 0;
            while (true) {
                int i8 = bArr[i4];
                i4++;
                i2 = i8 & 255;
                if (i2 != 255) {
                    break;
                }
                i7 += 255;
            }
            int i9 = i7 + i2;
            if (bArr[i4] != 1) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i6];
            System.arraycopy(bArr, i4, bArr2, 0, i6);
            int i10 = i4 + i6;
            if (bArr[i10] != 3) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i11 = i10 + i9;
            if (bArr[i11] != 5) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i11;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i11, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing vorbis codec private", null);
        }
    }

    private static boolean zzh(zzet zzetVar) throws zzat {
        try {
            int iZzu = zzetVar.zzu();
            if (iZzu == 1) {
                return true;
            }
            if (iZzu == 65534) {
                zzetVar.zzh(24);
                if (zzetVar.zzD() == zzakh.zzf.getMostSignificantBits()) {
                    if (zzetVar.zzD() == zzakh.zzf.getLeastSignificantBits()) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing MS/ACM codec private", null);
        }
    }

    @EnsuresNonNull({"codecPrivate"})
    private final byte[] zzi(String str) throws zzat {
        byte[] bArr = this.zzk;
        if (bArr != null) {
            return bArr;
        }
        String.valueOf(str);
        throw zzat.zzb("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0465  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06ac  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06af  */
    @RequiresNonNull({"codecId"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zza(int i) throws zzat {
        byte b;
        List listZzj;
        int i2;
        int i3;
        int i4;
        int i5;
        List listZzk;
        int i6;
        int iZzB;
        int i7;
        List list;
        String str;
        int i8;
        int i9;
        String str2;
        List listZzg;
        int i10;
        String str3;
        String str4;
        int iIntValue;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        zzfu zzfuVarZza;
        String str5 = this.zzc;
        switch (str5.hashCode()) {
            case -2095576542:
                b = !str5.equals("V_MPEG4/ISO/AP") ? (byte) -1 : (byte) 6;
                break;
            case -2095575984:
                if (str5.equals("V_MPEG4/ISO/SP")) {
                    b = 4;
                    break;
                }
                break;
            case -1985379776:
                if (str5.equals("A_MS/ACM")) {
                    b = Ascii.ETB;
                    break;
                }
                break;
            case -1784763192:
                if (str5.equals("A_TRUEHD")) {
                    b = Ascii.DC2;
                    break;
                }
                break;
            case -1730367663:
                if (str5.equals("A_VORBIS")) {
                    b = Ascii.VT;
                    break;
                }
                break;
            case -1482641358:
                if (str5.equals("A_MPEG/L2")) {
                    b = Ascii.SO;
                    break;
                }
                break;
            case -1482641357:
                if (str5.equals("A_MPEG/L3")) {
                    b = Ascii.SI;
                    break;
                }
                break;
            case -1373388978:
                if (str5.equals("V_MS/VFW/FOURCC")) {
                    b = 9;
                    break;
                }
                break;
            case -933872740:
                if (str5.equals("S_DVBSUB")) {
                    b = 33;
                    break;
                }
                break;
            case -538363189:
                if (str5.equals("V_MPEG4/ISO/ASP")) {
                    b = 5;
                    break;
                }
                break;
            case -538363109:
                if (str5.equals("V_MPEG4/ISO/AVC")) {
                    b = 7;
                    break;
                }
                break;
            case -425012669:
                if (str5.equals("S_VOBSUB")) {
                    b = Ascii.US;
                    break;
                }
                break;
            case -356037306:
                if (str5.equals("A_DTS/LOSSLESS")) {
                    b = Ascii.NAK;
                    break;
                }
                break;
            case 62923557:
                if (str5.equals("A_AAC")) {
                    b = Ascii.CR;
                    break;
                }
                break;
            case 62923603:
                if (str5.equals("A_AC3")) {
                    b = Ascii.DLE;
                    break;
                }
                break;
            case 62927045:
                if (str5.equals("A_DTS")) {
                    b = 19;
                    break;
                }
                break;
            case 82318131:
                if (str5.equals("V_AV1")) {
                    b = 2;
                    break;
                }
                break;
            case 82338133:
                if (str5.equals("V_VP8")) {
                    b = 0;
                    break;
                }
                break;
            case 82338134:
                if (str5.equals("V_VP9")) {
                    b = 1;
                    break;
                }
                break;
            case 99146302:
                if (str5.equals("S_HDMV/PGS")) {
                    b = 32;
                    break;
                }
                break;
            case 444813526:
                if (str5.equals("V_THEORA")) {
                    b = 10;
                    break;
                }
                break;
            case 542569478:
                if (str5.equals("A_DTS/EXPRESS")) {
                    b = Ascii.DC4;
                    break;
                }
                break;
            case 635596514:
                if (str5.equals("A_PCM/FLOAT/IEEE")) {
                    b = Ascii.SUB;
                    break;
                }
                break;
            case 725948237:
                if (str5.equals("A_PCM/INT/BIG")) {
                    b = Ascii.EM;
                    break;
                }
                break;
            case 725957860:
                if (str5.equals("A_PCM/INT/LIT")) {
                    b = Ascii.CAN;
                    break;
                }
                break;
            case 738597099:
                if (str5.equals("S_TEXT/ASS")) {
                    b = Ascii.FS;
                    break;
                }
                break;
            case 738614379:
                if (str5.equals("S_TEXT/SSA")) {
                    b = Ascii.GS;
                    break;
                }
                break;
            case 855502857:
                if (str5.equals("V_MPEGH/ISO/HEVC")) {
                    b = 8;
                    break;
                }
                break;
            case 1045209816:
                if (str5.equals("S_TEXT/WEBVTT")) {
                    b = Ascii.RS;
                    break;
                }
                break;
            case 1422270023:
                if (str5.equals("S_TEXT/UTF8")) {
                    b = Ascii.ESC;
                    break;
                }
                break;
            case 1809237540:
                if (str5.equals("V_MPEG2")) {
                    b = 3;
                    break;
                }
                break;
            case 1950749482:
                if (str5.equals("A_EAC3")) {
                    b = 17;
                    break;
                }
                break;
            case 1950789798:
                if (str5.equals("A_FLAC")) {
                    b = Ascii.SYN;
                    break;
                }
                break;
            case 1951062397:
                if (str5.equals("A_OPUS")) {
                    b = Ascii.FF;
                    break;
                }
                break;
        }
        String str6 = "audio/raw";
        switch (b) {
            case 0:
                str6 = "video/x-vnd.on2.vp8";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null || (zzfuVarZza = zzfu.zza(new zzet(this.zzN))) == null) {
                    str3 = str6;
                    str4 = str2;
                } else {
                    str4 = zzfuVarZza.zza;
                    str3 = "video/dolby-vision";
                }
                int i15 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar = new zzt();
                if (!zzas.zza(str3)) {
                    zztVar.zzG(this.zzO);
                    zztVar.zzH(this.zzQ);
                    zztVar.zzI(iZzB);
                } else if (zzas.zzb(str3)) {
                    if (this.zzr == 0) {
                        int i16 = this.zzp;
                        iIntValue = -1;
                        if (i16 == -1) {
                            i16 = this.zzm;
                        }
                        this.zzp = i16;
                        int i17 = this.zzq;
                        if (i17 == -1) {
                            i17 = this.zzn;
                        }
                        this.zzq = i17;
                    } else {
                        iIntValue = -1;
                    }
                    float f = (this.zzp == iIntValue || (i14 = this.zzq) == iIntValue) ? -1.0f : (this.zzn * r1) / (this.zzm * i14);
                    if (i2 == iIntValue) {
                        if (i3 != iIntValue) {
                            i2 = iIntValue;
                        } else if (i4 == iIntValue || this.zzA != iIntValue) {
                            i2 = this.zzy;
                            i3 = this.zzz;
                            i4 = this.zzA;
                        } else {
                            i2 = this.zzy;
                            i3 = this.zzz;
                        }
                    }
                    if (i6 == iIntValue && (i6 = this.zzo) == iIntValue) {
                        i6 = 8;
                    }
                    if (i5 == iIntValue) {
                        i11 = this.zzo;
                        if (i11 == iIntValue) {
                            i11 = 8;
                        }
                    } else {
                        i11 = i5;
                    }
                    if (this.zzD == -1.0f || this.zzE == -1.0f || this.zzF == -1.0f || this.zzG == -1.0f || this.zzH == -1.0f || this.zzI == -1.0f || this.zzJ == -1.0f || this.zzK == -1.0f || this.zzL == -1.0f) {
                        i12 = 0;
                        bArr = null;
                    } else if (this.zzM == -1.0f) {
                        bArr = null;
                        i12 = 0;
                    } else {
                        bArr = new byte[25];
                        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
                        i12 = 0;
                        byteBufferOrder.put((byte) 0);
                        byteBufferOrder.putShort((short) ((this.zzD * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzE * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzF * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzG * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzH * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzI * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzJ * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) ((this.zzK * 50000.0f) + 0.5f));
                        byteBufferOrder.putShort((short) (this.zzL + 0.5f));
                        byteBufferOrder.putShort((short) (this.zzM + 0.5f));
                        byteBufferOrder.putShort((short) this.zzB);
                        byteBufferOrder.putShort((short) this.zzC);
                    }
                    zzh zzhVar = new zzh();
                    zzhVar.zza(i2);
                    zzhVar.zzb(i4);
                    zzhVar.zzc(i3);
                    zzhVar.zzd(bArr);
                    zzhVar.zze(i6);
                    zzhVar.zzf(i11);
                    zzi zziVarZzg = zzhVar.zzg();
                    if (this.zzb != null) {
                        int i18 = zzakh.zza;
                        if (zzakh.zzg.containsKey(this.zzb)) {
                            iIntValue = ((Integer) zzakh.zzg.get(this.zzb)).intValue();
                        }
                    }
                    if (this.zzs == 0 && Float.compare(this.zzt, 0.0f) == 0 && Float.compare(this.zzu, 0.0f) == 0) {
                        if (Float.compare(this.zzv, 0.0f) == 0) {
                            i13 = i12;
                        } else if (Float.compare(this.zzv, 90.0f) == 0) {
                            i13 = 90;
                        } else if (Float.compare(this.zzv, -180.0f) == 0 || Float.compare(this.zzv, 180.0f) == 0) {
                            i13 = 180;
                        } else if (Float.compare(this.zzv, -90.0f) == 0) {
                            i13 = RotationOptions.ROTATE_270;
                        }
                        zztVar.zzv(this.zzm);
                        zztVar.zzw(this.zzn);
                        zztVar.zzB(f);
                        zztVar.zzA(i13);
                        zztVar.zzC(this.zzw);
                        zztVar.zzD(this.zzx);
                        zztVar.zzE(zziVarZzg);
                    } else {
                        i13 = iIntValue;
                        zztVar.zzv(this.zzm);
                        zztVar.zzw(this.zzn);
                        zztVar.zzB(f);
                        zztVar.zzA(i13);
                        zztVar.zzC(this.zzw);
                        zztVar.zzD(this.zzx);
                        zztVar.zzE(zziVarZzg);
                    }
                } else if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                    throw zzat.zzb("Unexpected MIME type.", null);
                }
                if (this.zzb != null) {
                    int i19 = zzakh.zza;
                    if (!zzakh.zzg.containsKey(this.zzb)) {
                        zztVar.zzc(this.zzb);
                    }
                }
                zztVar.zzb(i);
                zztVar.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar.zzo(str3);
                zztVar.zzp(i7);
                zztVar.zze(this.zzab);
                zztVar.zzf(i15);
                zztVar.zzr(listZzk);
                zztVar.zzk(str4);
                zztVar.zzs(this.zzl);
                this.zzY = zztVar.zzO();
                return;
            case 1:
                byte[] bArr2 = this.zzk;
                listZzj = bArr2 == null ? null : zzgwm.zzj(bArr2);
                str6 = "video/x-vnd.on2.vp9";
                listZzk = listZzj;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                    str3 = str6;
                    str4 = str2;
                }
                int i152 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2.zzb(i);
                zztVar2.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2.zzo(str3);
                zztVar2.zzp(i7);
                zztVar2.zze(this.zzab);
                zztVar2.zzf(i152);
                zztVar2.zzr(listZzk);
                zztVar2.zzk(str4);
                zztVar2.zzs(this.zzl);
                this.zzY = zztVar2.zzO();
                return;
            case 2:
                byte[] bArr3 = this.zzk;
                str6 = "video/av01";
                if (bArr3 != null) {
                    zzafc zzafcVarZza = zzafc.zza(bArr3);
                    List list2 = zzafcVarZza.zza;
                    i2 = zzafcVarZza.zzc;
                    i3 = zzafcVarZza.zze;
                    i4 = zzafcVarZza.zzd;
                    i5 = zzafcVarZza.zzb;
                    listZzk = list2;
                    i6 = i5;
                    iZzB = -1;
                    i7 = -1;
                    str2 = null;
                    if (this.zzN != null) {
                    }
                    int i1522 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                    zzt zztVar22 = new zzt();
                    if (!zzas.zza(str3)) {
                    }
                    if (this.zzb != null) {
                    }
                    zztVar22.zzb(i);
                    zztVar22.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                    zztVar22.zzo(str3);
                    zztVar22.zzp(i7);
                    zztVar22.zze(this.zzab);
                    zztVar22.zzf(i1522);
                    zztVar22.zzr(listZzk);
                    zztVar22.zzk(str4);
                    zztVar22.zzs(this.zzl);
                    this.zzY = zztVar22.zzO();
                    return;
                }
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222.zzb(i);
                zztVar222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222.zzo(str3);
                zztVar222.zzp(i7);
                zztVar222.zze(this.zzab);
                zztVar222.zzf(i15222);
                zztVar222.zzr(listZzk);
                zztVar222.zzk(str4);
                zztVar222.zzs(this.zzl);
                this.zzY = zztVar222.zzO();
                return;
            case 3:
                str6 = "video/mpeg2";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222.zzb(i);
                zztVar2222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222.zzo(str3);
                zztVar2222.zzp(i7);
                zztVar2222.zze(this.zzab);
                zztVar2222.zzf(i152222);
                zztVar2222.zzr(listZzk);
                zztVar2222.zzk(str4);
                zztVar2222.zzs(this.zzl);
                this.zzY = zztVar2222.zzO();
                return;
            case 4:
            case 5:
            case 6:
                byte[] bArr4 = this.zzk;
                listZzj = bArr4 == null ? null : Collections.singletonList(bArr4);
                str6 = "video/mp4v-es";
                listZzk = listZzj;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i1522222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222.zzb(i);
                zztVar22222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222.zzo(str3);
                zztVar22222.zzp(i7);
                zztVar22222.zze(this.zzab);
                zztVar22222.zzf(i1522222);
                zztVar22222.zzr(listZzk);
                zztVar22222.zzk(str4);
                zztVar22222.zzs(this.zzl);
                this.zzY = zztVar22222.zzO();
                return;
            case 7:
                zzafd zzafdVarZza = zzafd.zza(new zzet(zzi(this.zzc)));
                list = zzafdVarZza.zza;
                this.zzZ = zzafdVarZza.zzb;
                str = zzafdVarZza.zzl;
                i2 = zzafdVarZza.zzg;
                i3 = zzafdVarZza.zzi;
                i4 = zzafdVarZza.zzh;
                i8 = zzafdVarZza.zze;
                i9 = zzafdVarZza.zzf;
                str6 = "video/avc";
                listZzk = list;
                str2 = str;
                i6 = i8;
                i7 = -1;
                i5 = i9;
                iZzB = -1;
                if (this.zzN != null) {
                }
                int i15222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222.zzb(i);
                zztVar222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222.zzo(str3);
                zztVar222222.zzp(i7);
                zztVar222222.zze(this.zzab);
                zztVar222222.zzf(i15222222);
                zztVar222222.zzr(listZzk);
                zztVar222222.zzk(str4);
                zztVar222222.zzs(this.zzl);
                this.zzY = zztVar222222.zzO();
                return;
            case 8:
                zzags zzagsVarZza = zzags.zza(new zzet(zzi(this.zzc)));
                list = zzagsVarZza.zza;
                this.zzZ = zzagsVarZza.zzb;
                str = zzagsVarZza.zzn;
                i2 = zzagsVarZza.zzh;
                i3 = zzagsVarZza.zzj;
                i4 = zzagsVarZza.zzi;
                i8 = zzagsVarZza.zzf;
                i9 = zzagsVarZza.zzg;
                str6 = "video/hevc";
                listZzk = list;
                str2 = str;
                i6 = i8;
                i7 = -1;
                i5 = i9;
                iZzB = -1;
                if (this.zzN != null) {
                }
                int i152222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222.zzb(i);
                zztVar2222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222.zzo(str3);
                zztVar2222222.zzp(i7);
                zztVar2222222.zze(this.zzab);
                zztVar2222222.zzf(i152222222);
                zztVar2222222.zzr(listZzk);
                zztVar2222222.zzk(str4);
                zztVar2222222.zzs(this.zzl);
                this.zzY = zztVar2222222.zzO();
                return;
            case 9:
                Pair pairZzf = zzf(new zzet(zzi(this.zzc)));
                str6 = (String) pairZzf.first;
                listZzj = (List) pairZzf.second;
                listZzk = listZzj;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i1522222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222.zzb(i);
                zztVar22222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222.zzo(str3);
                zztVar22222222.zzp(i7);
                zztVar22222222.zze(this.zzab);
                zztVar22222222.zzf(i1522222222);
                zztVar22222222.zzr(listZzk);
                zztVar22222222.zzk(str4);
                zztVar22222222.zzs(this.zzl);
                this.zzY = zztVar22222222.zzO();
                return;
            case 10:
                str6 = "video/x-unknown";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222.zzb(i);
                zztVar222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222.zzo(str3);
                zztVar222222222.zzp(i7);
                zztVar222222222.zze(this.zzab);
                zztVar222222222.zzf(i15222222222);
                zztVar222222222.zzr(listZzk);
                zztVar222222222.zzk(str4);
                zztVar222222222.zzs(this.zzl);
                this.zzY = zztVar222222222.zzO();
                return;
            case 11:
                listZzg = zzg(zzi(str5));
                i10 = 8192;
                str6 = "audio/vorbis";
                listZzk = listZzg;
                i7 = i10;
                iZzB = -1;
                i6 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i152222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222.zzb(i);
                zztVar2222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222.zzo(str3);
                zztVar2222222222.zzp(i7);
                zztVar2222222222.zze(this.zzab);
                zztVar2222222222.zzf(i152222222222);
                zztVar2222222222.zzr(listZzk);
                zztVar2222222222.zzk(str4);
                zztVar2222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222.zzO();
                return;
            case 12:
                listZzg = new ArrayList(3);
                listZzg.add(zzi(this.zzc));
                listZzg.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzR).array());
                listZzg.add(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.zzS).array());
                i10 = 5760;
                str6 = "audio/opus";
                listZzk = listZzg;
                i7 = i10;
                iZzB = -1;
                i6 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i1522222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222.zzb(i);
                zztVar22222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222.zzo(str3);
                zztVar22222222222.zzp(i7);
                zztVar22222222222.zze(this.zzab);
                zztVar22222222222.zzf(i1522222222222);
                zztVar22222222222.zzr(listZzk);
                zztVar22222222222.zzk(str4);
                zztVar22222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222.zzO();
                return;
            case 13:
                List listSingletonList = Collections.singletonList(zzi(str5));
                zzaev zzaevVarZza = zzaew.zza(this.zzk);
                this.zzQ = zzaevVarZza.zza;
                this.zzO = zzaevVarZza.zzb;
                str6 = "audio/mp4a-latm";
                listZzk = listSingletonList;
                str2 = zzaevVarZza.zzc;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                if (this.zzN != null) {
                }
                int i15222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222.zzb(i);
                zztVar222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222.zzo(str3);
                zztVar222222222222.zzp(i7);
                zztVar222222222222.zze(this.zzab);
                zztVar222222222222.zzf(i15222222222222);
                zztVar222222222222.zzr(listZzk);
                zztVar222222222222.zzk(str4);
                zztVar222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222.zzO();
                return;
            case 14:
                str6 = "audio/mpeg-L2";
                i7 = 4096;
                iZzB = -1;
                i6 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222.zzb(i);
                zztVar2222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222.zzo(str3);
                zztVar2222222222222.zzp(i7);
                zztVar2222222222222.zze(this.zzab);
                zztVar2222222222222.zzf(i152222222222222);
                zztVar2222222222222.zzr(listZzk);
                zztVar2222222222222.zzk(str4);
                zztVar2222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222.zzO();
                return;
            case 15:
                str6 = "audio/mpeg";
                i7 = 4096;
                iZzB = -1;
                i6 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i1522222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222.zzb(i);
                zztVar22222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222.zzo(str3);
                zztVar22222222222222.zzp(i7);
                zztVar22222222222222.zze(this.zzab);
                zztVar22222222222222.zzf(i1522222222222222);
                zztVar22222222222222.zzr(listZzk);
                zztVar22222222222222.zzk(str4);
                zztVar22222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222.zzO();
                return;
            case 16:
                str6 = "audio/ac3";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222222.zzb(i);
                zztVar222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222222.zzo(str3);
                zztVar222222222222222.zzp(i7);
                zztVar222222222222222.zze(this.zzab);
                zztVar222222222222222.zzf(i15222222222222222);
                zztVar222222222222222.zzr(listZzk);
                zztVar222222222222222.zzk(str4);
                zztVar222222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222222.zzO();
                return;
            case 17:
                str6 = "audio/eac3";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222.zzb(i);
                zztVar2222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222.zzo(str3);
                zztVar2222222222222222.zzp(i7);
                zztVar2222222222222222.zze(this.zzab);
                zztVar2222222222222222.zzf(i152222222222222222);
                zztVar2222222222222222.zzr(listZzk);
                zztVar2222222222222222.zzk(str4);
                zztVar2222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222.zzO();
                return;
            case 18:
                this.zzT = new zzahl();
                str6 = "audio/true-hd";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i1522222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222222.zzb(i);
                zztVar22222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222222.zzo(str3);
                zztVar22222222222222222.zzp(i7);
                zztVar22222222222222222.zze(this.zzab);
                zztVar22222222222222222.zzf(i1522222222222222222);
                zztVar22222222222222222.zzr(listZzk);
                zztVar22222222222222222.zzk(str4);
                zztVar22222222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222222.zzO();
                return;
            case 19:
            case 20:
                this.zzU = true;
                str6 = "audio/vnd.dts";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222222222.zzb(i);
                zztVar222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222222222.zzo(str3);
                zztVar222222222222222222.zzp(i7);
                zztVar222222222222222222.zze(this.zzab);
                zztVar222222222222222222.zzf(i15222222222222222222);
                zztVar222222222222222222.zzr(listZzk);
                zztVar222222222222222222.zzk(str4);
                zztVar222222222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222222222.zzO();
                return;
            case 21:
                str6 = "audio/vnd.dts.hd";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222222.zzb(i);
                zztVar2222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222222.zzo(str3);
                zztVar2222222222222222222.zzp(i7);
                zztVar2222222222222222222.zze(this.zzab);
                zztVar2222222222222222222.zzf(i152222222222222222222);
                zztVar2222222222222222222.zzr(listZzk);
                zztVar2222222222222222222.zzk(str4);
                zztVar2222222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222222.zzO();
                return;
            case 22:
                listZzj = Collections.singletonList(zzi(str5));
                str6 = "audio/flac";
                listZzk = listZzj;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i1522222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222222222.zzb(i);
                zztVar22222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222222222.zzo(str3);
                zztVar22222222222222222222.zzp(i7);
                zztVar22222222222222222222.zze(this.zzab);
                zztVar22222222222222222222.zzf(i1522222222222222222222);
                zztVar22222222222222222222.zzr(listZzk);
                zztVar22222222222222222222.zzk(str4);
                zztVar22222222222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222222222.zzO();
                return;
            case 23:
                if (zzh(new zzet(zzi(this.zzc)))) {
                    iZzB = zzfl.zzB(this.zzP, ByteOrder.LITTLE_ENDIAN);
                    if (iZzB == 0) {
                        int i20 = this.zzP;
                        StringBuilder sb = new StringBuilder(String.valueOf(i20).length() + 64);
                        sb.append("Unsupported PCM bit depth: ");
                        sb.append(i20);
                        sb.append(". Setting mimeType to audio/x-unknown");
                        zzeg.zzc("MatroskaExtractor", sb.toString());
                    }
                    i6 = -1;
                    i7 = -1;
                    i2 = -1;
                    i3 = -1;
                    i4 = -1;
                    i5 = -1;
                    str2 = null;
                    listZzk = null;
                    if (this.zzN != null) {
                    }
                    int i15222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                    zzt zztVar222222222222222222222 = new zzt();
                    if (!zzas.zza(str3)) {
                    }
                    if (this.zzb != null) {
                    }
                    zztVar222222222222222222222.zzb(i);
                    zztVar222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                    zztVar222222222222222222222.zzo(str3);
                    zztVar222222222222222222222.zzp(i7);
                    zztVar222222222222222222222.zze(this.zzab);
                    zztVar222222222222222222222.zzf(i15222222222222222222222);
                    zztVar222222222222222222222.zzr(listZzk);
                    zztVar222222222222222222222.zzk(str4);
                    zztVar222222222222222222222.zzs(this.zzl);
                    this.zzY = zztVar222222222222222222222.zzO();
                    return;
                }
                zzeg.zzc("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                str6 = "audio/x-unknown";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222222222.zzb(i);
                zztVar2222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222222222.zzo(str3);
                zztVar2222222222222222222222.zzp(i7);
                zztVar2222222222222222222222.zze(this.zzab);
                zztVar2222222222222222222222.zzf(i152222222222222222222222);
                zztVar2222222222222222222222.zzr(listZzk);
                zztVar2222222222222222222222.zzk(str4);
                zztVar2222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222222222.zzO();
                return;
            case 24:
                iZzB = zzfl.zzB(this.zzP, ByteOrder.LITTLE_ENDIAN);
                if (iZzB == 0) {
                    int i21 = this.zzP;
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i21).length() + 78);
                    sb2.append("Unsupported little endian PCM bit depth: ");
                    sb2.append(i21);
                    sb2.append(". Setting mimeType to audio/x-unknown");
                    zzeg.zzc("MatroskaExtractor", sb2.toString());
                    str6 = "audio/x-unknown";
                    iZzB = -1;
                }
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i1522222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222222222222.zzb(i);
                zztVar22222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222222222222.zzo(str3);
                zztVar22222222222222222222222.zzp(i7);
                zztVar22222222222222222222222.zze(this.zzab);
                zztVar22222222222222222222222.zzf(i1522222222222222222222222);
                zztVar22222222222222222222222.zzr(listZzk);
                zztVar22222222222222222222222.zzk(str4);
                zztVar22222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222222222222.zzO();
                return;
            case 25:
                iZzB = zzfl.zzB(this.zzP, ByteOrder.BIG_ENDIAN);
                if (iZzB == 0) {
                    int i22 = this.zzP;
                    StringBuilder sb3 = new StringBuilder(String.valueOf(i22).length() + 75);
                    sb3.append("Unsupported big endian PCM bit depth: ");
                    sb3.append(i22);
                    sb3.append(". Setting mimeType to audio/x-unknown");
                    zzeg.zzc("MatroskaExtractor", sb3.toString());
                    str6 = "audio/x-unknown";
                    iZzB = -1;
                }
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222222222222222.zzb(i);
                zztVar222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222222222222222.zzo(str3);
                zztVar222222222222222222222222.zzp(i7);
                zztVar222222222222222222222222.zze(this.zzab);
                zztVar222222222222222222222222.zzf(i15222222222222222222222222);
                zztVar222222222222222222222222.zzr(listZzk);
                zztVar222222222222222222222222.zzk(str4);
                zztVar222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222222222222222.zzO();
                return;
            case 26:
                iZzB = zzfl.zzC(this.zzP);
                if (iZzB == 0) {
                    int i23 = this.zzP;
                    StringBuilder sb4 = new StringBuilder(String.valueOf(i23).length() + 79);
                    sb4.append("Unsupported floating point PCM bit depth: ");
                    sb4.append(i23);
                    sb4.append(". Setting mimeType to audio/x-unknown");
                    zzeg.zzc("MatroskaExtractor", sb4.toString());
                    str6 = "audio/x-unknown";
                    iZzB = -1;
                }
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222222222222.zzb(i);
                zztVar2222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222222222222.zzo(str3);
                zztVar2222222222222222222222222.zzp(i7);
                zztVar2222222222222222222222222.zze(this.zzab);
                zztVar2222222222222222222222222.zzf(i152222222222222222222222222);
                zztVar2222222222222222222222222.zzr(listZzk);
                zztVar2222222222222222222222222.zzk(str4);
                zztVar2222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222222222222.zzO();
                return;
            case 27:
                str6 = "application/x-subrip";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i1522222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222222222222222.zzb(i);
                zztVar22222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222222222222222.zzo(str3);
                zztVar22222222222222222222222222.zzp(i7);
                zztVar22222222222222222222222222.zze(this.zzab);
                zztVar22222222222222222222222222.zzf(i1522222222222222222222222222);
                zztVar22222222222222222222222222.zzr(listZzk);
                zztVar22222222222222222222222222.zzk(str4);
                zztVar22222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222222222222222.zzO();
                return;
            case 28:
            case 29:
                int i24 = zzakh.zza;
                listZzk = zzgwm.zzk(zzakh.zzc, zzi(this.zzc));
                str6 = "text/x-ssa";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i15222222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222222222222222222.zzb(i);
                zztVar222222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222222222222222222.zzo(str3);
                zztVar222222222222222222222222222.zzp(i7);
                zztVar222222222222222222222222222.zze(this.zzab);
                zztVar222222222222222222222222222.zzf(i15222222222222222222222222222);
                zztVar222222222222222222222222222.zzr(listZzk);
                zztVar222222222222222222222222222.zzk(str4);
                zztVar222222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222222222222222222.zzO();
                return;
            case 30:
                str6 = "text/vtt";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i152222222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222222222222222.zzb(i);
                zztVar2222222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222222222222222.zzo(str3);
                zztVar2222222222222222222222222222.zzp(i7);
                zztVar2222222222222222222222222222.zze(this.zzab);
                zztVar2222222222222222222222222222.zzf(i152222222222222222222222222222);
                zztVar2222222222222222222222222222.zzr(listZzk);
                zztVar2222222222222222222222222222.zzk(str4);
                zztVar2222222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222222222222222.zzO();
                return;
            case 31:
                listZzk = zzgwm.zzj(zzi(str5));
                str6 = "application/vobsub";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i1522222222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar22222222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar22222222222222222222222222222.zzb(i);
                zztVar22222222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar22222222222222222222222222222.zzo(str3);
                zztVar22222222222222222222222222222.zzp(i7);
                zztVar22222222222222222222222222222.zze(this.zzab);
                zztVar22222222222222222222222222222.zzf(i1522222222222222222222222222222);
                zztVar22222222222222222222222222222.zzr(listZzk);
                zztVar22222222222222222222222222222.zzk(str4);
                zztVar22222222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar22222222222222222222222222222.zzO();
                return;
            case 32:
                str6 = "application/pgs";
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                listZzk = null;
                if (this.zzN != null) {
                }
                int i15222222222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar222222222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar222222222222222222222222222222.zzb(i);
                zztVar222222222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar222222222222222222222222222222.zzo(str3);
                zztVar222222222222222222222222222222.zzp(i7);
                zztVar222222222222222222222222222222.zze(this.zzab);
                zztVar222222222222222222222222222222.zzf(i15222222222222222222222222222222);
                zztVar222222222222222222222222222222.zzr(listZzk);
                zztVar222222222222222222222222222222.zzk(str4);
                zztVar222222222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar222222222222222222222222222222.zzO();
                return;
            case 33:
                byte[] bArr5 = new byte[4];
                System.arraycopy(zzi(str5), 0, bArr5, 0, 4);
                listZzj = zzgwm.zzj(bArr5);
                str6 = "application/dvbsubs";
                listZzk = listZzj;
                iZzB = -1;
                i6 = -1;
                i7 = -1;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                str2 = null;
                if (this.zzN != null) {
                }
                int i152222222222222222222222222222222 = (this.zzW ? 1 : 0) | (true == this.zzV ? 0 : 2);
                zzt zztVar2222222222222222222222222222222 = new zzt();
                if (!zzas.zza(str3)) {
                }
                if (this.zzb != null) {
                }
                zztVar2222222222222222222222222222222.zzb(i);
                zztVar2222222222222222222222222222222.zzn(true == this.zza ? "video/x-matroska" : "video/webm");
                zztVar2222222222222222222222222222222.zzo(str3);
                zztVar2222222222222222222222222222222.zzp(i7);
                zztVar2222222222222222222222222222222.zze(this.zzab);
                zztVar2222222222222222222222222222222.zzf(i152222222222222222222222222222222);
                zztVar2222222222222222222222222222222.zzr(listZzk);
                zztVar2222222222222222222222222222222.zzk(str4);
                zztVar2222222222222222222222222222222.zzs(this.zzl);
                this.zzY = zztVar2222222222222222222222222222222.zzO();
                return;
            default:
                throw zzat.zzb("Unrecognized codec identifier.", null);
        }
    }

    final /* synthetic */ void zzb() {
        this.zzX.getClass();
    }

    final /* synthetic */ int zzc() {
        return this.zzaa;
    }

    final /* synthetic */ void zzd(int i) {
        this.zzaa = i;
    }

    final /* synthetic */ void zze(String str) {
        this.zzab = str;
    }
}
