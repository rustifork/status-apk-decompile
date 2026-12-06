package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import com.google.common.base.Ascii;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class W4 {
    public static byte[] A05;
    public static final Object A06;
    public static final Map<String, String> A07;
    public static final AtomicBoolean A08;
    public final SharedPreferences A00;
    public final SQ A01;
    public final T6 A02;
    public final String A03;
    public final String A04;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 79);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A05 = new byte[]{-100, -19, -14, -4, -25, -89, -45, -35, -32, -45, -29, 35, 47, 45, -18, 33, 46, 36, 50, 47, 41, 36, -18, 54, 37, 46, 36, 41, 46, 39, -21, -5, -23, -8, -15, 10, Ascii.SUB, 19, Ascii.SO, 10, -18, -20, -11, -20, -7, -16, -22};
    }

    static {
        A04();
        A07 = new HashMap();
        A06 = new Object();
        A08 = new AtomicBoolean();
    }

    public W4(SQ sq, String str) {
        this.A01 = sq;
        this.A03 = str;
        this.A02 = new T6(this.A01, str);
        this.A00 = AbstractC3209Ve.A00(this.A01);
        this.A04 = A01(1, 4, 93) + str + A01(0, 1, 18) + this.A02.A06();
    }

    private final String A00() {
        return this.A00.getString(this.A04, null);
    }

    public static String A02(SQ sq, String str) {
        try {
            PackageManager packageManager = sq.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            return C3243Wo.A03(packageManager.getApplicationInfo(str, 0).sourceDir);
        } catch (Exception e) {
            if (A08.compareAndSet(false, true)) {
                sq.A08().AAy(A01(40, 7, 56), AbstractC3150Sv.A1P, new C3151Sw(e));
            }
            return null;
        }
    }

    public static String A03(String str) {
        String str2;
        synchronized (A06) {
            str2 = A07.get(str);
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05() throws JSONException {
        String strA01 = null;
        if (Build.VERSION.SDK_INT < 31) {
            String strA012 = A01(5, 1, 5);
            String checksumApiFingerprint = Build.VERSION.CODENAME;
            if (strA012.equals(checksumApiFingerprint)) {
                if (U7.A2g(this.A01)) {
                    String strA013 = A01(11, 19, 113);
                    String checksumApiFingerprint2 = this.A02.A0B();
                    if (strA013.equals(checksumApiFingerprint2)) {
                        SQ sq = this.A01;
                        String checksumApiFingerprint3 = this.A03;
                        strA01 = C3243Wo.A01(sq, checksumApiFingerprint3);
                    }
                }
            }
        }
        if (strA01 == null) {
            SQ sq2 = this.A01;
            String checksumApiFingerprint4 = this.A03;
            strA01 = A02(sq2, checksumApiFingerprint4);
        } else if (U7.A1f(this.A01)) {
            SQ sq3 = this.A01;
            String checksumApiFingerprint5 = this.A03;
            String strA02 = A02(sq3, checksumApiFingerprint5);
            String checksumApiFingerprint6 = A01(6, 5, 33);
            C3151Sw c3151Sw = new C3151Sw(checksumApiFingerprint6);
            c3151Sw.A05(1);
            c3151Sw.A06(1);
            c3151Sw.A0A(false);
            JSONObject checksumsJson = new JSONObject();
            String checksumApiFingerprint7 = A01(30, 5, 57);
            checksumsJson.put(checksumApiFingerprint7, strA01);
            String checksumApiFingerprint8 = A01(35, 5, 88);
            checksumsJson.put(checksumApiFingerprint8, strA02);
            c3151Sw.A07(checksumsJson);
            InterfaceC3149Su interfaceC3149SuA08 = this.A01.A08();
            String legacyMd5 = A01(40, 7, 56);
            interfaceC3149SuA08.AAz(legacyMd5, AbstractC3150Sv.A1I, c3151Sw);
        }
        synchronized (A06) {
            Map<String, String> map = A07;
            String checksumApiFingerprint9 = this.A03;
            map.put(checksumApiFingerprint9, strA01);
        }
        SharedPreferences.Editor editorEdit = this.A00.edit();
        String checksumApiFingerprint10 = this.A04;
        editorEdit.putString(checksumApiFingerprint10, strA01).apply();
    }

    public final void A06() {
        String strA00 = A00();
        synchronized (A06) {
            Map<String, String> map = A07;
            String storedFingerprint = this.A03;
            map.put(storedFingerprint, strA00);
        }
    }
}
