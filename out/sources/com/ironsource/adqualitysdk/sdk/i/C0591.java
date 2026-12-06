package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import com.ironsource.adqualitysdk.sdk.StringFog;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ҭ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0591 {

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final String f1503;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final byte[] f1504;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final String f1505;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final String f1506;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final SecretKeySpec f1507;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public Cipher f1508;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public Cipher f1509;

    static {
        StringFog.decrypt("3Dw6vVGtLN/WK3WYR4cP7JUHBpJHkRbP0zsmsGO2Nt8=\n", "tU5V0wLCWa0=\n");
        f1506 = StringFog.decrypt("+NhLdIo=\n", "rYwNWbIeOlM=\n");
        StringFog.decrypt("wqGw9+Oni4raorTu7sH279CqoeHvoO6a0KDY4uk=\n", "kuP1oKrzw9k=\n");
        f1505 = StringFog.decrypt("hj6n/2zrJ4mXMLeDGvkFwqMSmrc=\n", "x3v00C+pZKY=\n");
        f1503 = StringFog.decrypt("yVje0YJrpjbGVp2dmGilMsRQnYqFbaV163LgsJNivCjJVseQgyn4Jw==\n", "qjez//EEyVs=\n");
        f1504 = new byte[]{Ascii.DLE, 74, 71, -80, 32, 101, -47, 72, 117, -14, 0, -29, 70, 65, -12, 74};
    }

    public C0591(byte[] bArr, String str, String str2, String str3) {
        byte[] bArrDigest;
        try {
            bArrDigest = SecretKeyFactory.getInstance(StringFog.decrypt("Qgxrlv62uztaD2+P89DGXlAHeoDysd4rUA0Dg/Q=\n", "Ek4uwbfi82g=\n")).generateSecret(new PBEKeySpec((str + str2 + str3).toCharArray(), bArr, 1024, 256)).getEncoded();
        } catch (GeneralSecurityException unused) {
            String strDecrypt = StringFog.decrypt("flf86BUTwidmXdvYIUDgA0F9yw==\n", "NRK5vlQzg2I=\n");
            String strDecrypt2 = StringFog.decrypt("pd0CHryWNi7VzgNctJo5OJjfDAi0ljYy1csICrSXP3nV+x8FtJo9d5HGCxq4hj85gY8MDK2GNTaW\nx0M=\n", "9a9tfN30Wlc=\n");
            String str4 = AbstractC0466.f1008;
            AbstractC0522.m10902(strDecrypt, strDecrypt2);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(StringFog.decrypt("HoWB\n", "U8G0It1gckk=\n"));
                char[] charArray = (str + str2 + str3).toCharArray();
                for (char c : charArray) {
                    messageDigest.update((byte) c);
                }
                bArrDigest = messageDigest.digest();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(StringFog.decrypt("RXKWeupzB9FpcpZy9HUNnGlylA==\n", "DBzgG4YaY/E=\n"), e);
            }
        }
        this.f1507 = new SecretKeySpec(bArrDigest, StringFog.decrypt("OqNH\n", "e+YUY3APVbw=\n"));
        m10939();
    }

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final synchronized String m10937(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            try {
                String str2 = new String(this.f1508.doFinal(AbstractC0588.m10936(str)), f1506);
                String str3 = f1503;
                if (str2.indexOf(str3) != 0) {
                    throw new C0592(StringFog.decrypt("lPP61GxgIcmz4rvWZmdvw/y+8t5/c23OuLb/0X1zIciutvDVcDs7\n", "3JabsAkSAac=\n") + str);
                }
                return str2.substring(str3.length(), str2.length());
            } catch (C0585 e) {
                m10939();
                throw new C0592(AbstractC0542.m10928("GA==\n", "ImXNY5HTsEk=\n", new StringBuilder().append(e.getMessage()), str));
            } catch (BadPaddingException e2) {
                m10939();
                throw new C0592(AbstractC0542.m10928("yA==\n", "8lilAS7wnPs=\n", new StringBuilder().append(e2.getMessage()), str));
            }
        } catch (UnsupportedEncodingException e3) {
            throw new RuntimeException(StringFog.decrypt("KApaRvB2Qy0EClpO7nBJYAQKWA==\n", "YWQsJ5wfJw0=\n"), e3);
        } catch (IllegalBlockSizeException e4) {
            m10939();
            throw new C0592(AbstractC0542.m10928("+A==\n", "wh0+yi7Jsi0=\n", new StringBuilder().append(e4.getMessage()), str));
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final void m10939() {
        try {
            String str = f1505;
            Cipher cipher = Cipher.getInstance(str);
            this.f1509 = cipher;
            SecretKeySpec secretKeySpec = this.f1507;
            byte[] bArr = f1504;
            cipher.init(1, secretKeySpec, new IvParameterSpec(bArr));
            Cipher cipher2 = Cipher.getInstance(str);
            this.f1508 = cipher2;
            cipher2.init(2, this.f1507, new IvParameterSpec(bArr));
        } catch (GeneralSecurityException e) {
            throw new RuntimeException(StringFog.decrypt("jJJWBi1raDCgklYOM21ifaCSVEdz\n", "xfwgZ0ECDBA=\n"), e);
        }
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final synchronized String m10938(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            try {
                return AbstractC0588.m10935(this.f1509.doFinal((f1503 + str).getBytes(f1506)));
            } catch (GeneralSecurityException e) {
                m10939();
                throw new RuntimeException(StringFog.decrypt("oh99pAYoFAqOH32sGC4eR44ffw==\n", "63ELxWpBcCo=\n"), e);
            }
        } catch (UnsupportedEncodingException e2) {
            m10939();
            throw new RuntimeException(StringFog.decrypt("mVwD/f9EbdS1XAP14UJnmbVcAQ==\n", "0DJ1nJMtCfQ=\n"), e2);
        }
    }
}
