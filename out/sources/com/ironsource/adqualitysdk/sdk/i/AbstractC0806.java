package com.ironsource.adqualitysdk.sdk.i;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᐨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0806 {
    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static String m11019(String str) {
        if (str == null) {
            return null;
        }
        try {
            byte[] bArrDigest = MessageDigest.getInstance(StringFog.decrypt("2ZXTM+RRKw==\n", "it2SHtZkHSw=\n")).digest(str.getBytes(StringFog.decrypt("qZB7EbY=\n", "/MQ9PI4strI=\n")));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                sb.append(String.format(StringFog.decrypt("XmcQVg==\n", "e1ciLmH1Jp0=\n"), Integer.valueOf(b & 255)));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        } catch (NoSuchAlgorithmException e2) {
            throw new RuntimeException(StringFog.decrypt("d1fTm7Iht1hKcOaW4WLgEUh+8Nrl\n", "JB+StoAUgXg=\n"), e2);
        }
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static ArrayList m11020(String str, String str2, boolean z) {
        ArrayList arrayList = new ArrayList();
        Matcher matcher = Pattern.compile(str2).matcher(str);
        loop0: while (matcher.find()) {
            if (matcher.groupCount() == 0) {
                arrayList.add(matcher.group());
                if (z) {
                    break;
                }
            } else {
                for (int i = 1; i <= matcher.groupCount(); i++) {
                    arrayList.add(matcher.group(i));
                    if (z) {
                        break loop0;
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static int m11022(String str, String str2) {
        String[] strArrSplit = str.replaceAll(StringFog.decrypt("gDs4IScQmA==\n", "22UIDB4+xRQ=\n"), "").split(StringFog.decrypt("yN8=\n", "lPFfAW/40K8=\n"));
        String[] strArrSplit2 = str2.replaceAll(StringFog.decrypt("REEv8rD76Q==\n", "Hx8f34nVtMk=\n"), "").split(StringFog.decrypt("rME=\n", "8O9dkBUMSts=\n"));
        int i = 0;
        while (i < strArrSplit.length && i < strArrSplit2.length && strArrSplit[i].equals(strArrSplit2[i])) {
            i++;
        }
        return (i >= strArrSplit.length || i >= strArrSplit2.length) ? Integer.signum(strArrSplit.length - strArrSplit2.length) : Integer.signum(Integer.valueOf(strArrSplit[i]).compareTo(Integer.valueOf(strArrSplit2[i])));
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static boolean m11021(String str) {
        Handler handler = AbstractC5073n.f500;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return false;
        }
        try {
            new GZIPInputStream(new ByteArrayInputStream(Base64.decode(str, 0))).close();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static boolean m11025(String str, int i) {
        return !TextUtils.isEmpty(str) && str.length() >= 1 && str.length() <= i;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11024(String str, String str2, boolean z) {
        if (z && !TextUtils.isEmpty(str2)) {
            if (!str2.startsWith(StringFog.decrypt("3Q==\n", "gyrnTIX+ELE=\n"))) {
                str2 = AbstractC0542.m10928("3KF7NDYcjzY=\n", "gvonR2pP0hw=\n", new StringBuilder(), str2);
            }
            if (!str2.endsWith(StringFog.decrypt("tg==\n", "kljOPeIpB4g=\n"))) {
                str2 = AbstractC1169.m11281("URFjDuXsGA==\n", "Ck0QUraxMkw=\n", new StringBuilder().append(str2));
            }
        }
        ArrayList arrayListM11020 = m11020(str, str2, true);
        if (arrayListM11020.size() > 0) {
            return (String) arrayListM11020.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11023(String str) {
        if (str != null) {
            Handler handler = AbstractC5073n.f500;
            if (Looper.myLooper() != Looper.getMainLooper() && m11021(str)) {
                int i = 0;
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(Base64.decode(str, 0));
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    new ByteArrayOutputStream();
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = gZIPInputStream.read(bArr, i, 8192 - i);
                        if (i2 == -1) {
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return new String(bArr, StringFog.decrypt("6HWiNvg=\n", "vSHkG8BZP8k=\n"));
                        }
                        i += i2;
                    }
                } catch (Throwable unused) {
                }
            }
        }
        return null;
    }
}
