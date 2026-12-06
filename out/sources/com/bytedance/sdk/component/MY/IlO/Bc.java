package com.bytedance.sdk.component.MY.IlO;

import com.google.common.base.Ascii;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.slf4j.Marker;

/* JADX INFO: loaded from: classes9.dex */
public final class Bc {
    private static final char[] tV = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> Bc;
    private final String Cc;
    private final String DmF;
    final int EO;
    final String IlO;
    final String MY;
    private final String NV;
    private final List<String> lEW;
    private final String vCE;

    Bc(IlO ilO) {
        this.IlO = ilO.IlO;
        this.Cc = IlO(ilO.MY, false);
        this.vCE = IlO(ilO.EO, false);
        this.MY = ilO.tV;
        this.EO = ilO.IlO();
        this.Bc = IlO(ilO.vCE, false);
        this.lEW = ilO.Bc != null ? IlO(ilO.Bc, true) : null;
        this.DmF = ilO.lEW != null ? IlO(ilO.lEW, false) : null;
        this.NV = ilO.toString();
    }

    public URL IlO() {
        try {
            return new URL(this.NV);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public String MY() {
        if (this.Cc.isEmpty()) {
            return "";
        }
        int length = this.IlO.length() + 3;
        String str = this.NV;
        return this.NV.substring(length, com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, length, str.length(), ":@"));
    }

    public String EO() {
        if (this.vCE.isEmpty()) {
            return "";
        }
        return this.NV.substring(this.NV.indexOf(58, this.IlO.length() + 3) + 1, this.NV.indexOf(64));
    }

    public static int IlO(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    static void IlO(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append(list.get(i));
        }
    }

    public List<String> tV() {
        int iIndexOf = this.NV.indexOf(47, this.IlO.length() + 3);
        String str = this.NV;
        int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iIlO) {
            int i = iIndexOf + 1;
            int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(this.NV, i, iIlO, '/');
            arrayList.add(this.NV.substring(i, iIlO2));
            iIndexOf = iIlO2;
        }
        return arrayList;
    }

