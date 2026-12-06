package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Debug;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒦ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0835 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String[] f2272 = {StringFog.decrypt("5NV0SzlTHs6o0HkQLBECjq3DfFs5UQHEucdwTQ==\n", "y7EVP1h8cqE=\n"), StringFog.decrypt("bWtwkAzOVMEhbn3LGYxIgTBqP4IfiFzPbHx0lhuESg==\n", "Qg8R5G3hOK4=\n"), StringFog.decrypt("4I4Oh0tJxbWpjwOASxbS/72LD5Y=\n", "z/1q5Co7oZo=\n"), StringFog.decrypt("ouOFaHnCAuHu5ogzbIAeoev1jXh5wA/p6OmQMmuC\n", "jYfkHBjtbo4=\n")};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String[] f2271 = {StringFog.decrypt("GGo1EWH6ebkdYX8RYfFruQR/dBBr/CH+EnxvAmL0auU=\n", "fA8bYw6YD5c=\n"), StringFog.decrypt("KYPjpIcQIhElkPCkjxE1FimC4e7EGCwIJ5bh+A==\n", "RvGEiup1TWY=\n"), StringFog.decrypt("4472YziOP/v/mfVjOZwh9euZ4w==\n", "jPyRTVT9T5Q=\n")};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String[] f2270 = {StringFog.decrypt("EA4FsBLdf01ZDx2uA899EFRSJLMJy3cGfQ8VpwHdPAheDw==\n", "P318w2a4EmI=\n"), StringFog.decrypt("8a9j7SqdHUeytXixMpESEK6zafs6pxEaqvJp8Q==\n", "3twanl74cGg=\n"), StringFog.decrypt("quxRDNUdYzvp9kpJlVdifefnWBDSHWpL5O1cUdIX\n", "hZ8of6F4DhQ=\n")};

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String[] f2269 = {StringFog.decrypt("zmsroQDN5mSAfyC7BQ==\n", "4RhJyG7iyAk=\n"), StringFog.decrypt("Bf5jXQFdfYhF/2Q=\n", "Ko0BNG9yU+s=\n"), StringFog.decrypt("EXd4WNcW/1NcPHRN0VDtXA==\n", "PhMZLLY5njc=\n"), StringFog.decrypt("YfGGAS6qS+csuooaK/BG5j0=\n", "TpXndU+FKoM=\n"), StringFog.decrypt("DDnoDk0ZKyJbKPgTFhEnako5+g==\n", "I0qRfTl8Rg0=\n")};

    /* JADX WARN: Removed duplicated region for block: B:157:0x00c4 A[EXC_TOP_SPLITTER, PHI: r2
      0x00c4: PHI (r2v2 java.io.BufferedReader) = (r2v1 java.io.BufferedReader), (r2v10 java.io.BufferedReader) binds: [B:33:0x00c9, B:19:0x0079] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01bc  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C0837 m11036(Context context) {
        BufferedReader bufferedReader;
        boolean z;
        boolean z2;
        BufferedReader bufferedReader2;
        String line;
        String lowerCase;
        ArrayList arrayList = new ArrayList();
        try {
            Process processExec = Runtime.getRuntime().exec(StringFog.decrypt("yyw=\n", "u1/saAvHbzs=\n"));
            bufferedReader2 = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            do {
                try {
                    String line2 = bufferedReader2.readLine();
                    if (line2 == null) {
                        bufferedReader2.close();
                        processExec.waitFor();
                        break;
                    }
                    lowerCase = line2.toLowerCase();
                    if (lowerCase.contains(StringFog.decrypt("Zqfvr66GIYJyo+O5\n", "ANWGy8+rUuc=\n"))) {
                        break;
                    }
                } finally {
                }
            } while (!lowerCase.contains(StringFog.decrypt("95vezWc=\n", "kem3qQabqYo=\n")));
            bufferedReader2.close();
            arrayList.add(10);
        } catch (Throwable unused) {
        }
        Socket socket = null;
        try {
            bufferedReader2 = new BufferedReader(new FileReader(StringFog.decrypt("7GkZKLLCO2Kvf0QqsJ07\n", "wxlrR9HtSAc=\n")));
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        while (true) {
            try {
                line = bufferedReader2.readLine();
            } catch (Throwable unused3) {
                if (bufferedReader != null) {
                }
            }
            if (line != null) {
                String lowerCase2 = line.toLowerCase();
                if (lowerCase2.contains(StringFog.decrypt("WQsEyLc=\n", "P3ltrNYDfTU=\n")) || lowerCase2.contains(StringFog.decrypt("c0GTTEr0JRRwXY4=\n", "FTP6KCvZRHM=\n")) || lowerCase2.contains(StringFog.decrypt("xxLHtolcbVrFB8um\n", "oWCu0uhxCjs=\n")) || lowerCase2.contains(StringFog.decrypt("8ao4dbNlN9Q=\n", "ncNaE8EMU7U=\n"))) {
                    arrayList.add(11);
                    break;
                }
            } else {
                try {
                    bufferedReader.close();
                    break;
                } catch (Throwable unused4) {
                }
            }
        }
        try {
            Socket socket2 = new Socket();
            try {
                socket2.connect(new InetSocketAddress(StringFog.decrypt("4/REm43T8nrj\n", "0sZztb39wlQ=\n"), 27042), 100);
                try {
                    socket2.close();
                } catch (Throwable unused5) {
                }
                arrayList.add(12);
            } catch (Throwable unused6) {
                socket = socket2;
                if (socket != null) {
                    try {
                        socket.close();
                    } catch (Throwable unused7) {
                    }
                }
            }
        } catch (Throwable unused8) {
        }
        String[] strArr = f2272;
        int length = strArr.length;
        boolean z3 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (new File(strArr[i]).exists()) {
                arrayList.add(13);
                break;
            }
            i++;
        }
        try {
            Class.forName(StringFog.decrypt("XkeFTam/IWVbTM9NqbQzZUJSxEyjuXkTSk3YWqKfJSJeRc4=\n", "OiKrP8bdV0s=\n"));
            arrayList.add(15);
        } catch (ClassNotFoundException unused9) {
        }
        PackageManager packageManager = context.getPackageManager();
        String[] strArr2 = f2271;
        int length2 = strArr2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            try {
                packageManager.getPackageInfo(strArr2[i2], 0);
                arrayList.add(16);
                break;
            } catch (Throwable unused10) {
                i2++;
            }
        }
        String[] strArr3 = f2270;
        int length3 = strArr3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                break;
            }
            if (new File(strArr3[i3]).exists()) {
                arrayList.add(17);
                break;
            }
            i3++;
        }
        if (Debug.isDebuggerConnected()) {
            arrayList.add(18);
        }
        try {
            if (Debug.isDebuggerConnected()) {
                z = true;
            } else {
                Process processExec2 = Runtime.getRuntime().exec(StringFog.decrypt("uCYsz4HCIYatLHbbls8kwbgiOtOW\n", "30NYv/OtUaY=\n"));
                bufferedReader2 = new BufferedReader(new InputStreamReader(processExec2.getInputStream()));
                try {
                    String line3 = bufferedReader2.readLine();
                    processExec2.waitFor();
                    if (line3 != null) {
                        z = line3.trim().equals(StringFog.decrypt("qQ==\n", "mKwwUaNZ+Wc=\n"));
                        bufferedReader2.close();
                    }
                } finally {
                }
            }
        } catch (Throwable unused11) {
            z = false;
        }
        if (z) {
            arrayList.add(19);
        }
        String[] strArr4 = f2269;
        int length4 = strArr4.length;
        int i4 = 0;
        while (true) {
            if (i4 >= length4) {
                z2 = false;
                break;
            }
            if (new File(strArr4[i4]).exists()) {
                z2 = true;
                break;
            }
            i4++;
        }
        if (z2) {
            arrayList.add(20);
        }
        Iterator it = arrayList.iterator();
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue >= 10 && iIntValue <= 14) {
                z4 = true;
            } else {
                if (iIntValue >= 15 && iIntValue <= 17) {
                    z5 = true;
                } else {
                    if (iIntValue == 18 || iIntValue == 19) {
                        z3 = true;
                    } else {
                        if (iIntValue == 20) {
                            z6 = true;
                        }
                    }
                }
            }
        }
        return new C0837(z4, z5, z3, z6, arrayList);
    }
}
