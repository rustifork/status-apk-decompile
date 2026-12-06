package com.ironsource.adqualitysdk.sdk.i;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.SensorManager;
import android.os.Build;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᓽ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0889 implements InterfaceC0772 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f2454;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String[] f2453 = {StringFog.decrypt("yllK\n", "uT0h2JR/Zi8=\n"), StringFog.decrypt("mI5vi22vPdObig==\n", "/+EA7AHKYqA=\n"), StringFog.decrypt("3fgNz3u/3iHA+Q==\n", "rpxmkBzPtk4=\n")};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String[] f2452 = {StringFog.decrypt("6FpaJmQSfMM=\n", "rTcvSgVmE7E=\n"), StringFog.decrypt("49olYNNbABbx8Ao=\n", "orRBErwyZDY=\n")};

    public C0889(Context context) {
        this.f2454 = context;
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m11049() {
        String lowerCase = Build.PRODUCT.toLowerCase();
        String str = Build.MODEL;
        for (String str2 : f2453) {
            if (lowerCase.contains(str2.toLowerCase())) {
                return true;
            }
        }
        for (String str3 : f2452) {
            if (str.toLowerCase().contains(str3.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    public final String getName() {
        return StringFog.decrypt("0etRiGSGMyf4/1eEdok1K9rjV5U=\n", "uYoj7BPnQUI=\n");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(49:0|2|(1:4)|(2:112|5)|(1:7)(43:8|11|(1:13)|14|110|15|16|(7:123|18|19|(2:22|20)|120|23|(1:25)(3:130|26|27))|129|30|(1:32)|131|33|(2:35|36)(5:37|(3:39|127|40)|132|41|42)|46|(1:53)|54|(1:56)|57|(1:61)|62|125|63|(1:65)(19:66|(1:70)|71|118|72|116|73|(1:75)(14:76|77|114|78|82|(1:84)|85|108|86|(3:88|(1:94)(1:93)|95)(0)|121|96|99|100)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100)|68|(0)|71|118|72|116|73|(0)(0)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100)|10|11|(0)|14|110|15|16|(0)|129|30|(0)|131|33|(0)(0)|46|(3:48|51|53)|54|(0)|57|(2:59|61)(0)|62|125|63|(0)(0)|68|(0)|71|118|72|116|73|(0)(0)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100|(1:(0))) */
    /* JADX WARN: Can't wrap try/catch for region: R(50:0|2|(1:4)|112|5|(1:7)(43:8|11|(1:13)|14|110|15|16|(7:123|18|19|(2:22|20)|120|23|(1:25)(3:130|26|27))|129|30|(1:32)|131|33|(2:35|36)(5:37|(3:39|127|40)|132|41|42)|46|(1:53)|54|(1:56)|57|(1:61)|62|125|63|(1:65)(19:66|(1:70)|71|118|72|116|73|(1:75)(14:76|77|114|78|82|(1:84)|85|108|86|(3:88|(1:94)(1:93)|95)(0)|121|96|99|100)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100)|68|(0)|71|118|72|116|73|(0)(0)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100)|10|11|(0)|14|110|15|16|(0)|129|30|(0)|131|33|(0)(0)|46|(3:48|51|53)|54|(0)|57|(2:59|61)(0)|62|125|63|(0)(0)|68|(0)|71|118|72|116|73|(0)(0)|81|82|(0)|85|108|86|(0)(0)|121|96|99|100|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ce, code lost:
    
        r17 = 1;
        r18 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0189, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0228, code lost:
    
        r2 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt("I5I=\n", "WO/nuZkEJfk=\n");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0093 A[Catch: Exception -> 0x0089, LOOP:2: B:31:0x0091->B:32:0x0093, LOOP_END, TryCatch #6 {Exception -> 0x0089, blocks: (B:23:0x0069, B:25:0x0076, B:26:0x0079, B:27:0x0086, B:32:0x0093, B:33:0x009c, B:35:0x00a4), top: B:120:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a4 A[Catch: Exception -> 0x0089, TRY_LEAVE, TryCatch #6 {Exception -> 0x0089, blocks: (B:23:0x0069, B:25:0x0076, B:26:0x0079, B:27:0x0086, B:32:0x0093, B:33:0x009c, B:35:0x00a4), top: B:120:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x014d A[Catch: Exception -> 0x0156, TRY_LEAVE, TryCatch #9 {Exception -> 0x0156, blocks: (B:63:0x013a, B:66:0x014d), top: B:125:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017b A[Catch: Exception -> 0x0179, TRY_LEAVE, TryCatch #4 {Exception -> 0x0179, blocks: (B:73:0x0168, B:76:0x017b), top: B:116:0x0168 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ab A[Catch: Exception -> 0x01ce, TryCatch #0 {Exception -> 0x01ce, blocks: (B:86:0x019d, B:88:0x01ab, B:90:0x01bb, B:95:0x01cb), top: B:108:0x019d }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c9  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1084 mo10982() {
        long j;
        char c;
        long j2;
        int i;
        long[] jArr;
        long j3;
        String lowerCase;
        int size;
        int i2;
        int intExtra;
        Intent intentRegisterReceiver;
        SensorManager sensorManager;
        int i3;
        int i4;
        double d;
        ActivityManager activityManager;
        ArrayList arrayList = new ArrayList();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (iAvailableProcessors < 3) {
            arrayList.add(50);
        }
        try {
            activityManager = (ActivityManager) this.f2454.getSystemService(StringFog.decrypt("RdbmBE4MPkY=\n", "JLWSbThlSj8=\n"));
        } catch (Exception unused) {
        }
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            j = memoryInfo.totalMem / 1048576;
            if (j < 1024) {
                arrayList.add(51);
            }
            long[] jArr2 = new long[5];
            for (i3 = 0; i3 < 5; i3++) {
                try {
                    long jNanoTime = System.nanoTime();
                    long j4 = 0;
                    j2 = 0;
                    for (int i5 = 0; i5 < 10000; i5++) {
                        long j5 = i5;
                        j4 = (j5 * j5) + j4;
                    }
                    try {
                        jArr2[i3] = System.nanoTime() - jNanoTime;
                        if (j4 == Long.MIN_VALUE) {
                            throw new RuntimeException(StringFog.decrypt("X4om/d8ssoFIiDE=\n", "KuRUmL5P2uA=\n"));
                        }
                    } catch (Exception unused2) {
                        c = 1;
                        i = 0;
                        jArr = new long[2];
                        jArr[i] = j2;
                        jArr[c] = -1;
                        long j6 = jArr[i];
                        j3 = jArr[c];
                        if (j3 > j2) {
                        }
                        if (m11049()) {
                        }
                        lowerCase = Build.FINGERPRINT.toLowerCase();
                        if (!lowerCase.contains(StringFog.decrypt("lbxhJ/yCtQ==\n", "8tkPQo7r1jU=\n"))) {
                        }
                        sensorManager = (SensorManager) this.f2454.getSystemService(StringFog.decrypt("VPZaGcHm\n", "J5M0aq6UVN0=\n"));
                        if (sensorManager == null) {
                        }
                        size = i;
                        if (size < 5) {
                        }
                        intentRegisterReceiver = this.f2454.registerReceiver(null, new IntentFilter(StringFog.decrypt("eKfQ9dbp2a5wp8Di1/ST4Xq93ejXrv/BTZ3x1eDf/shYh/PC/Q==\n", "Gcm0h7mAvYA=\n")));
                        if (intentRegisterReceiver != null) {
                        }
                        intExtra = i2;
                        if (intExtra == 250) {
                        }
                        JSONObject jSONObject = new JSONObject();
                        String strDecrypt = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
                        if (m11049()) {
                        }
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
                        jSONObject2.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
                        jSONObject2.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
                        jSONObject2.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
                        jSONObject2.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
                        jSONObject2.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
                        String strDecrypt2 = jSONObject2.toString();
                        return new C1084(arrayList.isEmpty(), arrayList, strDecrypt2, null);
                    }
                } catch (Exception unused3) {
                    j2 = 0;
                }
            }
            j2 = 0;
            double d2 = 0.0d;
            for (i4 = 0; i4 < 5; i4++) {
                d2 += jArr2[i4];
            }
            double d3 = 0.0d;
            double d4 = 5;
            d = d2 / d4;
            if (d != 0.0d) {
                jArr = new long[]{0, 0};
                c = 1;
                i = 0;
            } else {
                for (int i6 = 0; i6 < 5; i6++) {
                    c = 1;
                    i = 0;
                    try {
                        double d5 = jArr2[i6] - d;
                        d3 += d5 * d5;
                    } catch (Exception unused4) {
                        jArr = new long[2];
                        jArr[i] = j2;
                        jArr[c] = -1;
                        long j62 = jArr[i];
                        j3 = jArr[c];
                        if (j3 > j2) {
                        }
                        if (m11049()) {
                        }
                        lowerCase = Build.FINGERPRINT.toLowerCase();
                        if (!lowerCase.contains(StringFog.decrypt("lbxhJ/yCtQ==\n", "8tkPQo7r1jU=\n"))) {
                        }
                        sensorManager = (SensorManager) this.f2454.getSystemService(StringFog.decrypt("VPZaGcHm\n", "J5M0aq6UVN0=\n"));
                        if (sensorManager == null) {
                        }
                        size = i;
                        if (size < 5) {
                        }
                        intentRegisterReceiver = this.f2454.registerReceiver(null, new IntentFilter(StringFog.decrypt("eKfQ9dbp2a5wp8Di1/ST4Xq93ejXrv/BTZ3x1eDf/shYh/PC/Q==\n", "Gcm0h7mAvYA=\n")));
                        if (intentRegisterReceiver != null) {
                        }
                        intExtra = i2;
                        if (intExtra == 250) {
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        String strDecrypt3 = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
                        if (m11049()) {
                        }
                        JSONObject jSONObject22 = new JSONObject();
                        jSONObject22.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
                        jSONObject22.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
                        jSONObject22.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
                        jSONObject22.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
                        jSONObject22.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
                        jSONObject22.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject3.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
                        String strDecrypt22 = jSONObject22.toString();
                        return new C1084(arrayList.isEmpty(), arrayList, strDecrypt22, null);
                    }
                }
                c = 1;
                i = 0;
                jArr = new long[]{(long) d, (long) (d3 / d4)};
            }
            long j622 = jArr[i];
            j3 = jArr[c];
            if (j3 > j2 && j622 > j2 && Math.sqrt(j3) / j622 > 0.5d) {
                arrayList.add(52);
            }
            if (m11049()) {
                arrayList.add(53);
            }
            lowerCase = Build.FINGERPRINT.toLowerCase();
            if (!lowerCase.contains(StringFog.decrypt("lbxhJ/yCtQ==\n", "8tkPQo7r1jU=\n")) || lowerCase.contains(StringFog.decrypt("NKBbBXGtE9sz\n", "QMUocVzGdqI=\n"))) {
                arrayList.add(54);
            }
            sensorManager = (SensorManager) this.f2454.getSystemService(StringFog.decrypt("VPZaGcHm\n", "J5M0aq6UVN0=\n"));
            if (sensorManager == null) {
                size = sensorManager.getSensorList(-1).size();
                if (size < 5) {
                    arrayList.add(55);
                }
                intentRegisterReceiver = this.f2454.registerReceiver(null, new IntentFilter(StringFog.decrypt("eKfQ9dbp2a5wp8Di1/ST4Xq93ejXrv/BTZ3x1eDf/shYh/PC/Q==\n", "Gcm0h7mAvYA=\n")));
                if (intentRegisterReceiver != null) {
                    i2 = -1;
                    try {
                        intExtra = intentRegisterReceiver.getIntExtra(StringFog.decrypt("J+9CD9109Ssm+Eo=\n", "U4ovf7gGlF8=\n"), -1);
                    } catch (Exception unused5) {
                        intExtra = i2;
                    }
                    if (intExtra == 250) {
                        arrayList.add(56);
                    }
                    JSONObject jSONObject32 = new JSONObject();
                    String strDecrypt32 = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
                    if (m11049()) {
                        String lowerCase2 = Build.FINGERPRINT.toLowerCase();
                        boolean z = (lowerCase2.contains(StringFog.decrypt("lbxhJ/yCtQ==\n", "8tkPQo7r1jU=\n")) || lowerCase2.contains(StringFog.decrypt("NKBbBXGtE9sz\n", "QMUocVzGdqI=\n"))) ? c : i;
                        jSONObject32.put(strDecrypt32, z);
                    }
                    JSONObject jSONObject222 = new JSONObject();
                    jSONObject222.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
                    jSONObject222.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
                    jSONObject222.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
                    jSONObject222.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
                    jSONObject222.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
                    jSONObject222.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject32.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
                    String strDecrypt222 = jSONObject222.toString();
                    return new C1084(arrayList.isEmpty(), arrayList, strDecrypt222, null);
                }
                i2 = -1;
                intExtra = i2;
                if (intExtra == 250) {
                }
                JSONObject jSONObject322 = new JSONObject();
                String strDecrypt322 = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
                if (m11049()) {
                }
                JSONObject jSONObject2222 = new JSONObject();
                jSONObject2222.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
                jSONObject2222.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
                jSONObject2222.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
                jSONObject2222.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
                jSONObject2222.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
                jSONObject2222.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject322.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
                String strDecrypt2222 = jSONObject2222.toString();
                return new C1084(arrayList.isEmpty(), arrayList, strDecrypt2222, null);
            }
            size = i;
            if (size < 5) {
            }
            intentRegisterReceiver = this.f2454.registerReceiver(null, new IntentFilter(StringFog.decrypt("eKfQ9dbp2a5wp8Di1/ST4Xq93ejXrv/BTZ3x1eDf/shYh/PC/Q==\n", "Gcm0h7mAvYA=\n")));
            if (intentRegisterReceiver != null) {
            }
            intExtra = i2;
            if (intExtra == 250) {
            }
            JSONObject jSONObject3222 = new JSONObject();
            String strDecrypt3222 = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
            if (m11049()) {
            }
            JSONObject jSONObject22222 = new JSONObject();
            jSONObject22222.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
            jSONObject22222.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
            jSONObject22222.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
            jSONObject22222.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
            jSONObject22222.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
            jSONObject22222.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject3222.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
            String strDecrypt22222 = jSONObject22222.toString();
            return new C1084(arrayList.isEmpty(), arrayList, strDecrypt22222, null);
        }
        j = 0;
        if (j < 1024) {
        }
        long[] jArr22 = new long[5];
        while (i3 < 5) {
        }
        j2 = 0;
        double d22 = 0.0d;
        while (i4 < 5) {
        }
        double d32 = 0.0d;
        double d42 = 5;
        d = d22 / d42;
        if (d != 0.0d) {
        }
        long j6222 = jArr[i];
        j3 = jArr[c];
        if (j3 > j2) {
            arrayList.add(52);
        }
        if (m11049()) {
        }
        lowerCase = Build.FINGERPRINT.toLowerCase();
        if (!lowerCase.contains(StringFog.decrypt("lbxhJ/yCtQ==\n", "8tkPQo7r1jU=\n"))) {
            arrayList.add(54);
        }
        sensorManager = (SensorManager) this.f2454.getSystemService(StringFog.decrypt("VPZaGcHm\n", "J5M0aq6UVN0=\n"));
        if (sensorManager == null) {
        }
        size = i;
        if (size < 5) {
        }
        intentRegisterReceiver = this.f2454.registerReceiver(null, new IntentFilter(StringFog.decrypt("eKfQ9dbp2a5wp8Di1/ST4Xq93ejXrv/BTZ3x1eDf/shYh/PC/Q==\n", "Gcm0h7mAvYA=\n")));
        if (intentRegisterReceiver != null) {
        }
        intExtra = i2;
        if (intExtra == 250) {
        }
        JSONObject jSONObject32222 = new JSONObject();
        String strDecrypt32222 = StringFog.decrypt("dfMB+W8SHrVz8g==\n", "HIBElBp+f8E=\n");
        if (m11049()) {
        }
        JSONObject jSONObject222222 = new JSONObject();
        jSONObject222222.put(StringFog.decrypt("bfgV4iqzn9VvyRX0IbQ=\n", "HYp6gU/A7Lo=\n"), iAvailableProcessors);
        jSONObject222222.put(StringFog.decrypt("rliuVzLGBLC1RaN7HA==\n", "2jfaNl6LYd0=\n"), j);
        jSONObject222222.put(StringFog.decrypt("hBvO786JFxWCG8Low4sPBw==\n", "8HKjhqDuQXQ=\n"), j3);
        jSONObject222222.put(StringFog.decrypt("UlqIW1XHHThUUZI=\n", "IT/mKDq1Xlc=\n"), size);
        jSONObject222222.put(StringFog.decrypt("6rzq0LH5cCLtsO4=\n", "iN2epNSLCXY=\n"), intExtra);
        jSONObject222222.put(StringFog.decrypt("CLw9Frq0wFYUsjwDpa7cRA==\n", "YN1OU9fBrDc=\n"), jSONObject32222.optBoolean(StringFog.decrypt("0VmskYKCLd/XWA==\n", "uCrp/PfuTKs=\n"), i));
        String strDecrypt222222 = jSONObject222222.toString();
        return new C1084(arrayList.isEmpty(), arrayList, strDecrypt222222, null);
    }
}