    public String Cc() {
        if (this.lEW == null) {
            return null;
        }
        int iIndexOf = this.NV.indexOf(63) + 1;
        String str = this.NV;
        return this.NV.substring(iIndexOf, com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, iIndexOf, str.length(), '#'));
    }

    static void MY(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i = 0; i < size; i += 2) {
            String str = list.get(i);
            String str2 = list.get(i + 1);
            if (i > 0) {
                sb.append(Typography.amp);
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    static List<String> MY(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iIndexOf = str.indexOf(38, i);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i = iIndexOf + 1;
        }
        return arrayList;
    }

    public static Bc EO(String str) {
        IlO ilO = new IlO();
        if (ilO.IlO((Bc) null, str) == IlO.EnumC0232IlO.SUCCESS) {
            return ilO.MY();
        }
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof Bc) && ((Bc) obj).NV.equals(this.NV);
    }

    public int hashCode() {
        return this.NV.hashCode();
    }

    public String toString() {
        return this.NV;
    }

    public static final class IlO {
        List<String> Bc;
        String IlO;
        String lEW;
        String tV;
        final List<String> vCE;
        String MY = "";
        String EO = "";
        int Cc = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.MY.IlO.Bc$IlO$IlO, reason: collision with other inner class name */
        enum EnumC0232IlO {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public IlO() {
            ArrayList arrayList = new ArrayList();
            this.vCE = arrayList;
            arrayList.add("");
        }

        public IlO IlO(String str) {
            if (str == null) {
                throw new NullPointerException("scheme == null");
            }
            if (str.equalsIgnoreCase("http")) {
                this.IlO = "http";
                return this;
            }
            if (str.equalsIgnoreCase("https")) {
                this.IlO = "https";
                return this;
            }
            throw new IllegalArgumentException("unexpected scheme: ".concat(String.valueOf(str)));
        }

        public IlO MY(String str) {
            if (str == null) {
                throw new NullPointerException("host == null");
            }
            String strCc = Cc(str, 0, str.length());
            if (strCc == null) {
                throw new IllegalArgumentException("unexpected host: ".concat(String.valueOf(str)));
            }
            this.tV = strCc;
            return this;
        }

        int IlO() {
            int i = this.Cc;
            return i != -1 ? i : Bc.IlO(this.IlO);
        }

        public IlO EO(String str) {
            if (str == null) {
                throw new NullPointerException("encodedPathSegments == null");
            }
            return IlO(str, true);
        }

        private IlO IlO(String str, boolean z) {
            boolean z2;
            IlO ilO;
            String str2;
            boolean z3;
            int i = 0;
            while (true) {
                int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i, str.length(), "/\\");
                if (iIlO < str.length()) {
                    z2 = true;
                    str2 = str;
                    z3 = z;
                    ilO = this;
                } else {
                    z2 = false;
                    ilO = this;
                    str2 = str;
                    z3 = z;
                }
                ilO.IlO(str2, i, iIlO, z2, z3);
                i = iIlO + 1;
                if (i > str2.length()) {
                    return ilO;
                }
                str = str2;
                z = z3;
            }
        }

        public IlO tV(String str) {
            this.Bc = str != null ? Bc.MY(Bc.IlO(str, " \"'<>#", true, false, true, true)) : null;
            return this;
        }

        public IlO IlO(String str, String str2) {
            if (str == null) {
                throw new NullPointerException("encodedName == null");
            }
            if (this.Bc == null) {
                this.Bc = new ArrayList();
            }
            this.Bc.add(Bc.IlO(str, " \"'<>#&=", true, false, true, true));
            this.Bc.add(str2 != null ? Bc.IlO(str2, " \"'<>#&=", true, false, true, true) : null);
            return this;
        }

        public Bc MY() {
            if (this.IlO == null) {
                throw new IllegalStateException("scheme == null");
            }
            if (this.tV == null) {
                throw new IllegalStateException("host == null");
            }
            return new Bc(this);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.IlO);
            sb.append("://");
            if (!this.MY.isEmpty() || !this.EO.isEmpty()) {
                sb.append(this.MY);
                if (!this.EO.isEmpty()) {
                    sb.append(AbstractJsonLexerKt.COLON);
                    sb.append(this.EO);
                }
                sb.append('@');
            }
            if (this.tV.indexOf(58) != -1) {
                sb.append(AbstractJsonLexerKt.BEGIN_LIST);
                sb.append(this.tV);
                sb.append(AbstractJsonLexerKt.END_LIST);
            } else {
                sb.append(this.tV);
            }
            int iIlO = IlO();
            if (iIlO != Bc.IlO(this.IlO)) {
                sb.append(AbstractJsonLexerKt.COLON);
                sb.append(iIlO);
            }
            Bc.IlO(sb, this.vCE);
            if (this.Bc != null) {
                sb.append('?');
                Bc.MY(sb, this.Bc);
            }
            if (this.lEW != null) {
                sb.append('#');
                sb.append(this.lEW);
            }
            return sb.toString();
        }

        EnumC0232IlO IlO(Bc bc, String str) {
            int iIlO;
            String str2;
            int i;
            String str3;
            String str4 = str;
            int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str4, 0, str4.length());
            int iMY = com.bytedance.sdk.component.MY.IlO.MY.DmF.MY(str4, iIlO2, str4.length());
            if (MY(str4, iIlO2, iMY) != -1) {
                if (str4.regionMatches(true, iIlO2, "https:", 0, 6)) {
                    this.IlO = "https";
                    iIlO2 += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (str4.regionMatches(true, iIlO2, "http:", 0, 5)) {
                        this.IlO = "http";
                        iIlO2 += 5;
                    } else {
                        return EnumC0232IlO.UNSUPPORTED_SCHEME;
                    }
                }
            } else if (bc != null) {
                this.IlO = bc.IlO;
            } else {
                return EnumC0232IlO.MISSING_SCHEME;
            }
            int iEO = EO(str4, iIlO2, iMY);
            char c = '#';
            if (iEO >= 2 || bc == null || !bc.IlO.equals(this.IlO)) {
                int i2 = iIlO2 + iEO;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str4, i2, iMY, "@/\\?#");
                    byte bCharAt = iIlO != iMY ? str4.charAt(iIlO) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            i = iIlO;
                            str3 = str;
                            this.EO += "%40" + Bc.IlO(str3, i2, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                        } else {
                            int iIlO3 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str4, i2, iIlO, AbstractJsonLexerKt.COLON);
                            String strIlO = Bc.IlO(str, i2, iIlO3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strIlO = this.MY + "%40" + strIlO;
                            }
                            this.MY = strIlO;
                            if (iIlO3 != iIlO) {
                                i = iIlO;
                                this.EO = Bc.IlO(str, iIlO3 + 1, i, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            } else {
                                i = iIlO;
                            }
                            str3 = str;
                            z2 = true;
                        }
                        i2 = i + 1;
                        str4 = str3;
                        c = '#';
                    }
                }
                str2 = str4;
                int i3 = i2;
                int iTV = tV(str2, i3, iIlO);
                int i4 = iTV + 1;
                if (i4 < iIlO) {
                    this.tV = Cc(str2, i3, iTV);
                    int iVCE = vCE(str2, i4, iIlO);
                    this.Cc = iVCE;
                    if (iVCE == -1) {
                        return EnumC0232IlO.INVALID_PORT;
                    }
                } else {
                    this.tV = Cc(str2, i3, iTV);
                    this.Cc = Bc.IlO(this.IlO);
                }
                if (this.tV == null) {
                    return EnumC0232IlO.INVALID_HOST;
                }
                iIlO2 = iIlO;
            } else {
                this.MY = bc.MY();
                this.EO = bc.EO();
                this.tV = bc.MY;
                this.Cc = bc.EO;
                this.vCE.clear();
                this.vCE.addAll(bc.tV());
                if (iIlO2 == iMY || str4.charAt(iIlO2) == '#') {
                    tV(bc.Cc());
                }
                str2 = str4;
            }
            int iIlO4 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str2, iIlO2, iMY, "?#");
            IlO(str2, iIlO2, iIlO4);
            if (iIlO4 < iMY && str2.charAt(iIlO4) == '?') {
                int iIlO5 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str2, iIlO4, iMY, '#');
                this.Bc = Bc.MY(Bc.IlO(str2, iIlO4 + 1, iIlO5, " \"'<>#", true, false, true, true, null));
                iIlO4 = iIlO5;
            }
            if (iIlO4 < iMY && str2.charAt(iIlO4) == '#') {
                this.lEW = Bc.IlO(str2, iIlO4 + 1, iMY, "", true, false, false, false, null);
            }
            return EnumC0232IlO.SUCCESS;
        }

        private void IlO(String str, int i, int i2) {
            if (i == i2) {
                return;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.vCE.clear();
                this.vCE.add("");
                i++;
            } else {
                List<String> list = this.vCE;
                list.set(list.size() - 1, "");
            }
            int i3 = i;
            while (i3 < i2) {
                int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str, i3, i2, "/\\");
                boolean z = iIlO < i2;
                String str2 = str;
                IlO(str2, i3, iIlO, z, true);
                if (z) {
                    iIlO++;
                }
                i3 = iIlO;
                str = str2;
            }
        }

        private void IlO(String str, int i, int i2, boolean z, boolean z2) {
            String strIlO = Bc.IlO(str, i, i2, " \"<>^`{}|/\\?#", z2, false, false, true, null);
            if (Cc(strIlO)) {
                return;
            }
            if (vCE(strIlO)) {
                EO();
                return;
            }
            if (this.vCE.get(r11.size() - 1).isEmpty()) {
                this.vCE.set(r11.size() - 1, strIlO);
            } else {
                this.vCE.add(strIlO);
            }
            if (z) {
                this.vCE.add("");
            }
        }

        private boolean Cc(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private boolean vCE(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        private void EO() {
            if (this.vCE.remove(r0.size() - 1).isEmpty() && !this.vCE.isEmpty()) {
                this.vCE.set(r0.size() - 1, "");
            } else {
                this.vCE.add("");
            }
        }

        private static int MY(String str, int i, int i2) {
            if (i2 - i < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i++;
                    if (i >= i2) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        private static int EO(String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private static int tV(String str, int i, int i2) {
            while (i < i2) {
                char cCharAt = str.charAt(i);
                if (cCharAt == ':') {
                    return i;
                }
                if (cCharAt == '[') {
                    do {
                        i++;
                        if (i < i2) {
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private static String Cc(String str, int i, int i2) {
            return com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(Bc.IlO(str, i, i2, false));
        }

        private static int vCE(String str, int i, int i2) {
            int i3;
            try {
                i3 = Integer.parseInt(Bc.IlO(str, i, i2, "", false, false, false, true, null));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 > 65535) {
                return -1;
            }
            return i3;
        }
    }

    static String IlO(String str, boolean z) {
        return IlO(str, 0, str.length(), z);
    }

    private List<String> IlO(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            String str = list.get(i);
            arrayList.add(str != null ? IlO(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    static String IlO(String str, int i, int i2, boolean z) {
        for (int i3 = i; i3 < i2; i3++) {
            char cCharAt = str.charAt(i3);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.MY.IlO.MY.IlO ilO = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
                ilO.IlO(str, i, i3);
                IlO(ilO, str, i3, i2, z);
                return ilO.EO();
            }
        }
        return str.substring(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void IlO(com.bytedance.sdk.component.MY.IlO.MY.IlO ilO, String str, int i, int i2, boolean z) {
        int i3;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                int iIlO = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i + 1));
                int iIlO2 = com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i3));
                if (iIlO != -1 && iIlO2 != -1) {
                    ilO.MY((iIlO << 4) + iIlO2);
                    i = i3;
                }
            } else if (iCodePointAt == 43 && z) {
                ilO.MY(32);
            } else {
                ilO.IlO(iCodePointAt);
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static boolean IlO(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i + 1)) != -1 && com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO(str.charAt(i3)) != -1;
    }

    static String IlO(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i;
        while (iCharCount < i2) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || IlO(str, iCharCount, i2)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.bytedance.sdk.component.MY.IlO.MY.IlO ilO = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
                ilO.IlO(str, i, iCharCount);
                IlO(ilO, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                return ilO.EO();
            }
        }
        return str.substring(i, i2);
    }

    static void IlO(com.bytedance.sdk.component.MY.IlO.MY.IlO ilO, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.MY.IlO.MY.IlO ilO2 = null;
        while (i < i2) {
            int iCodePointAt = str.codePointAt(i);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    ilO.IlO(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !IlO(str, i, i2)))))) {
                    if (ilO2 == null) {
                        ilO2 = new com.bytedance.sdk.component.MY.IlO.MY.IlO();
                    }
                    if (charset == null || charset.equals(com.bytedance.sdk.component.MY.IlO.MY.DmF.IlO)) {
                        ilO2.IlO(iCodePointAt);
                    } else {
                        ilO2.IlO(str, i, Character.charCount(iCodePointAt) + i, charset);
                    }
                    while (!ilO2.IlO()) {
                        byte bMY = ilO2.MY();
                        ilO.MY(37);
                        char[] cArr = tV;
                        ilO.MY((int) cArr[((bMY & 255) >> 4) & 15]);
                        ilO.MY((int) cArr[bMY & Ascii.SI]);
                    }
                } else {
                    ilO.IlO(iCodePointAt);
                }
            }
            i += Character.charCount(iCodePointAt);
        }
    }

    static String IlO(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return IlO(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
