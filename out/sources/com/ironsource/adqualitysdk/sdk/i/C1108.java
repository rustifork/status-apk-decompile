package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.telephony.TelephonyManager;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ί, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C1108 implements InterfaceC0772 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final Context f3271;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String[] f3270 = {StringFog.decrypt("ku2c\n", "5pjyWNR/i9o=\n"), StringFog.decrypt("S34Z\n", "Ow5pLxt7Le4=\n"), StringFog.decrypt("bSrr/Ro=\n", "BFqYmHkkgeQ=\n")};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String[] f3269 = {StringFog.decrypt("YboUMg==\n", "Fc96AoSSJr8=\n"), StringFog.decrypt("slG/RA==\n", "wiHPdHd2ABA=\n")};

    public C1108(Context context) {
        this.f3271 = context;
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    public final String getName() {
        return StringFog.decrypt("/00kcXnSFh/4RjdjZNAPMP9c\n", "kShQBhagfVk=\n");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(33:0|2|(2:110|3)|(29:12|13|(1:16)|121|17|(1:19)(1:(4:22|(1:(2:24|(2:124|26)(1:27))(1:129))|32|20))|115|34|(2:36|(1:38)(1:39))(0)|(1:41)|42|112|43|(2:48|(1:51))(0)|114|52|(1:54)(2:55|(1:57)(2:58|(1:60)(2:61|(1:63)(2:64|(1:66)(2:67|(1:69)(2:70|(1:72)(2:73|(1:75)(1:76))))))))|119|79|(1:84)|109|85|(1:87)(4:88|(2:91|89)|123|93)|117|95|(1:97)(1:98)|99|102|103)(1:11)|14|(0)|121|17|(0)(0)|115|34|(0)(0)|(0)|42|112|43|(1:45)(18:46|48|(0)|114|52|(0)(0)|119|79|(1:81)(2:82|84)|109|85|(0)(0)|117|95|(0)(0)|99|102|103)|51|114|52|(0)(0)|119|79|(0)(0)|109|85|(0)(0)|117|95|(0)(0)|99|102|103) */
    /* JADX WARN: Can't wrap try/catch for region: R(34:0|2|110|3|(29:12|13|(1:16)|121|17|(1:19)(1:(4:22|(1:(2:24|(2:124|26)(1:27))(1:129))|32|20))|115|34|(2:36|(1:38)(1:39))(0)|(1:41)|42|112|43|(2:48|(1:51))(0)|114|52|(1:54)(2:55|(1:57)(2:58|(1:60)(2:61|(1:63)(2:64|(1:66)(2:67|(1:69)(2:70|(1:72)(2:73|(1:75)(1:76))))))))|119|79|(1:84)|109|85|(1:87)(4:88|(2:91|89)|123|93)|117|95|(1:97)(1:98)|99|102|103)(1:11)|14|(0)|121|17|(0)(0)|115|34|(0)(0)|(0)|42|112|43|(1:45)(18:46|48|(0)|114|52|(0)(0)|119|79|(1:81)(2:82|84)|109|85|(0)(0)|117|95|(0)(0)|99|102|103)|51|114|52|(0)(0)|119|79|(0)(0)|109|85|(0)(0)|117|95|(0)(0)|99|102|103) */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fd, code lost:
    
        r1 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt("TxI=\n", "NG9KpnA4F3I=\n");
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0069, code lost:
    
        r6 = com.ironsource.adqualitysdk.sdk.i.C1108.f3270;
        r7 = r6.length;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        if (r8 >= r7) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0075, code lost:
    
        if (r5.startsWith(r6[r8]) == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0162, code lost:
    
        r7 = com.ironsource.adqualitysdk.sdk.StringFog.decrypt("SJYus2hD/Q==\n", "PfhF3Qc0k+8=\n");
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01b0, code lost:
    
        r8 = java.util.Collections.emptyList();
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[Catch: Exception -> 0x0084, LOOP:1: B:20:0x0043->B:128:?, LOOP_LABEL: LOOP:1: B:20:0x0043->B:128:?, LOOP_START, TryCatch #7 {Exception -> 0x0084, blocks: (B:17:0x003c, B:20:0x0043, B:22:0x0049, B:24:0x005d, B:27:0x0066, B:28:0x0069, B:30:0x006f), top: B:121:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092 A[Catch: Exception -> 0x009e, TRY_LEAVE, TryCatch #4 {Exception -> 0x009e, blocks: (B:34:0x0084, B:36:0x0092), top: B:115:0x0084 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2 A[Catch: all -> 0x0162, TryCatch #3 {all -> 0x0162, blocks: (B:52:0x00d0, B:54:0x00e2, B:55:0x00ec, B:57:0x00f2, B:58:0x00fc, B:60:0x0102, B:61:0x010b, B:63:0x0111, B:64:0x011a, B:66:0x0120, B:67:0x0129, B:69:0x0130, B:70:0x0139, B:72:0x0140, B:73:0x0149, B:75:0x0150, B:76:0x0159), top: B:114:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ec A[Catch: all -> 0x0162, TryCatch #3 {all -> 0x0162, blocks: (B:52:0x00d0, B:54:0x00e2, B:55:0x00ec, B:57:0x00f2, B:58:0x00fc, B:60:0x0102, B:61:0x010b, B:63:0x0111, B:64:0x011a, B:66:0x0120, B:67:0x0129, B:69:0x0130, B:70:0x0139, B:72:0x0140, B:73:0x0149, B:75:0x0150, B:76:0x0159), top: B:114:0x00d0 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x017c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x017d A[Catch: Exception -> 0x018a, TryCatch #6 {Exception -> 0x018a, blocks: (B:79:0x016a, B:82:0x017d, B:84:0x0183), top: B:119:0x016a }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0190 A[Catch: Exception -> 0x01b0, TryCatch #0 {Exception -> 0x01b0, blocks: (B:85:0x018a, B:87:0x0190, B:88:0x0195, B:89:0x019a, B:91:0x01a0), top: B:109:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0195 A[Catch: Exception -> 0x01b0, TryCatch #0 {Exception -> 0x01b0, blocks: (B:85:0x018a, B:87:0x0190, B:88:0x0195, B:89:0x019a, B:91:0x01a0), top: B:109:0x018a }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e5  */
    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0772
    /* JADX INFO: renamed from: ﾒ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C1084 mo10982() {
        boolean z;
        boolean z2;
        String networkOperatorName;
        String strDecrypt;
        List listEmptyList;
        Enumeration<NetworkInterface> networkInterfaces;
        TelephonyManager telephonyManager;
        String simCountryIso;
        ConnectivityManager connectivityManager;
        TelephonyManager telephonyManager2;
        String property;
        Enumeration<NetworkInterface> networkInterfaces2;
        ConnectivityManager connectivityManager2;
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        ArrayList arrayList = new ArrayList();
        boolean z3 = true;
        try {
            connectivityManager2 = (ConnectivityManager) this.f3271.getSystemService(StringFog.decrypt("15sbmBf2RjLCnQGP\n", "tPR19nKVMls=\n"));
        } catch (Throwable unused) {
        }
        if (connectivityManager2 != null && (activeNetwork = connectivityManager2.getActiveNetwork()) != null && (networkCapabilities = connectivityManager2.getNetworkCapabilities(activeNetwork)) != null) {
            z = !networkCapabilities.hasCapability(15);
            if (z) {
                arrayList.add(30);
            }
            networkInterfaces2 = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces2 == null) {
                loop1: while (networkInterfaces2.hasMoreElements()) {
                    String lowerCase = networkInterfaces2.nextElement().getName().toLowerCase();
                    String[] strArr = f3269;
                    int length = strArr.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        if (lowerCase.equals(strArr[i])) {
                            break loop1;
                        }
                        i++;
                    }
                    arrayList.add(31);
                }
            }
            property = System.getProperty(StringFog.decrypt("AH+977isq+8QcoHw5ag=\n", "aAvJn5bc2YA=\n"));
            if (property == null) {
                z2 = !property.trim().isEmpty();
            }
            if (z2) {
                arrayList.add(32);
            }
            telephonyManager2 = (TelephonyManager) this.f3271.getSystemService(StringFog.decrypt("j7Gtno8=\n", "/9nC8OpI6Lw=\n"));
            if (telephonyManager2 != null && (networkOperatorName = telephonyManager2.getNetworkOperatorName()) != null) {
                if (networkOperatorName.trim().isEmpty()) {
                    networkOperatorName = null;
                }
            }
            connectivityManager = (ConnectivityManager) this.f3271.getSystemService(StringFog.decrypt("FLEWz9qwr5QBtwzY\n", "d954ob/T2/0=\n"));
            if (connectivityManager == null) {
                strDecrypt = StringFog.decrypt("HG+wZ6eK5A==\n", "aQHbCcj9ikE=\n");
            } else {
                Network activeNetwork2 = connectivityManager.getActiveNetwork();
                if (activeNetwork2 == null) {
                    strDecrypt = StringFog.decrypt("pmipqA==\n", "yAfHzervjxw=\n");
                } else {
                    NetworkCapabilities networkCapabilities2 = connectivityManager.getNetworkCapabilities(activeNetwork2);
                    strDecrypt = networkCapabilities2 == null ? StringFog.decrypt("QNvgLt3GEw==\n", "NbWLQLKxfWA=\n") : networkCapabilities2.hasTransport(1) ? StringFog.decrypt("bQi5Dw==\n", "GmHfZlviWwg=\n") : networkCapabilities2.hasTransport(0) ? StringFog.decrypt("nk0f0EP6FoA=\n", "/ShzvDaWd/I=\n") : networkCapabilities2.hasTransport(3) ? StringFog.decrypt("1a8GKksmweo=\n", "sNtuTzlIpJ4=\n") : networkCapabilities2.hasTransport(2) ? StringFog.decrypt("R5207IzKbRpN\n", "JfHBifilAm4=\n") : networkCapabilities2.hasTransport(4) ? StringFog.decrypt("zkSf\n", "uDTxuPobt2M=\n") : StringFog.decrypt("NDRVOiE=\n", "W0A9X1M7/UY=\n");
                }
            }
            telephonyManager = (TelephonyManager) this.f3271.getSystemService(StringFog.decrypt("Gv/u2ww=\n", "apeBtWnwMrc=\n"));
            if (telephonyManager == null && (simCountryIso = telephonyManager.getSimCountryIso()) != null) {
                simCountryIso.trim().isEmpty();
            }
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
                listEmptyList = Collections.emptyList();
            } else {
                ArrayList arrayList2 = new ArrayList();
                while (networkInterfaces.hasMoreElements()) {
                    arrayList2.add(networkInterfaces.nextElement().getName());
                }
                listEmptyList = arrayList2;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(StringFog.decrypt("1+ejjpI=\n", "vpT1/vywHeA=\n"), z);
            jSONObject.put(StringFog.decrypt("qFSRarK/zia/QYA=\n", "xjHlHd3NpXI=\n"), strDecrypt);
            jSONObject.put(StringFog.decrypt("MYid6s1S1mc3lavxxV/dQTw=\n", "WPvNmKIqryQ=\n"), z2);
            String strDecrypt2 = StringFog.decrypt("00xtePYca2neXw==\n", "uy0eO5duGQA=\n");
            if (networkOperatorName == null) {
                z3 = false;
            }
            jSONObject.put(strDecrypt2, z3);
            jSONObject.put(StringFog.decrypt("Gt5V+LtEQgoW807op1Y=\n", "c7AhnckiI2k=\n"), listEmptyList.size());
            String strDecrypt3 = jSONObject.toString();
            return new C1084(arrayList.isEmpty(), arrayList, strDecrypt3, null);
        }
        z = false;
        if (z) {
        }
        networkInterfaces2 = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces2 == null) {
        }
        property = System.getProperty(StringFog.decrypt("AH+977isq+8QcoHw5ag=\n", "aAvJn5bc2YA=\n"));
        if (property == null) {
        }
        if (z2) {
        }
        telephonyManager2 = (TelephonyManager) this.f3271.getSystemService(StringFog.decrypt("j7Gtno8=\n", "/9nC8OpI6Lw=\n"));
        if (telephonyManager2 != null) {
            if (networkOperatorName.trim().isEmpty()) {
            }
            connectivityManager = (ConnectivityManager) this.f3271.getSystemService(StringFog.decrypt("FLEWz9qwr5QBtwzY\n", "d954ob/T2/0=\n"));
            if (connectivityManager == null) {
            }
            telephonyManager = (TelephonyManager) this.f3271.getSystemService(StringFog.decrypt("Gv/u2ww=\n", "apeBtWnwMrc=\n"));
            if (telephonyManager == null) {
                simCountryIso.trim().isEmpty();
            }
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
            if (networkInterfaces == null) {
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(StringFog.decrypt("1+ejjpI=\n", "vpT1/vywHeA=\n"), z);
            jSONObject2.put(StringFog.decrypt("qFSRarK/zia/QYA=\n", "xjHlHd3NpXI=\n"), strDecrypt);
            jSONObject2.put(StringFog.decrypt("MYid6s1S1mc3lavxxV/dQTw=\n", "WPvNmKIqryQ=\n"), z2);
            String strDecrypt22 = StringFog.decrypt("00xtePYca2neXw==\n", "uy0eO5duGQA=\n");
            if (networkOperatorName == null) {
            }
            jSONObject2.put(strDecrypt22, z3);
            jSONObject2.put(StringFog.decrypt("Gt5V+LtEQgoW807op1Y=\n", "c7AhnckiI2k=\n"), listEmptyList.size());
            String strDecrypt32 = jSONObject2.toString();
            return new C1084(arrayList.isEmpty(), arrayList, strDecrypt32, null);
        }
        networkOperatorName = null;
        connectivityManager = (ConnectivityManager) this.f3271.getSystemService(StringFog.decrypt("FLEWz9qwr5QBtwzY\n", "d954ob/T2/0=\n"));
        if (connectivityManager == null) {
        }
        telephonyManager = (TelephonyManager) this.f3271.getSystemService(StringFog.decrypt("Gv/u2ww=\n", "apeBtWnwMrc=\n"));
        if (telephonyManager == null) {
        }
        networkInterfaces = NetworkInterface.getNetworkInterfaces();
        if (networkInterfaces == null) {
        }
        JSONObject jSONObject22 = new JSONObject();
        jSONObject22.put(StringFog.decrypt("1+ejjpI=\n", "vpT1/vywHeA=\n"), z);
        jSONObject22.put(StringFog.decrypt("qFSRarK/zia/QYA=\n", "xjHlHd3NpXI=\n"), strDecrypt);
        jSONObject22.put(StringFog.decrypt("MYid6s1S1mc3lavxxV/dQTw=\n", "WPvNmKIqryQ=\n"), z2);
        String strDecrypt222 = StringFog.decrypt("00xtePYca2neXw==\n", "uy0eO5duGQA=\n");
        if (networkOperatorName == null) {
        }
        jSONObject22.put(strDecrypt222, z3);
        jSONObject22.put(StringFog.decrypt("Gt5V+LtEQgoW807op1Y=\n", "c7AhnckiI2k=\n"), listEmptyList.size());
        String strDecrypt322 = jSONObject22.toString();
        return new C1084(arrayList.isEmpty(), arrayList, strDecrypt322, null);
    }
}
