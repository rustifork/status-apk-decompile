package com.facebook.ads.redexgen.core;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import io.bidmachine.displays.NativePlacementBuilder;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Jm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2911Jm {
    public static byte[] A00;
    public static String[] A01 = {"KgPme38LEDVaM0D12Uwlfvq6nYMDVVkT", "a5g98XiYqimDBheiX8ybcf7PetcT8W7U", "dRcctykKkiCtpnpKZqpaePhb1Qg1PkeN", "6JMbAfNKE0NkFS9oLsx1Zln6Fen7GSJu", "0ohFdoD3UqF2FgjtvUgt7lzB", "HqtC3No697vYpZ7G6OCOOOlSljo", "Ih90XUpH", "6OUjWPhHhDm3iVNi78UT7lOYQX351vXz"};

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C2909Jk A00(C2909Jk c2909Jk, Map<String, C2916Jr> map) {
        while (c2909Jk != null) {
            C2916Jr c2916JrA02 = A02(c2909Jk.A04, c2909Jk.A0H(), map);
            if (c2916JrA02 != null && c2916JrA02.A09() == 1) {
                return c2909Jk;
            }
            c2909Jk = c2909Jk.A03;
        }
        return null;
    }

    public static String A03(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[3].charAt(23) != strArr[0].charAt(23)) {
                throw new RuntimeException();
            }
            A01[6] = "lLmUOaES";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 115);
            i4++;
        }
    }

    public static void A05() {
        if (A01[2].charAt(10) == 'x') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[1] = "BbbzftLMD2m3WHwPv0bAANWrbX2mWIyE";
        strArr[7] = "7lYjBODxVBmaGubq4OQdXtxLEf46a0ab";
        A00 = new byte[]{-117, -75, -78, -103, -40, -30, -62, -40, -30, SignedBytes.MAX_POWER_OF_TWO, 88, 86, 93, 93, 86, 91, 84, Ascii.CR, 95, 98, 79, 102, 65, 82, 101, 97, Ascii.CR, 91, 92, 81, 82, Ascii.CR, 100, 86, 97, 85, 92, 98, 97, Ascii.CR, 82, 101, 78, 80, 97, 89, 102, Ascii.CR, 92, 91, 82, Ascii.CR, 97, 82, 101, 97, Ascii.CR, 80, 85, 86, 89, 81, Ascii.ESC, -10, Ascii.SYN, Ascii.SI, Ascii.SO, -12, 7, Ascii.DLE, 6, 7, Ascii.DC4, -9, Ascii.SYN, Ascii.VT, Ascii.SO, 73, Ascii.SO, -9, 74, 102, Ascii.RS, 48, -6, -5, 75, Ascii.EM};
    }

    static {
        A05();
    }

    public static C2909Jk A01(C2909Jk c2909Jk, Map<String, C2916Jr> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c2909Jk);
        while (!arrayDeque.isEmpty()) {
            C2909Jk c2909Jk2 = (C2909Jk) arrayDeque.pop();
            C2916Jr c2916Jr = c2909Jk2.A04;
            String[] strArrA0H = c2909Jk2.A0H();
            if (A01[6].length() != 8) {
                throw new RuntimeException();
            }
            A01[6] = "prCmMBcG";
            C2916Jr c2916JrA02 = A02(c2916Jr, strArrA0H, map);
            if (c2916JrA02 != null && c2916JrA02.A09() == 3) {
                return c2909Jk2;
            }
            for (int iA0C = c2909Jk2.A0C() - 1; iA0C >= 0; iA0C--) {
                arrayDeque.push(c2909Jk2.A0D(iA0C));
            }
        }
        return null;
    }

    public static C2916Jr A02(C2916Jr c2916Jr, String[] strArr, Map<String, C2916Jr> map) {
        int i = 0;
        if (c2916Jr == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C2916Jr c2916Jr2 = new C2916Jr();
                int length = strArr.length;
                while (i < length) {
                    c2916Jr2.A0O(map.get(strArr[i]));
                    i++;
                }
                return c2916Jr2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                String str = strArr[0];
                String[] strArr2 = A01;
                if (strArr2[1].charAt(10) != strArr2[7].charAt(10)) {
                    throw new RuntimeException();
                }
                A01[5] = "FXnyxRIFGSjHG1Q4pZ8iBycDDGv";
                return c2916Jr.A0O(map.get(str));
            }
            if (strArr != null) {
                int length2 = strArr.length;
                if (A01[2].charAt(10) == 'x') {
                    throw new RuntimeException();
                }
                A01[5] = "6UN5UNrVzg6BSs5KXnnHYvLLh5S";
                if (length2 > 1) {
                    int length3 = strArr.length;
                    while (i < length3) {
                        C2916Jr c2916Jr3 = map.get(strArr[i]);
                        if (A01[5].length() != 27) {
                            throw new RuntimeException();
                        }
                        A01[2] = "LBM9N0gh5w8sQTAl6eCIViVepwnbqV6U";
                        c2916Jr.A0O(c2916Jr3);
                        i++;
                    }
                    return c2916Jr;
                }
            }
        }
        return c2916Jr;
    }

    public static String A04(String str) {
        String strA03 = A03(1, 2, 53);
        String strA032 = A03(0, 1, 14);
        String strReplaceAll = str.replaceAll(strA03, strA032);
        String out = A03(4, 5, 69);
        String strReplaceAll2 = strReplaceAll.replaceAll(out, strA032);
        String strA033 = A03(3, 1, 6);
        String strReplaceAll3 = strReplaceAll2.replaceAll(strA032, strA033);
        String out2 = A03(77, 11, NativePlacementBuilder.TITLE_ASSET_ID);
        return strReplaceAll3.replaceAll(out2, strA033);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(Spannable spannable, int i, int i2, C2916Jr c2916Jr, C2909Jk c2909Jk, Map<String, C2916Jr> map, int i3) {
        C2909Jk c2909JkA01;
        C2916Jr c2916JrA02;
        int i4;
        int i5;
        int i6;
        if (c2916Jr.A0A() != -1) {
            spannable.setSpan(new StyleSpan(c2916Jr.A0A()), i, i2, 33);
        }
        if (c2916Jr.A0b()) {
            spannable.setSpan(new StrikethroughSpan(), i, i2, 33);
        }
        if (c2916Jr.A0c()) {
            spannable.setSpan(new UnderlineSpan(), i, i2, 33);
        }
        if (c2916Jr.A0a()) {
            C3H.A00(spannable, new ForegroundColorSpan(c2916Jr.A06()), i, i2, 33);
        }
        boolean zA0Z = c2916Jr.A0Z();
        if (A01[5].length() == 27) {
            A01[2] = "DOLHbyxdL1TIGmJ49PhqpcsDL7xIVQFO";
            if (zA0Z) {
                C3H.A00(spannable, new BackgroundColorSpan(c2916Jr.A05()), i, i2, 33);
            }
            if (c2916Jr.A0W() != null) {
                C3H.A00(spannable, new TypefaceSpan(c2916Jr.A0W()), i, i2, 33);
            }
            if (c2916Jr.A0D() != null) {
                C2905Jg c2905Jg = (C2905Jg) C3M.A01(c2916Jr.A0D());
                if (c2905Jg.A01 == -1) {
                    String[] strArr = A01;
                    if (strArr[1].charAt(10) == strArr[7].charAt(10)) {
                        A01[5] = "2MSbzH5cEcM3iPzp1Bk7CXgbIPr";
                        if (i3 == 2 || i3 == 1) {
                            i4 = 3;
                        } else {
                            i4 = 1;
                        }
                        i5 = 1;
                    }
                } else {
                    i4 = c2905Jg.A01;
                    i5 = c2905Jg.A00;
                }
                if (c2905Jg.A02 == -2) {
                    i6 = 1;
                } else {
                    i6 = c2905Jg.A02;
                }
                C3H.A00(spannable, new C4157nu(i4, i5, i6), i, i2, 33);
            }
            switch (c2916Jr.A09()) {
                case 2:
                    C2909Jk c2909JkA00 = A00(c2909Jk, map);
                    if (c2909JkA00 != null && (c2909JkA01 = A01(c2909JkA00, map)) != null) {
                        if (c2909JkA01.A0C() == 1) {
                            C2909Jk containerNode = c2909JkA01.A0D(0);
                            if (containerNode.A08 != null) {
                                C2909Jk containerNode2 = c2909JkA01.A0D(0);
                                String str = (String) AbstractC25264a.A0f(containerNode2.A08);
                                C2916Jr c2916JrA022 = A02(c2909JkA01.A04, c2909JkA01.A0H(), map);
                                int iA08 = c2916JrA022 != null ? c2916JrA022.A08() : -1;
                                if (iA08 == -1 && (c2916JrA02 = A02(c2909JkA00.A04, c2909JkA00.A0H(), map)) != null) {
                                    iA08 = c2916JrA02.A08();
                                }
                                spannable.setSpan(new C4158nv(str, iA08), i, i2, 33);
                            } else {
                                AnonymousClass44.A06(A03(63, 14, 47), A03(9, 54, 122));
                            }
                            break;
                        }
                    }
                    break;
                case 3:
                case 4:
                    spannable.setSpan(new C2902Jd(), i, i2, 33);
                    break;
            }
            if (c2916Jr.A0Y()) {
                C3H.A00(spannable, new C4159nw(), i, i2, 33);
            }
            switch (c2916Jr.A07()) {
                case 1:
                    C3H.A00(spannable, new AbsoluteSizeSpan((int) c2916Jr.A03(), true), i, i2, 33);
                    return;
                case 2:
                    C3H.A00(spannable, new RelativeSizeSpan(c2916Jr.A03()), i, i2, 33);
                    return;
                case 3:
                    C3H.A00(spannable, new RelativeSizeSpan(c2916Jr.A03() / 100.0f), i, i2, 33);
                    return;
                default:
                    return;
            }
        }
        throw new RuntimeException();
    }

    public static void A07(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length >= 0 && spannableStringBuilder.charAt(length) != '\n') {
            spannableStringBuilder.append('\n');
        }
    }
}
