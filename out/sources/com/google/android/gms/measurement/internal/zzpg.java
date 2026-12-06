package com.google.android.gms.measurement.internal;

import android.app.BroadcastOptions;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.collection.ArrayMap;
import androidx.collection.SieveCacheKt;
import com.amazon.a.a.o.b.f;
import com.applovin.sdk.AppLovinMediationProvider;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.stats.ConnectionTracker;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CollectionUtils;
import com.google.android.gms.common.wrappers.Wrappers;
import com.google.android.gms.internal.measurement.zzpr;
import com.google.android.gms.internal.measurement.zzqp;
import com.google.android.gms.internal.measurement.zzrb;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.common.net.HttpHeaders;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import com.mbridge.msdk.MBridgeConstans;
import expo.modules.interfaces.permissions.PermissionsResponse;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.GZIPInputStream;
import kotlinx.datetime.internal.DateCalculationsKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@23.0.0 */
/* JADX INFO: loaded from: classes12.dex */
public final class zzpg implements zzjg {
    private static volatile zzpg zzb;
    private List zzA;
    private long zzB;
    private final Map zzC;
    private final Map zzD;
    private final Map zzE;
    private zzlu zzG;
    private String zzH;
    private zzay zzI;
    private long zzJ;
    long zza;
    private final zzht zzc;
    private final zzgz zzd;
    private zzav zze;
    private zzhb zzf;
    private zzok zzg;
    private zzad zzh;
    private final zzpk zzi;
    private zzlp zzj;
    private zznn zzk;
    private final zzou zzl;
    private zzhk zzm;
    private final zzic zzn;
    private boolean zzp;
    private List zzq;
    private int zzs;
    private int zzt;
    private boolean zzu;
    private boolean zzv;
    private boolean zzw;
    private FileLock zzx;
    private FileChannel zzy;
    private List zzz;
    private final AtomicBoolean zzo = new AtomicBoolean(false);
    private final Deque zzr = new LinkedList();
    private final Map zzF = new HashMap();
    private final zzpo zzK = new zzpb(this);

    zzpg(zzph zzphVar, zzic zzicVar) {
        Preconditions.checkNotNull(zzphVar);
        this.zzn = zzic.zzy(zzphVar.zza, null, null);
        this.zzB = -1L;
        this.zzl = new zzou(this);
        zzpk zzpkVar = new zzpk(this);
        zzpkVar.zzax();
        this.zzi = zzpkVar;
        zzgz zzgzVar = new zzgz(this);
        zzgzVar.zzax();
        this.zzd = zzgzVar;
        zzht zzhtVar = new zzht(this);
        zzhtVar.zzax();
        this.zzc = zzhtVar;
        this.zzC = new HashMap();
        this.zzD = new HashMap();
        this.zzE = new HashMap();
        zzaW().zzj(new zzov(this, zzphVar));
    }

    public static zzpg zza(Context context) {
        Preconditions.checkNotNull(context);
        Preconditions.checkNotNull(context.getApplicationContext());
        if (zzb == null) {
            synchronized (zzpg.class) {
                if (zzb == null) {
                    zzb = new zzpg((zzph) Preconditions.checkNotNull(new zzph(context)), null);
                }
            }
        }
        return zzb;
    }

