package com.ironsource.adqualitysdk.sdk.i;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᘁ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0952 {

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final String[] f2625 = {StringFog.decrypt("3uayx7KsOLWJ96La6bog\n", "8ZXLtMbJVZo=\n"), StringFog.decrypt("lyNuwpfMp6/aOXmekNw=\n", "uFAXseOpyoA=\n"), StringFog.decrypt("x4bEHBHm0o0=\n", "6PWmdX/Jofg=\n"), StringFog.decrypt("KYiXjHZz6jl1jg==\n", "Bvvu/wIWhxY=\n"), StringFog.decrypt("Uc1w76lNwJMc12ez803VyFGQeuk=\n", "fr4JnN0orbw=\n"), StringFog.decrypt("hcmjLkwHh27fyahyTwfHL8/fvnBKDYU1hcmv\n", "qrraXThi6kE=\n"), StringFog.decrypt("Oqs+n1JZsxh0qDfDdUmuUmetNIlUEr9Hfg==\n", "FdhH7CY83jc=\n"), StringFog.decrypt("tYsYpTNcPIX5jhX+KhE5hLWcDA==\n", "mu950VJzUOo=\n"), StringFog.decrypt("CBwg0bEhWytEGS2KsmdZa1QN\n", "J3hBpdAON0Q=\n"), StringFog.decrypt("fJZYWuFNRfwwk1UB8xc=\n", "U/I5LoBiKZM=\n")};

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final String[] f2624 = {StringFog.decrypt("GKHcdoPo/7UOqN4tw+biuQmh2DzD9Pk=\n", "e86xWO2HjN0=\n"), StringFog.decrypt("RecW9pbFX5JT7hSt1stCnlTnErzW2VnUQ+QSrJ0=\n", "Joh72PiqLPo=\n"), StringFog.decrypt("5nU0T150h5flaWhJGGabieZyaVk=\n", "gwAaLDYV7vk=\n"), StringFog.decrypt("ozw1MmWIB3WoOjN4e5MGZ+4gLWxrlQd1pSE=\n", "wFNYHA7ncgY=\n"), StringFog.decrypt("p4rD+aMNNs6glc+loxxxz7GVy6WiFjrO\n", "xOWu19dlX7w=\n"), StringFog.decrypt("BIhQBkWw3/oIkFhbEqbG\n", "Z+c9KDzVs5Y=\n"), StringFog.decrypt("i5dLLbn2vPiHkEh0uLeh84+RVWg=\n", "6PgmA82ZzJI=\n"), StringFog.decrypt("5RT5UJx1wRb9AbJSgW6KFw==\n", "iHHXIPQd72U=\n"), StringFog.decrypt("O5XQRviOaUI3j84N4clkSjU=\n", "WPq9aJPnByU=\n")};

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final String[] f2623 = {StringFog.decrypt("nYBgKiyhRg==\n", "+uUOT17IJZQ=\n"), StringFog.decrypt("z19a2WeUvQ==\n", "ujExtwjj06Y=\n"), StringFog.decrypt("ahkCxvMuRHppHQ==\n", "DXZtoZ9LGwk=\n"), StringFog.decrypt("WcQjzVnnAj0=\n", "HKlWoTiTbU8=\n"), StringFog.decrypt("I2WFOMaoVWMxT6pqy7RYLxYrhyXb4Ul7VA==\n", "YgvhSqnBMUM=\n"), StringFog.decrypt("80DvZWmslgLuQQ==\n", "gCSEOg7c/m0=\n"), StringFog.decrypt("1ucQXLf+EA==\n", "oIV/JI/IYGo=\n"), StringFog.decrypt("ZT+2Ab7uYdM=\n", "AlDaZdiHErs=\n"), StringFog.decrypt("w+uYUmbt\n", "sYr2MQ6YYL4=\n")};

    /* JADX WARN: Removed duplicated region for block: B:63:0x014b  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1012 m11117(Context context) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        String[] strArr = f2625;
        int length = strArr.length;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (new File(strArr[i]).exists()) {
                arrayList.add(1);
                break;
            }
            i++;
        }
        PackageManager packageManager = context.getPackageManager();
        String[] strArr2 = f2624;
        int length2 = strArr2.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length2) {
                break;
            }
            try {
                packageManager.getPackageInfo(strArr2[i2], 0);
                arrayList.add(2);
                break;
            } catch (Exception unused) {
                i2++;
            }
        }
        String str = Build.TAGS;
        if (str != null && str.contains(StringFog.decrypt("jPEYKslFHR+L\n", "+JRrXuQueGY=\n"))) {
            arrayList.add(3);
        }
        try {
            Process processExec = Runtime.getRuntime().exec(StringFog.decrypt("PEigNuA=\n", "USfVWJROUhE=\n"));
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        bufferedReader.close();
                        processExec.waitFor();
                        break;
                    }
                    if (line.contains(StringFog.decrypt("6zxYDaTi+w==\n", "xE8hftCHllE=\n")) && line.contains(StringFog.decrypt("SWuI\n", "aRn/GQjAEdE=\n"))) {
                        arrayList.add(4);
                        break;
                    }
                } finally {
                    bufferedReader.close();
                }
            }
        } catch (Throwable unused2) {
        }
        String[] strArr3 = {Build.FINGERPRINT, Build.MODEL, Build.MANUFACTURER, Build.BRAND, Build.DEVICE, Build.PRODUCT};
        int i3 = 0;
        loop3: while (true) {
            if (i3 >= 6) {
                break;
            }
            String str2 = strArr3[i3];
            for (String str3 : f2623) {
                if (str2 == null ? false : str2.toLowerCase().contains(str3.toLowerCase())) {
                    arrayList.add(5);
                    break loop3;
                }
            }
            i3++;
        }
        String str4 = Build.HARDWARE;
        if (!(str4 == null ? false : str4.toLowerCase().contains(StringFog.decrypt("sExsB34Oz/s=\n", "1yMAYxhnvJM=\n").toLowerCase()))) {
            if (!(str4 == null ? false : str4.toLowerCase().contains(StringFog.decrypt("q7bw89nn\n", "2deekLGSnKY=\n").toLowerCase()))) {
                if (str4 == null ? false : str4.toLowerCase().contains(StringFog.decrypt("YKLjAmC3\n", "FsCMeliBdwQ=\n").toLowerCase())) {
                    arrayList.add(6);
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Integer) it.next()).intValue();
            if (iIntValue == 1 || iIntValue == 2 || iIntValue == 3 || iIntValue == 4) {
                z = true;
                break;
            }
        }
        z = false;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int iIntValue2 = ((Integer) it2.next()).intValue();
            if (iIntValue2 == 5 || iIntValue2 == 6) {
                z2 = true;
                break;
            }
        }
        return new C1012(z, z2, arrayList);
    }
}
