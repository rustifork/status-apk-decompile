package com.apollographql.apollo.api.http.internal;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import okio.Buffer;

/* JADX INFO: compiled from: UrlEncode.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0004\u001a\f\u0010\u0006\u001a\u00020\u0004*\u00020\u0002H\u0002¨\u0006\u0007"}, d2 = {"isUnreserved", "", "", "urlEncode", "", "urlDecode", "percentEncode", "apollo-api"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class UrlEncodeKt {
    private static final boolean isUnreserved(int i) {
        if (97 <= i && i < 123) {
            return true;
        }
        if (65 > i || i >= 91) {
            return (48 <= i && i < 58) || i == 45 || i == 46 || i == 95 || i == 126;
        }
        return true;
    }

    public static final String urlEncode(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = new StringBuilder();
        for (byte b : StringsKt.encodeToByteArray(str)) {
            int i = b & 255;
            if (isUnreserved(i)) {
                sb.append((char) i);
            } else {
                sb.append(percentEncode(i));
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String urlDecode(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Buffer buffer = new Buffer();
        int i = 0;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt == '%') {
                int i2 = i + 3;
                if (i2 > str.length()) {
                    throw new IllegalStateException("Check failed.".toString());
                }
                String strSubstring = str.substring(i + 1, i2);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                buffer.writeByte(Integer.parseInt(strSubstring, CharsKt.checkRadix(16)));
                i = i2;
            } else {
                buffer.writeUtf8CodePoint((int) cCharAt);
                i++;
            }
        }
        return buffer.readUtf8();
    }

    private static final String percentEncode(int i) {
        String string = Integer.toString(i, CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        if (upperCase.length() == 1) {
            upperCase = "0" + upperCase;
        }
        return "%" + upperCase;
    }
}