    static final void zzaA(com.google.android.gms.internal.measurement.zzhr zzhrVar, int i, String str) {
        List listZza = zzhrVar.zza();
        for (int i2 = 0; i2 < listZza.size(); i2++) {
            if ("_err".equals(((com.google.android.gms.internal.measurement.zzhw) listZza.get(i2)).zzb())) {
                return;
            }
        }
        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
        zzhvVarZzn.zzb("_err");
        zzhvVarZzn.zzf(Long.valueOf(i).longValue());
        com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn.zzbc();
        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn2 = com.google.android.gms.internal.measurement.zzhw.zzn();
        zzhvVarZzn2.zzb("_ev");
        zzhvVarZzn2.zzd(str);
        com.google.android.gms.internal.measurement.zzhw zzhwVar2 = (com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn2.zzbc();
        zzhrVar.zzf(zzhwVar);
        zzhrVar.zzf(zzhwVar2);
    }

    static final void zzaB(com.google.android.gms.internal.measurement.zzhr zzhrVar, String str) {
        List listZza = zzhrVar.zza();
        for (int i = 0; i < listZza.size(); i++) {
            if (str.equals(((com.google.android.gms.internal.measurement.zzhw) listZza.get(i)).zzb())) {
                zzhrVar.zzj(i);
                return;
            }
        }
    }

    private final int zzaC(String str, zzan zzanVar) {
        zzjk zzjkVar;
        zzji zzjiVarZzA;
        zzht zzhtVar = this.zzc;
        if (zzhtVar.zzx(str) == null) {
            zzanVar.zzc(zzjk.AD_PERSONALIZATION, zzam.FAILSAFE);
            return 1;
        }
        zzh zzhVarZzu = zzj().zzu(str);
        if (zzhVarZzu != null && zze.zzc(zzhVarZzu.zzaH()).zza() == zzji.POLICY && (zzjiVarZzA = zzhtVar.zzA(str, (zzjkVar = zzjk.AD_PERSONALIZATION))) != zzji.UNINITIALIZED) {
            zzanVar.zzc(zzjkVar, zzam.REMOTE_ENFORCED_DEFAULT);
            return zzjiVarZzA == zzji.GRANTED ? 0 : 1;
        }
        zzjk zzjkVar2 = zzjk.AD_PERSONALIZATION;
        zzanVar.zzc(zzjkVar2, zzam.REMOTE_DEFAULT);
        return zzhtVar.zzv(str, zzjkVar2) ? 0 : 1;
    }

    private final Map zzaD(com.google.android.gms.internal.measurement.zzhs zzhsVar) {
        HashMap map = new HashMap();
        zzp();
        for (Map.Entry entry : zzpk.zzH(zzhsVar, "gad_").entrySet()) {
            map.put((String) entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    private final zzay zzaE() {
        if (this.zzI == null) {
            this.zzI = new zzoy(this, this.zzn);
        }
        return this.zzI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaF, reason: merged with bridge method [inline-methods] */
    public final void zzav() {
        zzaW().zzg();
        if (this.zzr.isEmpty() || zzaE().zzc()) {
            return;
        }
        long jMax = Math.max(0L, ((long) ((Integer) zzfy.zzaB.zzb(null)).intValue()) - (zzaZ().elapsedRealtime() - this.zzJ));
        zzaV().zzk().zzb("Scheduling notify next app runnable, delay in ms", Long.valueOf(jMax));
        zzaE().zzb(jMax);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03b3 A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x03cc A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03e7 A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x04b5 A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x04f8 A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:196:0x05ab A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06c6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0715 A[Catch: all -> 0x0e15, TryCatch #1 {all -> 0x0e15, blocks: (B:3:0x0011, B:5:0x0028, B:8:0x0030, B:9:0x0044, B:12:0x005a, B:15:0x0082, B:17:0x00b7, B:20:0x00c8, B:22:0x00d2, B:228:0x06e0, B:25:0x0100, B:28:0x0112, B:30:0x0118, B:45:0x015a, B:47:0x0168, B:50:0x0188, B:52:0x018e, B:54:0x019e, B:56:0x01ac, B:58:0x01bc, B:59:0x01c9, B:60:0x01cc, B:63:0x01e2, B:74:0x0210, B:77:0x021a, B:79:0x0228, B:85:0x0278, B:80:0x0245, B:82:0x0255, B:89:0x0285, B:91:0x02b1, B:92:0x02db, B:94:0x0314, B:96:0x031a, B:119:0x03e7, B:120:0x03f3, B:123:0x0401, B:129:0x0424, B:126:0x0413, B:152:0x04ab, B:154:0x04b5, B:157:0x04c6, B:159:0x04d9, B:161:0x04e5, B:194:0x05a5, B:196:0x05ab, B:197:0x05b7, B:199:0x05bd, B:201:0x05cd, B:203:0x05d7, B:204:0x05ea, B:206:0x05f0, B:207:0x060b, B:209:0x0611, B:210:0x062f, B:211:0x063c, B:215:0x0667, B:212:0x0644, B:214:0x0654, B:216:0x0672, B:217:0x068c, B:219:0x0692, B:221:0x06a5, B:222:0x06b2, B:223:0x06b6, B:225:0x06bc, B:227:0x06cc, B:165:0x04f8, B:167:0x0504, B:170:0x0515, B:172:0x0528, B:174:0x0534, B:176:0x0542, B:178:0x0551, B:180:0x055b, B:182:0x0567, B:184:0x0571, B:187:0x057e, B:189:0x0584, B:191:0x0594, B:192:0x059f, B:133:0x0430, B:135:0x043c, B:137:0x0448, B:149:0x048d, B:141:0x0465, B:144:0x0477, B:146:0x047d, B:148:0x0487, B:99:0x0326, B:101:0x035d, B:102:0x0378, B:104:0x037e, B:106:0x038e, B:110:0x03a4, B:107:0x0398, B:113:0x03ab, B:116:0x03b3, B:117:0x03cc, B:34:0x0122, B:36:0x012f, B:38:0x013b, B:40:0x0141, B:44:0x014c, B:231:0x06f6, B:233:0x0704, B:235:0x070d, B:246:0x073d, B:236:0x0715, B:238:0x071e, B:240:0x0724, B:243:0x0730, B:245:0x0738, B:247:0x0740, B:248:0x074c, B:251:0x0754, B:253:0x0766, B:254:0x0771, B:256:0x0779, B:260:0x079f, B:262:0x07b9, B:264:0x07ce, B:266:0x07e8, B:268:0x07fd, B:269:0x080b, B:271:0x0811, B:273:0x0821, B:274:0x0828, B:276:0x0834, B:277:0x083b, B:278:0x083e, B:280:0x0880, B:282:0x0886, B:288:0x08ad, B:290:0x08b5, B:291:0x08be, B:293:0x08c4, B:294:0x08ca, B:296:0x08df, B:298:0x08ef, B:300:0x08ff, B:302:0x0907, B:303:0x090a, B:311:0x097e, B:313:0x0997, B:315:0x09ad, B:317:0x09b2, B:319:0x09b6, B:321:0x09ba, B:323:0x09c4, B:324:0x09ca, B:326:0x09ce, B:328:0x09d4, B:329:0x09e2, B:330:0x09eb, B:335:0x0a0e, B:338:0x0a14, B:283:0x0894, B:285:0x089a, B:287:0x08a0, B:267:0x07fa, B:263:0x07cb, B:257:0x077f, B:259:0x0785), top: B:478:0x0011, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:342:0x0a4a A[Catch: all -> 0x0dfd, TryCatch #4 {all -> 0x0dfd, blocks: (B:305:0x094c, B:306:0x095f, B:308:0x0965, B:398:0x0c1f, B:333:0x09f8, B:340:0x0a28, B:342:0x0a4a, B:343:0x0a52, B:345:0x0a58, B:347:0x0a68, B:354:0x0a90, B:355:0x0ab3, B:357:0x0abf, B:359:0x0ad3, B:361:0x0b14, B:365:0x0b2a, B:367:0x0b31, B:369:0x0b40, B:371:0x0b44, B:373:0x0b48, B:375:0x0b4c, B:376:0x0b58, B:377:0x0b5d, B:379:0x0b63, B:381:0x0b7d, B:382:0x0b82, B:397:0x0c1c, B:383:0x0b99, B:385:0x0b9d, B:389:0x0bc3, B:391:0x0beb, B:392:0x0bf6, B:393:0x0c06, B:395:0x0c0e, B:386:0x0baa, B:352:0x0a7c, B:399:0x0c2b, B:401:0x0c39, B:402:0x0c3f, B:403:0x0c47, B:405:0x0c4d, B:408:0x0c66, B:410:0x0c76, B:430:0x0cf3, B:411:0x0c8e, B:413:0x0c94, B:415:0x0c9c, B:417:0x0ca3, B:423:0x0cb1, B:425:0x0cb8, B:427:0x0ce4, B:429:0x0ceb, B:428:0x0ce8, B:424:0x0cb5, B:416:0x0ca0), top: B:484:0x094c }] */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0a7c A[Catch: all -> 0x0dfd, EDGE_INSN: B:539:0x0a7c->B:352:0x0a7c BREAK  A[LOOP:17: B:343:0x0a52->B:351:0x0a79], TryCatch #4 {all -> 0x0dfd, blocks: (B:305:0x094c, B:306:0x095f, B:308:0x0965, B:398:0x0c1f, B:333:0x09f8, B:340:0x0a28, B:342:0x0a4a, B:343:0x0a52, B:345:0x0a58, B:347:0x0a68, B:354:0x0a90, B:355:0x0ab3, B:357:0x0abf, B:359:0x0ad3, B:361:0x0b14, B:365:0x0b2a, B:367:0x0b31, B:369:0x0b40, B:371:0x0b44, B:373:0x0b48, B:375:0x0b4c, B:376:0x0b58, B:377:0x0b5d, B:379:0x0b63, B:381:0x0b7d, B:382:0x0b82, B:397:0x0c1c, B:383:0x0b99, B:385:0x0b9d, B:389:0x0bc3, B:391:0x0beb, B:392:0x0bf6, B:393:0x0c06, B:395:0x0c0e, B:386:0x0baa, B:352:0x0a7c, B:399:0x0c2b, B:401:0x0c39, B:402:0x0c3f, B:403:0x0c47, B:405:0x0c4d, B:408:0x0c66, B:410:0x0c76, B:430:0x0cf3, B:411:0x0c8e, B:413:0x0c94, B:415:0x0c9c, B:417:0x0ca3, B:423:0x0cb1, B:425:0x0cb8, B:427:0x0ce4, B:429:0x0ceb, B:428:0x0ce8, B:424:0x0cb5, B:416:0x0ca0), top: B:484:0x094c }] */
    /* JADX WARN: Removed duplicated region for block: B:354:0x0a90 A[Catch: all -> 0x0dfd, TryCatch #4 {all -> 0x0dfd, blocks: (B:305:0x094c, B:306:0x095f, B:308:0x0965, B:398:0x0c1f, B:333:0x09f8, B:340:0x0a28, B:342:0x0a4a, B:343:0x0a52, B:345:0x0a58, B:347:0x0a68, B:354:0x0a90, B:355:0x0ab3, B:357:0x0abf, B:359:0x0ad3, B:361:0x0b14, B:365:0x0b2a, B:367:0x0b31, B:369:0x0b40, B:371:0x0b44, B:373:0x0b48, B:375:0x0b4c, B:376:0x0b58, B:377:0x0b5d, B:379:0x0b63, B:381:0x0b7d, B:382:0x0b82, B:397:0x0c1c, B:383:0x0b99, B:385:0x0b9d, B:389:0x0bc3, B:391:0x0beb, B:392:0x0bf6, B:393:0x0c06, B:395:0x0c0e, B:386:0x0baa, B:352:0x0a7c, B:399:0x0c2b, B:401:0x0c39, B:402:0x0c3f, B:403:0x0c47, B:405:0x0c4d, B:408:0x0c66, B:410:0x0c76, B:430:0x0cf3, B:411:0x0c8e, B:413:0x0c94, B:415:0x0c9c, B:417:0x0ca3, B:423:0x0cb1, B:425:0x0cb8, B:427:0x0ce4, B:429:0x0ceb, B:428:0x0ce8, B:424:0x0cb5, B:416:0x0ca0), top: B:484:0x094c }] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0ab3 A[Catch: all -> 0x0dfd, TryCatch #4 {all -> 0x0dfd, blocks: (B:305:0x094c, B:306:0x095f, B:308:0x0965, B:398:0x0c1f, B:333:0x09f8, B:340:0x0a28, B:342:0x0a4a, B:343:0x0a52, B:345:0x0a58, B:347:0x0a68, B:354:0x0a90, B:355:0x0ab3, B:357:0x0abf, B:359:0x0ad3, B:361:0x0b14, B:365:0x0b2a, B:367:0x0b31, B:369:0x0b40, B:371:0x0b44, B:373:0x0b48, B:375:0x0b4c, B:376:0x0b58, B:377:0x0b5d, B:379:0x0b63, B:381:0x0b7d, B:382:0x0b82, B:397:0x0c1c, B:383:0x0b99, B:385:0x0b9d, B:389:0x0bc3, B:391:0x0beb, B:392:0x0bf6, B:393:0x0c06, B:395:0x0c0e, B:386:0x0baa, B:352:0x0a7c, B:399:0x0c2b, B:401:0x0c39, B:402:0x0c3f, B:403:0x0c47, B:405:0x0c4d, B:408:0x0c66, B:410:0x0c76, B:430:0x0cf3, B:411:0x0c8e, B:413:0x0c94, B:415:0x0c9c, B:417:0x0ca3, B:423:0x0cb1, B:425:0x0cb8, B:427:0x0ce4, B:429:0x0ceb, B:428:0x0ce8, B:424:0x0cb5, B:416:0x0ca0), top: B:484:0x094c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x014a  */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v19 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v62 */
    /* JADX WARN: Type inference failed for: r14v63 */
    /* JADX WARN: Type inference failed for: r14v64 */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [com.google.android.gms.internal.measurement.zzhr, com.google.android.gms.internal.measurement.zzmb] */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r19v0, types: [com.google.android.gms.internal.measurement.zzhr, com.google.android.gms.internal.measurement.zzmb] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v39 */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v11 */
    /* JADX WARN: Type inference failed for: r26v12 */
    /* JADX WARN: Type inference failed for: r26v13 */
    /* JADX WARN: Type inference failed for: r26v14 */
    /* JADX WARN: Type inference failed for: r26v15 */
    /* JADX WARN: Type inference failed for: r26v16 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r26v3 */
    /* JADX WARN: Type inference failed for: r26v4 */
    /* JADX WARN: Type inference failed for: r26v5 */
    /* JADX WARN: Type inference failed for: r26v6 */
    /* JADX WARN: Type inference failed for: r26v7 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v121 */
    /* JADX WARN: Type inference failed for: r2v123 */
    /* JADX WARN: Type inference failed for: r2v125 */
    /* JADX WARN: Type inference failed for: r2v126 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r2v3, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r2v4, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v33, types: [com.google.android.gms.internal.measurement.zzhr, com.google.android.gms.internal.measurement.zzmb] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v21, types: [com.google.android.gms.internal.measurement.zzic] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [com.google.android.gms.internal.measurement.zzic, com.google.android.gms.internal.measurement.zzmb] */
    /* JADX WARN: Type inference failed for: r6v30 */
    /* JADX WARN: Type inference failed for: r6v31 */
    /* JADX WARN: Type inference failed for: r6v32 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v6, types: [com.google.android.gms.internal.measurement.zzic] */
    /* JADX WARN: Type inference failed for: r6v7, types: [com.google.android.gms.internal.measurement.zzic] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean zzaG(String str, long j) throws Throwable {
        zzpc zzpcVar;
        List list;
        boolean z;
        ?? r2;
        int i;
        boolean z2;
        long j2;
        long j3;
        long j4;
        int iZzm;
        long j5;
        zzpc zzpcVar2;
        Boolean bool;
        ?? r16;
        SecureRandom secureRandom;
        long jZzaj;
        ?? r6;
        zzpg zzpgVar;
        boolean z3;
        int i2;
        ?? r26;
        boolean z4;
        String str2;
        ?? r262;
        zzpc zzpcVar3;
        int i3;
        ?? r14;
        ?? r162;
        int i4;
        String str3;
        int i5;
        int i6;
        int i7;
        int i8;
        zzpc zzpcVar4;
        boolean z5;
        ?? r263;
        ?? r163;
        ?? r142;
        ?? r1 = this;
        ?? r22 = "_ai";
        String str4 = FirebaseAnalytics.Event.PURCHASE;
        String str5 = "items";
        r1.zzj().zzb();
        try {
            zzpcVar = new zzpc(r1, null);
            r1.zzj().zzat(str, j, r1.zzB, zzpcVar);
            list = zzpcVar.zzc;
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            r22 = r1;
        }
        if (list == null || list.isEmpty()) {
            ?? r23 = r1;
            r23.zzj().zzc();
            z = false;
            r2 = r23;
        } else {
            ?? r62 = (com.google.android.gms.internal.measurement.zzic) zzpcVar.zza.zzcl();
            r62.zzi();
            ?? r143 = 0;
            ?? r164 = 0;
            int i9 = -1;
            int i10 = 0;
            int i11 = 0;
            boolean z6 = false;
            boolean z7 = false;
            int i12 = -1;
            ?? r24 = "_ai";
            while (true) {
                i = i11;
                boolean z8 = z6;
                z2 = z7;
                ?? r19 = r143;
                if (i10 >= zzpcVar.zzc.size()) {
                    break;
                }
                ?? r5 = (com.google.android.gms.internal.measurement.zzhr) ((com.google.android.gms.internal.measurement.zzhs) zzpcVar.zzc.get(i10)).zzcl();
                int i13 = i10;
                if (r1.zzh().zzj(zzpcVar.zza.zzA(), r5.zzk())) {
                    r1.zzaV().zze().zzc("Dropping blocked raw event. appId", zzgu.zzl(zzpcVar.zza.zzA()), r1.zzn.zzl().zza(r5.zzk()));
                    if (!r1.zzh().zzn(zzpcVar.zza.zzA()) && !r1.zzh().zzo(zzpcVar.zza.zzA()) && !"_err".equals(r5.zzk())) {
                        r1.zzt().zzN(r1.zzK, zzpcVar.zza.zzA(), 11, "_ev", r5.zzk(), 0);
                    }
                    r263 = r24;
                    str2 = str4;
                    str3 = str5;
                    i4 = i9;
                    r142 = r19;
                    i5 = i13;
                    i6 = i;
                    r163 = r164;
                } else {
                    String strZzk = r5.zzk();
                    String str6 = str5;
                    if (strZzk.equals(str4) || strZzk.equals("_iap") || strZzk.equals("ecommerce_purchase")) {
                        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                        i2 = i12;
                        zzhvVarZzn.zzb("_ct");
                        if (!z8) {
                            String strZzA = zzpcVar.zza.zzA();
                            String str7 = (r1.zzaP(strZzA, str4) && r1.zzaP(strZzA, "_iap") && r1.zzaP(strZzA, "ecommerce_purchase")) ? "new" : "returning";
                            zzhvVarZzn.zzd(str7);
                            r5.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn.zzbc());
                            z8 = true;
                        }
                    } else {
                        i2 = i12;
                    }
                    if (r5.zzk().equals(zzjm.zza(r24))) {
                        r5.zzl(r24);
                        r1.zzaV().zzk().zza("Renaming ad_impression to _ai");
                        if (Log.isLoggable(r1.zzaV().zzn(), 5)) {
                            for (int i14 = 0; i14 < r5.zzb(); i14++) {
                                if (FirebaseAnalytics.Param.AD_PLATFORM.equals(r5.zzc(i14).zzb()) && !r5.zzc(i14).zzd().isEmpty() && AppLovinMediationProvider.ADMOB.equalsIgnoreCase(r5.zzc(i14).zzd())) {
                                    r1.zzaV().zzh().zza("AdMob ad impression logged from app. Potentially duplicative.");
                                }
                            }
                        }
                    }
                    boolean zZzk = r1.zzh().zzk(zzpcVar.zza.zzA(), r5.zzk());
                    if (zZzk) {
                        r26 = r24;
                    } else {
                        r1.zzp();
                        String strZzk2 = r5.zzk();
                        Preconditions.checkNotEmpty(strZzk2);
                        ?? r264 = r24;
                        if (strZzk2.hashCode() == 95027) {
                            r26 = r264;
                            if (strZzk2.equals("_ui")) {
                            }
                            boolean z9 = z2;
                            if (z4) {
                                ArrayList arrayList = new ArrayList(r5.zza());
                                int i15 = 0;
                                int i16 = -1;
                                int i17 = -1;
                                while (true) {
                                    z2 = z9;
                                    zzpcVar3 = zzpcVar;
                                    if (i15 >= arrayList.size()) {
                                        break;
                                    }
                                    if ("value".equals(((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i15)).zzb())) {
                                        i16 = i15;
                                    } else if ("currency".equals(((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i15)).zzb())) {
                                        i17 = i15;
                                    }
                                    i15++;
                                    z9 = z2;
                                    zzpcVar = zzpcVar3;
                                }
                                if (i16 != -1) {
                                    if (((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i16)).zze() || ((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i16)).zzi()) {
                                        if (i17 != -1) {
                                            String strZzd = ((com.google.android.gms.internal.measurement.zzhw) arrayList.get(i17)).zzd();
                                            if (strZzd.length() == 3) {
                                                int iCharCount = 0;
                                                while (iCharCount < strZzd.length()) {
                                                    int iCodePointAt = strZzd.codePointAt(iCharCount);
                                                    if (Character.isLetter(iCodePointAt)) {
                                                        iCharCount += Character.charCount(iCodePointAt);
                                                    }
                                                }
                                            }
                                        }
                                        r1.zzaV().zzh().zza("Value parameter discarded. You must also supply a 3-letter ISO_4217 currency code in the currency parameter.");
                                        r5.zzj(i16);
                                        zzaB(r5, "_c");
                                        zzaA(r5, 19, "currency");
                                        break;
                                    }
                                    r1.zzaV().zzh().zza("Value must be specified with a numeric type.");
                                    r5.zzj(i16);
                                    zzaB(r5, "_c");
                                    zzaA(r5, 18, "value");
                                }
                                if ("_e".equals(r5.zzk())) {
                                    if ("_vs".equals(r5.zzk())) {
                                        r1.zzp();
                                        if (zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) r5.zzbc(), "_et") == null) {
                                            if (r19 != 0 && Math.abs(r19.zzn() - r5.zzn()) <= 1000) {
                                                com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) r19.clone();
                                                if (r1.zzaI(zzhrVar, r5)) {
                                                    int i18 = i2;
                                                    r62.zzf(i18, zzhrVar);
                                                    i12 = i18;
                                                    r14 = 0;
                                                    r162 = 0;
                                                    if (r5.zzb() != 0) {
                                                    }
                                                    i5 = i13;
                                                    zzpcVar.zzc.set(i5, (com.google.android.gms.internal.measurement.zzhs) r5.zzbc());
                                                    r62.zzg(r5);
                                                    i6 = i + 1;
                                                    r142 = r14;
                                                    r163 = r162;
                                                    r263 = r262;
                                                }
                                            }
                                            i3 = i2;
                                            i9 = i;
                                            r164 = r5;
                                        } else {
                                            i3 = i2;
                                        }
                                    } else {
                                        i3 = i2;
                                        if (r1.zzd().zzp(null, zzfy.zzbj) && (("_f".equals(r5.zzk()) || "_v".equals(r5.zzk())) && ("_f".equals(r5.zzk()) || "_v".equals(r5.zzk())))) {
                                            int i19 = 0;
                                            while (true) {
                                                if (i19 >= r5.zzb()) {
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.zzhw zzhwVarZzc = r5.zzc(i19);
                                                if ("_elt".equals(zzhwVarZzc.zzb())) {
                                                    r5.zzr(zzhwVarZzc.zzf());
                                                    r5.zzj(i19);
                                                    break;
                                                }
                                                i19++;
                                            }
                                        }
                                    }
                                    i12 = i3;
                                    r14 = r19;
                                    r162 = r164;
                                    if (r5.zzb() != 0) {
                                    }
                                    i5 = i13;
                                    zzpcVar.zzc.set(i5, (com.google.android.gms.internal.measurement.zzhs) r5.zzbc());
                                    r62.zzg(r5);
                                    i6 = i + 1;
                                    r142 = r14;
                                    r163 = r162;
                                    r263 = r262;
                                } else {
                                    r1.zzp();
                                    if (zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) r5.zzbc(), "_fr") == null) {
                                        if (r164 != 0 && Math.abs(r164.zzn() - r5.zzn()) <= 1000) {
                                            com.google.android.gms.internal.measurement.zzhr zzhrVar2 = (com.google.android.gms.internal.measurement.zzhr) r164.clone();
                                            if (r1.zzaI(r5, zzhrVar2)) {
                                                r62.zzf(i9, zzhrVar2);
                                                i12 = i2;
                                                r14 = 0;
                                                r162 = 0;
                                                if (r5.zzb() != 0) {
                                                    r1.zzp();
                                                    Bundle bundleZzE = zzpk.zzE(r5.zza());
                                                    int i20 = 0;
                                                    while (i20 < r5.zzb()) {
                                                        com.google.android.gms.internal.measurement.zzhw zzhwVarZzc2 = r5.zzc(i20);
                                                        String str8 = str6;
                                                        if (!zzhwVarZzc2.zzb().equals(str8) || zzhwVarZzc2.zzk().isEmpty()) {
                                                            i7 = i20;
                                                            i8 = i9;
                                                            zzpcVar4 = zzpcVar3;
                                                            if (!zzhwVarZzc2.zzb().equals(str8)) {
                                                                r1.zzU(r5.zzk(), (com.google.android.gms.internal.measurement.zzhv) zzhwVarZzc2.zzcl(), bundleZzE, zzpcVar4.zza.zzA());
                                                            }
                                                        } else {
                                                            zzpcVar4 = zzpcVar3;
                                                            String strZzA2 = zzpcVar4.zza.zzA();
                                                            List listZzk = zzhwVarZzc2.zzk();
                                                            Bundle[] bundleArr = new Bundle[listZzk.size()];
                                                            int i21 = 0;
                                                            while (i21 < listZzk.size()) {
                                                                com.google.android.gms.internal.measurement.zzhw zzhwVar = (com.google.android.gms.internal.measurement.zzhw) listZzk.get(i21);
                                                                r1.zzp();
                                                                Bundle bundleZzE2 = zzpk.zzE(zzhwVar.zzk());
                                                                Iterator it = zzhwVar.zzk().iterator();
                                                                while (it.hasNext()) {
                                                                    r1.zzU(r5.zzk(), (com.google.android.gms.internal.measurement.zzhv) ((com.google.android.gms.internal.measurement.zzhw) it.next()).zzcl(), bundleZzE2, strZzA2);
                                                                    i20 = i20;
                                                                    i9 = i9;
                                                                }
                                                                bundleArr[i21] = bundleZzE2;
                                                                i21++;
                                                                i20 = i20;
                                                                i9 = i9;
                                                            }
                                                            i7 = i20;
                                                            i8 = i9;
                                                            bundleZzE.putParcelableArray(str8, bundleArr);
                                                        }
                                                        i20 = i7 + 1;
                                                        str6 = str8;
                                                        zzpcVar3 = zzpcVar4;
                                                        i9 = i8;
                                                    }
                                                    i4 = i9;
                                                    str3 = str6;
                                                    zzpcVar = zzpcVar3;
                                                    r5.zzi();
                                                    zzpk zzpkVarZzp = r1.zzp();
                                                    ArrayList arrayList2 = new ArrayList();
                                                    for (String str9 : bundleZzE.keySet()) {
                                                        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn2 = com.google.android.gms.internal.measurement.zzhw.zzn();
                                                        zzhvVarZzn2.zzb(str9);
                                                        Object obj = bundleZzE.get(str9);
                                                        if (obj != null) {
                                                            zzpkVarZzp.zzd(zzhvVarZzn2, obj);
                                                            arrayList2.add((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn2.zzbc());
                                                        }
                                                    }
                                                    Iterator it2 = arrayList2.iterator();
                                                    while (it2.hasNext()) {
                                                        r5.zzf((com.google.android.gms.internal.measurement.zzhw) it2.next());
                                                    }
                                                } else {
                                                    i4 = i9;
                                                    str3 = str6;
                                                    zzpcVar = zzpcVar3;
                                                }
                                                i5 = i13;
                                                zzpcVar.zzc.set(i5, (com.google.android.gms.internal.measurement.zzhs) r5.zzbc());
                                                r62.zzg(r5);
                                                i6 = i + 1;
                                                r142 = r14;
                                                r163 = r162;
                                                r263 = r262;
                                            }
                                        }
                                        i12 = i;
                                        r14 = r5;
                                        r162 = r164;
                                        if (r5.zzb() != 0) {
                                        }
                                        i5 = i13;
                                        zzpcVar.zzc.set(i5, (com.google.android.gms.internal.measurement.zzhs) r5.zzbc());
                                        r62.zzg(r5);
                                        i6 = i + 1;
                                        r142 = r14;
                                        r163 = r162;
                                        r263 = r262;
                                    }
                                    i3 = i2;
                                    i12 = i3;
                                    r14 = r19;
                                    r162 = r164;
                                    if (r5.zzb() != 0) {
                                    }
                                    i5 = i13;
                                    zzpcVar.zzc.set(i5, (com.google.android.gms.internal.measurement.zzhs) r5.zzbc());
                                    r62.zzg(r5);
                                    i6 = i + 1;
                                    r142 = r14;
                                    r163 = r162;
                                    r263 = r262;
                                }
                            } else {
                                zzpcVar3 = zzpcVar;
                                z2 = z9;
                            }
                            if ("_e".equals(r5.zzk())) {
                            }
                        }
                        str2 = str4;
                        z4 = false;
                        r262 = r264;
                        boolean z92 = z2;
                        if (z4) {
                        }
                        if ("_e".equals(r5.zzk())) {
                        }
                    }
                    str2 = str4;
                    int i22 = 0;
                    boolean z10 = false;
                    boolean z11 = false;
                    while (true) {
                        z4 = zZzk;
                        if (i22 >= r5.zzb()) {
                            break;
                        }
                        if ("_c".equals(r5.zzc(i22).zzb())) {
                            com.google.android.gms.internal.measurement.zzhv zzhvVar = (com.google.android.gms.internal.measurement.zzhv) r5.zzc(i22).zzcl();
                            z5 = z11;
                            zzhvVar.zzf(1L);
                            r5.zzd(i22, (com.google.android.gms.internal.measurement.zzhw) zzhvVar.zzbc());
                            z10 = true;
                        } else {
                            z5 = z11;
                            if ("_r".equals(r5.zzc(i22).zzb())) {
                                com.google.android.gms.internal.measurement.zzhv zzhvVar2 = (com.google.android.gms.internal.measurement.zzhv) r5.zzc(i22).zzcl();
                                zzhvVar2.zzf(1L);
                                r5.zzd(i22, (com.google.android.gms.internal.measurement.zzhw) zzhvVar2.zzbc());
                                z11 = true;
                                z10 = z10;
                                i22++;
                                zZzk = z4;
                            }
                        }
                        z11 = z5;
                        i22++;
                        zZzk = z4;
                    }
                    boolean z12 = z11;
                    if (!z10 && z4) {
                        r1.zzaV().zzk().zzb("Marking event as conversion", r1.zzn.zzl().zza(r5.zzk()));
                        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn3 = com.google.android.gms.internal.measurement.zzhw.zzn();
                        zzhvVarZzn3.zzb("_c");
                        zzhvVarZzn3.zzf(1L);
                        r5.zzg(zzhvVarZzn3);
                    }
                    if (!z12) {
                        r1.zzaV().zzk().zzb("Marking event as real-time", r1.zzn.zzl().zza(r5.zzk()));
                        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn4 = com.google.android.gms.internal.measurement.zzhw.zzn();
                        zzhvVarZzn4.zzb("_r");
                        zzhvVarZzn4.zzf(1L);
                        r5.zzg(zzhvVarZzn4);
                    }
                    if (r1.zzj().zzw(r1.zzC(), zzpcVar.zza.zzA(), false, false, false, false, true, false, false).zze > r1.zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzo)) {
                        zzaB(r5, "_r");
                    } else {
                        z2 = true;
                    }
                    r262 = r26;
                    r262 = r26;
                    if (zzpp.zzh(r5.zzk()) && z4) {
                        r262 = r26;
                        if (r1.zzj().zzw(r1.zzC(), zzpcVar.zza.zzA(), false, false, true, false, false, false, false).zzc > r1.zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzn)) {
                            r1.zzaV().zze().zzb("Too many conversions. Not logging as conversion. appId", zzgu.zzl(zzpcVar.zza.zzA()));
                            int i23 = 0;
                            boolean z13 = false;
                            int i24 = -1;
                            com.google.android.gms.internal.measurement.zzhv zzhvVar3 = null;
                            while (i23 < r5.zzb()) {
                                com.google.android.gms.internal.measurement.zzhw zzhwVarZzc3 = r5.zzc(i23);
                                int i25 = i23;
                                if ("_c".equals(zzhwVarZzc3.zzb())) {
                                    zzhvVar3 = (com.google.android.gms.internal.measurement.zzhv) zzhwVarZzc3.zzcl();
                                    i24 = i25;
                                } else if ("_err".equals(zzhwVarZzc3.zzb())) {
                                    z13 = true;
                                }
                                i23 = i25 + 1;
                            }
                            if (z13) {
                                if (zzhvVar3 != null) {
                                    r5.zzj(i24);
                                    r262 = r26;
                                } else {
                                    zzhvVar3 = null;
                                    if (zzhvVar3 == null) {
                                    }
                                }
                            } else if (zzhvVar3 == null) {
                                com.google.android.gms.internal.measurement.zzhv zzhvVar4 = (com.google.android.gms.internal.measurement.zzhv) zzhvVar3.clone();
                                zzhvVar4.zzb("_err");
                                zzhvVar4.zzf(10L);
                                r5.zzd(i24, (com.google.android.gms.internal.measurement.zzhw) zzhvVar4.zzbc());
                                r262 = r26;
                            } else {
                                r1.zzaV().zzb().zzb("Did not find conversion parameter. appId", zzgu.zzl(zzpcVar.zza.zzA()));
                                r262 = r26;
                            }
                        }
                    }
                    boolean z922 = z2;
                    if (z4) {
                    }
                    if ("_e".equals(r5.zzk())) {
                    }
                }
                z6 = z8;
                z7 = z2;
                i10 = i5 + 1;
                str5 = str3;
                i9 = i4;
                str4 = str2;
                i11 = i6;
                r24 = r263;
                r143 = r142;
                r164 = r163;
                r22.zzj().zzd();
                throw th;
            }
            long j6 = 0;
            int i26 = i;
            long jLongValue = 0;
            int i27 = 0;
            while (i27 < i26) {
                com.google.android.gms.internal.measurement.zzhs zzhsVarZzd = r62.zzd(i27);
                if ("_e".equals(zzhsVarZzd.zzd())) {
                    r1.zzp();
                    if (zzpk.zzF(zzhsVarZzd, "_fr") != null) {
                        r62.zzj(i27);
                        i26--;
                        i27--;
                    } else {
                        r1.zzp();
                        com.google.android.gms.internal.measurement.zzhw zzhwVarZzF = zzpk.zzF(zzhsVarZzd, "_et");
                        if (zzhwVarZzF != null) {
                            Long lValueOf = zzhwVarZzF.zze() ? Long.valueOf(zzhwVarZzF.zzf()) : null;
                            if (lValueOf != null && lValueOf.longValue() > 0) {
                                jLongValue += lValueOf.longValue();
                            }
                        }
                    }
                }
                i27++;
            }
            r1.zzaH(r62, jLongValue, false);
            Iterator it3 = r62.zzb().iterator();
            while (true) {
                if (!it3.hasNext()) {
                    break;
                }
                if ("_s".equals(((com.google.android.gms.internal.measurement.zzhs) it3.next()).zzd())) {
                    r1.zzj().zzk(r62.zzK(), "_se");
                    break;
                }
            }
            if (zzpk.zzx(r62, "_sid") >= 0) {
                r1.zzaH(r62, jLongValue, true);
            } else {
                int iZzx = zzpk.zzx(r62, "_se");
                if (iZzx >= 0) {
                    r62.zzr(iZzx);
                    r1.zzaV().zzb().zzb("Session engagement user property is in the bundle without session ID. appId", zzgu.zzl(zzpcVar.zza.zzA()));
                }
            }
            String strZzA3 = zzpcVar.zza.zzA();
            r1.zzaW().zzg();
            r1.zzu();
            zzh zzhVarZzu = r1.zzj().zzu(strZzA3);
            if (zzhVarZzu == null) {
                r1.zzaV().zzb().zzb("Cannot fix consent fields without appInfo. appId", zzgu.zzl(strZzA3));
            } else {
                r1.zzI(zzhVarZzu, r62);
            }
            String strZzA4 = zzpcVar.zza.zzA();
            r1.zzaW().zzg();
            r1.zzu();
            zzh zzhVarZzu2 = r1.zzj().zzu(strZzA4);
            if (zzhVarZzu2 == null) {
                r1.zzaV().zze().zzb("Cannot populate ad_campaign_info without appInfo. appId", zzgu.zzl(strZzA4));
            } else {
                r1.zzJ(zzhVarZzu2, r62);
            }
            r62.zzv(Long.MAX_VALUE);
            r62.zzx(Long.MIN_VALUE);
            for (int i28 = 0; i28 < r62.zzc(); i28++) {
                com.google.android.gms.internal.measurement.zzhs zzhsVarZzd2 = r62.zzd(i28);
                if (zzhsVarZzd2.zzf() < r62.zzu()) {
                    r62.zzv(zzhsVarZzd2.zzf());
                }
                if (zzhsVarZzd2.zzf() > r62.zzw()) {
                    r62.zzx(zzhsVarZzd2.zzf());
                }
            }
            r62.zzak();
            zzjl zzjlVar = zzjl.zza;
            zzjl zzjlVarZzs = r1.zzB(zzpcVar.zza.zzA()).zzs(zzjl.zzf(zzpcVar.zza.zzaf(), 100));
            zzjl zzjlVarZzad = r1.zzj().zzad(zzpcVar.zza.zzA());
            r1.zzj().zzac(zzpcVar.zza.zzA(), zzjlVarZzs);
            zzjk zzjkVar = zzjk.ANALYTICS_STORAGE;
            if (!zzjlVarZzs.zzo(zzjkVar) && zzjlVarZzad.zzo(zzjkVar)) {
                r1.zzj().zzi(zzpcVar.zza.zzA());
            } else if (zzjlVarZzs.zzo(zzjkVar) && !zzjlVarZzad.zzo(zzjkVar)) {
                r1.zzj().zzj(zzpcVar.zza.zzA());
            }
            zzjk zzjkVar2 = zzjk.AD_STORAGE;
            if (!zzjlVarZzs.zzo(zzjkVar2)) {
                r62.zzR();
                r62.zzU();
                r62.zzan();
            }
            if (!zzjlVarZzs.zzo(zzjkVar)) {
                r62.zzX();
                r62.zzav();
            }
            zzqp.zza();
            if (r1.zzd().zzp(zzpcVar.zza.zzA(), zzfy.zzaP) && r1.zzt().zzX(zzpcVar.zza.zzA()) && r1.zzB(zzpcVar.zza.zzA()).zzo(zzjkVar2) && zzpcVar.zza.zzak()) {
                r1.zzT(r62, zzpcVar);
            }
            r62.zzag();
            r62.zzaf(r1.zzm().zzb(r62.zzK(), r62.zzb(), r62.zzk(), Long.valueOf(r62.zzu()), Long.valueOf(r62.zzw()), !zzjlVarZzs.zzo(zzjkVar)));
            if (r1.zzd().zzD(zzpcVar.zza.zzA())) {
                try {
                    HashMap map = new HashMap();
                    ArrayList arrayList3 = new ArrayList();
                    SecureRandom secureRandomZzf = r1.zzt().zzf();
                    int i29 = 0;
                    r1 = r1;
                    ?? r63 = r62;
                    while (i29 < r63.zzc()) {
                        com.google.android.gms.internal.measurement.zzhr zzhrVar3 = (com.google.android.gms.internal.measurement.zzhr) r63.zzd(i29).zzcl();
                        if (zzhrVar3.zzk().equals("_ep")) {
                            r1.zzp();
                            String str10 = (String) zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc(), "_en");
                            zzbc zzbcVarZzf = (zzbc) map.get(str10);
                            if (zzbcVarZzf == null && (zzbcVarZzf = r1.zzj().zzf(zzpcVar.zza.zzA(), (String) Preconditions.checkNotNull(str10))) != null) {
                                map.put(str10, zzbcVarZzf);
                            }
                            if (zzbcVarZzf != null && zzbcVarZzf.zzi == null) {
                                Long l = zzbcVarZzf.zzj;
                                if (l != null && l.longValue() > 1) {
                                    r1.zzp();
                                    zzpk.zzC(zzhrVar3, "_sr", l);
                                }
                                Boolean bool2 = zzbcVarZzf.zzk;
                                if (bool2 != null && bool2.booleanValue()) {
                                    r1.zzp();
                                    zzpk.zzC(zzhrVar3, "_efs", 1L);
                                }
                                arrayList3.add((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc());
                            }
                            r63.zzf(i29, zzhrVar3);
                            j4 = j6;
                        } else {
                            zzht zzhtVarZzh = r1.zzh();
                            String strZzA5 = zzpcVar.zza.zzA();
                            String strZza = zzhtVarZzh.zza(strZzA5, "measurement.account.time_zone_offset_minutes");
                            if (TextUtils.isEmpty(strZza)) {
                                j3 = j6;
                                j4 = j6;
                                long jZzaj2 = r1.zzt().zzaj(zzhrVar3.zzn(), j3);
                                com.google.android.gms.internal.measurement.zzhs zzhsVar = (com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc();
                                Long l2 = 1L;
                                if (TextUtils.isEmpty("_dbg")) {
                                }
                            } else {
                                try {
                                    j3 = Long.parseLong(strZza);
                                } catch (NumberFormatException e) {
                                    zzhtVarZzh.zzu.zzaV().zze().zzc("Unable to parse timezone offset. appId", zzgu.zzl(strZzA5), e);
                                    j3 = j6;
                                }
                                j4 = j6;
                                long jZzaj22 = r1.zzt().zzaj(zzhrVar3.zzn(), j3);
                                com.google.android.gms.internal.measurement.zzhs zzhsVar2 = (com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc();
                                Long l22 = 1L;
                                if (TextUtils.isEmpty("_dbg")) {
                                    Iterator it4 = zzhsVar2.zza().iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        com.google.android.gms.internal.measurement.zzhw zzhwVar2 = (com.google.android.gms.internal.measurement.zzhw) it4.next();
                                        if ("_dbg".equals(zzhwVar2.zzb())) {
                                            if (l22.equals(Long.valueOf(zzhwVar2.zzf()))) {
                                                iZzm = 1;
                                            }
                                        }
                                    }
                                    iZzm = zzh().zzm(zzpcVar.zza.zzA(), zzhrVar3.zzk());
                                    if (iZzm > 0) {
                                        zzaV().zze().zzc("Sample rate must be positive. event, rate", zzhrVar3.zzk(), Integer.valueOf(iZzm));
                                        arrayList3.add((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc());
                                        r63.zzf(i29, zzhrVar3);
                                    } else {
                                        zzbc zzbcVarZzc = (zzbc) map.get(zzhrVar3.zzk());
                                        if (zzbcVarZzc == null && (zzbcVarZzc = zzj().zzf(zzpcVar.zza.zzA(), zzhrVar3.zzk())) == null) {
                                            j5 = j3;
                                            zzaV().zze().zzc("Event being bundled has no eventAggregate. appId, eventName", zzpcVar.zza.zzA(), zzhrVar3.zzk());
                                            zzbcVarZzc = new zzbc(zzpcVar.zza.zzA(), zzhrVar3.zzk(), 1L, 1L, 1L, zzhrVar3.zzn(), 0L, null, null, null, null);
                                        } else {
                                            j5 = j3;
                                        }
                                        zzp();
                                        Long l3 = (Long) zzpk.zzI((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc(), "_eid");
                                        Boolean boolValueOf = Boolean.valueOf(l3 != null);
                                        if (iZzm == 1) {
                                            arrayList3.add((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc());
                                            if (boolValueOf.booleanValue() && (zzbcVarZzc.zzi != null || zzbcVarZzc.zzj != null || zzbcVarZzc.zzk != null)) {
                                                map.put(zzhrVar3.zzk(), zzbcVarZzc.zzc(null, null, null));
                                            }
                                            r63.zzf(i29, zzhrVar3);
                                        } else {
                                            if (secureRandomZzf.nextInt(iZzm) == 0) {
                                                zzp();
                                                Long lValueOf2 = Long.valueOf(iZzm);
                                                zzpk.zzC(zzhrVar3, "_sr", lValueOf2);
                                                arrayList3.add((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc());
                                                if (boolValueOf.booleanValue()) {
                                                    zzbcVarZzc = zzbcVarZzc.zzc(null, lValueOf2, null);
                                                }
                                                map.put(zzhrVar3.zzk(), zzbcVarZzc.zzb(zzhrVar3.zzn(), jZzaj22));
                                                secureRandom = secureRandomZzf;
                                                zzpcVar2 = zzpcVar;
                                                r63 = r63;
                                            } else {
                                                Long l4 = zzbcVarZzc.zzh;
                                                if (l4 != null) {
                                                    r16 = r63;
                                                    secureRandom = secureRandomZzf;
                                                    zzpcVar2 = zzpcVar;
                                                    jZzaj = l4.longValue();
                                                    bool = boolValueOf;
                                                } else {
                                                    zzpcVar2 = zzpcVar;
                                                    bool = boolValueOf;
                                                    r16 = r63;
                                                    secureRandom = secureRandomZzf;
                                                    jZzaj = zzt().zzaj(zzhrVar3.zzp(), j5);
                                                }
                                                if (jZzaj != jZzaj22) {
                                                    zzp();
                                                    zzpk.zzC(zzhrVar3, "_efs", 1L);
                                                    zzp();
                                                    Long lValueOf3 = Long.valueOf(iZzm);
                                                    zzpk.zzC(zzhrVar3, "_sr", lValueOf3);
                                                    arrayList3.add((com.google.android.gms.internal.measurement.zzhs) zzhrVar3.zzbc());
                                                    if (bool.booleanValue()) {
                                                        zzbcVarZzc = zzbcVarZzc.zzc(null, lValueOf3, true);
                                                    }
                                                    map.put(zzhrVar3.zzk(), zzbcVarZzc.zzb(zzhrVar3.zzn(), jZzaj22));
                                                } else if (bool.booleanValue()) {
                                                    map.put(zzhrVar3.zzk(), zzbcVarZzc.zzc(l3, null, null));
                                                }
                                                r63 = r16;
                                            }
                                            r63.zzf(i29, zzhrVar3);
                                        }
                                    }
                                } else {
                                    iZzm = zzh().zzm(zzpcVar.zza.zzA(), zzhrVar3.zzk());
                                    if (iZzm > 0) {
                                    }
                                }
                            }
                            i29++;
                            r1 = this;
                            j6 = j4;
                            secureRandomZzf = secureRandom;
                            zzpcVar = zzpcVar2;
                            r63 = r63;
                        }
                        secureRandom = secureRandomZzf;
                        zzpcVar2 = zzpcVar;
                        i29++;
                        r1 = this;
                        j6 = j4;
                        secureRandomZzf = secureRandom;
                        zzpcVar = zzpcVar2;
                        r63 = r63;
                    }
                    j2 = j6;
                    zzpc zzpcVar5 = zzpcVar;
                    if (arrayList3.size() < r63.zzc()) {
                        r63.zzi();
                        r63.zzh(arrayList3);
                    }
                    Iterator it5 = map.entrySet().iterator();
                    while (it5.hasNext()) {
                        zzj().zzh((zzbc) ((Map.Entry) it5.next()).getValue());
                    }
                    zzpcVar = zzpcVar5;
                    r6 = r63;
                } catch (Throwable th3) {
                    th = th3;
                    r22 = this;
                }
            } else {
                j2 = 0;
                r6 = r62;
            }
            String strZzA6 = zzpcVar.zza.zzA();
            zzh zzhVarZzu3 = zzj().zzu(strZzA6);
            if (zzhVarZzu3 == null) {
                zzaV().zzb().zzb("Bundling raw events w/o app info. appId", zzgu.zzl(zzpcVar.zza.zzA()));
            } else if (r6.zzc() > 0) {
                long jZzp = zzhVarZzu3.zzp();
                if (jZzp != j2) {
                    r6.zzA(jZzp);
                } else {
                    r6.zzB();
                }
                long jZzn = zzhVarZzu3.zzn();
                if (jZzn != j2) {
                    jZzp = jZzn;
                }
                if (jZzp != j2) {
                    r6.zzy(jZzp);
                } else {
                    r6.zzz();
                }
                zzhVarZzu3.zzM(r6.zzc());
                r6.zzaJ((int) zzhVarZzu3.zzaF());
                r6.zzZ((int) zzhVarZzu3.zzG());
                zzhVarZzu3.zzo(r6.zzu());
                zzhVarZzu3.zzq(r6.zzw());
                String strZzaa = zzhVarZzu3.zzaa();
                if (strZzaa != null) {
                    r6.zzaa(strZzaa);
                } else {
                    r6.zzab();
                }
                zzj().zzv(zzhVarZzu3, false, false);
            }
            if (r6.zzc() > 0) {
                zzpg zzpgVar2 = this;
                zzpgVar2.zzn.zzaU();
                com.google.android.gms.internal.measurement.zzgl zzglVarZzb = zzpgVar2.zzh().zzb(zzpcVar.zza.zzA());
                if (zzglVarZzb != null && zzglVarZzb.zza()) {
                    r6.zzal(zzglVarZzb.zzb());
                } else if (zzpcVar.zza.zzP().isEmpty()) {
                    r6.zzal(-1L);
                } else {
                    zzpgVar2.zzaV().zze().zzb("Did not find measurement config or missing version info. appId", zzgu.zzl(zzpcVar.zza.zzA()));
                }
                zzpgVar2.zzj().zzz((com.google.android.gms.internal.measurement.zzid) r6.zzbc(), z2);
                zzpgVar = zzpgVar2;
            } else {
                zzpgVar = this;
            }
            zzav zzavVarZzj = zzpgVar.zzj();
            List list2 = zzpcVar.zzb;
            Preconditions.checkNotNull(list2);
            zzavVarZzj.zzg();
            zzavVarZzj.zzaw();
            StringBuilder sb = new StringBuilder("rowid in (");
            for (int i30 = 0; i30 < list2.size(); i30++) {
                if (i30 != 0) {
                    sb.append(f.f4369a);
                }
                sb.append(((Long) list2.get(i30)).longValue());
            }
            sb.append(")");
            int iDelete = zzavVarZzj.zze().delete("raw_events", sb.toString(), null);
            if (iDelete != list2.size()) {
                zzavVarZzj.zzu.zzaV().zzb().zzc("Deleted fewer rows from raw events table than expected", Integer.valueOf(iDelete), Integer.valueOf(list2.size()));
            }
            zzav zzavVarZzj2 = zzpgVar.zzj();
            SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj2.zze();
            try {
                String[] strArr = new String[2];
                strArr[0] = strZzA6;
                z3 = true;
                try {
                    strArr[1] = strZzA6;
                    sQLiteDatabaseZze.execSQL("delete from raw_events_metadata where app_id=? and metadata_fingerprint not in (select distinct metadata_fingerprint from raw_events where app_id=?)", strArr);
                } catch (SQLiteException e2) {
                    e = e2;
                    zzavVarZzj2.zzu.zzaV().zzb().zzc("Failed to remove unused event metadata. appId", zzgu.zzl(strZzA6), e);
                }
            } catch (SQLiteException e3) {
                e = e3;
                z3 = true;
            }
            zzpgVar.zzj().zzc();
            z = z3;
            r2 = zzpgVar;
        }
        r2.zzj().zzd();
        return z;
    }

    private final void zzaH(com.google.android.gms.internal.measurement.zzic zzicVar, long j, boolean z) {
        Object obj;
        String str = true != z ? "_lte" : "_se";
        zzpn zzpnVarZzm = zzj().zzm(zzicVar.zzK(), str);
        zzpn zzpnVar = (zzpnVarZzm == null || (obj = zzpnVarZzm.zze) == null) ? new zzpn(zzicVar.zzK(), "auto", str, zzaZ().currentTimeMillis(), Long.valueOf(j)) : new zzpn(zzicVar.zzK(), "auto", str, zzaZ().currentTimeMillis(), Long.valueOf(((Long) obj).longValue() + j));
        com.google.android.gms.internal.measurement.zzit zzitVarZzm = com.google.android.gms.internal.measurement.zziu.zzm();
        zzitVarZzm.zzb(str);
        zzitVarZzm.zza(zzaZ().currentTimeMillis());
        Object obj2 = zzpnVar.zze;
        zzitVarZzm.zze(((Long) obj2).longValue());
        com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) zzitVarZzm.zzbc();
        int iZzx = zzpk.zzx(zzicVar, str);
        if (iZzx >= 0) {
            zzicVar.zzn(iZzx, zziuVar);
        } else {
            zzicVar.zzo(zziuVar);
        }
        if (j > 0) {
            zzj().zzl(zzpnVar);
            zzaV().zzk().zzc("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", obj2);
        }
    }

    private final boolean zzaI(com.google.android.gms.internal.measurement.zzhr zzhrVar, com.google.android.gms.internal.measurement.zzhr zzhrVar2) {
        Preconditions.checkArgument("_e".equals(zzhrVar.zzk()));
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzhwVarZzF = zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbc(), "_sc");
        String strZzd = zzhwVarZzF == null ? null : zzhwVarZzF.zzd();
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzhwVarZzF2 = zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) zzhrVar2.zzbc(), "_pc");
        String strZzd2 = zzhwVarZzF2 != null ? zzhwVarZzF2.zzd() : null;
        if (strZzd2 == null || !strZzd2.equals(strZzd)) {
            return false;
        }
        Preconditions.checkArgument("_e".equals(zzhrVar.zzk()));
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzhwVarZzF3 = zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbc(), "_et");
        if (zzhwVarZzF3 == null || !zzhwVarZzF3.zze() || zzhwVarZzF3.zzf() <= 0) {
            return true;
        }
        long jZzf = zzhwVarZzF3.zzf();
        zzp();
        com.google.android.gms.internal.measurement.zzhw zzhwVarZzF4 = zzpk.zzF((com.google.android.gms.internal.measurement.zzhs) zzhrVar2.zzbc(), "_et");
        if (zzhwVarZzF4 != null && zzhwVarZzF4.zzf() > 0) {
            jZzf += zzhwVarZzF4.zzf();
        }
        zzp();
        zzpk.zzC(zzhrVar2, "_et", Long.valueOf(jZzf));
        zzp();
        zzpk.zzC(zzhrVar, "_fr", 1L);
        return true;
    }

    private final boolean zzaJ() {
        zzaW().zzg();
        zzu();
        return zzj().zzP() || !TextUtils.isEmpty(zzj().zzF());
    }

    private static String zzaK(Map map, String str) {
        if (map == null) {
            return null;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (str.equalsIgnoreCase((String) entry.getKey())) {
                if (((List) entry.getValue()).isEmpty()) {
                    return null;
                }
                return (String) ((List) entry.getValue()).get(0);
            }
        }
        return null;
    }

    private final void zzaL() {
        long jMax;
        long jMax2;
        zzaW().zzg();
        zzu();
        if (this.zza > 0) {
            long jAbs = 3600000 - Math.abs(zzaZ().elapsedRealtime() - this.zza);
            if (jAbs > 0) {
                zzaV().zzk().zzb("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(jAbs));
                zzk().zzb();
                zzl().zzd();
                return;
            }
            this.zza = 0L;
        }
        if (!this.zzn.zzH() || !zzaJ()) {
            zzaV().zzk().zza("Nothing to upload or uploading impossible");
            zzk().zzb();
            zzl().zzd();
            return;
        }
        long jCurrentTimeMillis = zzaZ().currentTimeMillis();
        zzd();
        long jMax3 = Math.max(0L, ((Long) zzfy.zzO.zzb(null)).longValue());
        boolean z = true;
        if (!zzj().zzR() && !zzj().zzG()) {
            z = false;
        }
        if (z) {
            String strZzA = zzd().zzA();
            if (TextUtils.isEmpty(strZzA) || ".none.".equals(strZzA)) {
                zzd();
                jMax = Math.max(0L, ((Long) zzfy.zzI.zzb(null)).longValue());
            } else {
                zzd();
                jMax = Math.max(0L, ((Long) zzfy.zzJ.zzb(null)).longValue());
            }
        } else {
            zzd();
            jMax = Math.max(0L, ((Long) zzfy.zzH.zzb(null)).longValue());
        }
        long jZza = this.zzk.zzd.zza();
        long jZza2 = this.zzk.zze.zza();
        long j = 0;
        boolean z2 = z;
        long jMax4 = Math.max(zzj().zzM(), zzj().zzO());
        if (jMax4 == 0) {
            jMax2 = 0;
        } else {
            long jAbs2 = jCurrentTimeMillis - Math.abs(jMax4 - jCurrentTimeMillis);
            long jAbs3 = jCurrentTimeMillis - Math.abs(jZza - jCurrentTimeMillis);
            long jAbs4 = jCurrentTimeMillis - Math.abs(jZza2 - jCurrentTimeMillis);
            jMax2 = jMax3 + jAbs2;
            long jMax5 = Math.max(jAbs3, jAbs4);
            if (z2 && jMax5 > 0) {
                jMax2 = Math.min(jAbs2, jMax5) + jMax;
            }
            if (!zzp().zzs(jMax5, jMax)) {
                jMax2 = jMax5 + jMax;
            }
            if (jAbs4 != 0 && jAbs4 >= jAbs2) {
                int i = 0;
                while (true) {
                    zzd();
                    if (i >= Math.min(20, Math.max(0, ((Integer) zzfy.zzQ.zzb(null)).intValue()))) {
                        jMax2 = 0;
                        break;
                    }
                    zzd();
                    jMax2 += Math.max(j, ((Long) zzfy.zzP.zzb(null)).longValue()) * (1 << i);
                    if (jMax2 > jAbs4) {
                        break;
                    }
                    i++;
                    j = 0;
                }
            }
            j = 0;
        }
        if (jMax2 == j) {
            zzaV().zzk().zza("Next upload time is 0");
            zzk().zzb();
            zzl().zzd();
            return;
        }
        if (!zzi().zzb()) {
            zzaV().zzk().zza("No network");
            zzk().zza();
            zzl().zzd();
            return;
        }
        long jZza3 = this.zzk.zzc.zza();
        zzd();
        long jMax6 = Math.max(0L, ((Long) zzfy.zzF.zzb(null)).longValue());
        if (!zzp().zzs(jZza3, jMax6)) {
            jMax2 = Math.max(jMax2, jZza3 + jMax6);
        }
        zzk().zzb();
        long jCurrentTimeMillis2 = jMax2 - zzaZ().currentTimeMillis();
        if (jCurrentTimeMillis2 <= 0) {
            zzd();
            jCurrentTimeMillis2 = Math.max(0L, ((Long) zzfy.zzK.zzb(null)).longValue());
            this.zzk.zzd.zzb(zzaZ().currentTimeMillis());
        }
        zzaV().zzk().zzb("Upload scheduled in approximately ms", Long.valueOf(jCurrentTimeMillis2));
        zzl().zzc(jCurrentTimeMillis2);
    }

    private final void zzaM() {
        zzaW().zzg();
        if (this.zzu || this.zzv || this.zzw) {
            zzaV().zzk().zzd("Not stopping services. fetch, network, upload", Boolean.valueOf(this.zzu), Boolean.valueOf(this.zzv), Boolean.valueOf(this.zzw));
            return;
        }
        zzaV().zzk().zza("Stopping uploading service(s)");
        List list = this.zzq;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) Preconditions.checkNotNull(this.zzq)).clear();
    }

    private final Boolean zzaN(zzh zzhVar) {
        try {
            if (zzhVar.zzt() != SieveCacheKt.NodeMetaAndPreviousMask) {
                if (zzhVar.zzt() == Wrappers.packageManager(this.zzn.zzaY()).getPackageInfo(zzhVar.zzc(), 0).versionCode) {
                    return true;
                }
            } else {
                String str = Wrappers.packageManager(this.zzn.zzaY()).getPackageInfo(zzhVar.zzc(), 0).versionName;
                String strZzr = zzhVar.zzr();
                if (strZzr != null && strZzr.equals(str)) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final zzr zzaO(String str) {
        zzh zzhVarZzu = zzj().zzu(str);
        if (zzhVarZzu == null || TextUtils.isEmpty(zzhVarZzu.zzr())) {
            zzaV().zzj().zzb("No app data available; dropping", str);
            return null;
        }
        Boolean boolZzaN = zzaN(zzhVarZzu);
        if (boolZzaN == null || boolZzaN.booleanValue()) {
            return new zzr(str, zzhVarZzu.zzf(), zzhVarZzu.zzr(), zzhVarZzu.zzt(), zzhVarZzu.zzv(), zzhVarZzu.zzx(), zzhVarZzu.zzz(), (String) null, zzhVarZzu.zzD(), false, zzhVarZzu.zzl(), 0L, 0, zzhVarZzu.zzac(), false, zzhVarZzu.zzae(), zzhVarZzu.zzB(), zzhVarZzu.zzag(), zzB(str).zzl(), "", (String) null, zzhVarZzu.zzai(), zzhVarZzu.zzak(), zzB(str).zzb(), zzx(str).zze(), zzhVarZzu.zzao(), zzhVarZzu.zzaw(), zzhVarZzu.zzay(), zzhVarZzu.zzaH(), 0L, zzhVarZzu.zzaL());
        }
        zzaV().zzb().zzb("App version does not match; dropping. appId", zzgu.zzl(str));
        return null;
    }

    private final boolean zzaP(String str, String str2) {
        zzbc zzbcVarZzf = zzj().zzf(str, str2);
        return zzbcVarZzf == null || zzbcVarZzf.zzc < 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzaQ(Context context, Intent intent) {
        if (Build.VERSION.SDK_INT < 34) {
            context.sendBroadcast(intent);
        } else {
            context.sendBroadcast(intent, null, BroadcastOptions.makeBasic().setShareIdentityEnabled(true).toBundle());
        }
    }

    private static final boolean zzaR(zzr zzrVar) {
        return !TextUtils.isEmpty(zzrVar.zzb);
    }

    private static final zzos zzaS(zzos zzosVar) {
        if (zzosVar == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (zzosVar.zzav()) {
            return zzosVar;
        }
        String strValueOf = String.valueOf(zzosVar.getClass());
        String.valueOf(strValueOf);
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(strValueOf)));
    }

    private static final Boolean zzaT(zzr zzrVar) {
        Boolean bool = zzrVar.zzp;
        String str = zzrVar.zzC;
        if (!TextUtils.isEmpty(str)) {
            zzji zzjiVarZza = zze.zzc(str).zza();
            zzji zzjiVar = zzji.UNINITIALIZED;
            int iOrdinal = zzjiVarZza.ordinal();
            if (iOrdinal == 0 || iOrdinal == 1) {
                return null;
            }
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal == 3) {
                return false;
            }
        }
        return bool;
    }

    final void zzA(String str, zzjl zzjlVar) {
        zzaW().zzg();
        zzu();
        this.zzC.put(str, zzjlVar);
        zzj().zzZ(str, zzjlVar);
    }

    final zzjl zzB(String str) {
        zzjl zzjlVar = zzjl.zza;
        zzaW().zzg();
        zzu();
        zzjl zzjlVarZzX = (zzjl) this.zzC.get(str);
        if (zzjlVarZzX == null) {
            zzjlVarZzX = zzj().zzX(str);
            if (zzjlVarZzX == null) {
                zzjlVarZzX = zzjl.zza;
            }
            zzA(str, zzjlVarZzX);
        }
        return zzjlVarZzX;
    }

    final long zzC() {
        long jCurrentTimeMillis = zzaZ().currentTimeMillis();
        zznn zznnVar = this.zzk;
        zznnVar.zzaw();
        zznnVar.zzg();
        zzhe zzheVar = zznnVar.zzf;
        long jZza = zzheVar.zza();
        if (jZza == 0) {
            jZza = ((long) zznnVar.zzu.zzk().zzf().nextInt(DateCalculationsKt.MILLIS_PER_DAY)) + 1;
            zzheVar.zzb(jZza);
        }
        return ((((jCurrentTimeMillis + jZza) / 1000) / 60) / 60) / 24;
    }

    final void zzD(zzbg zzbgVar, String str) {
        zzh zzhVarZzu = zzj().zzu(str);
        if (zzhVarZzu == null || TextUtils.isEmpty(zzhVarZzu.zzr())) {
            zzaV().zzj().zzb("No app data available; dropping event", str);
            return;
        }
        Boolean boolZzaN = zzaN(zzhVarZzu);
        if (boolZzaN == null) {
            if (!"_ui".equals(zzbgVar.zza)) {
                zzaV().zze().zzb("Could not find package. appId", zzgu.zzl(str));
            }
        } else if (!boolZzaN.booleanValue()) {
            zzaV().zzb().zzb("App version does not match; dropping event. appId", zzgu.zzl(str));
            return;
        }
        zzE(zzbgVar, new zzr(str, zzhVarZzu.zzf(), zzhVarZzu.zzr(), zzhVarZzu.zzt(), zzhVarZzu.zzv(), zzhVarZzu.zzx(), zzhVarZzu.zzz(), (String) null, zzhVarZzu.zzD(), false, zzhVarZzu.zzl(), 0L, 0, zzhVarZzu.zzac(), false, zzhVarZzu.zzae(), zzhVarZzu.zzB(), zzhVarZzu.zzag(), zzB(str).zzl(), "", (String) null, zzhVarZzu.zzai(), zzhVarZzu.zzak(), zzB(str).zzb(), zzx(str).zze(), zzhVarZzu.zzao(), zzhVarZzu.zzaw(), zzhVarZzu.zzay(), zzhVarZzu.zzaH(), 0L, zzhVarZzu.zzaL()));
    }

    final void zzE(zzbg zzbgVar, zzr zzrVar) {
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzgv zzgvVarZza = zzgv.zza(zzbgVar);
        zzt().zzI(zzgvVarZza.zzd, zzj().zzU(str));
        zzt().zzG(zzgvVarZza, zzd().zzd(str));
        zzbg zzbgVarZzb = zzgvVarZza.zzb();
        if (!zzd().zzp(null, zzfy.zzbf) && Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(zzbgVarZzb.zza)) {
            zzbe zzbeVar = zzbgVarZzb.zzb;
            if ("referrer API v2".equals(zzbeVar.zzd("_cis"))) {
                String strZzd = zzbeVar.zzd("gclid");
                if (!TextUtils.isEmpty(strZzd)) {
                    zzac(new zzpl("_lgclid", zzbgVarZzb.zzd, strZzd, "auto"), zzrVar);
                }
            }
        }
        zzF(zzbgVarZzb, zzrVar);
    }

    final void zzF(zzbg zzbgVar, zzr zzrVar) {
        zzbg zzbgVar2;
        List<zzah> listZzt;
        List<zzah> listZzt2;
        List<zzah> listZzt3;
        String str;
        Preconditions.checkNotNull(zzrVar);
        String str2 = zzrVar.zza;
        Preconditions.checkNotEmpty(str2);
        zzaW().zzg();
        zzu();
        long j = zzbgVar.zzd;
        zzgv zzgvVarZza = zzgv.zza(zzbgVar);
        zzaW().zzg();
        boolean z = false;
        zzpp.zzav((this.zzG == null || (str = this.zzH) == null || !str.equals(str2)) ? null : this.zzG, zzgvVarZza.zzd, false);
        zzbg zzbgVarZzb = zzgvVarZza.zzb();
        zzp();
        if (zzpk.zzD(zzbgVarZzb, zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            List list = zzrVar.zzr;
            if (list != null) {
                String str3 = zzbgVarZzb.zza;
                if (!list.contains(str3)) {
                    zzaV().zzj().zzd("Dropping non-safelisted event. appId, event name, origin", str2, zzbgVarZzb.zza, zzbgVarZzb.zzc);
                    return;
                } else {
                    Bundle bundleZzf = zzbgVarZzb.zzb.zzf();
                    bundleZzf.putLong("ga_safelisted", 1L);
                    zzbgVar2 = new zzbg(str3, new zzbe(bundleZzf), zzbgVarZzb.zzc, zzbgVarZzb.zzd);
                }
            } else {
                zzbgVar2 = zzbgVarZzb;
            }
            zzj().zzb();
            try {
                String str4 = zzbgVar2.zza;
                if ("_s".equals(str4) && !zzj().zzQ(str2, "_s") && zzbgVar2.zzb.zzb("_sid").longValue() != 0) {
                    if (zzj().zzQ(str2, "_f") || zzj().zzQ(str2, "_v")) {
                        zzj().zzW(str2, null, "_sid", zzG(str2, zzbgVar2));
                    } else {
                        zzj().zzW(str2, Long.valueOf(zzaZ().currentTimeMillis() - 15000), "_sid", zzG(str2, zzbgVar2));
                    }
                }
                zzav zzavVarZzj = zzj();
                Preconditions.checkNotEmpty(str2);
                zzavVarZzj.zzg();
                zzavVarZzj.zzaw();
                char c = 2;
                boolean z2 = true;
                if (j < 0) {
                    zzavVarZzj.zzu.zzaV().zze().zzc("Invalid time querying timed out conditional properties", zzgu.zzl(str2), Long.valueOf(j));
                    listZzt = Collections.emptyList();
                } else {
                    listZzt = zzavVarZzj.zzt("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (zzah zzahVar : listZzt) {
                    if (zzahVar != null) {
                        boolean z3 = z;
                        boolean z4 = z2;
                        zzaV().zzk().zzd("User property timed out", zzahVar.zza, this.zzn.zzl().zzc(zzahVar.zzc.zzb), zzahVar.zzc.zza());
                        zzbg zzbgVar3 = zzahVar.zzg;
                        if (zzbgVar3 != null) {
                            zzH(new zzbg(zzbgVar3, j), zzrVar);
                        }
                        zzj().zzr(str2, zzahVar.zzc.zzb);
                        z = z3;
                        z2 = z4;
                    }
                }
                boolean z5 = z;
                boolean z6 = z2;
                zzav zzavVarZzj2 = zzj();
                Preconditions.checkNotEmpty(str2);
                zzavVarZzj2.zzg();
                zzavVarZzj2.zzaw();
                if (j < 0) {
                    zzavVarZzj2.zzu.zzaV().zze().zzc("Invalid time querying expired conditional properties", zzgu.zzl(str2), Long.valueOf(j));
                    listZzt2 = Collections.emptyList();
                } else {
                    String[] strArr = new String[2];
                    strArr[z5 ? 1 : 0] = str2;
                    strArr[z6 ? 1 : 0] = String.valueOf(j);
                    listZzt2 = zzavVarZzj2.zzt("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", strArr);
                }
                ArrayList arrayList = new ArrayList(listZzt2.size());
                for (zzah zzahVar2 : listZzt2) {
                    if (zzahVar2 != null) {
                        char c2 = c;
                        zzaV().zzk().zzd("User property expired", zzahVar2.zza, this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                        zzj().zzk(str2, zzahVar2.zzc.zzb);
                        zzbg zzbgVar4 = zzahVar2.zzk;
                        if (zzbgVar4 != null) {
                            arrayList.add(zzbgVar4);
                        }
                        zzj().zzr(str2, zzahVar2.zzc.zzb);
                        c = c2;
                    }
                }
                char c3 = c;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    zzH(new zzbg((zzbg) it.next(), j), zzrVar);
                }
                zzav zzavVarZzj3 = zzj();
                Preconditions.checkNotEmpty(str2);
                Preconditions.checkNotEmpty(str4);
                zzavVarZzj3.zzg();
                zzavVarZzj3.zzaw();
                if (j < 0) {
                    zzic zzicVar = zzavVarZzj3.zzu;
                    zzicVar.zzaV().zze().zzd("Invalid time querying triggered conditional properties", zzgu.zzl(str2), zzicVar.zzl().zza(str4), Long.valueOf(j));
                    listZzt3 = Collections.emptyList();
                } else {
                    String[] strArr2 = new String[3];
                    strArr2[z5 ? 1 : 0] = str2;
                    strArr2[z6 ? 1 : 0] = str4;
                    strArr2[c3] = String.valueOf(j);
                    listZzt3 = zzavVarZzj3.zzt("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", strArr2);
                }
                ArrayList arrayList2 = new ArrayList(listZzt3.size());
                for (zzah zzahVar3 : listZzt3) {
                    if (zzahVar3 != null) {
                        zzpl zzplVar = zzahVar3.zzc;
                        zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(zzahVar3.zza), zzahVar3.zzb, zzplVar.zzb, j, Preconditions.checkNotNull(zzplVar.zza()));
                        if (zzj().zzl(zzpnVar)) {
                            zzaV().zzk().zzd("User property triggered", zzahVar3.zza, this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                        } else {
                            zzaV().zzb().zzd("Too many active user properties, ignoring", zzgu.zzl(zzahVar3.zza), this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                        }
                        zzbg zzbgVar5 = zzahVar3.zzi;
                        if (zzbgVar5 != null) {
                            arrayList2.add(zzbgVar5);
                        }
                        zzahVar3.zzc = new zzpl(zzpnVar);
                        boolean z7 = z6 ? 1 : 0;
                        zzahVar3.zze = z7;
                        zzj().zzp(zzahVar3);
                        z6 = z7 ? 1 : 0;
                    }
                }
                zzH(zzbgVar2, zzrVar);
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    zzH(new zzbg((zzbg) it2.next(), j), zzrVar);
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final Bundle zzG(String str, zzbg zzbgVar) {
        Bundle bundle = new Bundle();
        bundle.putLong("_sid", zzbgVar.zzb.zzb("_sid").longValue());
        zzpn zzpnVarZzm = zzj().zzm(str, "_sno");
        if (zzpnVarZzm != null) {
            Object obj = zzpnVarZzm.zze;
            if (obj instanceof Long) {
                bundle.putLong("_sno", ((Long) obj).longValue());
            }
        }
        return bundle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x042d A[Catch: all -> 0x0b79, TRY_LEAVE, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:255:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x018c A[PHI: r28 r29
      0x018c: PHI (r28v6 java.lang.String) = (r28v1 java.lang.String), (r28v1 java.lang.String), (r28v7 java.lang.String) binds: [B:69:0x020b, B:71:0x0219, B:51:0x0188] A[DONT_GENERATE, DONT_INLINE]
      0x018c: PHI (r29v6 java.lang.String) = (r29v1 java.lang.String), (r29v1 java.lang.String), (r29v7 java.lang.String) binds: [B:69:0x020b, B:71:0x0219, B:51:0x0188] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x019c A[Catch: all -> 0x0b79, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01fb A[Catch: all -> 0x0b79, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x020d A[Catch: all -> 0x0b79, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0312 A[Catch: all -> 0x0b79, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0371 A[Catch: all -> 0x0b79, TryCatch #5 {all -> 0x0b79, blocks: (B:36:0x0155, B:39:0x0166, B:41:0x016e, B:46:0x0178, B:88:0x02fe, B:97:0x0334, B:99:0x0371, B:101:0x0376, B:102:0x038d, B:104:0x0398, B:106:0x03b1, B:108:0x03b6, B:109:0x03cd, B:112:0x03eb, B:116:0x040d, B:117:0x0424, B:118:0x042d, B:121:0x044a, B:122:0x045e, B:124:0x0466, B:126:0x0472, B:128:0x0478, B:129:0x047f, B:131:0x048c, B:133:0x0494, B:135:0x049c, B:137:0x04a4, B:138:0x04b0, B:139:0x04bd, B:141:0x04e3, B:143:0x04e7, B:154:0x0511, B:155:0x0526, B:157:0x0549, B:160:0x0560, B:163:0x059b, B:165:0x05c3, B:167:0x05fb, B:168:0x05fe, B:170:0x0606, B:171:0x0609, B:173:0x0611, B:174:0x0614, B:176:0x061c, B:177:0x061f, B:179:0x0628, B:180:0x062c, B:182:0x0639, B:183:0x063c, B:185:0x0668, B:187:0x0672, B:191:0x0687, B:196:0x0693, B:199:0x069c, B:203:0x06a9, B:207:0x06b7, B:211:0x06c5, B:215:0x06d3, B:219:0x06e1, B:223:0x06ec, B:227:0x06f9, B:228:0x0705, B:230:0x070b, B:231:0x070e, B:233:0x0731, B:236:0x073c, B:239:0x0744, B:240:0x075e, B:242:0x0764, B:244:0x0778, B:246:0x0784, B:248:0x0791, B:251:0x07aa, B:253:0x07bb, B:257:0x07c4, B:258:0x07c7, B:260:0x07d4, B:261:0x07d9, B:263:0x07f7, B:265:0x07fb, B:267:0x080b, B:269:0x0816, B:270:0x0821, B:272:0x082b, B:274:0x0837, B:276:0x0841, B:278:0x0847, B:280:0x0857, B:282:0x086d, B:284:0x0873, B:285:0x087c, B:287:0x088a, B:289:0x08c6, B:291:0x08d0, B:292:0x08d3, B:294:0x08dd, B:296:0x08f9, B:297:0x0904, B:299:0x093c, B:301:0x0944, B:303:0x094e, B:304:0x095b, B:306:0x0965, B:307:0x0972, B:308:0x097b, B:310:0x0981, B:312:0x09bd, B:314:0x09c7, B:316:0x09d9, B:318:0x09df, B:319:0x0a24, B:320:0x0a2f, B:321:0x0a3a, B:323:0x0a40, B:331:0x0a8d, B:332:0x0ad8, B:334:0x0ae9, B:346:0x0b48, B:337:0x0aff, B:339:0x0b03, B:326:0x0a4f, B:328:0x0a7b, B:342:0x0b1a, B:343:0x0b31, B:345:0x0b33, B:234:0x0736, B:164:0x05b7, B:151:0x04f8, B:91:0x0312, B:92:0x0319, B:94:0x031f, B:96:0x032e, B:53:0x0190, B:55:0x019c, B:57:0x01b1, B:63:0x01d1, B:68:0x0207, B:70:0x020d, B:72:0x021b, B:74:0x0230, B:77:0x0237, B:85:0x02c7, B:87:0x02d1, B:79:0x0263, B:80:0x0282, B:84:0x02ad, B:83:0x029a, B:66:0x01dd, B:67:0x01fb), top: B:363:0x0155, inners: #0, #3, #6, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzH(zzbg zzbgVar, zzr zzrVar) {
        String strZzd;
        String str;
        String str2;
        long jLongValue;
        zzbg zzbgVar2;
        zzpn zzpnVar;
        zzbe zzbeVar;
        long length;
        long jZzH;
        String str3;
        int i;
        long jDelete;
        zzbc zzbcVarZza;
        ArrayList arrayList;
        String str4;
        zzjk zzjkVar;
        int i2;
        zzh zzhVarZzu;
        SQLiteDatabase sQLiteDatabaseZze;
        String[] strArr;
        zzpn zzpnVarZzm;
        Preconditions.checkNotNull(zzrVar);
        String str5 = zzrVar.zza;
        Preconditions.checkNotEmpty(str5);
        long jNanoTime = System.nanoTime();
        zzaW().zzg();
        zzu();
        zzp();
        if (zzpk.zzD(zzbgVar, zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            zzht zzhtVarZzh = zzh();
            String str6 = zzbgVar.zza;
            if (zzhtVarZzh.zzj(str5, str6)) {
                zzaV().zze().zzc("Dropping blocked event. appId", zzgu.zzl(str5), this.zzn.zzl().zza(str6));
                if (!zzh().zzn(str5) && !zzh().zzo(str5)) {
                    if ("_err".equals(str6)) {
                        return;
                    }
                    zzt().zzN(this.zzK, str5, 11, "_ev", str6, 0);
                    return;
                }
                zzh zzhVarZzu2 = zzj().zzu(str5);
                if (zzhVarZzu2 != null) {
                    long jAbs = Math.abs(zzaZ().currentTimeMillis() - Math.max(zzhVarZzu2.zzJ(), zzhVarZzu2.zzH()));
                    zzd();
                    if (jAbs > ((Long) zzfy.zzN.zzb(null)).longValue()) {
                        zzaV().zzj().zza("Fetching config for blocked app");
                        zzW(zzhVarZzu2);
                        return;
                    }
                    return;
                }
                return;
            }
            zzgv zzgvVarZza = zzgv.zza(zzbgVar);
            zzt().zzG(zzgvVarZza, zzd().zzd(str5));
            int iZzn = zzd().zzn(str5, zzfy.zzag, 10, 35);
            Bundle bundle = zzgvVarZza.zzd;
            for (String str7 : new TreeSet(bundle.keySet())) {
                if ("items".equals(str7)) {
                    zzt().zzH(bundle.getParcelableArray(str7), iZzn);
                }
            }
            zzbg zzbgVarZzb = zzgvVarZza.zzb();
            if (Log.isLoggable(zzaV().zzn(), 2)) {
                zzaV().zzk().zzb("Logging event", this.zzn.zzl().zzd(zzbgVarZzb));
            }
            zzj().zzb();
            try {
                zzao(zzrVar);
                String str8 = zzbgVarZzb.zza;
                boolean z = "ecommerce_purchase".equals(str8) || FirebaseAnalytics.Event.PURCHASE.equals(str8) || FirebaseAnalytics.Event.REFUND.equals(str8);
                if ("_iap".equals(str8)) {
                    zzbe zzbeVar2 = zzbgVarZzb.zzb;
                    strZzd = zzbeVar2.zzd("currency");
                    if (z) {
                        str = "app_id";
                        str2 = "_fx";
                        jLongValue = zzbeVar2.zzb("value").longValue();
                    } else {
                        double dDoubleValue = zzbeVar2.zzc("value").doubleValue() * 1000000.0d;
                        if (dDoubleValue == 0.0d) {
                            str = "app_id";
                            str2 = "_fx";
                            dDoubleValue = zzbeVar2.zzb("value").longValue() * 1000000.0d;
                        } else {
                            str = "app_id";
                            str2 = "_fx";
                        }
                        if (dDoubleValue > 9.223372036854776E18d || dDoubleValue < -9.223372036854776E18d) {
                            zzaV().zze().zzc("Data lost. Currency value is too big. appId", zzgu.zzl(str5), Double.valueOf(dDoubleValue));
                            zzj().zzc();
                        } else {
                            jLongValue = Math.round(dDoubleValue);
                            if (FirebaseAnalytics.Event.REFUND.equals(str8)) {
                                jLongValue = -jLongValue;
                            }
                        }
                    }
                    if (TextUtils.isEmpty(strZzd)) {
                        String upperCase = strZzd.toUpperCase(Locale.US);
                        if (upperCase.matches("[A-Z]{3}")) {
                            String.valueOf(upperCase);
                            String strConcat = "_ltv_".concat(String.valueOf(upperCase));
                            zzpn zzpnVarZzm2 = zzj().zzm(str5, strConcat);
                            if (zzpnVarZzm2 == null || !(zzpnVarZzm2.zze instanceof Long)) {
                                zzav zzavVarZzj = zzj();
                                int iZzm = zzd().zzm(str5, zzfy.zzT) - 1;
                                Preconditions.checkNotEmpty(str5);
                                zzavVarZzj.zzg();
                                zzavVarZzj.zzaw();
                                try {
                                    zzavVarZzj.zze().execSQL("delete from user_attributes where app_id=? and name in (select name from user_attributes where app_id=? and name like '!_ltv!_%' escape '!'order by set_timestamp desc limit ?,10);", new String[]{str5, str5, String.valueOf(iZzm)});
                                } catch (SQLiteException e) {
                                    zzavVarZzj.zzu.zzaV().zzb().zzc("Error pruning currencies. appId", zzgu.zzl(str5), e);
                                }
                                String str9 = zzbgVarZzb.zzc;
                                long jCurrentTimeMillis = zzaZ().currentTimeMillis();
                                Long lValueOf = Long.valueOf(jLongValue);
                                zzbgVar2 = zzbgVarZzb;
                                zzpnVar = new zzpn(str5, str9, strConcat, jCurrentTimeMillis, lValueOf);
                                str5 = str5;
                            } else {
                                long jLongValue2 = ((Long) zzpnVarZzm2.zze).longValue();
                                String str10 = zzbgVarZzb.zzc;
                                long jCurrentTimeMillis2 = zzaZ().currentTimeMillis();
                                Long lValueOf2 = Long.valueOf(jLongValue2 + jLongValue);
                                zzbgVar2 = zzbgVarZzb;
                                zzpnVar = new zzpn(str5, str10, strConcat, jCurrentTimeMillis2, lValueOf2);
                                str5 = str5;
                            }
                            zzpn zzpnVar2 = zzpnVar;
                            if (!zzj().zzl(zzpnVar2)) {
                                zzaV().zzb().zzd("Too many unique user properties are set. Ignoring user property. appId", zzgu.zzl(str5), this.zzn.zzl().zzc(zzpnVar2.zzc), zzpnVar2.zze);
                                zzt().zzN(this.zzK, str5, 9, null, null, 0);
                            }
                        } else {
                            zzbgVar2 = zzbgVarZzb;
                        }
                        String str11 = zzbgVar2.zza;
                        boolean zZzh = zzpp.zzh(str11);
                        boolean zEquals = "_err".equals(str11);
                        zzt();
                        zzbeVar = zzbgVar2.zzb;
                        if (zzbeVar != null) {
                            length = 0;
                        } else {
                            zzbd zzbdVar = new zzbd(zzbeVar);
                            length = 0;
                            while (zzbdVar.hasNext()) {
                                String next = zzbdVar.next();
                                String str12 = next;
                                Object objZza = zzbeVar.zza(next);
                                if (objZza instanceof Parcelable[]) {
                                    length += (long) ((Parcelable[]) objZza).length;
                                }
                            }
                        }
                        String str13 = str5;
                        zzar zzarVarZzx = zzj().zzx(zzC(), str13, length + 1, true, zZzh, false, zEquals, false, false, false);
                        long j = zzarVarZzx.zzb;
                        zzd();
                        jZzH = j - zzal.zzH();
                        if (jZzH <= 0) {
                            if (jZzH % 1000 == 1) {
                                zzaV().zzb().zzc("Data loss. Too many events logged. appId, count", zzgu.zzl(str13), Long.valueOf(zzarVarZzx.zzb));
                            }
                            zzj().zzc();
                        } else if (zZzh) {
                            long j2 = zzarVarZzx.zza;
                            zzd();
                            long jIntValue = j2 - ((long) ((Integer) zzfy.zzm.zzb(null)).intValue());
                            if (jIntValue > 0) {
                                if (jIntValue % 1000 == 1) {
                                    zzaV().zzb().zzc("Data loss. Too many public events logged. appId, count", zzgu.zzl(str13), Long.valueOf(zzarVarZzx.zza));
                                }
                                zzt().zzN(this.zzK, str13, 16, "_ev", zzbgVar2.zza, 0);
                                zzj().zzc();
                            } else if (zEquals) {
                                long jMax = zzarVarZzx.zzd - ((long) Math.max(0, Math.min(1000000, zzd().zzm(zzrVar.zza, zzfy.zzl))));
                                if (jMax <= 0) {
                                    Bundle bundleZzf = zzbeVar.zzf();
                                    zzpp zzppVarZzt = zzt();
                                    String str14 = zzbgVar2.zzc;
                                    zzppVarZzt.zzM(bundleZzf, "_o", str14);
                                    if (zzt().zzaa(str13, zzrVar.zzB)) {
                                        zzt().zzM(bundleZzf, "_dbg", 1L);
                                        zzt().zzM(bundleZzf, "_r", 1L);
                                    }
                                    if ("_s".equals(str11) && (zzpnVarZzm = zzj().zzm(zzrVar.zza, "_sno")) != null) {
                                        Object obj = zzpnVarZzm.zze;
                                        if (obj instanceof Long) {
                                            zzt().zzM(bundleZzf, "_sno", obj);
                                        }
                                    }
                                    if (zzd().zzp(null, zzfy.zzaX) && Objects.equals(str14, "am") && Objects.equals(str11, "_ai")) {
                                        Object obj2 = bundleZzf.get("value");
                                        if (obj2 instanceof String) {
                                            try {
                                                double d = Double.parseDouble((String) obj2);
                                                bundleZzf.remove("value");
                                                bundleZzf.putDouble("value", d);
                                            } catch (NumberFormatException unused) {
                                            }
                                        }
                                    }
                                    zzav zzavVarZzj2 = zzj();
                                    Preconditions.checkNotEmpty(str13);
                                    zzavVarZzj2.zzg();
                                    zzavVarZzj2.zzaw();
                                    try {
                                        sQLiteDatabaseZze = zzavVarZzj2.zze();
                                        String strValueOf = String.valueOf(Math.max(0, Math.min(1000000, zzavVarZzj2.zzu.zzc().zzm(str13, zzfy.zzp))));
                                        strArr = new String[2];
                                        strArr[0] = str13;
                                        i = 1;
                                        try {
                                            strArr[1] = strValueOf;
                                            str3 = "raw_events";
                                        } catch (SQLiteException e2) {
                                            e = e2;
                                            str3 = "raw_events";
                                        }
                                    } catch (SQLiteException e3) {
                                        e = e3;
                                        str3 = "raw_events";
                                        i = 1;
                                    }
                                    try {
                                        jDelete = sQLiteDatabaseZze.delete(str3, "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", strArr);
                                    } catch (SQLiteException e4) {
                                        e = e4;
                                        zzavVarZzj2.zzu.zzaV().zzb().zzc("Error deleting over the limit events. appId", zzgu.zzl(str13), e);
                                        jDelete = 0;
                                    }
                                    if (jDelete > 0) {
                                        zzaV().zze().zzc("Data lost. Too many events stored on disk, deleted. appId", zzgu.zzl(str13), Long.valueOf(jDelete));
                                    }
                                    zzic zzicVar = this.zzn;
                                    String str15 = zzbgVar2.zzc;
                                    String str16 = zzbgVar2.zza;
                                    long j3 = zzbgVar2.zzd;
                                    int i3 = i;
                                    zzbb zzbbVar = new zzbb(zzicVar, str15, str13, str16, j3, 0L, bundleZzf);
                                    zzav zzavVarZzj3 = zzj();
                                    String str17 = zzbbVar.zzb;
                                    zzbc zzbcVarZzf = zzavVarZzj3.zzf(str13, str17);
                                    if (zzbcVarZzf != null) {
                                        zzbbVar = zzbbVar.zza(zzicVar, zzbcVarZzf.zzf);
                                        zzbcVarZza = zzbcVarZzf.zza(zzbbVar.zzd);
                                    } else if (zzj().zzS(str13) < zzd().zzh(str13) || !zZzh) {
                                        zzbcVarZza = new zzbc(str13, str17, 0L, 0L, 0L, zzbbVar.zzd, 0L, null, null, null, null);
                                    } else {
                                        zzaV().zzb().zzd("Too many event names used, ignoring event. appId, name, supported count", zzgu.zzl(str13), zzicVar.zzl().zza(str17), Integer.valueOf(zzd().zzh(str13)));
                                        zzt().zzN(this.zzK, str13, 8, null, null, 0);
                                    }
                                    zzbb zzbbVar2 = zzbbVar;
                                    zzj().zzh(zzbcVarZza);
                                    zzaW().zzg();
                                    zzu();
                                    Preconditions.checkNotNull(zzbbVar2);
                                    Preconditions.checkNotNull(zzrVar);
                                    String str18 = zzbbVar2.zza;
                                    Preconditions.checkNotEmpty(str18);
                                    String str19 = zzrVar.zza;
                                    Preconditions.checkArgument(str18.equals(str19));
                                    com.google.android.gms.internal.measurement.zzic zzicVarZzaE = com.google.android.gms.internal.measurement.zzid.zzaE();
                                    zzicVarZzaE.zza(i3);
                                    zzicVarZzaE.zzC("android");
                                    if (!TextUtils.isEmpty(str19)) {
                                        zzicVarZzaE.zzL(str19);
                                    }
                                    String str20 = zzrVar.zzd;
                                    if (!TextUtils.isEmpty(str20)) {
                                        zzicVarZzaE.zzJ(str20);
                                    }
                                    String str21 = zzrVar.zzc;
                                    if (!TextUtils.isEmpty(str21)) {
                                        zzicVarZzaE.zzM(str21);
                                    }
                                    String str22 = zzrVar.zzu;
                                    if (!TextUtils.isEmpty(str22)) {
                                        zzicVarZzaE.zzau(str22);
                                    }
                                    long j4 = zzrVar.zzj;
                                    if (j4 != SieveCacheKt.NodeMetaAndPreviousMask) {
                                        zzicVarZzaE.zzaj((int) j4);
                                    }
                                    zzicVarZzaE.zzN(zzrVar.zze);
                                    String str23 = zzrVar.zzb;
                                    if (!TextUtils.isEmpty(str23)) {
                                        zzicVarZzaE.zzad(str23);
                                    }
                                    zzjl zzjlVarZzs = zzB((String) Preconditions.checkNotNull(str19)).zzs(zzjl.zzf(zzrVar.zzs, 100));
                                    zzicVarZzaE.zzat(zzjlVarZzs.zzk());
                                    zzqp.zza();
                                    if (zzd().zzp(str19, zzfy.zzaP) && zzt().zzX(str19)) {
                                        zzicVarZzaE.zzaH(zzrVar.zzz);
                                        long j5 = zzrVar.zzA;
                                        if (!zzjlVarZzs.zzo(zzjk.AD_STORAGE) && j5 != 0) {
                                            j5 = (j5 & (-2)) | 32;
                                        }
                                        zzicVarZzaE.zzaz(j5 == 1 ? i3 : 0);
                                        if (j5 != 0) {
                                            com.google.android.gms.internal.measurement.zzhd zzhdVarZzh = com.google.android.gms.internal.measurement.zzhe.zzh();
                                            zzhdVarZzh.zza((j5 & 1) != 0 ? i3 : 0);
                                            zzhdVarZzh.zzb((j5 & 2) != 0 ? i3 : 0);
                                            zzhdVarZzh.zzc((j5 & 4) != 0 ? i3 : 0);
                                            zzhdVarZzh.zzd((j5 & 8) != 0 ? i3 : 0);
                                            zzhdVarZzh.zze((j5 & 16) != 0 ? i3 : 0);
                                            zzhdVarZzh.zzf((32 & j5) != 0 ? i3 : 0);
                                            zzhdVarZzh.zzg((j5 & 64) != 0 ? i3 : 0);
                                            zzicVarZzaE.zzaI((com.google.android.gms.internal.measurement.zzhe) zzhdVarZzh.zzbc());
                                        }
                                    }
                                    long j6 = zzrVar.zzf;
                                    if (j6 != 0) {
                                        zzicVarZzaE.zzY(j6);
                                    }
                                    zzicVarZzaE.zzar(zzrVar.zzq);
                                    zzpk zzpkVarZzp = zzp();
                                    com.google.android.gms.internal.measurement.zzjr zzjrVarZza = com.google.android.gms.internal.measurement.zzjr.zza(zzpkVarZzp.zzg.zzn.zzaY().getContentResolver(), com.google.android.gms.internal.measurement.zzkb.zza("com.google.android.gms.measurement"), zzfu.zza);
                                    Map mapEmptyMap = zzjrVarZza == null ? Collections.emptyMap() : zzjrVarZza.zzb();
                                    if (mapEmptyMap == null || mapEmptyMap.isEmpty()) {
                                        arrayList = null;
                                    } else {
                                        arrayList = new ArrayList();
                                        int iIntValue = ((Integer) zzfy.zzaf.zzb(null)).intValue();
                                        for (Map.Entry entry : mapEmptyMap.entrySet()) {
                                            if (((String) entry.getKey()).startsWith("measurement.id.")) {
                                                try {
                                                    int i4 = Integer.parseInt((String) entry.getValue());
                                                    if (i4 != 0) {
                                                        arrayList.add(Integer.valueOf(i4));
                                                        if (arrayList.size() >= iIntValue) {
                                                            zzpkVarZzp.zzu.zzaV().zze().zzb("Too many experiment IDs. Number of IDs", Integer.valueOf(arrayList.size()));
                                                            break;
                                                        }
                                                        continue;
                                                    } else {
                                                        continue;
                                                    }
                                                } catch (NumberFormatException e5) {
                                                    zzpkVarZzp.zzu.zzaV().zze().zzb("Experiment ID NumberFormatException", e5);
                                                }
                                            }
                                        }
                                        if (arrayList.isEmpty()) {
                                        }
                                    }
                                    if (arrayList != null) {
                                        zzicVarZzaE.zzaq(arrayList);
                                    }
                                    if (zzd().zzp(null, zzfy.zzba)) {
                                        zzicVarZzaE.zzaP("");
                                    }
                                    String str24 = zzrVar.zza;
                                    zzjl zzjlVarZzs2 = zzB((String) Preconditions.checkNotNull(str24)).zzs(zzjl.zzf(zzrVar.zzs, 100));
                                    zzjk zzjkVar2 = zzjk.AD_STORAGE;
                                    if (zzjlVarZzs2.zzo(zzjkVar2) && zzrVar.zzn) {
                                        Pair pairZzc = this.zzk.zzc(str24, zzjlVarZzs2);
                                        if (!TextUtils.isEmpty((CharSequence) pairZzc.first)) {
                                            zzicVarZzaE.zzQ((String) pairZzc.first);
                                            if (pairZzc.second != null) {
                                                zzicVarZzaE.zzT(((Boolean) pairZzc.second).booleanValue());
                                            }
                                            String str25 = str2;
                                            if (!zzbbVar2.zzb.equals(str25) && !((String) pairZzc.first).equals("00000000-0000-0000-0000-000000000000") && (zzhVarZzu = zzj().zzu(str24)) != null && zzhVarZzu.zzaq()) {
                                                zzR(str24, false, null, null);
                                                Bundle bundle2 = new Bundle();
                                                Long lZzas = zzhVarZzu.zzas();
                                                if (lZzas != null) {
                                                    long jLongValue3 = lZzas.longValue();
                                                    str4 = str3;
                                                    zzjkVar = zzjkVar2;
                                                    bundle2.putLong("_pfo", Math.max(0L, jLongValue3));
                                                } else {
                                                    str4 = str3;
                                                    zzjkVar = zzjkVar2;
                                                }
                                                Long lZzau = zzhVarZzu.zzau();
                                                if (lZzau != null) {
                                                    bundle2.putLong("_uwa", lZzau.longValue());
                                                }
                                                bundle2.putLong("_r", 1L);
                                                this.zzK.zza(str24, str25, bundle2);
                                            }
                                        }
                                    } else {
                                        str4 = str3;
                                        zzjkVar = zzjkVar2;
                                    }
                                    zzic zzicVar2 = this.zzn;
                                    zzicVar2.zzu().zzw();
                                    zzicVarZzaE.zzF(Build.MODEL);
                                    zzicVar2.zzu().zzw();
                                    zzicVarZzaE.zzE(Build.VERSION.RELEASE);
                                    zzicVarZzaE.zzI((int) zzicVar2.zzu().zzb());
                                    zzicVarZzaE.zzH(zzicVar2.zzu().zzc());
                                    zzicVarZzaE.zzay(zzrVar.zzw);
                                    if (zzicVar2.zzB()) {
                                        zzicVarZzaE.zzK();
                                        if (!TextUtils.isEmpty(null)) {
                                            zzicVarZzaE.zzam(null);
                                        }
                                    }
                                    zzh zzhVarZzu3 = zzj().zzu(str24);
                                    if (zzhVarZzu3 == null) {
                                        zzhVarZzu3 = new zzh(zzicVar2, str24);
                                        zzhVarZzu3.zze(zzK(zzjlVarZzs2));
                                        zzhVarZzu3.zzm(zzrVar.zzk);
                                        zzhVarZzu3.zzg(zzrVar.zzb);
                                        if (zzjlVarZzs2.zzo(zzjkVar)) {
                                            zzhVarZzu3.zzk(this.zzk.zzf(str24, zzrVar.zzn));
                                        }
                                        zzhVarZzu3.zzF(0L);
                                        zzhVarZzu3.zzo(0L);
                                        zzhVarZzu3.zzq(0L);
                                        zzhVarZzu3.zzs(zzrVar.zzc);
                                        zzhVarZzu3.zzu(zzrVar.zzj);
                                        zzhVarZzu3.zzw(zzrVar.zzd);
                                        zzhVarZzu3.zzy(zzrVar.zze);
                                        zzhVarZzu3.zzA(zzrVar.zzf);
                                        zzhVarZzu3.zzE(zzrVar.zzh);
                                        zzhVarZzu3.zzC(zzrVar.zzq);
                                        i2 = 0;
                                        zzj().zzv(zzhVarZzu3, false, false);
                                    } else {
                                        i2 = 0;
                                    }
                                    if (zzjlVarZzs2.zzo(zzjk.ANALYTICS_STORAGE) && !TextUtils.isEmpty(zzhVarZzu3.zzd())) {
                                        zzicVarZzaE.zzW((String) Preconditions.checkNotNull(zzhVarZzu3.zzd()));
                                    }
                                    if (!TextUtils.isEmpty(zzhVarZzu3.zzl())) {
                                        zzicVarZzaE.zzah((String) Preconditions.checkNotNull(zzhVarZzu3.zzl()));
                                    }
                                    List listZzn = zzj().zzn(str24);
                                    for (int i5 = i2; i5 < listZzn.size(); i5++) {
                                        com.google.android.gms.internal.measurement.zzit zzitVarZzm = com.google.android.gms.internal.measurement.zziu.zzm();
                                        zzitVarZzm.zzb(((zzpn) listZzn.get(i5)).zzc);
                                        zzitVarZzm.zza(((zzpn) listZzn.get(i5)).zzd);
                                        zzp().zzc(zzitVarZzm, ((zzpn) listZzn.get(i5)).zze);
                                        zzicVarZzaE.zzp(zzitVarZzm);
                                        if ("_sid".equals(((zzpn) listZzn.get(i5)).zzc) && zzhVarZzu3.zzam() != 0 && zzp().zzu(zzrVar.zzu) != zzhVarZzu3.zzam()) {
                                            zzicVarZzaE.zzav();
                                        }
                                    }
                                    try {
                                        zzav zzavVarZzj4 = zzj();
                                        com.google.android.gms.internal.measurement.zzid zzidVar = (com.google.android.gms.internal.measurement.zzid) zzicVarZzaE.zzbc();
                                        zzavVarZzj4.zzg();
                                        zzavVarZzj4.zzaw();
                                        Preconditions.checkNotNull(zzidVar);
                                        Preconditions.checkNotEmpty(zzidVar.zzA());
                                        byte[] bArrZzcc = zzidVar.zzcc();
                                        long jZzt = zzavVarZzj4.zzg.zzp().zzt(bArrZzcc);
                                        ContentValues contentValues = new ContentValues();
                                        String str26 = str;
                                        contentValues.put(str26, zzidVar.zzA());
                                        contentValues.put("metadata_fingerprint", Long.valueOf(jZzt));
                                        contentValues.put("metadata", bArrZzcc);
                                        try {
                                            zzavVarZzj4.zze().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
                                            zzav zzavVarZzj5 = zzj();
                                            zzbd zzbdVar2 = new zzbd(zzbbVar2.zzf);
                                            while (true) {
                                                if (zzbdVar2.hasNext()) {
                                                    String next2 = zzbdVar2.next();
                                                    String str27 = next2;
                                                    if ("_r".equals(next2)) {
                                                        break;
                                                    }
                                                } else {
                                                    zzht zzhtVarZzh2 = zzh();
                                                    String str28 = zzbbVar2.zza;
                                                    boolean zZzk = zzhtVarZzh2.zzk(str28, zzbbVar2.zzb);
                                                    zzar zzarVarZzw = zzj().zzw(zzC(), str28, false, false, false, false, false, false, false);
                                                    if (zZzk && zzarVarZzw.zze < zzd().zzm(str28, zzfy.zzo)) {
                                                    }
                                                }
                                            }
                                            i2 = 1;
                                            zzavVarZzj5.zzg();
                                            zzavVarZzj5.zzaw();
                                            Preconditions.checkNotNull(zzbbVar2);
                                            String str29 = zzbbVar2.zza;
                                            Preconditions.checkNotEmpty(str29);
                                            byte[] bArrZzcc2 = zzavVarZzj5.zzg.zzp().zzh(zzbbVar2).zzcc();
                                            ContentValues contentValues2 = new ContentValues();
                                            contentValues2.put(str26, str29);
                                            contentValues2.put("name", zzbbVar2.zzb);
                                            contentValues2.put("timestamp", Long.valueOf(zzbbVar2.zzd));
                                            contentValues2.put("metadata_fingerprint", Long.valueOf(jZzt));
                                            contentValues2.put("data", bArrZzcc2);
                                            contentValues2.put("realtime", Integer.valueOf(i2));
                                            try {
                                                if (zzavVarZzj5.zze().insert(str4, null, contentValues2) == -1) {
                                                    zzavVarZzj5.zzu.zzaV().zzb().zzb("Failed to insert raw event (got -1). appId", zzgu.zzl(str29));
                                                } else {
                                                    this.zza = 0L;
                                                }
                                            } catch (SQLiteException e6) {
                                                zzavVarZzj5.zzu.zzaV().zzb().zzc("Error storing raw event. appId", zzgu.zzl(zzbbVar2.zza), e6);
                                            }
                                        } catch (SQLiteException e7) {
                                            zzavVarZzj4.zzu.zzaV().zzb().zzc("Error storing raw event metadata. appId", zzgu.zzl(zzidVar.zzA()), e7);
                                            throw e7;
                                        }
                                    } catch (IOException e8) {
                                        zzaV().zzb().zzc("Data loss. Failed to insert raw event metadata. appId", zzgu.zzl(zzicVarZzaE.zzK()), e8);
                                    }
                                    zzj().zzc();
                                    zzj().zzd();
                                    zzaL();
                                    zzaV().zzk().zzb("Background event processing time, ms", Long.valueOf(((System.nanoTime() - jNanoTime) + 500000) / 1000000));
                                    return;
                                }
                                if (jMax == 1) {
                                    zzaV().zzb().zzc("Too many error events logged. appId, count", zzgu.zzl(str13), Long.valueOf(zzarVarZzx.zzd));
                                }
                                zzj().zzc();
                            }
                        }
                    }
                } else if (z) {
                    z = true;
                    zzbe zzbeVar22 = zzbgVarZzb.zzb;
                    strZzd = zzbeVar22.zzd("currency");
                    if (z) {
                    }
                    if (TextUtils.isEmpty(strZzd)) {
                    }
                } else {
                    str = "app_id";
                    str2 = "_fx";
                    zzbgVar2 = zzbgVarZzb;
                    String str112 = zzbgVar2.zza;
                    boolean zZzh2 = zzpp.zzh(str112);
                    boolean zEquals2 = "_err".equals(str112);
                    zzt();
                    zzbeVar = zzbgVar2.zzb;
                    if (zzbeVar != null) {
                    }
                    String str132 = str5;
                    zzar zzarVarZzx2 = zzj().zzx(zzC(), str132, length + 1, true, zZzh2, false, zEquals2, false, false, false);
                    long j7 = zzarVarZzx2.zzb;
                    zzd();
                    jZzH = j7 - zzal.zzH();
                    if (jZzH <= 0) {
                    }
                }
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzI(zzh zzhVar, com.google.android.gms.internal.measurement.zzic zzicVar) {
        com.google.android.gms.internal.measurement.zziu zziuVar;
        zzaW().zzg();
        zzu();
        zzan zzanVarZzd = zzan.zzd(zzicVar.zzaA());
        String strZzc = zzhVar.zzc();
        zzaW().zzg();
        zzu();
        zzjl zzjlVarZzB = zzB(strZzc);
        zzji zzjiVar = zzji.UNINITIALIZED;
        int iOrdinal = zzjlVarZzB.zzp().ordinal();
        if (iOrdinal == 1) {
            zzanVarZzd.zzc(zzjk.AD_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal == 2 || iOrdinal == 3) {
            zzanVarZzd.zzb(zzjk.AD_STORAGE, zzjlVarZzB.zzb());
        } else {
            zzanVarZzd.zzc(zzjk.AD_STORAGE, zzam.FAILSAFE);
        }
        int iOrdinal2 = zzjlVarZzB.zzq().ordinal();
        if (iOrdinal2 == 1) {
            zzanVarZzd.zzc(zzjk.ANALYTICS_STORAGE, zzam.REMOTE_ENFORCED_DEFAULT);
        } else if (iOrdinal2 == 2 || iOrdinal2 == 3) {
            zzanVarZzd.zzb(zzjk.ANALYTICS_STORAGE, zzjlVarZzB.zzb());
        } else {
            zzanVarZzd.zzc(zzjk.ANALYTICS_STORAGE, zzam.FAILSAFE);
        }
        String strZzc2 = zzhVar.zzc();
        zzaW().zzg();
        zzu();
        zzaz zzazVarZzz = zzz(strZzc2, zzx(strZzc2), zzB(strZzc2), zzanVarZzd);
        zzicVar.zzaD(((Boolean) Preconditions.checkNotNull(zzazVarZzz.zzj())).booleanValue());
        if (!TextUtils.isEmpty(zzazVarZzz.zzk())) {
            zzicVar.zzaF(zzazVarZzz.zzk());
        }
        zzaW().zzg();
        zzu();
        Iterator it = zzicVar.zzk().iterator();
        while (true) {
            if (it.hasNext()) {
                zziuVar = (com.google.android.gms.internal.measurement.zziu) it.next();
                if ("_npa".equals(zziuVar.zzc())) {
                    break;
                }
            } else {
                zziuVar = null;
                break;
            }
        }
        if (zziuVar != null) {
            zzjk zzjkVar = zzjk.AD_PERSONALIZATION;
            if (zzanVarZzd.zza(zzjkVar) == zzam.UNSET) {
                zzpn zzpnVarZzm = zzj().zzm(zzhVar.zzc(), "_npa");
                if (zzpnVarZzm != null) {
                    String str = zzpnVarZzm.zzb;
                    if ("tcf".equals(str)) {
                        zzanVarZzd.zzc(zzjkVar, zzam.TCF);
                    } else if (MBridgeConstans.DYNAMIC_VIEW_WX_APP.equals(str)) {
                        zzanVarZzd.zzc(zzjkVar, zzam.API);
                    } else {
                        zzanVarZzd.zzc(zzjkVar, zzam.MANIFEST);
                    }
                } else {
                    Boolean boolZzae = zzhVar.zzae();
                    if (boolZzae == null || ((boolZzae.booleanValue() && zziuVar.zzg() != 1) || !(boolZzae.booleanValue() || zziuVar.zzg() == 0))) {
                        zzanVarZzd.zzc(zzjkVar, zzam.API);
                    } else {
                        zzanVarZzd.zzc(zzjkVar, zzam.MANIFEST);
                    }
                }
            }
        } else {
            int iZzaC = zzaC(zzhVar.zzc(), zzanVarZzd);
            com.google.android.gms.internal.measurement.zzit zzitVarZzm = com.google.android.gms.internal.measurement.zziu.zzm();
            zzitVarZzm.zzb("_npa");
            zzitVarZzm.zza(zzaZ().currentTimeMillis());
            zzitVarZzm.zze(iZzaC);
            zzicVar.zzo((com.google.android.gms.internal.measurement.zziu) zzitVarZzm.zzbc());
            zzaV().zzk().zzc("Setting user property", "non_personalized_ads(_npa)", Integer.valueOf(iZzaC));
        }
        zzicVar.zzaB(zzanVarZzd.toString());
        boolean zZzy = this.zzc.zzy(zzhVar.zzc());
        List listZzb = zzicVar.zzb();
        int i = 0;
        for (int i2 = 0; i2 < listZzb.size(); i2++) {
            if ("_tcf".equals(((com.google.android.gms.internal.measurement.zzhs) listZzb.get(i2)).zzd())) {
                com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) ((com.google.android.gms.internal.measurement.zzhs) listZzb.get(i2)).zzcl();
                List listZza = zzhrVar.zza();
                int i3 = 0;
                while (true) {
                    if (i3 >= listZza.size()) {
                        break;
                    }
                    if ("_tcfd".equals(((com.google.android.gms.internal.measurement.zzhw) listZza.get(i3)).zzb())) {
                        String strZzd = ((com.google.android.gms.internal.measurement.zzhw) listZza.get(i3)).zzd();
                        if (zZzy && strZzd.length() > 4) {
                            char[] charArray = strZzd.toCharArray();
                            int i4 = 1;
                            while (true) {
                                if (i4 >= 64) {
                                    break;
                                }
                                if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i4)) {
                                    i = i4;
                                    break;
                                }
                                i4++;
                            }
                            charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i | 1);
                            strZzd = String.valueOf(charArray);
                        }
                        com.google.android.gms.internal.measurement.zzhv zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                        zzhvVarZzn.zzb("_tcfd");
                        zzhvVarZzn.zzd(strZzd);
                        zzhrVar.zze(i3, zzhvVarZzn);
                    } else {
                        i3++;
                    }
                }
                zzicVar.zzf(i2, zzhrVar);
                return;
            }
        }
    }

    final void zzJ(zzh zzhVar, com.google.android.gms.internal.measurement.zzic zzicVar) {
        zzaW().zzg();
        zzu();
        com.google.android.gms.internal.measurement.zzgx zzgxVarZzr = com.google.android.gms.internal.measurement.zzha.zzr();
        byte[] bArrZzaJ = zzhVar.zzaJ();
        if (bArrZzaJ != null) {
            try {
                zzgxVarZzr = (com.google.android.gms.internal.measurement.zzgx) zzpk.zzw(zzgxVarZzr, bArrZzaJ);
            } catch (com.google.android.gms.internal.measurement.zzmr unused) {
                zzaV().zze().zzb("Failed to parse locally stored ad campaign info. appId", zzgu.zzl(zzhVar.zzc()));
            }
        }
        for (com.google.android.gms.internal.measurement.zzhs zzhsVar : zzicVar.zzb()) {
            if (zzhsVar.zzd().equals(Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN)) {
                String str = (String) zzpk.zzJ(zzhsVar, "gclid", "");
                String str2 = (String) zzpk.zzJ(zzhsVar, "gbraid", "");
                String str3 = (String) zzpk.zzJ(zzhsVar, "gad_source", "");
                String[] strArrSplit = ((String) zzfy.zzbg.zzb(null)).split(f.f4369a);
                zzp();
                if (!zzpk.zzG(zzhsVar, strArrSplit).isEmpty()) {
                    long jLongValue = ((Long) zzpk.zzJ(zzhsVar, "click_timestamp", 0L)).longValue();
                    if (jLongValue <= 0) {
                        jLongValue = zzhsVar.zzf();
                    }
                    if ("referrer API v2".equals(zzpk.zzI(zzhsVar, "_cis"))) {
                        if (jLongValue > zzgxVarZzr.zzo()) {
                            if (str.isEmpty()) {
                                zzgxVarZzr.zzj();
                            } else {
                                zzgxVarZzr.zzi(str);
                            }
                            if (str2.isEmpty()) {
                                zzgxVarZzr.zzl();
                            } else {
                                zzgxVarZzr.zzk(str2);
                            }
                            if (str3.isEmpty()) {
                                zzgxVarZzr.zzn();
                            } else {
                                zzgxVarZzr.zzm(str3);
                            }
                            zzgxVarZzr.zzp(jLongValue);
                            zzgxVarZzr.zzs();
                            zzgxVarZzr.zzt(zzaD(zzhsVar));
                        }
                    } else if (jLongValue > zzgxVarZzr.zzg()) {
                        if (str.isEmpty()) {
                            zzgxVarZzr.zzb();
                        } else {
                            zzgxVarZzr.zza(str);
                        }
                        if (str2.isEmpty()) {
                            zzgxVarZzr.zzd();
                        } else {
                            zzgxVarZzr.zzc(str2);
                        }
                        if (str3.isEmpty()) {
                            zzgxVarZzr.zzf();
                        } else {
                            zzgxVarZzr.zze(str3);
                        }
                        zzgxVarZzr.zzh(jLongValue);
                        zzgxVarZzr.zzq();
                        zzgxVarZzr.zzr(zzaD(zzhsVar));
                    }
                }
            }
        }
        if (!((com.google.android.gms.internal.measurement.zzha) zzgxVarZzr.zzbc()).equals(com.google.android.gms.internal.measurement.zzha.zzs())) {
            zzicVar.zzaM((com.google.android.gms.internal.measurement.zzha) zzgxVarZzr.zzbc());
        }
        zzhVar.zzaI(((com.google.android.gms.internal.measurement.zzha) zzgxVarZzr.zzbc()).zzcc());
        if (zzhVar.zza()) {
            zzj().zzv(zzhVar, false, false);
        }
        if (zzd().zzp(null, zzfy.zzbf)) {
            zzj().zzk(zzhVar.zzc(), "_lgclid");
        }
    }

    final String zzK(zzjl zzjlVar) {
        if (!zzjlVar.zzo(zzjk.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        zzt().zzf().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void zzL(List list) {
        Preconditions.checkArgument(!list.isEmpty());
        if (this.zzz != null) {
            zzaV().zzb().zza("Set uploading progress before finishing the previous upload");
        } else {
            this.zzz = new ArrayList(list);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0108 A[Catch: all -> 0x01b9, DONT_GENERATE, PHI: r0 r6 r8
      0x0108: PHI (r0v25 java.lang.Object) = (r0v34 java.lang.Object), (r0v35 java.lang.Object), (r0v36 java.lang.Object) binds: [B:43:0x0125, B:37:0x0110, B:33:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r6v10 long) = (r6v6 long), (r6v11 long), (r6v6 long) binds: [B:43:0x0125, B:37:0x0110, B:33:0x0106] A[DONT_GENERATE, DONT_INLINE]
      0x0108: PHI (r8v13 ??) = (r8v22 ??), (r8v23 ??), (r8v24 ??) binds: [B:43:0x0125, B:37:0x0110, B:33:0x0106] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01b9, blocks: (B:3:0x000e, B:5:0x001d, B:6:0x002c, B:8:0x0032, B:9:0x0041, B:11:0x0049, B:12:0x004e, B:14:0x0059, B:15:0x0068, B:17:0x0072, B:18:0x0084, B:20:0x00a3, B:22:0x00a9, B:23:0x00ac, B:25:0x00c5, B:26:0x00dc, B:28:0x00ec, B:30:0x00f2, B:34:0x0108, B:45:0x0128, B:47:0x012d, B:48:0x0130, B:49:0x0131, B:50:0x0136, B:56:0x0173, B:70:0x0198, B:72:0x019e, B:74:0x01a8, B:80:0x01b5, B:81:0x01b8, B:31:0x00f6, B:36:0x010c, B:42:0x0116), top: B:92:0x000e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0173 A[Catch: all -> 0x01b9, PHI: r0 r4 r8
      0x0173: PHI (r0v8 ??) = (r0v46 ??), (r0v47 ??), (r0v48 ??) binds: [B:59:0x017b, B:55:0x0171, B:68:0x0195] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r4v5 ??) = (r4v17 ??), (r4v18 ??), (r4v19 ??) binds: [B:59:0x017b, B:55:0x0171, B:68:0x0195] A[DONT_GENERATE, DONT_INLINE]
      0x0173: PHI (r8v2 ??) = (r8v33 ??), (r8v17 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), (r8v34 ??) binds: [B:59:0x017b, B:55:0x0171, B:68:0x0195] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x01b9, blocks: (B:3:0x000e, B:5:0x001d, B:6:0x002c, B:8:0x0032, B:9:0x0041, B:11:0x0049, B:12:0x004e, B:14:0x0059, B:15:0x0068, B:17:0x0072, B:18:0x0084, B:20:0x00a3, B:22:0x00a9, B:23:0x00ac, B:25:0x00c5, B:26:0x00dc, B:28:0x00ec, B:30:0x00f2, B:34:0x0108, B:45:0x0128, B:47:0x012d, B:48:0x0130, B:49:0x0131, B:50:0x0136, B:56:0x0173, B:70:0x0198, B:72:0x019e, B:74:0x01a8, B:80:0x01b5, B:81:0x01b8, B:31:0x00f6, B:36:0x010c, B:42:0x0116), top: B:92:0x000e, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019e A[Catch: all -> 0x01b9, TryCatch #5 {all -> 0x01b9, blocks: (B:3:0x000e, B:5:0x001d, B:6:0x002c, B:8:0x0032, B:9:0x0041, B:11:0x0049, B:12:0x004e, B:14:0x0059, B:15:0x0068, B:17:0x0072, B:18:0x0084, B:20:0x00a3, B:22:0x00a9, B:23:0x00ac, B:25:0x00c5, B:26:0x00dc, B:28:0x00ec, B:30:0x00f2, B:34:0x0108, B:45:0x0128, B:47:0x012d, B:48:0x0130, B:49:0x0131, B:50:0x0136, B:56:0x0173, B:70:0x0198, B:72:0x019e, B:74:0x01a8, B:80:0x01b5, B:81:0x01b8, B:31:0x00f6, B:36:0x010c, B:42:0x0116), top: B:92:0x000e, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.google.android.gms.measurement.internal.zzav] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v43 */
    /* JADX WARN: Type inference failed for: r0v44 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47 */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.android.gms.measurement.internal.zzpg] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [com.google.android.gms.measurement.internal.zzav, com.google.android.gms.measurement.internal.zzje, com.google.android.gms.measurement.internal.zzos] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.google.android.gms.measurement.internal.zzje] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:85:0x01ab -> B:93:0x01ab). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzM() {
        long jZzF;
        Throwable th;
        SQLiteException e;
        ?? r4;
        ?? r0;
        boolean zIsEmpty;
        ?? r8;
        Object obj;
        ?? r82;
        Object obj2;
        boolean zMoveToFirst;
        zzaW().zzg();
        zzu();
        ?? RawQuery = 1;
        this.zzw = true;
        try {
            zzic zzicVar = this.zzn;
            zzicVar.zzaU();
            Boolean boolZzJ = zzicVar.zzt().zzJ();
            if (boolZzJ == null) {
                zzaV().zze().zza("Upload data called on the client side before use of service was decided");
            } else if (boolZzJ.booleanValue()) {
                zzaV().zzb().zza("Upload called in the client side when service should be used");
            } else if (this.zza > 0) {
                zzaL();
            } else {
                zzaW().zzg();
                if (this.zzz != null) {
                    zzaV().zzk().zza("Uploading requested multiple times");
                } else if (zzi().zzb()) {
                    long jCurrentTimeMillis = zzaZ().currentTimeMillis();
                    ?? r83 = 0;
                    RawQuery = 0;
                    RawQuery = 0;
                    RawQuery = 0;
                    RawQuery = 0;
                    ?? r84 = 0;
                    RawQuery = 0;
                    ?? RawQuery2 = 0;
                    int iZzm = zzd().zzm(null, zzfy.zzai);
                    zzd();
                    long jZzF2 = jCurrentTimeMillis - zzal.zzF();
                    for (int i = 0; i < iZzm && zzaG(null, jZzF2); i++) {
                    }
                    zzqp.zza();
                    zzaW().zzg();
                    zzav();
                    long jZza = this.zzk.zzd.zza();
                    if (jZza != 0) {
                        zzaV().zzj().zzb("Uploading events. Elapsed time since last upload attempt (ms)", Long.valueOf(Math.abs(jCurrentTimeMillis - jZza)));
                    }
                    ?? ZzF = zzj().zzF();
                    long j = -1;
                    if (TextUtils.isEmpty(ZzF)) {
                        try {
                            this.zzB = -1L;
                            ZzF = zzj();
                            zzd();
                            jZzF = jCurrentTimeMillis - zzal.zzF();
                            ZzF.zzg();
                            ZzF.zzaw();
                        } catch (Throwable th2) {
                            th = th2;
                            r83 = RawQuery;
                        }
                        try {
                            RawQuery = ZzF.zze().rawQuery("select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;", new String[]{String.valueOf(jZzF)});
                            try {
                            } catch (SQLiteException e2) {
                                e = e2;
                                zzgs zzgsVarZzb = ZzF.zzu.zzaV().zzb();
                                String str = "Error selecting expired configs";
                                zzgsVarZzb.zzb("Error selecting expired configs", e);
                                ZzF = str;
                                RawQuery2 = RawQuery2;
                                r0 = RawQuery;
                                r4 = str;
                                r84 = RawQuery2;
                                if (RawQuery != 0) {
                                }
                            }
                        } catch (SQLiteException e3) {
                            e = e3;
                            RawQuery = 0;
                            zzgs zzgsVarZzb2 = ZzF.zzu.zzaV().zzb();
                            String str2 = "Error selecting expired configs";
                            zzgsVarZzb2.zzb("Error selecting expired configs", e);
                            ZzF = str2;
                            RawQuery2 = RawQuery2;
                            r0 = RawQuery;
                            r4 = str2;
                            r84 = RawQuery2;
                            if (RawQuery != 0) {
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (r83 != 0) {
                                r83.close();
                            }
                            throw th;
                        }
                        if (RawQuery.moveToFirst()) {
                            String string = RawQuery.getString(0);
                            ZzF = ZzF;
                            RawQuery2 = string;
                            r0 = RawQuery;
                            r4 = ZzF;
                            r84 = string;
                            if (RawQuery != 0) {
                            }
                            zIsEmpty = TextUtils.isEmpty(RawQuery2);
                            RawQuery = zIsEmpty;
                            if (!zIsEmpty) {
                            }
                        } else {
                            ZzF.zzu.zzaV().zzk().zza("No expired configs for apps with pending events");
                            ZzF = ZzF;
                            r0 = RawQuery;
                            r4 = ZzF;
                            if (RawQuery != 0) {
                                r0.close();
                                ZzF = r4;
                                RawQuery2 = r84;
                            }
                            zIsEmpty = TextUtils.isEmpty(RawQuery2);
                            RawQuery = zIsEmpty;
                            if (!zIsEmpty) {
                                zzh zzhVarZzu = zzj().zzu(RawQuery2);
                                RawQuery = zzhVarZzu;
                                if (zzhVarZzu != null) {
                                    zzW(zzhVarZzu);
                                    RawQuery = zzhVarZzu;
                                }
                            }
                        }
                    } else {
                        int i2 = (this.zzB > (-1L) ? 1 : (this.zzB == (-1L) ? 0 : -1));
                        RawQuery = i2;
                        if (i2 == 0) {
                            zzav zzavVarZzj = zzj();
                            try {
                                try {
                                    RawQuery2 = zzavVarZzj.zze().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                                    zMoveToFirst = RawQuery2.moveToFirst();
                                    obj2 = zzavVarZzj;
                                    r82 = RawQuery2;
                                    obj = zzavVarZzj;
                                    r8 = RawQuery2;
                                } catch (SQLiteException e4) {
                                    zzgs zzgsVarZzb3 = zzavVarZzj.zzu.zzaV().zzb();
                                    zzgsVarZzb3.zzb("Error querying raw events", e4);
                                    obj2 = zzgsVarZzb3;
                                    r82 = RawQuery2;
                                    obj = zzgsVarZzb3;
                                    r8 = RawQuery2;
                                    if (RawQuery2 != 0) {
                                    }
                                    this.zzB = j;
                                    RawQuery = obj;
                                    RawQuery2 = r8;
                                    zzN(ZzF, jCurrentTimeMillis);
                                }
                                if (zMoveToFirst) {
                                    j = RawQuery2.getLong(0);
                                    obj2 = zzavVarZzj;
                                    r82 = RawQuery2;
                                    obj = zzavVarZzj;
                                    r8 = RawQuery2;
                                    if (RawQuery2 != 0) {
                                    }
                                    this.zzB = j;
                                    RawQuery = obj;
                                    RawQuery2 = r8;
                                } else {
                                    this.zzB = j;
                                    RawQuery = obj;
                                    RawQuery2 = r8;
                                }
                            } finally {
                                if (RawQuery2 != 0) {
                                    RawQuery2.close();
                                }
                            }
                        }
                        zzN(ZzF, jCurrentTimeMillis);
                    }
                } else {
                    zzaV().zzk().zza("Network not connected, ignoring upload request");
                    zzaL();
                }
            }
        } finally {
            this.zzw = false;
            zzaM();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0447 A[PHI: r10 r16 r17
      0x0447: PHI (r10v39 java.util.List) = (r10v51 java.util.List), (r10v38 java.util.List) binds: [B:167:0x0474, B:155:0x0445] A[DONT_GENERATE, DONT_INLINE]
      0x0447: PHI (r16v7 java.util.List) = (r16v12 java.util.List), (r16v14 java.util.List) binds: [B:167:0x0474, B:155:0x0445] A[DONT_GENERATE, DONT_INLINE]
      0x0447: PHI (r17v4 android.database.Cursor) = (r17v8 android.database.Cursor), (r17v11 android.database.Cursor) binds: [B:167:0x0474, B:155:0x0445] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0552  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x056d  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05e9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0612  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x09b3  */
    /* JADX WARN: Removed duplicated region for block: B:454:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:456:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:457:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0214  */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r32v0, types: [com.google.android.gms.measurement.internal.zzpg] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzN(String str, long j) throws Throwable {
        ?? r14;
        long j2;
        Cursor cursorQuery;
        List listEmptyList;
        List<Pair> listSubList;
        zzjl zzjlVarZzB;
        zzjk zzjkVar;
        com.google.android.gms.internal.measurement.zzhz zzhzVarZzh;
        int size;
        int i;
        boolean z;
        String strZzi;
        String string;
        zzot zzotVar;
        boolean z2;
        List list;
        boolean z3;
        int i2;
        String strZzG;
        Cursor cursor;
        List list2;
        Cursor cursor2;
        Iterator it;
        List list3;
        int i3;
        int i4;
        SQLiteDatabase sQLiteDatabaseZze;
        long jCurrentTimeMillis;
        Cursor cursorQuery2;
        byte[] blob;
        zzpk zzpkVarZzp;
        long jZzg;
        long jZzg2;
        int iZzm = zzd().zzm(str, zzfy.zzg);
        int i5 = 0;
        int iMax = Math.max(0, zzd().zzm(str, zzfy.zzh));
        zzav zzavVarZzj = zzj();
        zzavVarZzj.zzg();
        zzavVarZzj.zzaw();
        int i6 = 1;
        Preconditions.checkArgument(iZzm > 0);
        ?? r10 = iMax > 0 ? 1 : 0;
        Preconditions.checkArgument(r10);
        Preconditions.checkNotEmpty(str);
        try {
            try {
                try {
                    j2 = -1;
                    try {
                        cursorQuery = zzavVarZzj.zze().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(iZzm));
                        try {
                        } catch (SQLiteException e) {
                            e = e;
                            zzavVarZzj.zzu.zzaV().zzb().zzc("Error querying bundles. appId", zzgu.zzl(str), e);
                            listEmptyList = Collections.emptyList();
                            if (cursorQuery != null) {
                            }
                            listSubList = listEmptyList;
                            if (!listSubList.isEmpty()) {
                            }
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        cursorQuery = null;
                        zzavVarZzj.zzu.zzaV().zzb().zzc("Error querying bundles. appId", zzgu.zzl(str), e);
                        listEmptyList = Collections.emptyList();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        listSubList = listEmptyList;
                        if (!listSubList.isEmpty()) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r14 = 0;
                    if (r14 != 0) {
                        r14.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                j2 = -1;
            }
            if (cursorQuery.moveToFirst()) {
                listSubList = new ArrayList();
                int length = 0;
                while (true) {
                    long j3 = cursorQuery.getLong(i5);
                    try {
                        blob = cursorQuery.getBlob(i6);
                        zzpkVarZzp = zzavVarZzj.zzg.zzp();
                    } catch (IOException e4) {
                        zzavVarZzj.zzu.zzaV().zzb().zzc("Failed to unzip queued bundle. appId", zzgu.zzl(str), e4);
                    }
                    try {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(blob);
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i7 = gZIPInputStream.read(bArr);
                            if (i7 <= 0) {
                                break;
                            }
                            ByteArrayInputStream byteArrayInputStream2 = byteArrayInputStream;
                            byteArrayOutputStream.write(bArr, 0, i7);
                            byteArrayInputStream = byteArrayInputStream2;
                        }
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        if (!listSubList.isEmpty() && byteArray.length + length > iMax) {
                            break;
                        }
                        try {
                            com.google.android.gms.internal.measurement.zzic zzicVar = (com.google.android.gms.internal.measurement.zzic) zzpk.zzw(com.google.android.gms.internal.measurement.zzid.zzaE(), byteArray);
                            if (!listSubList.isEmpty()) {
                                com.google.android.gms.internal.measurement.zzid zzidVar = (com.google.android.gms.internal.measurement.zzid) ((Pair) listSubList.get(0)).first;
                                com.google.android.gms.internal.measurement.zzid zzidVar2 = (com.google.android.gms.internal.measurement.zzid) zzicVar.zzbc();
                                if (!zzidVar.zzaf().equals(zzidVar2.zzaf()) || !zzidVar.zzam().equals(zzidVar2.zzam()) || zzidVar.zzao() != zzidVar2.zzao() || !zzidVar.zzaq().equals(zzidVar2.zzaq())) {
                                    break;
                                }
                                Iterator it2 = zzidVar.zzf().iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        jZzg = -1;
                                        break;
                                    }
                                    com.google.android.gms.internal.measurement.zziu zziuVar = (com.google.android.gms.internal.measurement.zziu) it2.next();
                                    Iterator it3 = it2;
                                    if ("_npa".equals(zziuVar.zzc())) {
                                        jZzg = zziuVar.zzg();
                                        break;
                                    }
                                    it2 = it3;
                                }
                                Iterator it4 = zzidVar2.zzf().iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        jZzg2 = -1;
                                        break;
                                    }
                                    com.google.android.gms.internal.measurement.zziu zziuVar2 = (com.google.android.gms.internal.measurement.zziu) it4.next();
                                    if ("_npa".equals(zziuVar2.zzc())) {
                                        jZzg2 = zziuVar2.zzg();
                                        break;
                                    }
                                }
                                if (jZzg != jZzg2) {
                                    break;
                                }
                            }
                            if (!cursorQuery.isNull(2)) {
                                zzicVar.zzao(cursorQuery.getInt(2));
                            }
                            length += byteArray.length;
                            listSubList.add(Pair.create((com.google.android.gms.internal.measurement.zzid) zzicVar.zzbc(), Long.valueOf(j3)));
                        } catch (IOException e5) {
                            zzavVarZzj.zzu.zzaV().zzb().zzc("Failed to merge queued bundle. appId", zzgu.zzl(str), e5);
                        }
                        if (!cursorQuery.moveToNext() || length > iMax) {
                            break;
                        }
                        i5 = 0;
                        i6 = 1;
                    } catch (IOException e6) {
                        zzpkVarZzp.zzu.zzaV().zzb().zzb("Failed to ungzip content", e6);
                        throw e6;
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                if (!listSubList.isEmpty()) {
                }
            } else {
                listEmptyList = Collections.emptyList();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                listSubList = listEmptyList;
                if (!listSubList.isEmpty()) {
                    return;
                }
                com.google.android.gms.internal.measurement.zzpo.zza();
                zzal zzalVarZzd = zzd();
                zzfx zzfxVar = zzfy.zzbh;
                if (zzalVarZzd.zzp(null, zzfxVar)) {
                    com.google.android.gms.internal.measurement.zzpo.zza();
                    if (zzd().zzp(null, zzfxVar)) {
                        if (zzB(str).zzo(zzjk.ANALYTICS_STORAGE) || !zzh().zzB(str)) {
                            ArrayList arrayList = new ArrayList(listSubList.size());
                            zzav zzavVarZzj2 = zzj();
                            Preconditions.checkNotEmpty(str);
                            zzavVarZzj2.zzg();
                            zzavVarZzj2.zzaw();
                            List arrayList2 = new ArrayList();
                            try {
                                try {
                                    sQLiteDatabaseZze = zzavVarZzj2.zze();
                                    jCurrentTimeMillis = zzavVarZzj2.zzu.zzaZ().currentTimeMillis();
                                    cursorQuery2 = sQLiteDatabaseZze.query("no_data_mode_events", new String[]{"data"}, "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str, String.valueOf(jCurrentTimeMillis)}, null, null, "rowid", null);
                                    list2 = listSubList;
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    list2 = listSubList;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                cursor = null;
                            }
                            try {
                            } catch (SQLiteException e8) {
                                e = e8;
                                cursor2 = cursorQuery2;
                                zzavVarZzj2.zzu.zzaV().zzb().zzc("Error flushing NO_DATA mode events. appId", zzgu.zzl(str), e);
                                arrayList2 = Collections.emptyList();
                                if (cursor2 != null) {
                                }
                                it = list2.iterator();
                                boolean z4 = true;
                                while (it.hasNext()) {
                                }
                                listSubList = arrayList;
                                if (listSubList.isEmpty()) {
                                }
                                zzjlVarZzB = zzB(str);
                                zzjkVar = zzjk.AD_STORAGE;
                                if (zzjlVarZzB.zzo(zzjkVar)) {
                                }
                                zzhzVarZzh = com.google.android.gms.internal.measurement.zzib.zzh();
                                size = listSubList.size();
                                ArrayList arrayList3 = new ArrayList(listSubList.size());
                                if (zzd().zzC(str)) {
                                }
                                boolean zZzo = zzB(str).zzo(zzjkVar);
                                boolean zZzo2 = zzB(str).zzo(zzjk.ANALYTICS_STORAGE);
                                zzrb.zza();
                                boolean zZzp = zzd().zzp(str, zzfy.zzaM);
                                zzou zzouVar = this.zzl;
                                zzot zzotVarZza = zzouVar.zza(str);
                                i = 0;
                                while (i < size) {
                                }
                                if (zzhzVarZzh.zzb() != 0) {
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                cursor2 = cursorQuery2;
                                cursor = cursor2;
                                if (cursor != null) {
                                }
                                throw th;
                            }
                            if (cursorQuery2.moveToFirst()) {
                                while (true) {
                                    try {
                                        arrayList2.add((com.google.android.gms.internal.measurement.zzhs) ((com.google.android.gms.internal.measurement.zzhr) zzpk.zzw(com.google.android.gms.internal.measurement.zzhs.zzk(), cursorQuery2.getBlob(0))).zzbc());
                                        cursor2 = cursorQuery2;
                                    } catch (com.google.android.gms.internal.measurement.zzmr e9) {
                                        cursor2 = cursorQuery2;
                                        try {
                                            try {
                                                zzavVarZzj2.zzu.zzaV().zzh().zzc("Failed to parse stored NO_DATA mode event, appId", zzgu.zzl(str), e9);
                                            } catch (SQLiteException e10) {
                                                e = e10;
                                                zzavVarZzj2.zzu.zzaV().zzb().zzc("Error flushing NO_DATA mode events. appId", zzgu.zzl(str), e);
                                                arrayList2 = Collections.emptyList();
                                                if (cursor2 != null) {
                                                }
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            cursor = cursor2;
                                            if (cursor != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    if (!cursor2.moveToNext()) {
                                        break;
                                    } else {
                                        cursorQuery2 = cursor2;
                                    }
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    throw th;
                                }
                                cursor2.close();
                                try {
                                    int iDelete = sQLiteDatabaseZze.delete("no_data_mode_events", "app_id=? AND timestamp_millis <= CAST(? AS INTEGER)", new String[]{str, String.valueOf(jCurrentTimeMillis)});
                                    zzgs zzgsVarZzk = zzavVarZzj2.zzu.zzaV().zzk();
                                    StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 34);
                                    sb.append("Pruned ");
                                    sb.append(iDelete);
                                    sb.append(" NO_DATA mode events. appId");
                                    zzgsVarZzk.zzb(sb.toString(), str);
                                } catch (SQLiteException e11) {
                                    e = e11;
                                    cursor2 = null;
                                    zzavVarZzj2.zzu.zzaV().zzb().zzc("Error flushing NO_DATA mode events. appId", zzgu.zzl(str), e);
                                    arrayList2 = Collections.emptyList();
                                    if (cursor2 != null) {
                                    }
                                }
                            } else {
                                cursor2 = cursorQuery2;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                            }
                            it = list2.iterator();
                            boolean z42 = true;
                            while (it.hasNext()) {
                                Pair pair = (Pair) it.next();
                                com.google.android.gms.internal.measurement.zzic zzicVar2 = (com.google.android.gms.internal.measurement.zzic) ((com.google.android.gms.internal.measurement.zzid) pair.first).zzcl();
                                if (z42 && !arrayList2.isEmpty()) {
                                    List listZzb = zzicVar2.zzb();
                                    zzicVar2.zzi();
                                    zzicVar2.zzh(arrayList2);
                                    zzicVar2.zzh(listZzb);
                                    z42 = false;
                                }
                                com.google.android.gms.internal.measurement.zzhh zzhhVarZzb = com.google.android.gms.internal.measurement.zzho.zzb();
                                com.google.android.gms.internal.measurement.zzgf zzgfVarZzx = zzh().zzx(str);
                                ArrayList arrayList4 = new ArrayList();
                                if (zzgfVarZzx != null) {
                                    for (com.google.android.gms.internal.measurement.zzfu zzfuVar : zzgfVarZzx.zza()) {
                                        com.google.android.gms.internal.measurement.zzhk zzhkVarZza = com.google.android.gms.internal.measurement.zzhl.zza();
                                        int iZzb = zzfuVar.zzb();
                                        zzji zzjiVar = zzji.UNINITIALIZED;
                                        Iterator it5 = it;
                                        int i8 = iZzb - 1;
                                        boolean z5 = z42;
                                        if (i8 == 1) {
                                            list3 = arrayList2;
                                            i3 = 3;
                                            i4 = 2;
                                        } else if (i8 != 2) {
                                            list3 = arrayList2;
                                            i3 = 3;
                                            i4 = i8 != 3 ? i8 != 4 ? 1 : 5 : 4;
                                        } else {
                                            list3 = arrayList2;
                                            i3 = 3;
                                            i4 = 3;
                                        }
                                        zzhkVarZza.zza(i4);
                                        int iZzd = zzfuVar.zzd() - 1;
                                        zzhkVarZza.zzb(iZzd != 1 ? iZzd != 2 ? 1 : i3 : 2);
                                        arrayList4.add((com.google.android.gms.internal.measurement.zzhl) zzhkVarZza.zzbc());
                                        z42 = z5;
                                        it = it5;
                                        arrayList2 = list3;
                                    }
                                }
                                Iterator it6 = it;
                                boolean z6 = z42;
                                List list4 = arrayList2;
                                zzhhVarZzb.zza(arrayList4);
                                zzicVar2.zzaQ(zzhhVarZzb);
                                arrayList.add(Pair.create((com.google.android.gms.internal.measurement.zzid) zzicVar2.zzbc(), (Long) pair.second));
                                z42 = z6;
                                it = it6;
                                arrayList2 = list4;
                            }
                            listSubList = arrayList;
                        } else {
                            List listAsList = Arrays.asList(((String) zzfy.zzbi.zzb(null)).split(f.f4369a));
                            for (Pair pair2 : listSubList) {
                                try {
                                    zzj().zzH(((Long) pair2.second).longValue());
                                    for (com.google.android.gms.internal.measurement.zzhs zzhsVar : ((com.google.android.gms.internal.measurement.zzid) pair2.first).zzc()) {
                                        if (listAsList.contains(zzhsVar.zzd())) {
                                            if (zzhsVar.zzd().equals("_f") || zzhsVar.zzd().equals("_v")) {
                                                com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzhsVar.zzcl();
                                                zzp();
                                                zzpk.zzC(zzhrVar, "_dac", 1L);
                                                zzhsVar = (com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbc();
                                            }
                                            zzav zzavVarZzj3 = zzj();
                                            zzavVarZzj3.zzg();
                                            zzavVarZzj3.zzaw();
                                            Preconditions.checkNotNull(zzhsVar);
                                            Preconditions.checkNotEmpty(str);
                                            zzic zzicVar3 = zzavVarZzj3.zzu;
                                            zzicVar3.zzaV().zzk().zzb("Caching events in NO_DATA mode", zzhsVar);
                                            ContentValues contentValues = new ContentValues();
                                            contentValues.put("app_id", str);
                                            contentValues.put("name", zzhsVar.zzd());
                                            contentValues.put("data", zzhsVar.zzcc());
                                            contentValues.put("timestamp_millis", Long.valueOf(zzhsVar.zzf()));
                                            try {
                                                if (zzavVarZzj3.zze().insert("no_data_mode_events", null, contentValues) == j2) {
                                                    zzicVar3.zzaV().zzb().zzb("Failed to insert NO_DATA mode event (got -1). appId", zzgu.zzl(str));
                                                }
                                            } catch (SQLiteException e12) {
                                                zzavVarZzj3.zzu.zzaV().zzb().zzc("Error storing NO_DATA mode event. appId", zzgu.zzl(str), e12);
                                            }
                                        }
                                    }
                                } catch (SQLiteException unused) {
                                    zzaV().zzh().zzb("Failed handling NO_DATA mode bundles. appId", str);
                                }
                            }
                            listSubList = Collections.emptyList();
                        }
                    }
                    if (listSubList.isEmpty()) {
                        return;
                    }
                }
                zzjlVarZzB = zzB(str);
                zzjkVar = zzjk.AD_STORAGE;
                if (zzjlVarZzB.zzo(zzjkVar)) {
                    Iterator it7 = listSubList.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            strZzG = null;
                            break;
                        }
                        com.google.android.gms.internal.measurement.zzid zzidVar3 = (com.google.android.gms.internal.measurement.zzid) ((Pair) it7.next()).first;
                        if (!zzidVar3.zzG().isEmpty()) {
                            strZzG = zzidVar3.zzG();
                            break;
                        }
                    }
                    if (strZzG != null) {
                        int i9 = 0;
                        while (true) {
                            if (i9 >= listSubList.size()) {
                                break;
                            }
                            com.google.android.gms.internal.measurement.zzid zzidVar4 = (com.google.android.gms.internal.measurement.zzid) ((Pair) listSubList.get(i9)).first;
                            if (!zzidVar4.zzG().isEmpty() && !zzidVar4.zzG().equals(strZzG)) {
                                listSubList = listSubList.subList(0, i9);
                                break;
                            }
                            i9++;
                        }
                    }
                }
                zzhzVarZzh = com.google.android.gms.internal.measurement.zzib.zzh();
                size = listSubList.size();
                ArrayList arrayList32 = new ArrayList(listSubList.size());
                boolean z7 = !zzd().zzC(str) && zzB(str).zzo(zzjkVar);
                boolean zZzo3 = zzB(str).zzo(zzjkVar);
                boolean zZzo22 = zzB(str).zzo(zzjk.ANALYTICS_STORAGE);
                zzrb.zza();
                boolean zZzp2 = zzd().zzp(str, zzfy.zzaM);
                zzou zzouVar2 = this.zzl;
                zzot zzotVarZza2 = zzouVar2.zza(str);
                i = 0;
                while (i < size) {
                    boolean z8 = zZzo3;
                    com.google.android.gms.internal.measurement.zzic zzicVar4 = (com.google.android.gms.internal.measurement.zzic) ((com.google.android.gms.internal.measurement.zzid) ((Pair) listSubList.get(i)).first).zzcl();
                    int i10 = size;
                    arrayList32.add((Long) ((Pair) listSubList.get(i)).second);
                    zzd().zzi();
                    boolean z9 = z7;
                    boolean z10 = zZzo22;
                    zzicVar4.zzO(133005L);
                    zzicVar4.zzs(j);
                    this.zzn.zzaU();
                    zzicVar4.zzae(false);
                    if (!z9) {
                        zzicVar4.zzan();
                    }
                    if (!z8) {
                        zzicVar4.zzR();
                        zzicVar4.zzU();
                    }
                    if (!z10) {
                        zzicVar4.zzX();
                    }
                    zzS(str, zzicVar4);
                    if (!zZzp2) {
                        zzicVar4.zzav();
                    }
                    if (!z10) {
                        zzicVar4.zzag();
                    }
                    String strZzP = zzicVar4.zzP();
                    if (TextUtils.isEmpty(strZzP) || strZzP.equals("00000000-0000-0000-0000-000000000000")) {
                        ArrayList arrayList5 = new ArrayList(zzicVar4.zzb());
                        Iterator it8 = arrayList5.iterator();
                        z2 = z9;
                        Long lValueOf = null;
                        Long lValueOf2 = null;
                        boolean z11 = false;
                        boolean z12 = false;
                        while (it8.hasNext()) {
                            List list5 = listSubList;
                            com.google.android.gms.internal.measurement.zzhs zzhsVar2 = (com.google.android.gms.internal.measurement.zzhs) it8.next();
                            boolean z13 = zZzp2;
                            int i11 = i;
                            if ("_fx".equals(zzhsVar2.zzd())) {
                                it8.remove();
                                zZzp2 = z13;
                                listSubList = list5;
                                i = i11;
                                z11 = true;
                            } else if ("_f".equals(zzhsVar2.zzd())) {
                                zzp();
                                com.google.android.gms.internal.measurement.zzhw zzhwVarZzF = zzpk.zzF(zzhsVar2, "_pfo");
                                if (zzhwVarZzF != null) {
                                    lValueOf = Long.valueOf(zzhwVarZzF.zzf());
                                }
                                zzp();
                                com.google.android.gms.internal.measurement.zzhw zzhwVarZzF2 = zzpk.zzF(zzhsVar2, "_uwa");
                                if (zzhwVarZzF2 != null) {
                                    lValueOf2 = Long.valueOf(zzhwVarZzF2.zzf());
                                }
                                zZzp2 = z13;
                                listSubList = list5;
                                i = i11;
                            } else {
                                zZzp2 = z13;
                                listSubList = list5;
                                i = i11;
                            }
                            z12 = true;
                        }
                        list = listSubList;
                        z3 = zZzp2;
                        i2 = i;
                        if (z11) {
                            zzicVar4.zzi();
                            zzicVar4.zzh(arrayList5);
                        }
                        if (z12) {
                            zzR(zzicVar4.zzK(), true, lValueOf, lValueOf2);
                        }
                    } else {
                        z2 = z9;
                        list = listSubList;
                        z3 = zZzp2;
                        i2 = i;
                    }
                    if (zzicVar4.zzc() != 0) {
                        if (zzd().zzp(str, zzfy.zzaC)) {
                            zzicVar4.zzas(zzp().zzt(((com.google.android.gms.internal.measurement.zzid) zzicVar4.zzbc()).zzcc()));
                        }
                        com.google.android.gms.internal.measurement.zzis zzisVarZzd = zzotVarZza2.zzd();
                        if (zzisVarZzd != null) {
                            zzicVar4.zzaN(zzisVarZzd);
                        }
                        zzhzVarZzh.zze(zzicVar4);
                    }
                    i = i2 + 1;
                    zZzo22 = z10;
                    zZzo3 = z8;
                    size = i10;
                    z7 = z2;
                    zZzp2 = z3;
                    listSubList = list;
                }
                if (zzhzVarZzh.zzb() != 0) {
                    zzL(arrayList32);
                    zzV(false, 204, null, null, str, Collections.emptyList());
                    return;
                }
                com.google.android.gms.internal.measurement.zzib zzibVar = (com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc();
                ArrayList arrayList6 = new ArrayList();
                boolean z14 = zzotVarZza2.zzc() == zzls.SGTM_CLIENT;
                if (zzotVarZza2.zzc() == zzls.SGTM) {
                    z = z14;
                } else {
                    if (!z14) {
                        strZzi = null;
                        if (zzi().zzb()) {
                            return;
                        }
                        if (Log.isLoggable(zzaV().zzn(), 2)) {
                            strZzi = zzp().zzi(zzibVar);
                        }
                        zzp();
                        byte[] bArrZzcc = zzibVar.zzcc();
                        zzL(arrayList32);
                        this.zzk.zze.zzb(j);
                        zzaV().zzk().zzd("Uploading data. app, uncompressed size, data", str, Integer.valueOf(bArrZzcc.length), strZzi);
                        this.zzv = true;
                        zzi().zzc(str, zzotVarZza2, zzibVar, new zzow(this, str, arrayList6));
                        return;
                    }
                    z = true;
                }
                Iterator it9 = ((com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc()).zza().iterator();
                while (true) {
                    if (it9.hasNext()) {
                        if (((com.google.android.gms.internal.measurement.zzid) it9.next()).zzY()) {
                            string = UUID.randomUUID().toString();
                            break;
                        }
                    } else {
                        string = null;
                        break;
                    }
                }
                com.google.android.gms.internal.measurement.zzib zzibVar2 = (com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc();
                zzaW().zzg();
                zzu();
                com.google.android.gms.internal.measurement.zzhz zzhzVarZzi = com.google.android.gms.internal.measurement.zzib.zzi(zzibVar2);
                if (!TextUtils.isEmpty(string)) {
                    zzhzVarZzi.zzi(string);
                }
                String strZzc = zzh().zzc(str);
                if (!TextUtils.isEmpty(strZzc)) {
                    zzhzVarZzi.zzj(strZzc);
                }
                ArrayList arrayList7 = new ArrayList();
                Iterator it10 = zzibVar2.zza().iterator();
                while (it10.hasNext()) {
                    com.google.android.gms.internal.measurement.zzic zzicVarZzaF = com.google.android.gms.internal.measurement.zzid.zzaF((com.google.android.gms.internal.measurement.zzid) it10.next());
                    zzicVarZzaF.zzan();
                    arrayList7.add((com.google.android.gms.internal.measurement.zzid) zzicVarZzaF.zzbc());
                }
                zzhzVarZzi.zzg();
                zzhzVarZzi.zzf(arrayList7);
                zzaV().zzk().zzb("[sgtm] Processed MeasurementBatch for sGTM with sgtmJoinId: ", TextUtils.isEmpty(string) ? "null" : zzhzVarZzi.zzh());
                com.google.android.gms.internal.measurement.zzib zzibVar3 = (com.google.android.gms.internal.measurement.zzib) zzhzVarZzi.zzbc();
                if (TextUtils.isEmpty(string)) {
                    strZzi = null;
                } else {
                    com.google.android.gms.internal.measurement.zzib zzibVar4 = (com.google.android.gms.internal.measurement.zzib) zzhzVarZzh.zzbc();
                    zzaW().zzg();
                    zzu();
                    com.google.android.gms.internal.measurement.zzhz zzhzVarZzh2 = com.google.android.gms.internal.measurement.zzib.zzh();
                    zzaV().zzk().zzb("[sgtm] Processing Google Signal, sgtmJoinId:", string);
                    zzhzVarZzh2.zzi(string);
                    for (com.google.android.gms.internal.measurement.zzid zzidVar5 : zzibVar4.zza()) {
                        com.google.android.gms.internal.measurement.zzic zzicVarZzaE = com.google.android.gms.internal.measurement.zzid.zzaE();
                        zzicVarZzaE.zzam(zzidVar5.zzZ());
                        zzicVarZzaE.zzaJ(zzidVar5.zzav());
                        zzhzVarZzh2.zze(zzicVarZzaE);
                    }
                    com.google.android.gms.internal.measurement.zzib zzibVar5 = (com.google.android.gms.internal.measurement.zzib) zzhzVarZzh2.zzbc();
                    String strZzc2 = zzouVar2.zzg.zzh().zzc(str);
                    if (TextUtils.isEmpty(strZzc2)) {
                        strZzi = null;
                        zzotVar = new zzot((String) zzfy.zzr.zzb(null), Collections.emptyMap(), z ? zzls.GOOGLE_SIGNAL_PENDING : zzls.GOOGLE_SIGNAL, null);
                    } else {
                        Uri uri = Uri.parse((String) zzfy.zzr.zzb(null));
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        String authority = uri.getAuthority();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(strZzc2).length() + 1 + String.valueOf(authority).length());
                        sb2.append(strZzc2);
                        sb2.append(".");
                        sb2.append(authority);
                        builderBuildUpon.authority(sb2.toString());
                        strZzi = null;
                        zzotVar = new zzot(builderBuildUpon.build().toString(), Collections.emptyMap(), z ? zzls.GOOGLE_SIGNAL_PENDING : zzls.GOOGLE_SIGNAL, null);
                    }
                    arrayList6.add(Pair.create(zzibVar5, zzotVar));
                }
                if (z) {
                    com.google.android.gms.internal.measurement.zzhz zzhzVar = (com.google.android.gms.internal.measurement.zzhz) zzibVar3.zzcl();
                    for (int i12 = 0; i12 < zzibVar3.zzb(); i12++) {
                        com.google.android.gms.internal.measurement.zzic zzicVar5 = (com.google.android.gms.internal.measurement.zzic) zzibVar3.zzc(i12).zzcl();
                        zzicVar5.zzt();
                        zzicVar5.zzaO(j);
                        zzhzVar.zzd(i12, zzicVar5);
                    }
                    arrayList6.add(Pair.create((com.google.android.gms.internal.measurement.zzib) zzhzVar.zzbc(), zzotVarZza2));
                    zzL(arrayList32);
                    zzV(false, 204, null, null, str, arrayList6);
                    if (zzO(str, zzotVarZza2.zza())) {
                        zzaV().zzk().zzb("[sgtm] Sending sgtm batches available notification to app", str);
                        Intent intent = new Intent();
                        intent.setAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        intent.setPackage(str);
                        zzaQ(this.zzn.zzaY(), intent);
                        return;
                    }
                    return;
                }
                zzibVar = zzibVar3;
                if (zzi().zzb()) {
                }
            }
        } catch (Throwable th5) {
            th = th5;
            r14 = r10;
        }
    }

    final boolean zzO(String str, String str2) {
        zzh zzhVarZzu = zzj().zzu(str);
        if (zzhVarZzu != null && zzt().zzaa(str, zzhVarZzu.zzay())) {
            this.zzF.remove(str2);
            return true;
        }
        zzpe zzpeVar = (zzpe) this.zzF.get(str2);
        if (zzpeVar == null) {
            return true;
        }
        return zzpeVar.zzb();
    }

    final void zzP(String str) {
        com.google.android.gms.internal.measurement.zzib zzibVarZzd;
        zzaW().zzg();
        zzu();
        this.zzw = true;
        try {
            zzic zzicVar = this.zzn;
            zzicVar.zzaU();
            Boolean boolZzJ = zzicVar.zzt().zzJ();
            if (boolZzJ == null) {
                zzaV().zze().zza("Upload data called on the client side before use of service was decided");
            } else if (boolZzJ.booleanValue()) {
                zzaV().zzb().zza("Upload called in the client side when service should be used");
            } else if (this.zza > 0) {
                zzaL();
            } else if (!zzi().zzb()) {
                zzaV().zzk().zza("Network not connected, ignoring upload request");
                zzaL();
            } else if (zzj().zzD(str)) {
                zzav zzavVarZzj = zzj();
                Preconditions.checkNotEmpty(str);
                zzavVarZzj.zzg();
                zzavVarZzj.zzaw();
                List listZzC = zzavVarZzj.zzC(str, zzoo.zza(zzls.GOOGLE_SIGNAL), 1);
                zzpj zzpjVar = listZzC.isEmpty() ? null : (zzpj) listZzC.get(0);
                if (zzpjVar != null && (zzibVarZzd = zzpjVar.zzd()) != null) {
                    zzaV().zzk().zzd("[sgtm] Uploading data from upload queue. appId, type, url", str, zzpjVar.zzf(), zzpjVar.zze());
                    byte[] bArrZzcc = zzibVarZzd.zzcc();
                    if (Log.isLoggable(zzaV().zzn(), 2)) {
                        zzaV().zzk().zzd("[sgtm] Uploading data from upload queue. appId, uncompressed size, data", str, Integer.valueOf(bArrZzcc.length), zzp().zzi(zzibVarZzd));
                    }
                    zzot zzotVarZza = zzpjVar.zza();
                    this.zzv = true;
                    zzi().zzc(str, zzotVarZza, zzibVarZzd, new zzox(this, str, zzpjVar));
                }
            } else {
                zzaV().zzk().zzb("[sgtm] Upload queue has no batches for appId", str);
            }
        } finally {
            this.zzw = false;
            zzaM();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e A[Catch: all -> 0x0010, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000d, B:19:0x005a, B:22:0x0080, B:13:0x001e, B:15:0x0048, B:17:0x0052, B:18:0x0056), top: B:27:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzQ(String str, int i, Throwable th, byte[] bArr, zzpj zzpjVar) {
        zzaW().zzg();
        zzu();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.zzv = false;
                zzaM();
                throw th2;
            }
        }
        if (i != 200) {
            if (i == 204) {
                i = 204;
                if (th != null) {
                }
            }
            String str2 = new String(bArr, StandardCharsets.UTF_8);
            String strSubstring = str2.substring(0, Math.min(32, str2.length()));
            zzgs zzgsVarZzh = zzaV().zzh();
            Integer numValueOf = Integer.valueOf(i);
            Object obj = th;
            if (th == null) {
            }
            zzgsVarZzh.zzd("Network upload failed. Will retry later. appId, status, error", str, numValueOf, obj);
            zzj().zzK(Long.valueOf(zzpjVar.zzc()));
            zzaL();
        } else if (th != null) {
            zzj().zzE(Long.valueOf(zzpjVar.zzc()));
            zzaV().zzk().zzc("Successfully uploaded batch from upload queue. appId, status", str, Integer.valueOf(i));
            if (zzi().zzb() && zzj().zzD(str)) {
                zzP(str);
            } else {
                zzaL();
            }
        } else {
            String str22 = new String(bArr, StandardCharsets.UTF_8);
            String strSubstring2 = str22.substring(0, Math.min(32, str22.length()));
            zzgs zzgsVarZzh2 = zzaV().zzh();
            Integer numValueOf2 = Integer.valueOf(i);
            Object obj2 = th;
            if (th == null) {
                obj2 = strSubstring2;
            }
            zzgsVarZzh2.zzd("Network upload failed. Will retry later. appId, status, error", str, numValueOf2, obj2);
            zzj().zzK(Long.valueOf(zzpjVar.zzc()));
            zzaL();
        }
        this.zzv = false;
        zzaM();
    }

    final void zzR(String str, boolean z, Long l, Long l2) {
        zzh zzhVarZzu = zzj().zzu(str);
        if (zzhVarZzu != null) {
            zzhVarZzu.zzar(z);
            zzhVarZzu.zzat(l);
            zzhVarZzu.zzav(l2);
            if (zzhVarZzu.zza()) {
                zzj().zzv(zzhVarZzu, false, false);
            }
        }
    }

    final void zzS(String str, com.google.android.gms.internal.measurement.zzic zzicVar) {
        int iZzx;
        int iIndexOf;
        Set setZzl = zzh().zzl(str);
        if (setZzl != null) {
            zzicVar.zzaw(setZzl);
        }
        if (zzh().zzp(str)) {
            zzicVar.zzG();
        }
        if (zzh().zzq(str)) {
            String strZzD = zzicVar.zzD();
            if (!TextUtils.isEmpty(strZzD) && (iIndexOf = strZzD.indexOf(".")) != -1) {
                zzicVar.zzE(strZzD.substring(0, iIndexOf));
            }
        }
        if (zzh().zzr(str) && (iZzx = zzpk.zzx(zzicVar, "_id")) != -1) {
            zzicVar.zzr(iZzx);
        }
        if (zzh().zzs(str)) {
            zzicVar.zzan();
        }
        if (zzh().zzt(str)) {
            zzicVar.zzX();
            if (zzB(str).zzo(zzjk.ANALYTICS_STORAGE)) {
                Map map = this.zzE;
                zzpd zzpdVar = (zzpd) map.get(str);
                if (zzpdVar == null || zzpdVar.zzb + zzd().zzl(str, zzfy.zzak) < zzaZ().elapsedRealtime()) {
                    zzpdVar = new zzpd(this, (byte[]) null);
                    map.put(str, zzpdVar);
                }
                zzicVar.zzax(zzpdVar.zza);
            }
        }
        if (zzh().zzu(str)) {
            zzicVar.zzav();
        }
    }

    final void zzT(com.google.android.gms.internal.measurement.zzic zzicVar, zzpc zzpcVar) {
        for (int i = 0; i < zzicVar.zzc(); i++) {
            com.google.android.gms.internal.measurement.zzhr zzhrVar = (com.google.android.gms.internal.measurement.zzhr) zzicVar.zzd(i).zzcl();
            Iterator it = zzhrVar.zza().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if ("_c".equals(((com.google.android.gms.internal.measurement.zzhw) it.next()).zzb())) {
                    if (zzpcVar.zza.zzar() >= zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzal)) {
                        int iZzm = zzd().zzm(zzpcVar.zza.zzA(), zzfy.zzay);
                        String strZzaw = null;
                        if (iZzm <= 0) {
                            if (zzd().zzp(zzpcVar.zza.zzA(), zzfy.zzaR)) {
                                strZzaw = zzt().zzaw();
                                com.google.android.gms.internal.measurement.zzhv zzhvVarZzn = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzhvVarZzn.zzb("_tu");
                                zzhvVarZzn.zzd(strZzaw);
                                zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn.zzbc());
                            }
                            com.google.android.gms.internal.measurement.zzhv zzhvVarZzn2 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzhvVarZzn2.zzb("_tr");
                            zzhvVarZzn2.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn2.zzbc());
                            zzoh zzohVarZzf = zzp().zzf(zzpcVar.zza.zzA(), zzicVar, zzhrVar, strZzaw);
                            if (zzohVarZzf != null) {
                                zzaV().zzk().zzc("Generated trigger URI. appId, uri", zzpcVar.zza.zzA(), zzohVarZzf.zza);
                                zzj().zzY(zzpcVar.zza.zzA(), zzohVarZzf);
                                Deque deque = this.zzr;
                                if (!deque.contains(zzpcVar.zza.zzA())) {
                                    deque.add(zzpcVar.zza.zzA());
                                }
                            }
                        } else if (zzj().zzw(zzC(), zzpcVar.zza.zzA(), false, false, false, false, false, false, true).zzg > iZzm) {
                            com.google.android.gms.internal.measurement.zzhv zzhvVarZzn3 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzhvVarZzn3.zzb("_tnr");
                            zzhvVarZzn3.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn3.zzbc());
                        } else {
                            if (zzd().zzp(zzpcVar.zza.zzA(), zzfy.zzaR)) {
                                strZzaw = zzt().zzaw();
                                com.google.android.gms.internal.measurement.zzhv zzhvVarZzn4 = com.google.android.gms.internal.measurement.zzhw.zzn();
                                zzhvVarZzn4.zzb("_tu");
                                zzhvVarZzn4.zzd(strZzaw);
                                zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn4.zzbc());
                            }
                            com.google.android.gms.internal.measurement.zzhv zzhvVarZzn5 = com.google.android.gms.internal.measurement.zzhw.zzn();
                            zzhvVarZzn5.zzb("_tr");
                            zzhvVarZzn5.zzf(1L);
                            zzhrVar.zzf((com.google.android.gms.internal.measurement.zzhw) zzhvVarZzn5.zzbc());
                            zzoh zzohVarZzf2 = zzp().zzf(zzpcVar.zza.zzA(), zzicVar, zzhrVar, strZzaw);
                            if (zzohVarZzf2 != null) {
                                zzaV().zzk().zzc("Generated trigger URI. appId, uri", zzpcVar.zza.zzA(), zzohVarZzf2.zza);
                                zzj().zzY(zzpcVar.zza.zzA(), zzohVarZzf2);
                                Deque deque2 = this.zzr;
                                if (!deque2.contains(zzpcVar.zza.zzA())) {
                                    deque2.add(zzpcVar.zza.zzA());
                                }
                            }
                        }
                    }
                    zzicVar.zze(i, (com.google.android.gms.internal.measurement.zzhs) zzhrVar.zzbc());
                }
            }
        }
    }

    final void zzU(String str, com.google.android.gms.internal.measurement.zzhv zzhvVar, Bundle bundle, String str2) {
        List listListOf = CollectionUtils.listOf((Object[]) new String[]{"_o", "_sn", "_sc", "_si"});
        long jZzf = (zzpp.zzZ(zzhvVar.zza()) || zzpp.zzZ(str)) ? zzd().zzf(str2, true) : zzd().zze(str2, true);
        long jCodePointCount = zzhvVar.zzc().codePointCount(0, zzhvVar.zzc().length());
        zzpp zzppVarZzt = zzt();
        String strZza = zzhvVar.zza();
        zzd();
        String strZzC = zzppVarZzt.zzC(strZza, 40, true);
        if (jCodePointCount <= jZzf || listListOf.contains(zzhvVar.zza())) {
            return;
        }
        if ("_ev".equals(zzhvVar.zza())) {
            bundle.putString("_ev", zzt().zzC(zzhvVar.zzc(), zzd().zzf(str2, true), true));
            return;
        }
        zzaV().zzh().zzc("Param value is too long; discarded. Name, value length", strZzC, Long.valueOf(jCodePointCount));
        if (bundle.getLong("_err") == 0) {
            bundle.putLong("_err", 4L);
            if (bundle.getString("_ev") == null) {
                bundle.putString("_ev", strZzC);
                bundle.putLong("_el", jCodePointCount);
            }
        }
        bundle.remove(zzhvVar.zza());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006e A[Catch: all -> 0x028f, TryCatch #3 {all -> 0x028f, blocks: (B:4:0x0013, B:6:0x0018, B:14:0x0031, B:19:0x007d, B:18:0x006e, B:20:0x0089, B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0, B:84:0x025f), top: B:94:0x0013, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089 A[Catch: all -> 0x028f, PHI: r0
      0x0089: PHI (r0v2 int) = (r0v0 int), (r0v37 int) binds: [B:7:0x0024, B:13:0x002f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #3 {all -> 0x028f, blocks: (B:4:0x0013, B:6:0x0018, B:14:0x0031, B:19:0x007d, B:18:0x006e, B:20:0x0089, B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0, B:84:0x025f), top: B:94:0x0013, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd A[Catch: SQLiteException -> 0x025e, all -> 0x028f, TryCatch #2 {SQLiteException -> 0x025e, blocks: (B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0), top: B:93:0x00a0, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00d0 A[Catch: SQLiteException -> 0x025e, all -> 0x028f, TryCatch #2 {SQLiteException -> 0x025e, blocks: (B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0), top: B:93:0x00a0, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f5 A[Catch: all -> 0x0255, TryCatch #0 {all -> 0x0255, blocks: (B:28:0x00e4, B:29:0x00ed, B:31:0x00f5, B:33:0x010c, B:37:0x0136, B:39:0x0140, B:41:0x014e, B:42:0x0153, B:44:0x0159, B:46:0x0170, B:48:0x0195, B:50:0x01b0, B:52:0x01d3, B:53:0x01e4, B:54:0x01e8, B:56:0x01ee, B:57:0x01f5, B:60:0x0202, B:62:0x0206, B:65:0x020d, B:66:0x020e), top: B:90:0x00e4, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0159 A[Catch: all -> 0x0255, TryCatch #0 {all -> 0x0255, blocks: (B:28:0x00e4, B:29:0x00ed, B:31:0x00f5, B:33:0x010c, B:37:0x0136, B:39:0x0140, B:41:0x014e, B:42:0x0153, B:44:0x0159, B:46:0x0170, B:48:0x0195, B:50:0x01b0, B:52:0x01d3, B:53:0x01e4, B:54:0x01e8, B:56:0x01ee, B:57:0x01f5, B:60:0x0202, B:62:0x0206, B:65:0x020d, B:66:0x020e), top: B:90:0x00e4, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01b0 A[Catch: all -> 0x0255, TryCatch #0 {all -> 0x0255, blocks: (B:28:0x00e4, B:29:0x00ed, B:31:0x00f5, B:33:0x010c, B:37:0x0136, B:39:0x0140, B:41:0x014e, B:42:0x0153, B:44:0x0159, B:46:0x0170, B:48:0x0195, B:50:0x01b0, B:52:0x01d3, B:53:0x01e4, B:54:0x01e8, B:56:0x01ee, B:57:0x01f5, B:60:0x0202, B:62:0x0206, B:65:0x020d, B:66:0x020e), top: B:90:0x00e4, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ee A[Catch: all -> 0x0255, TRY_LEAVE, TryCatch #0 {all -> 0x0255, blocks: (B:28:0x00e4, B:29:0x00ed, B:31:0x00f5, B:33:0x010c, B:37:0x0136, B:39:0x0140, B:41:0x014e, B:42:0x0153, B:44:0x0159, B:46:0x0170, B:48:0x0195, B:50:0x01b0, B:52:0x01d3, B:53:0x01e4, B:54:0x01e8, B:56:0x01ee, B:57:0x01f5, B:60:0x0202, B:62:0x0206, B:65:0x020d, B:66:0x020e), top: B:90:0x00e4, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0238 A[Catch: SQLiteException -> 0x025e, all -> 0x028f, TryCatch #2 {SQLiteException -> 0x025e, blocks: (B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0), top: B:93:0x00a0, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x024c A[Catch: SQLiteException -> 0x025e, all -> 0x028f, TryCatch #2 {SQLiteException -> 0x025e, blocks: (B:22:0x00a0, B:23:0x00af, B:25:0x00bd, B:27:0x00dd, B:67:0x0215, B:69:0x0228, B:71:0x0232, B:79:0x0252, B:73:0x0238, B:75:0x0242, B:77:0x0248, B:78:0x024c, B:81:0x0256, B:82:0x025d, B:26:0x00d0), top: B:93:0x00a0, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzV(boolean z, int i, Throwable th, byte[] bArr, String str, List list) {
        byte[] bArr2;
        Iterator it;
        Iterator it2;
        List listZzC;
        int i2 = i;
        zzaW().zzg();
        zzu();
        if (bArr == null) {
            try {
                bArr2 = new byte[0];
            } finally {
                this.zzv = false;
                zzaM();
            }
        } else {
            bArr2 = bArr;
        }
        List<Long> list2 = (List) Preconditions.checkNotNull(this.zzz);
        this.zzz = null;
        if (!z) {
            zzgs zzgsVarZzk = zzaV().zzk();
            Integer numValueOf = Integer.valueOf(i2);
            zzgsVarZzk.zzc("Network upload successful with code, uploadAttempted", numValueOf, Boolean.valueOf(z));
            if (z) {
                try {
                    this.zzk.zzd.zzb(zzaZ().currentTimeMillis());
                    this.zzk.zze.zzb(0L);
                    zzaL();
                    if (z) {
                        zzaV().zzk().zza("Purged empty bundles");
                    } else {
                        zzaV().zzk().zzc("Successful upload. Got network response. code, size", numValueOf, Integer.valueOf(bArr2.length));
                    }
                    zzj().zzb();
                    try {
                        HashMap map = new HashMap();
                        it = list.iterator();
                        while (it.hasNext()) {
                            Pair pair = (Pair) it.next();
                            com.google.android.gms.internal.measurement.zzib zzibVar = (com.google.android.gms.internal.measurement.zzib) pair.first;
                            zzot zzotVar = (zzot) pair.second;
                            if (zzotVar.zzc() != zzls.SGTM_CLIENT) {
                                long jZzA = zzj().zzA(str, zzibVar, zzotVar.zza(), zzotVar.zzb(), zzotVar.zzc(), null);
                                if (zzotVar.zzc() == zzls.GOOGLE_SIGNAL_PENDING && jZzA != -1 && !zzibVar.zze().isEmpty()) {
                                    map.put(zzibVar.zze(), Long.valueOf(jZzA));
                                }
                            }
                        }
                        it2 = list.iterator();
                        while (it2.hasNext()) {
                            Pair pair2 = (Pair) it2.next();
                            com.google.android.gms.internal.measurement.zzib zzibVar2 = (com.google.android.gms.internal.measurement.zzib) pair2.first;
                            zzot zzotVar2 = (zzot) pair2.second;
                            if (zzotVar2.zzc() == zzls.SGTM_CLIENT) {
                                zzj().zzA(str, zzibVar2, zzotVar2.zza(), zzotVar2.zzb(), zzotVar2.zzc(), (Long) map.get(zzibVar2.zze()));
                            }
                        }
                        listZzC = zzj().zzC(str, zzoo.zza(zzls.SGTM_CLIENT), 1);
                        if (!listZzC.isEmpty()) {
                            long jZzg = ((zzpj) listZzC.get(0)).zzg();
                            if (zzaZ().currentTimeMillis() > ((Long) zzfy.zzE.zzb(null)).longValue() + jZzg) {
                                zzaV().zze().zzc("[sgtm] client batches are queued too long. appId, creationTime", str, Long.valueOf(jZzg));
                            }
                        }
                        for (Long l : list2) {
                            try {
                                zzj().zzH(l.longValue());
                            } catch (SQLiteException e) {
                                List list3 = this.zzA;
                                if (list3 == null || !list3.contains(l)) {
                                    throw e;
                                }
                            }
                        }
                        zzj().zzc();
                        zzj().zzd();
                        this.zzA = null;
                        if (!zzi().zzb() && zzj().zzD(str)) {
                            zzP(str);
                        } else if (zzi().zzb() || !zzaJ()) {
                            this.zzB = -1L;
                            zzaL();
                        } else {
                            zzM();
                        }
                        this.zza = 0L;
                    } catch (Throwable th2) {
                        zzj().zzd();
                        throw th2;
                    }
                } catch (SQLiteException e2) {
                    zzaV().zzb().zzb("Database error while trying to delete uploaded bundles", e2);
                    this.zza = zzaZ().elapsedRealtime();
                    zzaV().zzk().zzb("Disable upload, time", Long.valueOf(this.zza));
                }
            } else {
                this.zzk.zze.zzb(0L);
                zzaL();
                if (z) {
                }
                zzj().zzb();
                HashMap map2 = new HashMap();
                it = list.iterator();
                while (it.hasNext()) {
                }
                it2 = list.iterator();
                while (it2.hasNext()) {
                }
                listZzC = zzj().zzC(str, zzoo.zza(zzls.SGTM_CLIENT), 1);
                if (!listZzC.isEmpty()) {
                }
                while (r2.hasNext()) {
                }
                zzj().zzc();
                zzj().zzd();
                this.zzA = null;
                if (!zzi().zzb()) {
                    if (zzi().zzb()) {
                        this.zzB = -1L;
                        zzaL();
                        this.zza = 0L;
                    }
                }
            }
        } else if (i2 != 200) {
            if (i2 == 204) {
                i2 = 204;
                if (th == null) {
                }
            }
            String str2 = new String(bArr2, StandardCharsets.UTF_8);
            zzaV().zzh().zzd("Network upload failed. Will retry later. code, error", Integer.valueOf(i2), th, str2.substring(0, Math.min(32, str2.length())));
            this.zzk.zze.zzb(zzaZ().currentTimeMillis());
            if (i2 != 503) {
                this.zzk.zzc.zzb(zzaZ().currentTimeMillis());
                zzj().zzJ(list2);
                zzaL();
            }
        } else if (th == null) {
            String str22 = new String(bArr2, StandardCharsets.UTF_8);
            zzaV().zzh().zzd("Network upload failed. Will retry later. code, error", Integer.valueOf(i2), th, str22.substring(0, Math.min(32, str22.length())));
            this.zzk.zze.zzb(zzaZ().currentTimeMillis());
            if (i2 != 503 || i2 == 429) {
                this.zzk.zzc.zzb(zzaZ().currentTimeMillis());
            }
            zzj().zzJ(list2);
            zzaL();
        }
    }

    final void zzW(zzh zzhVar) {
        zzaW().zzg();
        if (TextUtils.isEmpty(zzhVar.zzf())) {
            zzX((String) Preconditions.checkNotNull(zzhVar.zzc()), 204, null, null, null);
            return;
        }
        String str = (String) Preconditions.checkNotNull(zzhVar.zzc());
        zzaV().zzk().zzb("Fetching remote configuration", str);
        com.google.android.gms.internal.measurement.zzgl zzglVarZzb = zzh().zzb(str);
        String strZzd = zzh().zzd(str);
        ArrayMap arrayMap = null;
        if (zzglVarZzb != null) {
            if (!TextUtils.isEmpty(strZzd)) {
                ArrayMap arrayMap2 = new ArrayMap();
                arrayMap2.put(HttpHeaders.IF_MODIFIED_SINCE, strZzd);
                arrayMap = arrayMap2;
            }
            String strZze = zzh().zze(str);
            if (!TextUtils.isEmpty(strZze)) {
                if (arrayMap == null) {
                    arrayMap = new ArrayMap();
                }
                arrayMap.put(HttpHeaders.IF_NONE_MATCH, strZze);
            }
        }
        this.zzu = true;
        zzi().zzd(zzhVar, arrayMap, new zzgw() { // from class: com.google.android.gms.measurement.internal.zzpf
            @Override // com.google.android.gms.measurement.internal.zzgw
            public final /* synthetic */ void zza(String str2, int i, Throwable th, byte[] bArr, Map map) {
                this.zza.zzX(str2, i, th, bArr, map);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzX(String str, int i, Throwable th, byte[] bArr, Map map) {
        boolean z;
        zzaW().zzg();
        zzu();
        Preconditions.checkNotEmpty(str);
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } finally {
                this.zzu = false;
                zzaM();
            }
        }
        zzgs zzgsVarZzk = zzaV().zzk();
        Integer numValueOf = Integer.valueOf(bArr.length);
        zzgsVarZzk.zzb("onConfigFetched. Response size", numValueOf);
        zzj().zzb();
        try {
            zzh zzhVarZzu = zzj().zzu(str);
            if (i == 200 || i == 204) {
                z = th != null;
            } else {
                if (i == 304) {
                    i = 304;
                    if (th != null) {
                    }
                }
            }
            if (zzhVarZzu == null) {
                zzaV().zze().zzb("App does not exist in onConfigFetched. appId", zzgu.zzl(str));
            } else if (z || i == 404) {
                String strZzaK = zzaK(map, HttpHeaders.LAST_MODIFIED);
                String strZzaK2 = zzaK(map, "ETag");
                if (i != 404 && i != 304) {
                    zzh().zzi(str, bArr, strZzaK, strZzaK2);
                } else if (zzh().zzb(str) == null) {
                    zzh().zzi(str, null, null, null);
                }
                zzhVarZzu.zzI(zzaZ().currentTimeMillis());
                zzj().zzv(zzhVarZzu, false, false);
                if (i == 404) {
                    zzaV().zzh().zzb("Config not found. Using empty config. appId", str);
                } else {
                    zzaV().zzk().zzc("Successfully fetched config. Got network response. code, size", Integer.valueOf(i), numValueOf);
                }
                if (zzi().zzb() && zzaJ()) {
                    zzM();
                } else if (zzi().zzb() && zzj().zzD(zzhVarZzu.zzc())) {
                    zzP(zzhVarZzu.zzc());
                } else {
                    zzaL();
                }
            } else {
                zzhVarZzu.zzK(zzaZ().currentTimeMillis());
                zzj().zzv(zzhVarZzu, false, false);
                zzaV().zzk().zzc("Fetching config failed. code, error", Integer.valueOf(i), th);
                zzh().zzf(str);
                this.zzk.zze.zzb(zzaZ().currentTimeMillis());
                if (i == 503 || i == 429) {
                    this.zzk.zzc.zzb(zzaZ().currentTimeMillis());
                }
                zzaL();
            }
            zzj().zzc();
        } finally {
            zzj().zzd();
        }
    }

    final void zzY(Runnable runnable) {
        zzaW().zzg();
        if (this.zzq == null) {
            this.zzq = new ArrayList();
        }
        this.zzq.add(runnable);
    }

    final void zzZ() {
        zzaW().zzg();
        zzu();
        if (this.zzp) {
            return;
        }
        this.zzp = true;
        if (zzaa()) {
            FileChannel fileChannel = this.zzy;
            zzaW().zzg();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                zzaV().zzb().zza("Bad channel to read from");
            } else {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int i2 = fileChannel.read(byteBufferAllocate);
                    if (i2 == 4) {
                        byteBufferAllocate.flip();
                        i = byteBufferAllocate.getInt();
                    } else if (i2 != -1) {
                        zzaV().zze().zzb("Unexpected data length. Bytes read", Integer.valueOf(i2));
                    }
                } catch (IOException e) {
                    zzaV().zzb().zzb("Failed to read from channel", e);
                }
            }
            int iZzm = this.zzn.zzv().zzm();
            zzaW().zzg();
            if (i > iZzm) {
                zzaV().zzb().zzc("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
                return;
            }
            if (i < iZzm) {
                FileChannel fileChannel2 = this.zzy;
                zzaW().zzg();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    zzaV().zzb().zza("Bad channel to read from");
                } else {
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(4);
                    byteBufferAllocate2.putInt(iZzm);
                    byteBufferAllocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(byteBufferAllocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            zzaV().zzb().zzb("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        zzaV().zzk().zzc("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
                        return;
                    } catch (IOException e2) {
                        zzaV().zzb().zzb("Failed to write to channel", e2);
                    }
                }
                zzaV().zzb().zzc("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(iZzm));
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzae zzaU() {
        return this.zzn.zzaU();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzgu zzaV() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzaV();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final zzhz zzaW() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzaW();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final Context zzaY() {
        return this.zzn.zzaY();
    }

    @Override // com.google.android.gms.measurement.internal.zzjg
    public final Clock zzaZ() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzaZ();
    }

    final boolean zzaa() {
        zzaW().zzg();
        FileLock fileLock = this.zzx;
        if (fileLock != null && fileLock.isValid()) {
            zzaV().zzk().zza("Storage concurrent access okay");
            return true;
        }
        this.zze.zzu.zzc();
        File filesDir = this.zzn.zzaY().getFilesDir();
        com.google.android.gms.internal.measurement.zzbv.zza();
        int i = com.google.android.gms.internal.measurement.zzca.zzb;
        try {
            FileChannel channel = new RandomAccessFile(new File(new File(filesDir, "google_app_measurement.db").getPath()), "rw").getChannel();
            this.zzy = channel;
            FileLock fileLockTryLock = channel.tryLock();
            this.zzx = fileLockTryLock;
            if (fileLockTryLock != null) {
                zzaV().zzk().zza("Storage concurrent access okay");
                return true;
            }
            zzaV().zzb().zza("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            zzaV().zzb().zzb("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            zzaV().zzb().zzb("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            zzaV().zze().zzb("Storage lock already acquired", e3);
            return false;
        }
    }

    final void zzab(zzr zzrVar) {
        if (this.zzz != null) {
            ArrayList arrayList = new ArrayList();
            this.zzA = arrayList;
            arrayList.addAll(this.zzz);
        }
        zzav zzavVarZzj = zzj();
        String str = (String) Preconditions.checkNotNull(zzrVar.zza);
        Preconditions.checkNotEmpty(str);
        zzavVarZzj.zzg();
        zzavVarZzj.zzaw();
        try {
            SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj.zze();
            String[] strArr = {str};
            int iDelete = sQLiteDatabaseZze.delete("apps", "app_id=?", strArr) + sQLiteDatabaseZze.delete("events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("events_snapshot", "app_id=?", strArr) + sQLiteDatabaseZze.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseZze.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseZze.delete("queue", "app_id=?", strArr) + sQLiteDatabaseZze.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZze.delete("main_event_params", "app_id=?", strArr) + sQLiteDatabaseZze.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseZze.delete("trigger_uris", "app_id=?", strArr) + sQLiteDatabaseZze.delete("upload_queue", "app_id=?", strArr);
            com.google.android.gms.internal.measurement.zzpo.zza();
            zzic zzicVar = zzavVarZzj.zzu;
            if (zzicVar.zzc().zzp(null, zzfy.zzbh)) {
                iDelete += sQLiteDatabaseZze.delete("no_data_mode_events", "app_id=?", strArr);
            }
            if (iDelete > 0) {
                zzicVar.zzaV().zzk().zzc("Reset analytics data. app, records", str, Integer.valueOf(iDelete));
            }
        } catch (SQLiteException e) {
            zzavVarZzj.zzu.zzaV().zzb().zzc("Error resetting analytics data. appId, error", zzgu.zzl(str), e);
        }
        if (zzrVar.zzh) {
            zzah(zzrVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void zzac(zzpl zzplVar, zzr zzrVar) {
        zzpn zzpnVarZzm;
        long jLongValue;
        zzaW().zzg();
        zzu();
        if (zzaR(zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            zzpp zzppVarZzt = zzt();
            String str = zzplVar.zzb;
            int iZzp = zzppVarZzt.zzp(str);
            if (iZzp != 0) {
                zzpp zzppVarZzt2 = zzt();
                zzd();
                zzt().zzN(this.zzK, zzrVar.zza, iZzp, "_ev", zzppVarZzt2.zzC(str, 24, true), str != null ? str.length() : 0);
                return;
            }
            int iZzK = zzt().zzK(str, zzplVar.zza());
            if (iZzK != 0) {
                zzpp zzppVarZzt3 = zzt();
                zzd();
                String strZzC = zzppVarZzt3.zzC(str, 24, true);
                Object objZza = zzplVar.zza();
                if (objZza != null && ((objZza instanceof String) || (objZza instanceof CharSequence))) {
                    length = objZza.toString().length();
                }
                zzt().zzN(this.zzK, zzrVar.zza, iZzK, "_ev", strZzC, length);
                return;
            }
            Object objZzL = zzt().zzL(str, zzplVar.zza());
            if (objZzL != null) {
                if ("_sid".equals(str)) {
                    long j = zzplVar.zzc;
                    String str2 = zzplVar.zzf;
                    String str3 = (String) Preconditions.checkNotNull(zzrVar.zza);
                    zzpn zzpnVarZzm2 = zzj().zzm(str3, "_sno");
                    if (zzpnVarZzm2 != null) {
                        Object obj = zzpnVarZzm2.zze;
                        if (obj instanceof Long) {
                            jLongValue = ((Long) obj).longValue();
                        } else {
                            if (zzpnVarZzm2 != null) {
                                zzaV().zze().zzb("Retrieved last session number from database does not contain a valid (long) value", zzpnVarZzm2.zze);
                            }
                            zzbc zzbcVarZzf = zzj().zzf(str3, "_s");
                            if (zzbcVarZzf != null) {
                                zzgs zzgsVarZzk = zzaV().zzk();
                                long j2 = zzbcVarZzf.zzc;
                                zzgsVarZzk.zzb("Backfill the session number. Last used session number", Long.valueOf(j2));
                                jLongValue = j2;
                            } else {
                                jLongValue = 0;
                            }
                        }
                        zzac(new zzpl("_sno", j, Long.valueOf(jLongValue + 1), str2), zzrVar);
                    }
                }
                String str4 = zzrVar.zza;
                zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(str4), (String) Preconditions.checkNotNull(zzplVar.zzf), str, zzplVar.zzc, objZzL);
                zzgs zzgsVarZzk2 = zzaV().zzk();
                zzic zzicVar = this.zzn;
                String str5 = zzpnVar.zzc;
                zzgsVarZzk2.zzc("Setting user property", zzicVar.zzl().zzc(str5), objZzL);
                zzj().zzb();
                try {
                    if ("_id".equals(str5) && (zzpnVarZzm = zzj().zzm(str4, "_id")) != null && !zzpnVar.zze.equals(zzpnVarZzm.zze)) {
                        zzj().zzk(str4, "_lair");
                    }
                    zzao(zzrVar);
                    boolean zZzl = zzj().zzl(zzpnVar);
                    if ("_sid".equals(str)) {
                        long jZzu = zzp().zzu(zzrVar.zzu);
                        zzh zzhVarZzu = zzj().zzu(str4);
                        if (zzhVarZzu != null) {
                            zzhVarZzu.zzan(jZzu);
                            if (zzhVarZzu.zza()) {
                                zzj().zzv(zzhVarZzu, false, false);
                            }
                        }
                    }
                    zzj().zzc();
                    if (!zZzl) {
                        zzaV().zzb().zzc("Too many unique user properties are set. Ignoring user property", zzicVar.zzl().zzc(str5), zzpnVar.zze);
                        zzt().zzN(this.zzK, str4, 9, null, null, 0);
                    }
                } finally {
                    zzj().zzd();
                }
            }
        }
    }

    final void zzad(String str, zzr zzrVar) {
        zzaW().zzg();
        zzu();
        if (zzaR(zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            Boolean boolZzaT = zzaT(zzrVar);
            if ("_npa".equals(str) && boolZzaT != null) {
                zzaV().zzj().zza("Falling back to manifest metadata value for ad personalization");
                zzac(new zzpl("_npa", zzaZ().currentTimeMillis(), Long.valueOf(true != boolZzaT.booleanValue() ? 0L : 1L), "auto"), zzrVar);
                return;
            }
            zzgs zzgsVarZzj = zzaV().zzj();
            zzic zzicVar = this.zzn;
            zzgsVarZzj.zzb("Removing user property", zzicVar.zzl().zzc(str));
            zzj().zzb();
            try {
                zzao(zzrVar);
                if ("_id".equals(str)) {
                    zzj().zzk((String) Preconditions.checkNotNull(zzrVar.zza), "_lair");
                }
                zzj().zzk((String) Preconditions.checkNotNull(zzrVar.zza), str);
                zzj().zzc();
                zzaV().zzj().zzb("User property removed", zzicVar.zzl().zzc(str));
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzae() {
        this.zzs++;
    }

    final void zzaf() {
        this.zzt++;
    }

    final zzic zzag() {
        return this.zzn;
    }

    final void zzah(zzr zzrVar) {
        long j;
        long j2;
        zzbc zzbcVarZzf;
        boolean z;
        String str;
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        long j3;
        boolean z2;
        zzaW().zzg();
        zzu();
        Preconditions.checkNotNull(zzrVar);
        String str2 = zzrVar.zza;
        Preconditions.checkNotEmpty(str2);
        if (zzaR(zzrVar)) {
            zzh zzhVarZzu = zzj().zzu(str2);
            if (zzhVarZzu != null && TextUtils.isEmpty(zzhVarZzu.zzf()) && !TextUtils.isEmpty(zzrVar.zzb)) {
                zzhVarZzu.zzI(0L);
                zzj().zzv(zzhVarZzu, false, false);
                zzh().zzh(str2);
            }
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            long jCurrentTimeMillis = zzrVar.zzl;
            if (jCurrentTimeMillis == 0) {
                jCurrentTimeMillis = zzaZ().currentTimeMillis();
            }
            long j4 = jCurrentTimeMillis;
            int i = zzrVar.zzm;
            if (i != 0 && i != 1) {
                zzaV().zze().zzc("Incorrect app type, assuming installed app. appId, appType", zzgu.zzl(str2), Integer.valueOf(i));
                i = 0;
            }
            zzj().zzb();
            try {
                zzpn zzpnVarZzm = zzj().zzm(str2, "_npa");
                Boolean boolZzaT = zzaT(zzrVar);
                if (zzpnVarZzm != null && !"auto".equals(zzpnVarZzm.zzb)) {
                    j = j4;
                    j2 = 1;
                } else if (boolZzaT != null) {
                    zzpl zzplVar = new zzpl("_npa", j4, Long.valueOf(true != boolZzaT.booleanValue() ? 0L : 1L), "auto");
                    j2 = 1;
                    j = j4;
                    if (zzpnVarZzm == null || !zzpnVarZzm.zze.equals(zzplVar.zzd)) {
                        zzac(zzplVar, zzrVar);
                    }
                } else {
                    j = j4;
                    j2 = 1;
                    if (zzpnVarZzm != null) {
                        zzad("_npa", zzrVar);
                    }
                }
                if (zzd().zzp(null, zzfy.zzbb)) {
                    zzan(zzrVar, zzrVar.zzD);
                } else {
                    zzan(zzrVar, j);
                }
                zzao(zzrVar);
                if (i == 0) {
                    zzbcVarZzf = zzj().zzf(str2, "_f");
                    z = false;
                } else {
                    zzbcVarZzf = zzj().zzf(str2, "_v");
                    z = true;
                }
                if (zzbcVarZzf == null) {
                    long j5 = ((j / 3600000) + j2) * 3600000;
                    if (z) {
                        long j6 = j;
                        zzac(new zzpl("_fvt", j6, Long.valueOf(j5), "auto"), zzrVar);
                        zzaW().zzg();
                        zzu();
                        Bundle bundle = new Bundle();
                        bundle.putLong("_c", 1L);
                        bundle.putLong("_r", 1L);
                        bundle.putLong("_et", 1L);
                        if (zzrVar.zzo) {
                            bundle.putLong("_dac", 1L);
                        }
                        if (zzd().zzp(null, zzfy.zzbj)) {
                            bundle.putLong("_elt", zzaZ().currentTimeMillis());
                        }
                        zzE(new zzbg("_v", new zzbe(bundle), "auto", j6), zzrVar);
                    } else {
                        Long lValueOf = Long.valueOf(j5);
                        long j7 = j;
                        zzac(new zzpl("_fot", j7, lValueOf, "auto"), zzrVar);
                        zzaW().zzg();
                        zzhk zzhkVar = (zzhk) Preconditions.checkNotNull(this.zzm);
                        if (str2 == null || str2.isEmpty()) {
                            str = "_elt";
                            zzhkVar.zza.zzaV().zzf().zza("Install Referrer Reporter was called with invalid app package name");
                        } else {
                            zzic zzicVar = zzhkVar.zza;
                            zzicVar.zzaW().zzg();
                            if (zzhkVar.zza()) {
                                zzhj zzhjVar = new zzhj(zzhkVar, str2);
                                zzicVar.zzaW().zzg();
                                Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
                                str = "_elt";
                                intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
                                PackageManager packageManager = zzicVar.zzaY().getPackageManager();
                                if (packageManager == null) {
                                    zzicVar.zzaV().zzf().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        zzicVar.zzaV().zzi().zza("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ResolveInfo resolveInfo = listQueryIntentServices.get(0);
                                        if (resolveInfo.serviceInfo != null) {
                                            String str3 = resolveInfo.serviceInfo.packageName;
                                            if (resolveInfo.serviceInfo.name != null && "com.android.vending".equals(str3) && zzhkVar.zza()) {
                                                try {
                                                    zzicVar.zzaV().zzk().zzb("Install Referrer Service is", ConnectionTracker.getInstance().bindService(zzicVar.zzaY(), new Intent(intent), zzhjVar, 1) ? "available" : "not available");
                                                } catch (RuntimeException e) {
                                                    zzhkVar.zza.zzaV().zzb().zzb("Exception occurred while binding to Install Referrer Service", e.getMessage());
                                                }
                                            } else {
                                                zzicVar.zzaV().zze().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                zzicVar.zzaV().zzi().zza("Install Referrer Reporter is not available");
                                str = "_elt";
                            }
                        }
                        zzaW().zzg();
                        zzu();
                        Bundle bundle2 = new Bundle();
                        long j8 = j2;
                        bundle2.putLong("_c", j8);
                        bundle2.putLong("_r", j8);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        bundle2.putLong("_sys", 0L);
                        bundle2.putLong("_sysu", 0L);
                        bundle2.putLong("_et", j8);
                        if (zzrVar.zzo) {
                            bundle2.putLong("_dac", j8);
                        }
                        String str4 = (String) Preconditions.checkNotNull(zzrVar.zza);
                        zzav zzavVarZzj = zzj();
                        Preconditions.checkNotEmpty(str4);
                        zzavVarZzj.zzg();
                        zzavVarZzj.zzaw();
                        long jZzN = zzavVarZzj.zzN(str4, "first_open_count");
                        zzic zzicVar2 = this.zzn;
                        if (zzicVar2.zzaY().getPackageManager() == null) {
                            zzaV().zzb().zzb("PackageManager is null, first open report might be inaccurate. appId", zzgu.zzl(str4));
                        } else {
                            try {
                                packageInfo = Wrappers.packageManager(zzicVar2.zzaY()).getPackageInfo(str4, 0);
                            } catch (PackageManager.NameNotFoundException e2) {
                                zzaV().zzb().zzc("Package info is null, first open report might be inaccurate. appId", zzgu.zzl(str4), e2);
                                packageInfo = null;
                            }
                            if (packageInfo != null && packageInfo.firstInstallTime != 0) {
                                if (packageInfo.firstInstallTime != packageInfo.lastUpdateTime) {
                                    if (!zzd().zzp(null, zzfy.zzaI)) {
                                        bundle2.putLong("_uwa", 1L);
                                    } else if (jZzN == 0) {
                                        bundle2.putLong("_uwa", 1L);
                                        jZzN = 0;
                                    }
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                zzac(new zzpl("_fi", j7, Long.valueOf(true != z2 ? 0L : 1L), "auto"), zzrVar);
                            }
                            try {
                                applicationInfo = Wrappers.packageManager(this.zzn.zzaY()).getApplicationInfo(str4, 0);
                            } catch (PackageManager.NameNotFoundException e3) {
                                zzaV().zzb().zzc("Application info is null, first open report might be inaccurate. appId", zzgu.zzl(str4), e3);
                                applicationInfo = null;
                            }
                            if (applicationInfo != null) {
                                if ((applicationInfo.flags & 1) != 0) {
                                    j3 = 1;
                                    bundle2.putLong("_sys", 1L);
                                } else {
                                    j3 = 1;
                                }
                                if ((applicationInfo.flags & 128) != 0) {
                                    bundle2.putLong("_sysu", j3);
                                }
                            }
                        }
                        if (jZzN >= 0) {
                            bundle2.putLong("_pfo", jZzN);
                        }
                        if (zzd().zzp(null, zzfy.zzbj)) {
                            bundle2.putLong(str, zzaZ().currentTimeMillis());
                        }
                        zzE(new zzbg("_f", new zzbe(bundle2), "auto", j7), zzrVar);
                    }
                } else {
                    long j9 = j;
                    if (zzrVar.zzi) {
                        zzE(new zzbg("_cd", new zzbe(new Bundle()), "auto", j9), zzrVar);
                    }
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzai(zzr zzrVar) throws Throwable {
        zzaW().zzg();
        zzu();
        Preconditions.checkNotNull(zzrVar);
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        int i = 0;
        if (zzd().zzp(null, zzfy.zzaz)) {
            long jCurrentTimeMillis = zzaZ().currentTimeMillis();
            int iZzm = zzd().zzm(null, zzfy.zzai);
            zzd();
            long jZzF = jCurrentTimeMillis - zzal.zzF();
            while (i < iZzm && zzaG(null, jZzF)) {
                i++;
            }
        } else {
            zzd();
            long jZzH = zzal.zzH();
            while (i < jZzH && zzaG(str, 0L)) {
                i++;
            }
        }
        if (zzd().zzp(null, zzfy.zzaA)) {
            zzaW().zzg();
            zzav();
        }
        if (this.zzl.zzc(str, com.google.android.gms.internal.measurement.zzin.zzb(zzrVar.zzE))) {
            zzaV().zzk().zzb("[sgtm] Going background, trigger client side upload. appId", str);
            zzN(str, zzaZ().currentTimeMillis());
        }
    }

    final void zzaj(zzah zzahVar) {
        zzr zzrVarZzaO = zzaO((String) Preconditions.checkNotNull(zzahVar.zza));
        if (zzrVarZzaO != null) {
            zzak(zzahVar, zzrVarZzaO);
        }
    }

    final void zzak(zzah zzahVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzahVar);
        Preconditions.checkNotEmpty(zzahVar.zza);
        Preconditions.checkNotNull(zzahVar.zzb);
        Preconditions.checkNotNull(zzahVar.zzc);
        Preconditions.checkNotEmpty(zzahVar.zzc.zzb);
        zzaW().zzg();
        zzu();
        if (zzaR(zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            zzah zzahVar2 = new zzah(zzahVar);
            boolean z = false;
            zzahVar2.zze = false;
            zzj().zzb();
            try {
                zzah zzahVarZzq = zzj().zzq((String) Preconditions.checkNotNull(zzahVar2.zza), zzahVar2.zzc.zzb);
                if (zzahVarZzq != null && !zzahVarZzq.zzb.equals(zzahVar2.zzb)) {
                    zzaV().zze().zzd("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzb, zzahVarZzq.zzb);
                }
                if (zzahVarZzq != null && zzahVarZzq.zze) {
                    zzahVar2.zzb = zzahVarZzq.zzb;
                    zzahVar2.zzd = zzahVarZzq.zzd;
                    zzahVar2.zzh = zzahVarZzq.zzh;
                    zzahVar2.zzf = zzahVarZzq.zzf;
                    zzahVar2.zzi = zzahVarZzq.zzi;
                    zzahVar2.zze = true;
                    zzpl zzplVar = zzahVar2.zzc;
                    zzahVar2.zzc = new zzpl(zzplVar.zzb, zzahVarZzq.zzc.zzc, zzplVar.zza(), zzahVarZzq.zzc.zzf);
                } else if (TextUtils.isEmpty(zzahVar2.zzf)) {
                    zzpl zzplVar2 = zzahVar2.zzc;
                    zzahVar2.zzc = new zzpl(zzplVar2.zzb, zzahVar2.zzd, zzplVar2.zza(), zzahVar2.zzc.zzf);
                    zzahVar2.zze = true;
                    z = true;
                }
                if (zzahVar2.zze) {
                    zzpl zzplVar3 = zzahVar2.zzc;
                    zzpn zzpnVar = new zzpn((String) Preconditions.checkNotNull(zzahVar2.zza), zzahVar2.zzb, zzplVar3.zzb, zzplVar3.zzc, Preconditions.checkNotNull(zzplVar3.zza()));
                    if (zzj().zzl(zzpnVar)) {
                        zzaV().zzj().zzd("User property updated immediately", zzahVar2.zza, this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                    } else {
                        zzaV().zzb().zzd("(2)Too many active user properties, ignoring", zzgu.zzl(zzahVar2.zza), this.zzn.zzl().zzc(zzpnVar.zzc), zzpnVar.zze);
                    }
                    if (z && zzahVar2.zzi != null) {
                        zzH(new zzbg(zzahVar2.zzi, zzahVar2.zzd), zzrVar);
                    }
                }
                if (zzj().zzp(zzahVar2)) {
                    zzaV().zzj().zzd("Conditional property added", zzahVar2.zza, this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                } else {
                    zzaV().zzb().zzd("Too many conditional properties, ignoring", zzgu.zzl(zzahVar2.zza), this.zzn.zzl().zzc(zzahVar2.zzc.zzb), zzahVar2.zzc.zza());
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzal(zzah zzahVar) {
        zzr zzrVarZzaO = zzaO((String) Preconditions.checkNotNull(zzahVar.zza));
        if (zzrVarZzaO != null) {
            zzam(zzahVar, zzrVarZzaO);
        }
    }

    final void zzam(zzah zzahVar, zzr zzrVar) {
        Preconditions.checkNotNull(zzahVar);
        Preconditions.checkNotEmpty(zzahVar.zza);
        Preconditions.checkNotNull(zzahVar.zzc);
        Preconditions.checkNotEmpty(zzahVar.zzc.zzb);
        zzaW().zzg();
        zzu();
        if (zzaR(zzrVar)) {
            if (!zzrVar.zzh) {
                zzao(zzrVar);
                return;
            }
            zzj().zzb();
            try {
                zzao(zzrVar);
                String str = (String) Preconditions.checkNotNull(zzahVar.zza);
                zzah zzahVarZzq = zzj().zzq(str, zzahVar.zzc.zzb);
                if (zzahVarZzq != null) {
                    zzaV().zzj().zzc("Removing conditional user property", zzahVar.zza, this.zzn.zzl().zzc(zzahVar.zzc.zzb));
                    zzj().zzr(str, zzahVar.zzc.zzb);
                    if (zzahVarZzq.zze) {
                        zzj().zzk(str, zzahVar.zzc.zzb);
                    }
                    zzbg zzbgVar = zzahVar.zzk;
                    if (zzbgVar != null) {
                        zzbe zzbeVar = zzbgVar.zzb;
                        zzH((zzbg) Preconditions.checkNotNull(zzt().zzac(str, ((zzbg) Preconditions.checkNotNull(zzbgVar)).zza, zzbeVar != null ? zzbeVar.zzf() : null, zzahVarZzq.zzb, zzbgVar.zzd, true, true)), zzrVar);
                    }
                } else {
                    zzaV().zze().zzc("Conditional user property doesn't exist", zzgu.zzl(zzahVar.zza), this.zzn.zzl().zzc(zzahVar.zzc.zzb));
                }
                zzj().zzc();
            } finally {
                zzj().zzd();
            }
        }
    }

    final void zzan(zzr zzrVar, long j) {
        zzh zzhVarZzu = zzj().zzu((String) Preconditions.checkNotNull(zzrVar.zza));
        if (zzhVarZzu != null && zzt().zzB(zzrVar.zzb, zzhVarZzu.zzf())) {
            zzaV().zze().zzb("New GMP App Id passed in. Removing cached database data. appId", zzgu.zzl(zzhVarZzu.zzc()));
            zzav zzavVarZzj = zzj();
            String strZzc = zzhVarZzu.zzc();
            zzavVarZzj.zzaw();
            zzavVarZzj.zzg();
            Preconditions.checkNotEmpty(strZzc);
            try {
                SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj.zze();
                String[] strArr = {strZzc};
                int iDelete = sQLiteDatabaseZze.delete("events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("user_attributes", "app_id=?", strArr) + sQLiteDatabaseZze.delete("conditional_properties", "app_id=?", strArr) + sQLiteDatabaseZze.delete("apps", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events", "app_id=?", strArr) + sQLiteDatabaseZze.delete("raw_events_metadata", "app_id=?", strArr) + sQLiteDatabaseZze.delete("event_filters", "app_id=?", strArr) + sQLiteDatabaseZze.delete("property_filters", "app_id=?", strArr) + sQLiteDatabaseZze.delete("audience_filter_values", "app_id=?", strArr) + sQLiteDatabaseZze.delete("consent_settings", "app_id=?", strArr) + sQLiteDatabaseZze.delete("default_event_params", "app_id=?", strArr) + sQLiteDatabaseZze.delete("trigger_uris", "app_id=?", strArr);
                com.google.android.gms.internal.measurement.zzpo.zza();
                zzic zzicVar = zzavVarZzj.zzu;
                if (zzicVar.zzc().zzp(null, zzfy.zzbh)) {
                    iDelete += sQLiteDatabaseZze.delete("no_data_mode_events", "app_id=?", strArr);
                }
                if (iDelete > 0) {
                    zzicVar.zzaV().zzk().zzc("Deleted application data. app, records", strZzc, Integer.valueOf(iDelete));
                }
            } catch (SQLiteException e) {
                zzavVarZzj.zzu.zzaV().zzb().zzc("Error deleting application data. appId, error", zzgu.zzl(strZzc), e);
            }
            zzhVarZzu = null;
        }
        if (zzhVarZzu != null) {
            boolean z = (zzhVarZzu.zzt() == SieveCacheKt.NodeMetaAndPreviousMask || zzhVarZzu.zzt() == zzrVar.zzj) ? false : true;
            String strZzr = zzhVarZzu.zzr();
            if (z || ((zzhVarZzu.zzt() != SieveCacheKt.NodeMetaAndPreviousMask || strZzr == null || strZzr.equals(zzrVar.zzc)) ? false : true)) {
                Bundle bundle = new Bundle();
                bundle.putString("_pv", strZzr);
                zzbg zzbgVar = new zzbg("_au", new zzbe(bundle), "auto", j);
                if (zzd().zzp(null, zzfy.zzbc)) {
                    zzE(zzbgVar, zzrVar);
                } else {
                    zzF(zzbgVar, zzrVar);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzh zzao(zzr zzrVar) {
        boolean z;
        String str;
        long j;
        String str2;
        String str3;
        String str4;
        zzaW().zzg();
        zzu();
        Preconditions.checkNotNull(zzrVar);
        String str5 = zzrVar.zza;
        Preconditions.checkNotEmpty(str5);
        String str6 = zzrVar.zzt;
        byte[] bArr = null;
        if (!str6.isEmpty()) {
            this.zzE.put(str5, new zzpd(this, str6, bArr));
        }
        zzh zzhVarZzu = zzj().zzu(str5);
        zzjl zzjlVarZzs = zzB(str5).zzs(zzjl.zzf(zzrVar.zzs, 100));
        zzjk zzjkVar = zzjk.AD_STORAGE;
        String strZzf = zzjlVarZzs.zzo(zzjkVar) ? this.zzk.zzf(str5, zzrVar.zzn) : "";
        boolean z2 = true;
        if (zzhVarZzu == null) {
            zzh zzhVar = new zzh(this.zzn, str5);
            if (zzjlVarZzs.zzo(zzjk.ANALYTICS_STORAGE)) {
                zzhVar.zze(zzK(zzjlVarZzs));
            }
            if (zzjlVarZzs.zzo(zzjkVar)) {
                zzhVar.zzk(strZzf);
            }
            zzhVarZzu = zzhVar;
        } else if (zzjlVarZzs.zzo(zzjkVar) && strZzf != null && !strZzf.equals(zzhVarZzu.zzj())) {
            boolean zIsEmpty = TextUtils.isEmpty(zzhVarZzu.zzj());
            zzhVarZzu.zzk(strZzf);
            if (zzrVar.zzn && !"00000000-0000-0000-0000-000000000000".equals(this.zzk.zzc(str5, zzjlVarZzs).first) && !zIsEmpty) {
                if (zzjlVarZzs.zzo(zzjk.ANALYTICS_STORAGE)) {
                    zzhVarZzu.zze(zzK(zzjlVarZzs));
                    z = false;
                } else {
                    z = true;
                }
                if (zzj().zzm(str5, "_id") != null && zzj().zzm(str5, "_lair") == null) {
                    zzj().zzl(new zzpn(str5, "auto", "_lair", zzaZ().currentTimeMillis(), 1L));
                }
                zzhVarZzu.zzg(zzrVar.zzb);
                str = zzrVar.zzk;
                if (!TextUtils.isEmpty(str)) {
                    zzhVarZzu.zzm(str);
                }
                j = zzrVar.zze;
                if (j != 0) {
                    zzhVarZzu.zzy(j);
                }
                str2 = zzrVar.zzc;
                if (!TextUtils.isEmpty(str2)) {
                    zzhVarZzu.zzs(str2);
                }
                zzhVarZzu.zzu(zzrVar.zzj);
                str3 = zzrVar.zzd;
                if (str3 != null) {
                    zzhVarZzu.zzw(str3);
                }
                zzhVarZzu.zzA(zzrVar.zzf);
                zzhVarZzu.zzE(zzrVar.zzh);
                str4 = zzrVar.zzg;
                if (!TextUtils.isEmpty(str4)) {
                    zzhVarZzu.zzab(str4);
                }
                zzhVarZzu.zzad(zzrVar.zzn);
                zzhVarZzu.zzaf(zzrVar.zzp);
                zzhVarZzu.zzC(zzrVar.zzq);
                zzhVarZzu.zzi(zzrVar.zzu);
                zzpr.zza();
                if (zzd().zzp(null, zzfy.zzaL)) {
                    zzpr.zza();
                    if (zzd().zzp(null, zzfy.zzaK)) {
                        zzhVarZzu.zzah(null);
                    }
                } else {
                    zzhVarZzu.zzah(zzrVar.zzr);
                }
                zzhVarZzu.zzaj(zzrVar.zzv);
                zzhVarZzu.zzaz(zzrVar.zzB);
                zzqp.zza();
                if (zzd().zzp(null, zzfy.zzaP)) {
                    zzhVarZzu.zzap(zzrVar.zzz);
                }
                zzhVarZzu.zzal(zzrVar.zzw);
                zzhVarZzu.zzaG(zzrVar.zzC);
                zzhVarZzu.zzaK(zzrVar.zzE);
                if (!zzhVarZzu.zza()) {
                    z2 = z;
                } else if (!z) {
                    return zzhVarZzu;
                }
                zzj().zzv(zzhVarZzu, z2, false);
                return zzhVarZzu;
            }
            if (TextUtils.isEmpty(zzhVarZzu.zzd()) && zzjlVarZzs.zzo(zzjk.ANALYTICS_STORAGE)) {
                zzhVarZzu.zze(zzK(zzjlVarZzs));
            }
        } else if (TextUtils.isEmpty(zzhVarZzu.zzd()) && zzjlVarZzs.zzo(zzjk.ANALYTICS_STORAGE)) {
            zzhVarZzu.zze(zzK(zzjlVarZzs));
        }
        z = false;
        zzhVarZzu.zzg(zzrVar.zzb);
        str = zzrVar.zzk;
        if (!TextUtils.isEmpty(str)) {
        }
        j = zzrVar.zze;
        if (j != 0) {
        }
        str2 = zzrVar.zzc;
        if (!TextUtils.isEmpty(str2)) {
        }
        zzhVarZzu.zzu(zzrVar.zzj);
        str3 = zzrVar.zzd;
        if (str3 != null) {
        }
        zzhVarZzu.zzA(zzrVar.zzf);
        zzhVarZzu.zzE(zzrVar.zzh);
        str4 = zzrVar.zzg;
        if (!TextUtils.isEmpty(str4)) {
        }
        zzhVarZzu.zzad(zzrVar.zzn);
        zzhVarZzu.zzaf(zzrVar.zzp);
        zzhVarZzu.zzC(zzrVar.zzq);
        zzhVarZzu.zzi(zzrVar.zzu);
        zzpr.zza();
        if (zzd().zzp(null, zzfy.zzaL)) {
        }
        zzhVarZzu.zzaj(zzrVar.zzv);
        zzhVarZzu.zzaz(zzrVar.zzB);
        zzqp.zza();
        if (zzd().zzp(null, zzfy.zzaP)) {
        }
        zzhVarZzu.zzal(zzrVar.zzw);
        zzhVarZzu.zzaG(zzrVar.zzC);
        zzhVarZzu.zzaK(zzrVar.zzE);
        if (!zzhVarZzu.zza()) {
        }
        zzj().zzv(zzhVarZzu, z2, false);
        return zzhVarZzu;
    }

    final String zzap(zzr zzrVar) {
        try {
            return (String) zzaW().zzh(new zzoz(this, zzrVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            zzaV().zzb().zzc("Failed to get app instance id. appId", zzgu.zzl(zzrVar.zza), e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00de  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final List zzaq(zzr zzrVar, Bundle bundle) {
        int i;
        int i2;
        int i3;
        zzaW().zzg();
        zzqp.zza();
        zzal zzalVarZzd = zzd();
        String str = zzrVar.zza;
        if (!zzalVarZzd.zzp(str, zzfy.zzaP) || str == null) {
            return new ArrayList();
        }
        if (bundle != null) {
            int[] intArray = bundle.getIntArray("uriSources");
            long[] longArray = bundle.getLongArray("uriTimestamps");
            if (intArray == null) {
                i = 2;
                i2 = 0;
                i3 = 1;
            } else if (longArray == null || longArray.length != intArray.length) {
                i = 2;
                i2 = 0;
                i3 = 1;
                zzaV().zzb().zza("Uri sources and timestamps do not match");
            } else {
                for (int i4 = 0; i4 < intArray.length; i4++) {
                    zzav zzavVarZzj = zzj();
                    int i5 = intArray[i4];
                    long j = longArray[i4];
                    Preconditions.checkNotEmpty(str);
                    zzavVarZzj.zzg();
                    zzavVarZzj.zzaw();
                    try {
                        try {
                            int iDelete = zzavVarZzj.zze().delete("trigger_uris", "app_id=? and source=? and timestamp_millis<=?", new String[]{str, String.valueOf(i5), String.valueOf(j)});
                            zzgs zzgsVarZzk = zzavVarZzj.zzu.zzaV().zzk();
                            StringBuilder sb = new StringBuilder(String.valueOf(iDelete).length() + 46);
                            sb.append("Pruned ");
                            sb.append(iDelete);
                            sb.append(" trigger URIs. appId, source, timestamp");
                            zzgsVarZzk.zzd(sb.toString(), str, Integer.valueOf(i5), Long.valueOf(j));
                        } catch (SQLiteException e) {
                            e = e;
                            zzavVarZzj.zzu.zzaV().zzb().zzc("Error pruning trigger URIs. appId", zzgu.zzl(str), e);
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                    }
                }
                i = 2;
                i2 = 0;
                i3 = 1;
            }
        }
        zzav zzavVarZzj2 = zzj();
        String str2 = zzrVar.zza;
        Preconditions.checkNotEmpty(str2);
        zzavVarZzj2.zzg();
        zzavVarZzj2.zzaw();
        List arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj2.zze();
                String[] strArr = new String[3];
                strArr[i2] = "trigger_uri";
                strArr[i3] = "timestamp_millis";
                strArr[i] = "source";
                String[] strArr2 = new String[i3];
                strArr2[i2] = str2;
                cursorQuery = sQLiteDatabaseZze.query("trigger_uris", strArr, "app_id=?", strArr2, null, null, "rowid", null);
                if (cursorQuery.moveToFirst()) {
                    int i6 = i2;
                    while (true) {
                        String string = cursorQuery.getString(i6);
                        if (string == null) {
                            string = "";
                        }
                        int i7 = i;
                        arrayList.add(new zzoh(string, cursorQuery.getLong(1), cursorQuery.getInt(i7)));
                        if (!cursorQuery.moveToNext()) {
                            break;
                        }
                        i = i7;
                    }
                }
            } catch (Throwable th) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            zzavVarZzj2.zzu.zzaV().zzb().zzc("Error querying trigger uris. appId", zzgu.zzl(str2), e3);
            arrayList = Collections.emptyList();
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return arrayList;
    }

    final void zzar(String str, zzaf zzafVar) {
        zzaW().zzg();
        zzu();
        zzav zzavVarZzj = zzj();
        long j = zzafVar.zza;
        zzpj zzpjVarZzB = zzavVarZzj.zzB(j);
        if (zzpjVarZzB == null) {
            zzaV().zze().zzc("[sgtm] Queued batch doesn't exist. appId, rowId", str, Long.valueOf(j));
            return;
        }
        String strZze = zzpjVarZzB.zze();
        if (zzafVar.zzb != zzlr.SUCCESS.zza()) {
            if (zzafVar.zzb == zzlr.BACKOFF.zza()) {
                Map map = this.zzF;
                zzpe zzpeVar = (zzpe) map.get(strZze);
                if (zzpeVar == null) {
                    zzpeVar = new zzpe(this);
                    map.put(strZze, zzpeVar);
                } else {
                    zzpeVar.zza();
                }
                zzaV().zzk().zzd("[sgtm] Putting sGTM server in backoff mode. appId, destination, nextRetryInSeconds", str, strZze, Long.valueOf((zzpeVar.zzc() - zzaZ().currentTimeMillis()) / 1000));
            }
            zzav zzavVarZzj2 = zzj();
            Long lValueOf = Long.valueOf(zzafVar.zza);
            zzavVarZzj2.zzK(lValueOf);
            zzaV().zzk().zzc("[sgtm] increased batch retry count after failed client upload. appId, rowId", str, lValueOf);
            return;
        }
        Map map2 = this.zzF;
        if (map2.containsKey(strZze)) {
            map2.remove(strZze);
        }
        zzav zzavVarZzj3 = zzj();
        Long lValueOf2 = Long.valueOf(j);
        zzavVarZzj3.zzE(lValueOf2);
        zzaV().zzk().zzc("[sgtm] queued batch deleted after successful client upload. appId, rowId", str, lValueOf2);
        long j2 = zzafVar.zzc;
        if (j2 > 0) {
            zzav zzavVarZzj4 = zzj();
            zzavVarZzj4.zzg();
            zzavVarZzj4.zzaw();
            Long lValueOf3 = Long.valueOf(j2);
            Preconditions.checkNotNull(lValueOf3);
            ContentValues contentValues = new ContentValues();
            contentValues.put("upload_type", Integer.valueOf(zzls.GOOGLE_SIGNAL.zza()));
            zzic zzicVar = zzavVarZzj4.zzu;
            contentValues.put(AppMeasurementSdk.ConditionalUserProperty.CREATION_TIMESTAMP, Long.valueOf(zzicVar.zzaZ().currentTimeMillis()));
            try {
                if (zzavVarZzj4.zze().update("upload_queue", contentValues, "rowid=? AND app_id=? AND upload_type=?", new String[]{String.valueOf(j2), str, String.valueOf(zzls.GOOGLE_SIGNAL_PENDING.zza())}) != 1) {
                    zzicVar.zzaV().zze().zzc("Google Signal pending batch not updated. appId, rowId", str, lValueOf3);
                }
                zzaV().zzk().zzc("[sgtm] queued Google Signal batch updated. appId, signalRowId", str, Long.valueOf(zzafVar.zzc));
                zzP(str);
            } catch (SQLiteException e) {
                zzavVarZzj4.zzu.zzaV().zzb().zzd("Failed to update google Signal pending batch. appid, rowId", str, Long.valueOf(j2), e);
                throw e;
            }
        }
    }

    final void zzas(boolean z) {
        zzaL();
    }

    public final void zzat(String str, zzlu zzluVar) {
        zzaW().zzg();
        String str2 = this.zzH;
        if (str2 == null || str2.equals(str) || zzluVar != null) {
            this.zzH = str;
            this.zzG = zzluVar;
        }
    }

    final /* synthetic */ void zzau(zzph zzphVar) {
        zzaW().zzg();
        this.zzm = new zzhk(this);
        zzav zzavVar = new zzav(this);
        zzavVar.zzax();
        this.zze = zzavVar;
        zzd().zza((zzak) Preconditions.checkNotNull(this.zzc));
        zznn zznnVar = new zznn(this);
        zznnVar.zzax();
        this.zzk = zznnVar;
        zzad zzadVar = new zzad(this);
        zzadVar.zzax();
        this.zzh = zzadVar;
        zzlp zzlpVar = new zzlp(this);
        zzlpVar.zzax();
        this.zzj = zzlpVar;
        zzok zzokVar = new zzok(this);
        zzokVar.zzax();
        this.zzg = zzokVar;
        this.zzf = new zzhb(this);
        if (this.zzs != this.zzt) {
            zzaV().zzb().zzc("Not all upload components initialized", Integer.valueOf(this.zzs), Integer.valueOf(this.zzt));
        }
        this.zzo.set(true);
        zzaV().zzk().zza("UploadController is now fully initialized");
    }

    final /* synthetic */ zzic zzax() {
        return this.zzn;
    }

    final /* synthetic */ Deque zzay() {
        return this.zzr;
    }

    final /* synthetic */ void zzaz(long j) {
        this.zzJ = j;
    }

    protected final void zzc() {
        zzaW().zzg();
        zzj().zzI();
        zzav zzavVarZzj = zzj();
        zzavVarZzj.zzg();
        zzavVarZzj.zzaw();
        if (zzavVarZzj.zzag()) {
            zzfx zzfxVar = zzfy.zzav;
            if (((Long) zzfxVar.zzb(null)).longValue() != 0) {
                SQLiteDatabase sQLiteDatabaseZze = zzavVarZzj.zze();
                zzic zzicVar = zzavVarZzj.zzu;
                int iDelete = sQLiteDatabaseZze.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(zzicVar.zzaZ().currentTimeMillis()), String.valueOf(zzfxVar.zzb(null))});
                if (iDelete > 0) {
                    zzicVar.zzaV().zzk().zzb("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                }
            }
        }
        if (this.zzk.zzd.zza() == 0) {
            this.zzk.zzd.zzb(zzaZ().currentTimeMillis());
        }
        zzaL();
    }

    public final zzal zzd() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzc();
    }

    public final zzou zzf() {
        return this.zzl;
    }

    public final zzht zzh() {
        zzht zzhtVar = this.zzc;
        zzaS(zzhtVar);
        return zzhtVar;
    }

    public final zzgz zzi() {
        zzgz zzgzVar = this.zzd;
        zzaS(zzgzVar);
        return zzgzVar;
    }

    public final zzav zzj() {
        zzav zzavVar = this.zze;
        zzaS(zzavVar);
        return zzavVar;
    }

    public final zzhb zzk() {
        zzhb zzhbVar = this.zzf;
        if (zzhbVar != null) {
            return zzhbVar;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    public final zzok zzl() {
        zzok zzokVar = this.zzg;
        zzaS(zzokVar);
        return zzokVar;
    }

    public final zzad zzm() {
        zzad zzadVar = this.zzh;
        zzaS(zzadVar);
        return zzadVar;
    }

    public final zzlp zzn() {
        zzlp zzlpVar = this.zzj;
        zzaS(zzlpVar);
        return zzlpVar;
    }

    public final zzpk zzp() {
        zzpk zzpkVar = this.zzi;
        zzaS(zzpkVar);
        return zzpkVar;
    }

    public final zznn zzq() {
        return this.zzk;
    }

    public final zzgn zzs() {
        return this.zzn.zzl();
    }

    public final zzpp zzt() {
        return ((zzic) Preconditions.checkNotNull(this.zzn)).zzk();
    }

    final void zzu() {
        if (!this.zzo.get()) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    final void zzv(zzr zzrVar) {
        zzaW().zzg();
        zzu();
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzjl zzjlVarZzf = zzjl.zzf(zzrVar.zzs, zzrVar.zzx);
        zzB(str);
        zzaV().zzk().zzc("Setting storage consent for package", str, zzjlVarZzf);
        zzA(str, zzjlVarZzf);
    }

    final void zzw(zzr zzrVar) {
        zzaW().zzg();
        zzu();
        String str = zzrVar.zza;
        Preconditions.checkNotEmpty(str);
        zzaz zzazVarZzg = zzaz.zzg(zzrVar.zzy);
        zzaV().zzk().zzc("Setting DMA consent for package", str, zzazVarZzg);
        zzaW().zzg();
        zzu();
        zzji zzjiVarZzc = zzaz.zzh(zzy(str), 100).zzc();
        this.zzD.put(str, zzazVarZzg);
        zzj().zzab(str, zzazVarZzg);
        zzji zzjiVarZzc2 = zzaz.zzh(zzy(str), 100).zzc();
        zzaW().zzg();
        zzu();
        zzji zzjiVar = zzji.DENIED;
        boolean z = zzjiVarZzc == zzjiVar && zzjiVarZzc2 == zzji.GRANTED;
        boolean z2 = zzjiVarZzc == zzji.GRANTED && zzjiVarZzc2 == zzjiVar;
        if (z || z2) {
            zzaV().zzk().zzb("Generated _dcu event for", str);
            Bundle bundle = new Bundle();
            if (zzj().zzw(zzC(), str, false, false, false, false, false, false, false).zzf < zzd().zzm(str, zzfy.zzam)) {
                bundle.putLong("_r", 1L);
                zzaV().zzk().zzc("_dcu realtime event count", str, Long.valueOf(zzj().zzw(zzC(), str, false, false, false, false, false, true, false).zzf));
            }
            this.zzK.zza(str, "_dcu", bundle);
        }
    }

    final zzaz zzx(String str) {
        zzaW().zzg();
        zzu();
        Map map = this.zzD;
        zzaz zzazVar = (zzaz) map.get(str);
        if (zzazVar != null) {
            return zzazVar;
        }
        zzaz zzazVarZzaa = zzj().zzaa(str);
        map.put(str, zzazVarZzaa);
        return zzazVarZzaa;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    final Bundle zzy(String str) {
        zzaW().zzg();
        zzu();
        if (zzh().zzx(str) == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        zzjl zzjlVarZzB = zzB(str);
        bundle.putAll(zzjlVarZzB.zzn());
        bundle.putAll(zzz(str, zzx(str), zzjlVarZzB, new zzan()).zzf());
        zzpn zzpnVarZzm = zzj().zzm(str, "_npa");
        bundle.putString("ad_personalization", 1 != (zzpnVarZzm != null ? zzpnVarZzm.zze.equals(1L) : zzaC(str, new zzan())) ? PermissionsResponse.GRANTED_KEY : "denied");
        return bundle;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final zzaz zzz(String str, zzaz zzazVar, zzjl zzjlVar, zzan zzanVar) {
        zzji zzjiVar;
        int iZzb = 90;
        if (zzh().zzx(str) == null) {
            if (zzazVar.zzc() == zzji.DENIED) {
                iZzb = zzazVar.zzb();
                zzanVar.zzb(zzjk.AD_USER_DATA, iZzb);
            } else {
                zzanVar.zzc(zzjk.AD_USER_DATA, zzam.FAILSAFE);
            }
            return new zzaz((Boolean) false, iZzb, (Boolean) true, "-");
        }
        zzji zzjiVarZzc = zzazVar.zzc();
        zzji zzjiVar2 = zzji.GRANTED;
        if (zzjiVarZzc == zzjiVar2 || zzjiVarZzc == (zzjiVar = zzji.DENIED)) {
            iZzb = zzazVar.zzb();
            zzanVar.zzb(zzjk.AD_USER_DATA, iZzb);
        } else if (zzjiVarZzc == zzji.POLICY) {
            zzht zzhtVar = this.zzc;
            zzjk zzjkVar = zzjk.AD_USER_DATA;
            zzji zzjiVarZzA = zzhtVar.zzA(str, zzjkVar);
            if (zzjiVarZzA != zzji.UNINITIALIZED) {
                zzanVar.zzc(zzjkVar, zzam.REMOTE_ENFORCED_DEFAULT);
                zzjiVarZzc = zzjiVarZzA;
            } else {
                zzht zzhtVar2 = this.zzc;
                zzjk zzjkVar2 = zzjk.AD_USER_DATA;
                zzjk zzjkVarZzw = zzhtVar2.zzw(str, zzjkVar2);
                zzji zzjiVarZzp = zzjlVar.zzp();
                boolean z = zzjiVarZzp == zzjiVar2 || zzjiVarZzp == zzjiVar;
                if (zzjkVarZzw == zzjk.AD_STORAGE && z) {
                    zzanVar.zzc(zzjkVar2, zzam.REMOTE_DELEGATION);
                    zzjiVarZzc = zzjiVarZzp;
                } else {
                    zzanVar.zzc(zzjkVar2, zzam.REMOTE_DEFAULT);
                    zzjiVarZzc = true != zzhtVar2.zzv(str, zzjkVar2) ? zzjiVar : zzjiVar2;
                }
            }
        }
        boolean zZzy = this.zzc.zzy(str);
        SortedSet sortedSetZzz = zzh().zzz(str);
        if (zzjiVarZzc == zzji.DENIED || sortedSetZzz.isEmpty()) {
            return new zzaz((Boolean) false, iZzb, Boolean.valueOf(zZzy), "-");
        }
        return new zzaz((Boolean) true, iZzb, Boolean.valueOf(zZzy), zZzy ? TextUtils.join("", sortedSetZzz) : "");
    }
}
