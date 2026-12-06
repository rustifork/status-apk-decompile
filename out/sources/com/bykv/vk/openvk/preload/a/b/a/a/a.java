package com.bykv.vk.openvk.preload.a.b.a.a;

import java.text.ParseException;
import java.text.ParsePosition;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: ISO8601Utils.java */
/* JADX INFO: loaded from: classes9.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final TimeZone f5196a = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Removed duplicated region for block: B:49:0x00d4 A[Catch: IllegalArgumentException -> 0x01ba, IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, IndexOutOfBoundsException -> 0x01be, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:17:0x0051, B:19:0x0061, B:20:0x0063, B:22:0x006f, B:23:0x0072, B:25:0x0078, B:29:0x0082, B:34:0x0092, B:36:0x009a, B:47:0x00ce, B:49:0x00d4, B:51:0x00da, B:75:0x0181, B:55:0x00e4, B:56:0x00fe, B:57:0x00ff, B:61:0x011d, B:63:0x012a, B:66:0x0133, B:68:0x014b, B:71:0x015a, B:72:0x017c, B:74:0x017f, B:60:0x010a, B:77:0x01b2, B:78:0x01b9, B:40:0x00b2, B:41:0x00b5), top: B:94:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b2 A[Catch: IllegalArgumentException -> 0x01ba, IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, IndexOutOfBoundsException -> 0x01be, TryCatch #2 {IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException -> 0x01bc, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0036, B:13:0x003c, B:17:0x0051, B:19:0x0061, B:20:0x0063, B:22:0x006f, B:23:0x0072, B:25:0x0078, B:29:0x0082, B:34:0x0092, B:36:0x009a, B:47:0x00ce, B:49:0x00d4, B:51:0x00da, B:75:0x0181, B:55:0x00e4, B:56:0x00fe, B:57:0x00ff, B:61:0x011d, B:63:0x012a, B:66:0x0133, B:68:0x014b, B:71:0x015a, B:72:0x017c, B:74:0x017f, B:60:0x010a, B:77:0x01b2, B:78:0x01b9, B:40:0x00b2, B:41:0x00b5), top: B:94:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Date a(String str, ParsePosition parsePosition) throws ParseException {
        int i;
        int i2;
        int i3;
        int iA;
        int length;
        TimeZone timeZone;
        char cCharAt;
        try {
            int index = parsePosition.getIndex();
            int i4 = index + 4;
            int iA2 = a(str, index, i4);
            if (a(str, i4, Soundex.SILENT_MARKER)) {
                i4 = index + 5;
            }
            int i5 = i4 + 2;
            int iA3 = a(str, i4, i5);
            if (a(str, i5, Soundex.SILENT_MARKER)) {
                i5 = i4 + 3;
            }
            int i6 = i5 + 2;
            int iA4 = a(str, i5, i6);
            boolean zA = a(str, i6, 'T');
            if (!zA && str.length() <= i6) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar(iA2, iA3 - 1, iA4);
                parsePosition.setIndex(i6);
                return gregorianCalendar.getTime();
            }
            if (zA) {
                int i7 = i5 + 5;
                int iA5 = a(str, i5 + 3, i7);
                if (a(str, i7, AbstractJsonLexerKt.COLON)) {
                    i7 = i5 + 6;
                }
                int i8 = i7 + 2;
                int iA6 = a(str, i7, i8);
                if (a(str, i8, AbstractJsonLexerKt.COLON)) {
                    i8 = i7 + 3;
                }
                if (str.length() > i8 && (cCharAt = str.charAt(i8)) != 'Z' && cCharAt != '+' && cCharAt != '-') {
                    int i9 = i8 + 2;
                    iA = a(str, i8, i9);
                    if (iA > 59 && iA < 63) {
                        iA = 59;
                    }
                    if (a(str, i9, '.')) {
                        int i10 = i8 + 3;
                        int iA7 = a(str, i8 + 4);
                        int iMin = Math.min(iA7, i8 + 6);
                        int iA8 = a(str, i10, iMin);
                        int i11 = iMin - i10;
                        if (i11 == 1) {
                            iA8 *= 100;
                        } else if (i11 == 2) {
                            iA8 *= 10;
                        }
                        i = iA5;
                        i6 = iA7;
                        i2 = iA6;
                        i3 = iA8;
                    } else {
                        i = iA5;
                        i6 = i9;
                        i2 = iA6;
                        i3 = 0;
                    }
                    if (str.length() > i6) {
                        throw new IllegalArgumentException("No time zone indicator");
                    }
                    char cCharAt2 = str.charAt(i6);
                    if (cCharAt2 == 'Z') {
                        timeZone = f5196a;
                        length = i6 + 1;
                    } else {
                        if (cCharAt2 != '+' && cCharAt2 != '-') {
                            throw new IndexOutOfBoundsException("Invalid time zone indicator '" + cCharAt2 + "'");
                        }
                        String strSubstring = str.substring(i6);
                        if (strSubstring.length() < 5) {
                            strSubstring = strSubstring + "00";
                        }
                        length = i6 + strSubstring.length();
                        if ("+0000".equals(strSubstring) || "+00:00".equals(strSubstring)) {
                            timeZone = f5196a;
                        } else {
                            String strConcat = "GMT".concat(String.valueOf(strSubstring));
                            TimeZone timeZone2 = TimeZone.getTimeZone(strConcat);
                            String id = timeZone2.getID();
                            if (!id.equals(strConcat) && !id.replace(":", "").equals(strConcat)) {
                                throw new IndexOutOfBoundsException("Mismatching time zone indicator: " + strConcat + " given, resolves to " + timeZone2.getID());
                            }
                            timeZone = timeZone2;
                        }
                    }
                    GregorianCalendar gregorianCalendar2 = new GregorianCalendar(timeZone);
                    gregorianCalendar2.setLenient(false);
                    gregorianCalendar2.set(1, iA2);
                    gregorianCalendar2.set(2, iA3 - 1);
                    gregorianCalendar2.set(5, iA4);
                    gregorianCalendar2.set(11, i);
                    gregorianCalendar2.set(12, i2);
                    gregorianCalendar2.set(13, iA);
                    gregorianCalendar2.set(14, i3);
                    parsePosition.setIndex(length);
                    return gregorianCalendar2.getTime();
                }
                i6 = i8;
                i = iA5;
                i2 = iA6;
            } else {
                i = 0;
                i2 = 0;
            }
            i3 = 0;
            iA = 0;
            if (str.length() > i6) {
            }
        } catch (IllegalArgumentException | IndexOutOfBoundsException | NumberFormatException e) {
            String str2 = str == null ? null : "\"" + str + '\"';
            String message = e.getMessage();
            if (message == null || message.isEmpty()) {
                message = "(" + e.getClass().getName() + ")";
            }
            ParseException parseException = new ParseException("Failed to parse date [" + str2 + "]: " + message, parsePosition.getIndex());
            parseException.initCause(e);
            throw parseException;
        }
    }

    private static boolean a(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int a(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int i5 = i4 + 1;
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                throw new NumberFormatException("Invalid number: " + str.substring(i, i2));
            }
            i3 = (i3 * 10) - iDigit2;
            i4 = i5;
        }
        return -i3;
    }

    private static int a(String str, int i) {
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '0' || cCharAt > '9') {
                return i;
            }
            i++;
        }
        return str.length();
    }
}
