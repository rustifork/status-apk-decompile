package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import io.ktor.util.date.GMTDateParser;
import java.util.HashMap;
import java.util.Map;
import kotlin.io.encoding.Base64;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.legacy.math.linearalgebra.Matrix;

/* JADX INFO: compiled from: SameBase64Tool.java */
/* JADX INFO: loaded from: classes13.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<Character, Character> f7557a;
    private static Map<Character, Character> b;
    private static byte[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, -1, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1};
    private static char[] d = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', Matrix.MATRIX_TYPE_RANDOM_LT, GMTDateParser.MONTH, 'N', 'O', 'P', 'Q', Matrix.MATRIX_TYPE_RANDOM_REGULAR, 'S', 'T', Matrix.MATRIX_TYPE_RANDOM_UT, 'V', 'W', 'X', GMTDateParser.YEAR, Matrix.MATRIX_TYPE_ZERO, 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f', 'g', GMTDateParser.HOURS, 'i', 'j', 'k', 'l', GMTDateParser.MINUTES, 'n', 'o', 'p', 'q', 'r', GMTDateParser.SECONDS, 't', AbstractJsonLexerKt.UNICODE_ESC, 'v', 'w', 'x', 'y', GMTDateParser.ZONE, '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', '/'};

    static {
        HashMap map = new HashMap();
        f7557a = map;
        map.put('v', 'A');
        f7557a.put('S', 'B');
        f7557a.put('o', 'C');
        f7557a.put('a', 'D');
        f7557a.put('j', 'E');
        f7557a.put('c', 'F');
        f7557a.put('7', 'G');
        f7557a.put(Character.valueOf(GMTDateParser.DAY_OF_MONTH), 'H');
        f7557a.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR), 'I');
        f7557a.put(Character.valueOf(GMTDateParser.ZONE), 'J');
        f7557a.put('p', 'K');
        f7557a.put('W', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT));
        f7557a.put('i', Character.valueOf(GMTDateParser.MONTH));
        f7557a.put('f', 'N');
        f7557a.put('G', 'O');
        f7557a.put('y', 'P');
        f7557a.put('N', 'Q');
        f7557a.put('x', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR));
        f7557a.put(Character.valueOf(Matrix.MATRIX_TYPE_ZERO), 'S');
        f7557a.put('n', 'T');
        f7557a.put('V', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT));
        f7557a.put('5', 'V');
        f7557a.put('k', 'W');
        f7557a.put('+', 'X');
        f7557a.put('D', Character.valueOf(GMTDateParser.YEAR));
        f7557a.put('H', Character.valueOf(Matrix.MATRIX_TYPE_ZERO));
        f7557a.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT), 'a');
        f7557a.put(Character.valueOf(GMTDateParser.YEAR), 'b');
        f7557a.put(Character.valueOf(GMTDateParser.HOURS), 'c');
        f7557a.put('J', Character.valueOf(GMTDateParser.DAY_OF_MONTH));
        f7557a.put('4', 'e');
        f7557a.put('6', 'f');
        f7557a.put('l', 'g');
        f7557a.put('t', Character.valueOf(GMTDateParser.HOURS));
        f7557a.put('0', 'i');
        f7557a.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), 'j');
        f7557a.put('3', 'k');
        f7557a.put('Q', 'l');
        f7557a.put('r', Character.valueOf(GMTDateParser.MINUTES));
        f7557a.put('g', 'n');
        f7557a.put('E', 'o');
        f7557a.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), 'p');
        f7557a.put('q', 'q');
        f7557a.put('8', 'r');
        f7557a.put(Character.valueOf(GMTDateParser.SECONDS), Character.valueOf(GMTDateParser.SECONDS));
        f7557a.put('w', 't');
        f7557a.put('/', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        f7557a.put('X', 'v');
        f7557a.put(Character.valueOf(GMTDateParser.MONTH), 'w');
        f7557a.put('e', 'x');
        f7557a.put('B', 'y');
        f7557a.put('A', Character.valueOf(GMTDateParser.ZONE));
        f7557a.put('T', '0');
        f7557a.put('2', '1');
        f7557a.put('F', '2');
        f7557a.put('b', '3');
        f7557a.put('9', '4');
        f7557a.put('P', '5');
        f7557a.put('1', '6');
        f7557a.put('O', '7');
        f7557a.put('I', '8');
        f7557a.put('K', '9');
        f7557a.put(Character.valueOf(GMTDateParser.MINUTES), '+');
        f7557a.put('C', '/');
        HashMap map2 = new HashMap();
        b = map2;
        map2.put('A', 'v');
        b.put('B', 'S');
        b.put('C', 'o');
        b.put('D', 'a');
        b.put('E', 'j');
        b.put('F', 'c');
        b.put('G', '7');
        b.put('H', Character.valueOf(GMTDateParser.DAY_OF_MONTH));
        b.put('I', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR));
        b.put('J', Character.valueOf(GMTDateParser.ZONE));
        b.put('K', 'p');
        b.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT), 'W');
        b.put(Character.valueOf(GMTDateParser.MONTH), 'i');
        b.put('N', 'f');
        b.put('O', 'G');
        b.put('P', 'y');
        b.put('Q', 'N');
        b.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR), 'x');
        b.put('S', Character.valueOf(Matrix.MATRIX_TYPE_ZERO));
        b.put('T', 'n');
        b.put(Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), 'V');
        b.put('V', '5');
        b.put('W', 'k');
        b.put('X', '+');
        b.put(Character.valueOf(GMTDateParser.YEAR), 'D');
        b.put(Character.valueOf(Matrix.MATRIX_TYPE_ZERO), 'H');
        b.put('a', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT));
        b.put('b', Character.valueOf(GMTDateParser.YEAR));
        b.put('c', Character.valueOf(GMTDateParser.HOURS));
        b.put(Character.valueOf(GMTDateParser.DAY_OF_MONTH), 'J');
        b.put('e', '4');
        b.put('f', '6');
        b.put('g', 'l');
        b.put(Character.valueOf(GMTDateParser.HOURS), 't');
        b.put('i', '0');
        b.put('j', Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT));
        b.put('k', '3');
        b.put('l', 'Q');
        b.put(Character.valueOf(GMTDateParser.MINUTES), 'r');
        b.put('n', 'g');
        b.put('o', 'E');
        b.put('p', Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC));
        b.put('q', 'q');
        b.put('r', '8');
        b.put(Character.valueOf(GMTDateParser.SECONDS), Character.valueOf(GMTDateParser.SECONDS));
        b.put('t', 'w');
        b.put(Character.valueOf(AbstractJsonLexerKt.UNICODE_ESC), '/');
        b.put('v', 'X');
        b.put('w', Character.valueOf(GMTDateParser.MONTH));
        b.put('x', 'e');
        b.put('y', 'B');
        b.put(Character.valueOf(GMTDateParser.ZONE), 'A');
        b.put('0', 'T');
        b.put('1', '2');
        b.put('2', 'F');
        b.put('3', 'b');
        b.put('4', '9');
        b.put('5', 'P');
        b.put('6', '1');
        b.put('7', 'O');
        b.put('8', 'I');
        b.put('9', 'K');
        b.put('+', Character.valueOf(GMTDateParser.MINUTES));
        b.put('/', 'C');
    }

    public static String a(String str) {
        return r0.b(str);
    }

    public static String b(String str) {
        return TextUtils.isEmpty(str) ? "" : r0.c(str);
    }
}
