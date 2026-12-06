package com.facebook.ads.redexgen.core;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import android.util.Base64OutputStream;
import com.facebook.ads.internal.util.process.ProcessUtils;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.common.base.Ascii;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.zip.DeflaterOutputStream;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3232Wb implements TX {
    public static PackageInfo A02;
    public static boolean A03;
    public static byte[] A04;
    public static String[] A05 = {"txu4RBo63YQ5Q7SoAp", "BY8ga9ljLbuWBmJa1ktUn6UmPorDtudq", "oIcH05TUMC1H4eRB0f575BffOzLV6s", "RDV9o0Xs0wR3bMJwiMoqv", "Drf", "fWBbnfM052TaJjbz2mNIhyXx2yjBcv", "vwrAcDNdoQtjOaT8FPnJSektvmYH0bUo", "A7bgPIcOUjT1m5u12vt0AimohlYQKPcw"};
    public static final LK[] A06;
    public final S5 A00;
    public final SQ A01;

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 63);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        if (A05[4].length() != 3) {
            throw new RuntimeException();
        }
        String[] strArr = A05;
        strArr[3] = "e8Iif6peCxlhmB6JTHauJ";
        strArr[0] = "U2Egyo0LhTV3FJWkcb";
        A04 = new byte[]{-98, -70, -85, -83, -83, -81, -67, -67, -77, -84, -77, -74, -77, -66, -61, -55, -81, -72, -85, -84, -74, -81, -82, -26, -13, -26, -15, -12, -20, -69, -54, -54, -39, -57, -61, -56, -39, -51, -66, -59, -39, -48, -65, -52, -51, -61, -55, -56, -38, -20, -31, -38, -20, -25, -7, -17, -22, -14, 5, 5, 3, -6, -13, 6, 5, -6, 0, -1, Ascii.DLE, -6, -11, -7, 0, -5, -5, -4, 9, Ascii.SYN, Ascii.VT, 6, 2, -4, 5, Ascii.SYN, -4, Ascii.SI, Ascii.VT, 9, -8, 10, -124, -117, -122, -122, -121, -108, -95, -106, -111, -115, -121, -112, -95, -106, -107, -95, -113, -107, -26, -7, -14, -24, -16, -23, -110, -112, -110, -105, -108, -73, -75, -60, -60, -71, -72, -45, -67, -72, -57, -96, -98, -81, -81, -90, -94, -81, -32, -35, -16, -35, -5, -20, -18, -21, -33, -31, -17, -17, -27, -22, -29, -5, -21, -20, -16, -27, -21, -22, -17, -120, -123, -104, -123, -93, -108, -106, -109, -121, -119, -105, -105, -115, -110, -117, -93, -109, -108, -104, -115, -109, -110, -105, -93, -121, -109, -103, -110, -104, -106, -99, -104, -107, -88, -107, -77, -92, -90, -93, -105, -103, -89, -89, -99, -94, -101, -77, -93, -92, -88, -99, -93, -94, -89, -77, -89, -88, -107, -88, -103, -71, -70, -61, -56, -66, -55, -50, -41, -26, -33, -33, -42, -35, -16, -44, -32, -29, -42, -16, -42, -25, -42, -33, -27, -28, -25, -10, -17, -17, -26, -19, 0, -19, -16, -24, -24, -26, -27, -81, -54, -46, -43, -50, -51, -119, -35, -40, -119, -53, -34, -46, -43, -51, -119, -34, -36, -50, -37, -119, -35, -40, -44, -50, -41, -96, -103, -85, -73, -99, -80, -89, -88, -92, -103, -79, -99, -86, -6, -11, -9, -14, -57, -62, -35, -63, -65, -63, -58, -61, -35, -46, -47, -35, -53, -47, -69, -74, -47, -59, -63, -57, -60, -75, -73, -24, -19, -14, -13, -32, -21, -21, -28, -15, -104, -101, -113, -115, -104, -111, 1, -11, -1, -7, -75, -83, -84, -79, -87, PSSSigner.TRAILER_IMPLICIT, -79, -73, -74, -57, -69, -83, -70, -66, -79, -85, -83, -10, -19, -4, -1, -9, -6, -13, 7, -4, 1, -8, -19, -82, -94, -76, -85, -76, -78, -66, -76, -78, -92, -79, -66, -88, -93, -100, -103, -103, -98, -113, -114, -74, -74, -61, -89, -80, -83, -87, -78, -72, -61, -73, -88, -81, -61, -70, -87, -74, -73, -83, -77, -78, 2, 2, Ascii.SI, -13, -1, -2, -10, -7, -9, Ascii.SI, 4, 3, Ascii.SI, -3, 3, -6, -6, 7, -19, 0, -4, -6, -23, -5, -89, -89, -76, -98, -88, -76, -101, -89, -92, -94, -76, -88, -102, -89, -85, -98, -104, -102, -111, -111, -98, -110, -124, -111, -107, -120, -126, -124, -98, -110, -125, -118, -98, -107, -124, -111, -110, -120, -114, -115, -42, -40, -54, -29, -54, -58, -29, -59, -44, -44, -29, -51, -46, -41, -40, -59, -48, -48, -55, -56, -109, -107, -121, -96, -121, -125, -96, -126, -111, -111, -96, -105, -122, -109, -108, -118, -112, -113, -17, -33, -18, -31, -31, -22, -5, -28, -31, -27, -29, -28, -16, -10, -26, -11, -24, -24, -15, 2, -6, -20, -25, -9, -21, -27, -42, -35, -15, -43, -45, -30, -45, -44, -37, -34, -37, -26, -21, -65, -80, -73, -53, -71, -83, -70, -83, -77, -79, -80, -53, -81, -83, -81, -76, -79, -9, -23, -9, -9, -19, -13, -14, 3, -8, -19, -15, -23, 17, 10, 5, Ascii.DLE, Ascii.NAK, -106, -108, -122, -109, -96, -126, -120, -122, -113, -107, -59, -80, -69, -65, -80, -63, -80, PSSSigner.TRAILER_IMPLICIT, -62, -60, -53, -62, -62};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final String A05(TV tv) {
        TT.A08(this.A01, true, null);
        ByteArrayOutputStream byteArrayOutputStream = null;
        Base64OutputStream base64OutputStream = null;
        DeflaterOutputStream deflaterOutputStream = null;
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 0);
                deflaterOutputStream = new DeflaterOutputStream(base64OutputStream);
                Map mapA06 = A06();
                if (TextUtils.isEmpty(AbstractC3121Rr.A00().A03())) {
                    AbstractC3121Rr.A07(this.A01);
                }
                mapA06.put(A01(296, 4, 114), AbstractC3121Rr.A00().A03());
                mapA06.put(A01(587, 10, 2), AbstractC3156Tb.A06(new T6(this.A01), this.A01, false));
                if (U7.A1w(this.A01)) {
                    mapA06.put(A01(119, 10, 53), MW.A01(this.A01).A0K());
                }
                Iterator it = mapA06.entrySet().iterator();
                while (it.hasNext()) {
                    if (!tv.A32((String) ((Map.Entry) it.next()).getKey())) {
                        it.remove();
                    }
                }
                deflaterOutputStream.write(new JSONObject(mapA06).toString().getBytes());
                deflaterOutputStream.close();
                String strReplaceAll = byteArrayOutputStream.toString().replaceAll(A01(0, 1, 85), A01(0, 0, 46));
                try {
                    deflaterOutputStream.close();
                    base64OutputStream.close();
                    byteArrayOutputStream.close();
                } catch (IOException unused) {
                }
                return strReplaceAll;
            } catch (IOException e) {
                throw new RuntimeException(A01(257, 26, 42), e);
            }
        } catch (Throwable th) {
            if (A05[4].length() != 3) {
                throw new RuntimeException();
            }
            A05[1] = "YYekAclIzhra9Pv39zprUDIkOoogCrwo";
            if (deflaterOutputStream != null) {
                try {
                    deflaterOutputStream.close();
                } catch (IOException unused2) {
                    throw th;
                }
            }
            if (base64OutputStream != null) {
                base64OutputStream.close();
            }
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.close();
            }
            throw th;
        }
    }

    public final /* synthetic */ Map A06() {
        return TU.A00(this);
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x040a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x04af  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x04d6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04d8  */
    @Override // com.facebook.ads.redexgen.core.TX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Map<String, String> A7q(TL tl) {
        String strA03;
        String[] strArr;
        LK[] lkArr;
        int i;
        String[] strArr2;
        PackageInfo packageInfoA00;
        Map<String, String> mapA02;
        String strA7z;
        String strA71 = tl != null ? tl.A71() : null;
        String packageName = strA71 != null ? strA71 : this.A01.getPackageName();
        TT.A08(this.A01, ProcessUtils.isRemoteRenderingProcess() ? true : U7.A0n(this.A01), strA71);
        T5.A0B(this.A01);
        T5.A08(this.A01);
        HashMap map = new HashMap();
        TQ.A03(this.A01, map, strA71);
        map.put(A01(332, 6, 13), Locale.getDefault().toString());
        float f = AbstractC3240Wl.A02;
        int i2 = this.A01.getResources().getDisplayMetrics().widthPixels;
        int i3 = this.A01.getResources().getDisplayMetrics().heightPixels;
        map.put(A01(219, 7, 54), String.valueOf(f));
        map.put(A01(527, 12, 100), String.valueOf((int) (i2 / f)));
        map.put(A01(EventTypeExtended.EVENT_TYPE_EXTENDED_IMPRESSION_OPPORTUNITY_VALUE, 13, 93), String.valueOf((int) (i3 / f)));
        map.put(A01(57, 14, 114), AbstractC3121Rr.A03());
        map.put(A01(314, 9, 51), AbstractC3121Rr.A00().A02().name());
        map.put(A01(300, 14, 63), String.valueOf(AbstractC3121Rr.A00().A01()));
        T6 t6 = new T6(this.A01, strA71);
        map.put(A01(108, 6, 101), AbstractC3156Tb.A03(this.A01, t6));
        map.put(A01(129, 7, 30), t6.A08());
        map.put(A01(338, 4, 117), t6.A09());
        map.put(A01(385, 6, 11), String.valueOf(TT.A00(this.A01).A00));
        map.put(A01(323, 9, 96), t6.A0B());
        map.put(A01(539, 14, 83), WU.A01());
        map.put(A01(359, 12, 105), String.valueOf(XE.A00(this.A01).A00));
        map.put(A01(570, 12, 101), XG.A03(this.A01.A09().A01()));
        TT.A06(this.A01, packageName, map);
        String strA032 = C3238Wj.A03(this.A01, packageName);
        if (strA032 != null) {
            map.put(A01(48, 5, 90), strA032);
        }
        String strA01 = A01(582, 5, 125);
        if (tl != null && tl.AAb() != null) {
            Boolean boolAAb = tl.AAb();
            String[] strArr3 = A05;
            if (strArr3[7].charAt(0) != strArr3[6].charAt(0)) {
                String[] strArr4 = A05;
                strArr4[5] = "32RBgLNf778xvD9weLhwI46Snl5hrv";
                strArr4[2] = "IyuqHiwE4txdUinr9J2yO2mEn55tsE";
                map.put(strA01, String.valueOf(boolAAb));
            }
            throw new RuntimeException();
        }
        boolean zA05 = C3241Wm.A05(this.A01);
        String[] strArr5 = A05;
        if (strArr5[3].length() == strArr5[0].length()) {
            throw new RuntimeException();
        }
        A05[4] = "M1q";
        map.put(strA01, String.valueOf(zA05));
        String strA8N = (tl == null || tl.A8O() == null) ? this.A01.A05().A8N() : tl.A8O();
        if (strA8N != null) {
            String[] strArr6 = A05;
            if (strArr6[7].charAt(0) != strArr6[6].charAt(0)) {
                String[] strArr7 = A05;
                strArr7[5] = "lzJ4Ecl31LKhf9GNtdySIIM2KCn5d6";
                strArr7[2] = "MfUCKgpZ3l00IXdOSEBXHLe94uIrQG";
                map.put(A01(342, 17, 41), strA8N);
            } else {
                map.put(A01(342, 17, 41), strA8N);
            }
        }
        map.put(A01(2, 21, 43), String.valueOf(t6.A0C()));
        if (t6.A03() != -1) {
            map.put(A01(29, 19, 59), String.valueOf(t6.A03()));
        }
        map.put(A01(597, 9, 48), TM.A05(this.A01, packageName));
        map.put(A01(23, 6, 102), AbstractC3246Wr.A01(T5.A02()));
        if (U6.A05(this.A01) && (strA7z = this.A01.A05().A7z()) != null) {
            map.put(A01(53, 4, 103), strA7z);
        }
        String strA8U = this.A01.A05().A8U();
        if (!TextUtils.isEmpty(strA8U)) {
            map.put(A01(371, 14, 32), strA8U);
        }
        C3133Se c3133SeA7c = null;
        if (tl != null) {
            SQ sq = this.A01;
            String[] strArr8 = A05;
            if (strArr8[7].charAt(0) != strArr8[6].charAt(0)) {
                String[] strArr9 = A05;
                strArr9[3] = "QL1vZoGO1wQ14zpGXE2Sg";
                strArr9[0] = "5V9s84iDx7Ocfd5gsL";
                c3133SeA7c = tl.A7e(sq);
                if (c3133SeA7c == null) {
                    InterfaceC3136Sh interfaceC3136ShA07 = this.A01.A07();
                    String[] strArr10 = A05;
                    if (strArr10[3].length() != strArr10[0].length()) {
                        String[] strArr11 = A05;
                        strArr11[7] = "UvZ2k7gEJDaOAPFQ7LljUQwSSHt3Qj5l";
                        strArr11[6] = "lsSUyvw0Epval1a8yRy7YtOStWYNlmUT";
                        c3133SeA7c = interfaceC3136ShA07.A7c();
                    }
                }
                String strA012 = A01(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 29, 21);
                String strA013 = A01(159, 31, 5);
                String strA014 = A01(136, 23, 93);
                if (c3133SeA7c == null) {
                    map.put(strA014, c3133SeA7c.A08());
                    map.put(strA013, String.valueOf(c3133SeA7c.A05()));
                    map.put(strA012, String.valueOf(c3133SeA7c.A06()));
                } else {
                    String strA015 = A01(606, 4, 23);
                    map.put(strA014, strA015);
                    map.put(strA013, strA015);
                    map.put(strA012, strA015);
                }
                map.put(A01(119, 10, 53), MW.A01(this.A01).A0K());
                strA03 = this.A00.A03(this.A01);
                if (strA03 != null && !TextUtils.isEmpty(strA03)) {
                    map.put(A01(71, 19, 120), strA03);
                }
                SQ sq2 = this.A01;
                strArr = A05;
                if (strArr[3].length() == strArr[0].length()) {
                    A05[1] = "xfpBh2d17TpisnhOgc4FARMiGoOeOma4";
                    if (UA.A0D(sq2)) {
                        map.put(A01(90, 18, 3), XG.A07(XG.A00()));
                    }
                } else {
                    A05[4] = "SgB";
                    if (UA.A0D(sq2)) {
                    }
                }
                map.put(A01(283, 13, 25), String.valueOf(this.A01.A04().A9e()));
                map.put(A01(244, 13, 98), String.valueOf(C3144Sp.A0H(this.A01)));
                StringBuilder sb = new StringBuilder();
                lkArr = A06;
                i = 0;
                while (true) {
                    int length = lkArr.length;
                    strArr2 = A05;
                    if (strArr2[3].length() == strArr2[0].length()) {
                        String[] strArr12 = A05;
                        strArr12[5] = "zWUmLpLkv5ZkeLP8Nx8FR5P0NkpI1z";
                        strArr12[2] = "rR6LCigUl1U30r1W401qlH7SB9R1I9";
                        if (i >= length) {
                            break;
                        }
                        sb.append(lkArr[i].A03() + 4000);
                        if (i == lkArr.length - 1) {
                            sb.append(A01(1, 1, 79));
                        }
                        i++;
                    } else {
                        if (i >= length) {
                            break;
                        }
                        sb.append(lkArr[i].A03() + 4000);
                        if (i == lkArr.length - 1) {
                        }
                        i++;
                    }
                }
                map.put(A01(226, 18, 82), sb.toString());
                packageInfoA00 = A00(this.A01);
                map.put(A01(476, 20, 69), String.valueOf(packageInfoA00 != null));
                if (packageInfoA00 != null) {
                    map.put(A01(496, 18, 2), String.valueOf(packageInfoA00.versionCode));
                }
                A03(tl, map);
                if (A05[4].length() == 3) {
                    throw new RuntimeException();
                }
                String[] strArr13 = A05;
                strArr13[3] = "GvfG5gBfjM6hmXKTNV25n";
                strArr13[0] = "CjMBMD2IWFco7mVmEr";
                if (U7.A0y(this.A01) && (mapA02 = TO.A02(this.A01.A02())) != null) {
                    map.put(A01(553, 17, 45), AbstractC3246Wr.A01(mapA02));
                }
                return map;
            }
        } else {
            if (c3133SeA7c == null) {
            }
            String strA0122 = A01(FacebookRequestErrorClassification.EC_INVALID_TOKEN, 29, 21);
            String strA0132 = A01(159, 31, 5);
            String strA0142 = A01(136, 23, 93);
            if (c3133SeA7c == null) {
            }
            map.put(A01(119, 10, 53), MW.A01(this.A01).A0K());
            strA03 = this.A00.A03(this.A01);
            if (strA03 != null) {
                map.put(A01(71, 19, 120), strA03);
            }
            SQ sq22 = this.A01;
            strArr = A05;
            if (strArr[3].length() == strArr[0].length()) {
            }
            map.put(A01(283, 13, 25), String.valueOf(this.A01.A04().A9e()));
            map.put(A01(244, 13, 98), String.valueOf(C3144Sp.A0H(this.A01)));
            StringBuilder sb2 = new StringBuilder();
            lkArr = A06;
            i = 0;
            while (true) {
                int length2 = lkArr.length;
                strArr2 = A05;
                if (strArr2[3].length() == strArr2[0].length()) {
                }
                i++;
            }
            map.put(A01(226, 18, 82), sb2.toString());
            packageInfoA00 = A00(this.A01);
            map.put(A01(476, 20, 69), String.valueOf(packageInfoA00 != null));
            if (packageInfoA00 != null) {
            }
            A03(tl, map);
            if (A05[4].length() == 3) {
            }
        }
        throw new RuntimeException();
    }

    static {
        A02();
        A03 = false;
        A06 = new LK[]{LK.A16, LK.A0k, LK.A17, LK.A1F, LK.A11, LK.A13, LK.A2R, LK.A2S, LK.A2T};
    }

    public C3232Wb(SQ sq, boolean z, S5 s5) {
        this.A01 = sq;
        this.A00 = s5;
        TT.A08(sq, z, null);
    }

    public static synchronized PackageInfo A00(SQ sq) {
        if (!A03) {
            A02 = AbstractC3251Ww.A00(sq);
            A03 = true;
        }
        return A02;
    }

    private void A03(TL tl, Map<String, String> map) {
        String strA01;
        if (tl != null && tl.AAX()) {
            map.put(A01(436, 18, 22), Boolean.TRUE.toString());
            if (tl.A7F() != null) {
                map.put(A01(391, 21, 37), tl.A7F());
            }
        }
        if (UA.A09(this.A01)) {
            SQ sq = this.A01;
            if (A05[1].charAt(25) != 'o') {
                throw new RuntimeException();
            }
            String[] strArr = A05;
            strArr[7] = "qhmjNI7uMFHuEfCbgrNi3HvbFW0uqLeT";
            strArr[6] = "rAF5k5sPuv4hj6bjGKLvAsDqqwbdtY33";
            String strA03 = TN.A03(sq.A02());
            if (strA03 != null) {
                String remoteRenderingSdkVersion = A01(454, 22, 0);
                map.put(remoteRenderingSdkVersion, strA03);
            }
            String strA02 = TN.A02(this.A01.A02());
            if (strA03 != null) {
                String remoteRenderingSdkVersion2 = A01(427, 9, 105);
                map.put(remoteRenderingSdkVersion2, strA02);
            }
            if (UA.A0D(this.A01)) {
                String strA012 = TN.A01(this.A01.A02());
                String[] strArr2 = A05;
                String remoteRenderingExtras = strArr2[7];
                if (remoteRenderingExtras.charAt(0) == strArr2[6].charAt(0)) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A05;
                strArr3[7] = "Mj9TvIbv6bgZbZ2pKznECnYI7EK5ROuc";
                strArr3[6] = "5qjAp4YjV3Q6sbLE0XRdgT3gO1lX1tGk";
                if (strA03 != null) {
                    String remoteRenderingSdkVersion3 = A01(412, 15, 113);
                    map.put(remoteRenderingSdkVersion3, strA012);
                }
            }
        }
        if (U7.A0x(this.A01) && (strA01 = TO.A01(this.A01.A02())) != null) {
            String cache = A01(114, 5, 16);
            map.put(cache, strA01);
        }
    }

    public final String A04() {
        return A05(TW.A00());
    }
}
