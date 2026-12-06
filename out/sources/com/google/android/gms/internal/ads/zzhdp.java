package com.google.android.gms.internal.ads;

import androidx.collection.SieveCacheKt;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import org.bouncycastle.asn1.cmc.BodyPartID;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzhdp implements zzhed {
    private static final Charset zza = Charset.forName("UTF-8");
    private final InputStream zzb;

    private zzhdp(InputStream inputStream) {
        this.zzb = inputStream;
    }

    public static zzhdp zza(String str) {
        return new zzhdp(new ByteArrayInputStream(str.getBytes(zza)));
    }

    private static int zzc(zzibg zzibgVar) throws IOException {
        if (!(zzibgVar instanceof zzibk)) {
            throw new IOException("invalid key id: not a JSON primitive");
        }
        if (!zzibgVar.zzg().zzc()) {
            throw new IOException("invalid key id: not a JSON number");
        }
        try {
            long jZzc = zzhlm.zzc(zzibgVar.zzg().zzh());
            if (jZzc > BodyPartID.bodyIdMax || jZzc < SieveCacheKt.NodeMetaAndPreviousMask) {
                throw new IOException("invalid key id");
            }
            return (int) jZzc;
        } catch (NumberFormatException e) {
            throw new IOException(e);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x014d  */
    @Override // com.google.android.gms.internal.ads.zzhed
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zzhsz zzb() throws IOException {
        byte b;
        int i;
        byte b2;
        zzhtm zzhtmVar;
        byte b3;
        zzhsp zzhspVar;
        String str = "status";
        String str2 = "keyData";
        try {
            try {
                InputStream inputStream = this.zzb;
                int i2 = zzheo.zza;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    InputStream inputStream2 = inputStream;
                    if (i3 == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i3);
                    inputStream = inputStream2;
                }
                zzibi zzibiVarZze = zzhlm.zzb(new String(byteArrayOutputStream.toByteArray(), zza)).zze();
                if (!zzibiVarZze.zzc("key")) {
                    throw new zzibj("invalid keyset: no key");
                }
                zzibg zzibgVarZzh = zzibiVarZze.zzh("key");
                if (!(zzibgVarZzh instanceof zzibf)) {
                    throw new zzibj("invalid keyset: key must be an array");
                }
                zzibf zzibfVarZzf = zzibgVarZzh.zzf();
                if (zzibfVarZzf.zzb() == 0) {
                    throw new zzibj("invalid keyset: key is empty");
                }
                zzhsw zzhswVarZzh = zzhsz.zzh();
                if (zzibiVarZze.zzc("primaryKeyId")) {
                    zzhswVarZzh.zza(zzc(zzibiVarZze.zzh("primaryKeyId")));
                }
                int i4 = 0;
                while (i4 < zzibfVarZzf.zzb()) {
                    zzibi zzibiVarZze2 = zzibfVarZzf.zzc(i4).zze();
                    if (!zzibiVarZze2.zzc(str2) || !zzibiVarZze2.zzc(str) || !zzibiVarZze2.zzc("keyId") || !zzibiVarZze2.zzc("outputPrefixType")) {
                        throw new zzibj("invalid key");
                    }
                    zzibg zzibgVarZzh2 = zzibiVarZze2.zzh(str2);
                    if (!(zzibgVarZzh2 instanceof zzibi)) {
                        throw new zzibj("invalid key: keyData must be an object");
                    }
                    zzhsx zzhsxVarZze = zzhsy.zze();
                    String strZzd = zzibiVarZze2.zzh(str).zzd();
                    String str3 = str;
                    int iHashCode = strZzd.hashCode();
                    String str4 = str2;
                    int i5 = i4;
                    if (iHashCode != -891611359) {
                        if (iHashCode != 478389753) {
                            b = (iHashCode == 1053567612 && strZzd.equals("DISABLED")) ? (byte) 1 : (byte) -1;
                        } else if (strZzd.equals("DESTROYED")) {
                            b = 2;
                        }
                    } else if (strZzd.equals("ENABLED")) {
                        b = 0;
                    }
                    if (b == 0) {
                        i = 3;
                    } else if (b == 1) {
                        i = 4;
                    } else {
                        if (b != 2) {
                            String.valueOf(strZzd);
                            throw new zzibj("unknown status: ".concat(String.valueOf(strZzd)));
                        }
                        i = 5;
                    }
                    zzhsxVarZze.zze(i);
                    zzhsxVarZze.zzc(zzc(zzibiVarZze2.zzh("keyId")));
                    String strZzd2 = zzibiVarZze2.zzh("outputPrefixType").zzd();
                    switch (strZzd2.hashCode()) {
                        case -2053249079:
                            b2 = !strZzd2.equals("LEGACY") ? (byte) -1 : (byte) 2;
                            break;
                        case 80904:
                            if (strZzd2.equals("RAW")) {
                                b2 = 1;
                                break;
                            }
                            break;
                        case 2575090:
                            if (strZzd2.equals("TINK")) {
                                b2 = 0;
                                break;
                            }
                            break;
                        case 1761684556:
                            if (strZzd2.equals("CRUNCHY")) {
                                b2 = 3;
                                break;
                            }
                            break;
                    }
                    if (b2 == 0) {
                        zzhtmVar = zzhtm.TINK;
                    } else if (b2 == 1) {
                        zzhtmVar = zzhtm.RAW;
                    } else if (b2 == 2) {
                        zzhtmVar = zzhtm.LEGACY;
                    } else {
                        if (b2 != 3) {
                            String.valueOf(strZzd2);
                            throw new zzibj("unknown output prefix type: ".concat(String.valueOf(strZzd2)));
                        }
                        zzhtmVar = zzhtm.CRUNCHY;
                    }
                    zzhsxVarZze.zzd(zzhtmVar);
                    zzibi zzibiVarZze3 = zzibgVarZzh2.zze();
                    if (!zzibiVarZze3.zzc("typeUrl") || !zzibiVarZze3.zzc("value") || !zzibiVarZze3.zzc("keyMaterialType")) {
                        throw new zzibj("invalid keyData");
                    }
                    byte[] bArrZza = zzhzk.zza(zzibiVarZze3.zzh("value").zzd(), 2);
                    zzhso zzhsoVarZzd = zzhsq.zzd();
                    zzhsoVarZzd.zza(zzibiVarZze3.zzh("typeUrl").zzd());
                    zzida zzidaVar = zzida.zza;
                    zzhsoVarZzd.zzb(zzida.zzt(bArrZza, 0, bArrZza.length));
                    String strZzd3 = zzibiVarZze3.zzh("keyMaterialType").zzd();
                    switch (strZzd3.hashCode()) {
                        case -1881281466:
                            b3 = !strZzd3.equals("REMOTE") ? (byte) -1 : (byte) 3;
                            break;
                        case -1609477353:
                            if (strZzd3.equals("SYMMETRIC")) {
                                b3 = 0;
                                break;
                            }
                            break;
                        case 249237018:
                            if (strZzd3.equals("ASYMMETRIC_PRIVATE")) {
                                b3 = 1;
                                break;
                            }
                            break;
                        case 1534613202:
                            if (strZzd3.equals("ASYMMETRIC_PUBLIC")) {
                                b3 = 2;
                                break;
                            }
                            break;
                    }
                    if (b3 == 0) {
                        zzhspVar = zzhsp.SYMMETRIC;
                    } else if (b3 == 1) {
                        zzhspVar = zzhsp.ASYMMETRIC_PRIVATE;
                    } else if (b3 == 2) {
                        zzhspVar = zzhsp.ASYMMETRIC_PUBLIC;
                    } else {
                        if (b3 != 3) {
                            String.valueOf(strZzd3);
                            throw new zzibj("unknown key material type: ".concat(String.valueOf(strZzd3)));
                        }
                        zzhspVar = zzhsp.REMOTE;
                    }
                    zzhsoVarZzd.zzc(zzhspVar);
                    zzhsxVarZze.zza((zzhsq) zzhsoVarZzd.zzbu());
                    zzhswVarZzh.zzb((zzhsy) zzhsxVarZze.zzbu());
                    i4 = i5 + 1;
                    str = str3;
                    str2 = str4;
                }
                return (zzhsz) zzhswVarZzh.zzbu();
            } finally {
                this.zzb.close();
            }
        } catch (zzibj | IllegalStateException e) {
            throw new IOException(e);
        }
    }
}
