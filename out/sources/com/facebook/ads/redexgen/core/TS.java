package com.facebook.ads.redexgen.core;

import android.content.SharedPreferences;
import android.os.Build;
import com.moloco.sdk.BidRequest;
import java.util.Arrays;
import java.util.concurrent.Callable;
import kotlin.io.encoding.Base64;
import org.json.JSONObject;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class TS implements Callable<Boolean> {
    public static byte[] A04;
    public static String[] A05 = {"dMyKB8n8mY8sFmfmCsf5VwvZBLoVpPiR", "TBvdqjLuIRaxglwGY5TjNnUOxCNoUnNv", "FK0GmuaP9q8EyodOlfs4PJ6Rrg0VVoxV", "1UM", "Fv6ZlsmxNYwaZ6XY1w8nvtw6Sd1Ai0k0", "lERcqI9wEyu6Ta8yIDBCfbsl7aq4DQ3Q", "fq", "Qdyh6wSbko6o8Mj4qT2RTqVvwzMlz"};
    public final /* synthetic */ SharedPreferences A00;
    public final /* synthetic */ SQ A01;
    public final /* synthetic */ T6 A02;
    public final /* synthetic */ String A03;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 46);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A04 = new byte[]{37, 105, 103, 122, 105, 121, Base64.padSymbol, 49, 51, 112, 63, 48, 58, 44, 49, 55, 58, 112, 40, 59, 48, 58, 55, 48, 57, 48, 32, 50, 35, 58, 62, 46, 49, 58, 62, 99, 97, 106, 97, 118, 109, 103};
    }

    static {
        A02();
    }

    public TS(SQ sq, T6 t6, SharedPreferences sharedPreferences, String str) {
        this.A01 = sq;
        this.A02 = t6;
        this.A00 = sharedPreferences;
        this.A03 = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0017  */
    @Override // java.util.concurrent.Callable
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Boolean call() throws Exception {
        String strA01 = null;
        if (Build.VERSION.SDK_INT < 31) {
            String strA012 = A01(0, 1, 88);
            String checksumApiFingerprint = Build.VERSION.CODENAME;
            if (strA012.equals(checksumApiFingerprint)) {
                if (U7.A2g(this.A01)) {
                    String strA0B = this.A02.A0B();
                    String checksumApiFingerprint2 = A01(6, 19, 112);
                    if (checksumApiFingerprint2.equals(strA0B)) {
                        SQ sq = this.A01;
                        String checksumApiFingerprint3 = this.A01.getPackageName();
                        strA01 = C3243Wo.A01(sq, checksumApiFingerprint3);
                    }
                }
            }
        }
        if (strA01 == null) {
            SQ sq2 = this.A01;
            String checksumApiFingerprint4 = this.A01.getPackageName();
            TT.A00 = W4.A02(sq2, checksumApiFingerprint4);
        } else {
            boolean zA1f = U7.A1f(this.A01);
            String[] strArr = A05;
            String str = strArr[7];
            String checksumApiFingerprint5 = strArr[0];
            if (str.length() == checksumApiFingerprint5.length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A05;
            strArr2[1] = "kDvoq9mMnaUwO0DWwqxaQOFrfqCdc2U4";
            strArr2[5] = "nyTkqSQWVKKnLYnFLp1tRd7YKhoP35dr";
            if (zA1f) {
                SQ sq3 = this.A01;
                String checksumApiFingerprint6 = this.A01.getPackageName();
                String strA02 = W4.A02(sq3, checksumApiFingerprint6);
                String checksumApiFingerprint7 = A01(1, 5, 36);
                C3151Sw c3151Sw = new C3151Sw(checksumApiFingerprint7);
                c3151Sw.A05(1);
                c3151Sw.A06(1);
                c3151Sw.A0A(false);
                JSONObject jSONObject = new JSONObject();
                String checksumApiFingerprint8 = A01(25, 5, 125);
                jSONObject.put(checksumApiFingerprint8, strA01);
                String checksumApiFingerprint9 = A01(30, 5, BidRequest.SdkBidRequest.Imp.Native.NativeRequest.EventTrackers.EventType.CUSTOM_ACTION_15_VALUE);
                jSONObject.put(checksumApiFingerprint9, strA02);
                c3151Sw.A07(jSONObject);
                InterfaceC3149Su interfaceC3149SuA08 = this.A01.A08();
                int i = AbstractC3150Sv.A1I;
                String checksumApiFingerprint10 = A01(35, 7, 42);
                interfaceC3149SuA08.AAz(checksumApiFingerprint10, i, c3151Sw);
            }
            TT.A00 = strA01;
        }
        SharedPreferences.Editor editorEdit = this.A00.edit();
        String str2 = this.A03;
        String checksumApiFingerprint11 = TT.A00;
        editorEdit.putString(str2, checksumApiFingerprint11).apply();
        TT.A05.set(2);
        return true;
    }
}
