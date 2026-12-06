package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import com.google.common.net.HttpHeaders;
import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public class zzatt implements zzasx {
    protected final zzatv zza;
    private final zzats zzb;

    public zzatt(zzats zzatsVar) {
        zzatv zzatvVar = new zzatv(4096);
        this.zzb = zzatsVar;
        this.zza = zzatvVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:96:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bd  */
    @Override // com.google.android.gms.internal.ads.zzasx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzata zza(zzate zzateVar) throws Throwable {
        byte[] bArr;
        zzatn zzaszVar;
        String str;
        int iZzo;
        Map mapEmptyMap;
        zzauc zzaucVarZza;
        byte[] byteArray;
        byte[] bArrZza;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        while (true) {
            Collections.emptyList();
            zzauc zzaucVar = null;
            try {
                zzasn zzasnVarZzk = zzateVar.zzk();
                if (zzasnVarZzk == null) {
                    mapEmptyMap = Collections.emptyMap();
                } else {
                    HashMap map = new HashMap();
                    String str2 = zzasnVarZzk.zzb;
                    if (str2 != null) {
                        map.put(HttpHeaders.IF_NONE_MATCH, str2);
                    }
                    long j = zzasnVarZzk.zzd;
                    if (j > 0) {
                        map.put(HttpHeaders.IF_MODIFIED_SINCE, zzaub.zzc(j));
                    }
                    mapEmptyMap = map;
                }
                zzaucVarZza = this.zzb.zza(zzateVar, mapEmptyMap);
            } catch (IOException e) {
                e = e;
                bArr = null;
            }
            try {
                int iZza = zzaucVarZza.zza();
                List listZzb = zzaucVarZza.zzb();
                if (iZza == 304) {
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    zzasn zzasnVarZzk2 = zzateVar.zzk();
                    if (zzasnVarZzk2 == null) {
                        return new zzata(304, (byte[]) null, true, jElapsedRealtime2, listZzb);
                    }
                    TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                    if (!listZzb.isEmpty()) {
                        Iterator it = listZzb.iterator();
                        while (it.hasNext()) {
                            treeSet.add(((zzasw) it.next()).zza());
                        }
                    }
                    ArrayList arrayList = new ArrayList(listZzb);
                    List list = zzasnVarZzk2.zzh;
                    if (list != null) {
                        if (!list.isEmpty()) {
                            for (zzasw zzaswVar : zzasnVarZzk2.zzh) {
                                if (!treeSet.contains(zzaswVar.zza())) {
                                    arrayList.add(zzaswVar);
                                }
                            }
                        }
                    } else if (!zzasnVarZzk2.zzg.isEmpty()) {
                        for (Map.Entry entry : zzasnVarZzk2.zzg.entrySet()) {
                            if (!treeSet.contains(entry.getKey())) {
                                arrayList.add(new zzasw((String) entry.getKey(), (String) entry.getValue()));
                            }
                        }
                    }
                    return new zzata(304, zzasnVarZzk2.zza, true, jElapsedRealtime2, (List) arrayList);
                }
                InputStream inputStreamZzd = zzaucVarZza.zzd();
                if (inputStreamZzd != null) {
                    int iZzc = zzaucVarZza.zzc();
                    zzatv zzatvVar = this.zza;
                    zzaug zzaugVar = new zzaug(zzatvVar, iZzc);
                    try {
                        bArrZza = zzatvVar.zza(1024);
                        while (true) {
                            try {
                                int i = inputStreamZzd.read(bArrZza);
                                if (i == -1) {
                                    break;
                                }
                                zzaugVar.write(bArrZza, 0, i);
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    inputStreamZzd.close();
                                    break;
                                } catch (IOException unused) {
                                    zzatq.zza("Error occurred when closing InputStream", new Object[0]);
                                }
                                zzatvVar.zzb(bArrZza);
                                zzaugVar.close();
                                throw th;
                            }
                        }
                        byteArray = zzaugVar.toByteArray();
                        try {
                            inputStreamZzd.close();
                        } catch (IOException unused2) {
                            zzatq.zza("Error occurred when closing InputStream", new Object[0]);
                        }
                        zzatvVar.zzb(bArrZza);
                        zzaugVar.close();
                    } catch (Throwable th2) {
                        th = th2;
                        bArrZza = null;
                    }
                } else {
                    byteArray = new byte[0];
                }
                byte[] bArr2 = byteArray;
                try {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                    if (zzatq.zzb || jElapsedRealtime3 > 3000) {
                        zzatq.zzb("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", zzateVar, Long.valueOf(jElapsedRealtime3), bArr2 != null ? Integer.valueOf(bArr2.length) : "null", Integer.valueOf(iZza), Integer.valueOf(zzateVar.zzy().zzb()));
                    }
                    if (iZza < 200 || iZza > 299) {
                        throw new IOException();
                    }
                    return new zzata(iZza, bArr2, false, SystemClock.elapsedRealtime() - jElapsedRealtime, listZzb);
                } catch (IOException e2) {
                    e = e2;
                    zzaucVar = zzaucVarZza;
                    bArr = bArr2;
                    if (!(e instanceof SocketTimeoutException)) {
                        zzaszVar = new zzatm();
                        str = "socket";
                    } else {
                        if (e instanceof MalformedURLException) {
                            String strZzh = zzateVar.zzh();
                            String.valueOf(strZzh);
                            throw new RuntimeException("Bad URL ".concat(String.valueOf(strZzh)), e);
                        }
                        if (zzaucVar == null) {
                            throw new zzatb(e);
                        }
                        int iZza2 = zzaucVar.zza();
                        zzatq.zzc("Unexpected response code %d for %s", Integer.valueOf(iZza2), zzateVar.zzh());
                        if (bArr != null) {
                            zzata zzataVar = new zzata(iZza2, bArr, false, SystemClock.elapsedRealtime() - jElapsedRealtime, zzaucVar.zzb());
                            if (iZza2 != 401 && iZza2 != 403) {
                                if (iZza2 < 400 || iZza2 > 499) {
                                    throw new zzatl(zzataVar);
                                }
                                throw new zzasr(zzataVar);
                            }
                            zzaszVar = new zzasm(zzataVar);
                            str = "auth";
                        } else {
                            zzaszVar = new zzasz();
                            str = "network";
                        }
                    }
                    zzass zzassVarZzy = zzateVar.zzy();
                    iZzo = zzateVar.zzo();
                    try {
                        zzassVarZzy.zzc(zzaszVar);
                        zzateVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
                    } catch (zzatn e3) {
                        zzateVar.zzc(String.format("%s-timeout-giveup [timeout=%s]", str, Integer.valueOf(iZzo)));
                        throw e3;
                    }
                }
            } catch (IOException e4) {
                e = e4;
                bArr = null;
                zzaucVar = zzaucVarZza;
                if (!(e instanceof SocketTimeoutException)) {
                }
                zzass zzassVarZzy2 = zzateVar.zzy();
                iZzo = zzateVar.zzo();
                zzassVarZzy2.zzc(zzaszVar);
                zzateVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
            }
            zzateVar.zzc(String.format("%s-retry [timeout=%s]", str, Integer.valueOf(iZzo)));
        }
    }
}
