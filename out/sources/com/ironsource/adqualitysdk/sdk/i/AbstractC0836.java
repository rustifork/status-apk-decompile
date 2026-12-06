package com.ironsource.adqualitysdk.sdk.i;

import android.text.TextUtils;
import com.ironsource.adqualitysdk.sdk.StringFog;
import io.bidmachine.displays.NativePlacementBuilder;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ᒧ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC0836 {

    /* JADX INFO: renamed from: ﱡ, reason: contains not printable characters */
    public static volatile boolean f2273;

    /* JADX INFO: renamed from: ﺙ, reason: contains not printable characters */
    public static final C0839 f2274;

    /* JADX INFO: renamed from: ﻏ, reason: contains not printable characters */
    public static final Pattern f2275;

    /* JADX INFO: renamed from: ﻐ, reason: contains not printable characters */
    public static final Pattern f2276;

    /* JADX INFO: renamed from: ﻛ, reason: contains not printable characters */
    public static final Pattern f2277;

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public static final Pattern f2278;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public static final Pattern f2279;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static final Pattern f2280;

    static {
        StringFog.decrypt("oa5X5QY=\n", "7csvgHTSJ/s=\n");
        f2280 = Pattern.compile(StringFog.decrypt("bZS/8WrGyJ0XkIOHcaqfhh6V7vEpo7qaGQ==\n", "M8/e3BCH5cc=\n"));
        f2279 = Pattern.compile(StringFog.decrypt("MUXpAdmT3zQTPJ8cvuapNA==\n", "b2fBPuPPgxY=\n"));
        f2278 = Pattern.compile(StringFog.decrypt("b/teXd7Z5BFNhyhFuaySEQ==\n", "Mdx2YuSFuDY=\n"));
        f2277 = Pattern.compile(StringFog.decrypt("ADUCViEmU2JwNQJWISZT\n", "Xm4yexh7eD4=\n"));
        f2276 = Pattern.compile(StringFog.decrypt("cFJexlRMBg==\n", "Lglu620RLTw=\n"));
        f2275 = Pattern.compile(StringFog.decrypt("LQpdGLiEJdlXDmFuo+hywl4LDBj74VetLntgG6GpafAAeQMUnu0h\n", "c1E8NcLFCIM=\n"));
        f2274 = new C0839();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:28:0x0049. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:29:0x004c. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x004f. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:119:0x025c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151  */
    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList m11038(String str, String str2, String str3) {
        C5082s c5082s;
        int length;
        int length2;
        synchronized (C5082s.class) {
            c5082s = C5082s.f538;
            if (c5082s == null) {
                c5082s = new C5082s();
                C5082s.f538 = c5082s;
            }
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < str3.length()) {
            char cCharAt = str3.charAt(i);
            int i2 = i + 1;
            char cCharAt2 = i2 < str3.length() ? str3.charAt(i2) : (char) 0;
            if (cCharAt != '\n') {
                if (cCharAt != '[' && cCharAt != ']') {
                    if (cCharAt != '!') {
                        if (cCharAt != '\"') {
                            switch (cCharAt) {
                                case '%':
                                case '(':
                                case ')':
                                case '*':
                                case ',':
                                case '.':
                                    break;
                                case '&':
                                    if (cCharAt2 == cCharAt) {
                                        arrayList.add(c5082s.m10852(cCharAt, cCharAt2));
                                        i += 2;
                                    } else if (Character.isWhitespace(cCharAt)) {
                                        String strM11037 = m11037(f2280, str3, i);
                                        if (TextUtils.isEmpty(strM11037)) {
                                            String strM110372 = m11037(f2277, str3, i);
                                            if (TextUtils.isEmpty(strM110372)) {
                                                String strM110373 = m11037(f2276, str3, i);
                                                if (TextUtils.isEmpty(strM110373)) {
                                                    AbstractC0927.m11093(AbstractC0542.m10928("g+mnVphU\n", "z4zfM+p7Ygw=\n", new StringBuilder(), str), AbstractC0542.m10928("XhJWag==\n", "fns4SuAD+Kw=\n", new StringBuilder().append(StringFog.decrypt("+/wdOoW1p8HH6Ao7xrmoztyy\n", "rpJvX+bawK8=\n")).append(cCharAt).append(StringFog.decrypt("hbKJXZgAiYPRupITyA==\n", "pdP9fehv+uo=\n")).append(i), str2), null, null);
                                                } else {
                                                    arrayList.add(c5082s.m10850(strM110373));
                                                    length2 = strM110373.length();
                                                }
                                            } else {
                                                arrayList.add(c5082s.m10853(strM110372));
                                                length2 = strM110372.length();
                                            }
                                            break;
                                        } else {
                                            int length3 = strM11037.length() + i;
                                            if (length3 >= str3.length() || str3.charAt(length3) != '.') {
                                                arrayList.add(c5082s.m10848(strM11037));
                                                length2 = strM11037.length();
                                            } else {
                                                String strM110374 = m11037(f2275, str3, i);
                                                if (!TextUtils.isEmpty(strM110374)) {
                                                    arrayList.add(new r(EnumC5079q.f523, strM110374));
                                                    length2 = strM110374.length();
                                                }
                                            }
                                        }
                                        i += length2;
                                    }
                                    break;
                                case '\'':
                                    String strM110375 = m11037(f2278, str3, i);
                                    if (strM110375 != null) {
                                        String strSubstring = strM110375.substring(1, strM110375.length() - 1);
                                        if (strSubstring.length() == 1) {
                                            arrayList.add(c5082s.m10850(String.valueOf((int) strSubstring.charAt(0))));
                                        } else {
                                            arrayList.add(c5082s.m10849(strSubstring));
                                        }
                                        length = strSubstring.length();
                                        length2 = length + 2;
                                        i += length2;
                                    } else {
                                        AbstractC0927.m11093(AbstractC0542.m10928("7dPKYaQa\n", "obayBNY1HFE=\n", new StringBuilder(), str), AbstractC0542.m10928("VdpstQ==\n", "dbMClXqGSfw=\n", new StringBuilder().append(StringFog.decrypt("cCo8RiJLzn1HKydHN0vNaEcxIE5wCso8RTc9QCQC0XIV\n", "NVhOKVBrvhw=\n")).append(i), str2), null, null);
                                    }
                                    break;
                                case '+':
                                    if (cCharAt2 != '+') {
                                        arrayList.add(!c5082s.f548 ? new r(EnumC5079q.f528, String.valueOf(cCharAt)) : c5082s.f547[cCharAt]);
                                    } else {
                                        arrayList.add(c5082s.m10852(cCharAt, cCharAt2));
                                        i += 2;
                                    }
                                    break;
                                case '-':
                                    if (cCharAt2 == '-') {
                                        arrayList.add(c5082s.m10852(cCharAt, cCharAt2));
                                        i += 2;
                                    }
                                    break;
                                case '/':
                                    arrayList.add(!c5082s.f548 ? new r(EnumC5079q.f528, String.valueOf(cCharAt)) : c5082s.f547[cCharAt]);
                                    break;
                                default:
                                    switch (cCharAt) {
                                        case ':':
                                        case ';':
                                        case '?':
                                            break;
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            switch (cCharAt) {
                                                case NativePlacementBuilder.TITLE_ASSET_ID /* 123 */:
                                                case '}':
                                                    break;
                                                case NativePlacementBuilder.ICON_ASSET_ID /* 124 */:
                                                    break;
                                                default:
                                                    if (Character.isWhitespace(cCharAt)) {
                                                    }
                                                    break;
                                            }
                                            break;
                                    }
                                    break;
                            }
                        } else {
                            String strM110376 = m11037(f2279, str3, i);
                            if (strM110376 == null) {
                                AbstractC0927.m11093(AbstractC0542.m10928("zOgVkw83\n", "gI1t9n0YSWk=\n", new StringBuilder(), str), AbstractC0542.m10928("Blk7Ag==\n", "JjBVIvByx4Q=\n", new StringBuilder().append(StringFog.decrypt("eEKLpgnoCzJPQ5CnHOgIJ09Zl65bqQ9zTV+KoA+hFD0d\n", "PTD5yXvIe1M=\n")).append(i), str2), null, null);
                            } else {
                                String strSubstring2 = strM110376.substring(1, strM110376.length() - 1);
                                arrayList.add(c5082s.m10849(strSubstring2));
                                length = strSubstring2.length();
                                length2 = length + 2;
                                i += length2;
                            }
                        }
                    }
                    if (cCharAt2 == '=') {
                        arrayList.add(c5082s.m10852(cCharAt, cCharAt2));
                        i += 2;
                    } else {
                        arrayList.add(!c5082s.f548 ? new r(EnumC5079q.f528, String.valueOf(cCharAt)) : c5082s.f547[cCharAt]);
                    }
                }
                arrayList.add(!c5082s.f548 ? new r(EnumC5079q.f528, String.valueOf(cCharAt)) : c5082s.f547[cCharAt]);
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public static String m11037(Pattern pattern, String str, int i) {
        Matcher matcher;
        if (f2273) {
            Map map = (Map) f2274.get();
            matcher = (Matcher) map.get(pattern);
            if (matcher == null) {
                matcher = pattern.matcher("");
                map.put(pattern, matcher);
            }
            matcher.reset(str);
        } else {
            matcher = pattern.matcher(str);
        }
        matcher.region(i, str.length());
        if (matcher.find()) {
            return str.substring(matcher.start(), matcher.end());
        }
        return null;
    }
}
