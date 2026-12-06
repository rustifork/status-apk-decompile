package com.facebook.ads.redexgen.core;

import android.os.ConditionVariable;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.io.File;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Random;
import java.util.TreeSet;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ir, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3861ir implements InterfaceC2964Ln {
    public static byte[] A0B;
    public static String[] A0C = {"", "bCiwVY89t3fNm3gVh5Cta1r1ex617UD6", "2pbQHFWCVx6Uhmp9EyO9uCwpcu4x9Dl0", "32tJ4jyYWOzcf72n5Wgg62", "i6oCPG91V", "KagoX429g1hrk2zqYLocuLLyf0lslURo", "DhZpyS71VRHuUy7Qk1AUkZm91VAyIgrZ", "oeCQOWeJcqbtbEq5qioytyhoePvaJg5Z"};
    public static final HashSet<File> A0D;
    public long A00;
    public long A01;
    public C2961Lk A02;
    public boolean A03;
    public final InterfaceC3866iw A04;
    public final C2970Lt A05;
    public final M6 A06;
    public final File A07;
    public final HashMap<String, ArrayList<InterfaceC2963Lm>> A08;
    public final Random A09;
    public final boolean A0A;

    public static String A04(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        int i4 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0C;
            if (strArr[3].length() == strArr[4].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[6] = "f7QnNjNC08rjnWmNVHuGYagSWe5Lcp9o";
            strArr2[7] = "r0Bisby3rM4igG5oRpf6tXDb0tjiDQ2I";
            if (i4 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 43);
            i4++;
        }
    }

    public static void A07() {
        A0B = new byte[]{110, 53, 41, 36, 99, 76, 77, 86, 74, 71, 80, 2, 113, 75, 79, 82, 78, 71, 97, 67, 65, 74, 71, 2, 75, 76, 81, 86, 67, 76, 65, 71, 2, 87, 81, 71, 81, 2, 86, 74, 71, 2, 68, 77, 78, 70, 71, 80, Ascii.CAN, 2, 114, 79, 88, 103, 91, 86, 78, 82, 69, Ascii.CR, 100, 94, 90, 71, 91, 82, 116, 86, 84, 95, 82, 126, 89, 94, 67, 35, 4, Ascii.FF, 9, 0, 1, 69, 17, 10, 69, 6, Ascii.ETB, 0, 4, 17, 0, 69, 48, 44, 33, 69, 3, Ascii.FF, 9, 0, 95, 69, Ascii.US, 56, 48, 53, 60, Base64.padSymbol, 121, 45, 54, 121, 58, 43, 60, 56, 45, 60, 121, 58, 56, 58, 49, 60, 121, Ascii.FF, Ascii.DLE, Ascii.GS, 99, 121, 108, 75, 67, 70, 79, 78, 10, 94, 69, 10, 73, 88, 79, 75, 94, 79, 10, 73, 75, 73, 66, 79, 10, 78, 67, 88, 79, 73, 94, 69, 88, 83, Ascii.DLE, 10, 112, 87, 95, 90, 83, 82, Ascii.SYN, 66, 89, Ascii.SYN, 95, 88, 95, 66, 95, 87, 90, 95, 76, 83, Ascii.SYN, 85, 87, 85, 94, 83, Ascii.SYN, 95, 88, 82, 95, 85, 83, 69, Ascii.FF, Ascii.SYN, 43, Ascii.FF, 4, 1, 8, 9, 77, Ascii.EM, 2, 77, 1, 4, Ascii.RS, Ascii.EM, 77, Ascii.SO, Ascii.FF, Ascii.SO, 5, 8, 77, 9, 4, Ascii.US, 8, Ascii.SO, Ascii.EM, 2, Ascii.US, Ascii.DC4, 77, Ascii.VT, 4, 1, 8, Ascii.RS, 87, 77, 48, Ascii.ETB, Ascii.US, Ascii.SUB, 19, Ascii.DC2, 86, 2, Ascii.EM, 86, 4, 19, Ascii.ESC, Ascii.EM, 0, 19, 86, Ascii.DLE, Ascii.US, Ascii.SUB, 19, 86, Ascii.US, Ascii.CAN, Ascii.DC2, 19, Ascii.SO, 86, 19, Ascii.CAN, 2, 4, Ascii.SI, 86, Ascii.DLE, Ascii.EM, 4, 76, 86, 56, Ascii.DC4, Ascii.EM, 19, Ascii.SUB, 7, Ascii.CAN, Ascii.DLE, 17, 85, 32, 60, 49, 85, 19, Ascii.FS, Ascii.EM, Ascii.DLE, 79, 85, 102, 92, 88, 69, 89, 80, 118, 84, 86, 93, 80, 97, 70, 93, SignedBytes.MAX_POWER_OF_TWO, 91, 92, 85, Ascii.DC2, 91, 92, 86, 87, 74, Ascii.DC2, 84, 91, 94, 87, Ascii.DC2, 84, 83, 91, 94, 87, 86};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0G(File file, boolean z, File[] fileArr, Map<String, C2969Ls> map) {
        if (fileArr == null || fileArr.length == 0) {
            if (z) {
                return;
            }
            file.delete();
            return;
        }
        for (File file2 : fileArr) {
            if (A0C[2].charAt(26) != '8') {
                String[] strArr = A0C;
                strArr[6] = "8aOt5QXsfRNGpIpRxoAxSAZDoaRpec1S";
                strArr[7] = "wFGX3oecQoVuPclALoyOBFGO19d1hLj7";
                String name = file2.getName();
                if (z && name.indexOf(46) == -1) {
                    A0G(file2, false, file2.listFiles(), map);
                } else if (z) {
                    boolean zA0A = M6.A0A(name);
                    if (A0C[0].length() != 2) {
                        String[] strArr2 = A0C;
                        strArr2[3] = "SjNVVRrUmgTFjXqPeyNmbh";
                        strArr2[4] = "SAWP83LvD";
                        if (!zA0A && !name.endsWith(A04(0, 4, 107))) {
                            long j = -1;
                            long j2 = -9223372036854775807L;
                            C2969Ls c2969LsRemove = map != null ? map.remove(name) : null;
                            if (c2969LsRemove != null) {
                                j = c2969LsRemove.A01;
                                j2 = c2969LsRemove.A00;
                            }
                            C3860iq c3860iqA01 = C3860iq.A01(file2, j, j2, this.A06);
                            if (c3860iqA01 != null) {
                                A0C(c3860iqA01);
                            } else {
                                file2.delete();
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized NavigableSet<C2974Lx> A0I(String str) {
        M4 m4A0C;
        C3M.A08(!this.A03);
        m4A0C = this.A06.A0C(str);
        return (m4A0C == null || m4A0C.A09()) ? new TreeSet() : new TreeSet((Collection) m4A0C.A06());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized long A73(String str, long j, long j2) {
        long j3;
        long j4 = j;
        synchronized (this) {
            long j5 = j2 == -1 ? Long.MAX_VALUE : j4 + j2;
            if (j5 < 0) {
                j5 = Long.MAX_VALUE;
            }
            j3 = 0;
            while (j4 < j5) {
                long jA74 = A74(str, j4, j5 - j4);
                if (jA74 > 0) {
                    j3 += jA74;
                } else {
                    jA74 = -jA74;
                }
                j4 += jA74;
            }
        }
        return j3;
    }

    static {
        A07();
        A0D = new HashSet<>();
    }

    @Deprecated
    public C3861ir(File file, InterfaceC3866iw interfaceC3866iw) {
        this(file, interfaceC3866iw, (byte[]) null, false);
    }

    public C3861ir(File file, InterfaceC3866iw interfaceC3866iw, InterfaceC25384m interfaceC25384m, byte[] bArr, boolean z, boolean z2) {
        C2970Lt c2970Lt;
        M6 m6 = new M6(interfaceC25384m, file, bArr, z, z2);
        if (interfaceC25384m != null && !z2) {
            c2970Lt = new C2970Lt(interfaceC25384m);
        } else {
            c2970Lt = null;
        }
        this(file, interfaceC3866iw, m6, c2970Lt);
    }

    public C3861ir(File file, InterfaceC3866iw interfaceC3866iw, M6 m6, C2970Lt c2970Lt) {
        if (A0H(file)) {
            this.A07 = file;
            this.A04 = interfaceC3866iw;
            this.A06 = m6;
            this.A05 = c2970Lt;
            this.A08 = new HashMap<>();
            this.A09 = new Random();
            this.A0A = interfaceC3866iw.AHz();
            this.A01 = -1L;
            ConditionVariable conditionVariable = new ConditionVariable();
            new MD(this, A04(50, 25, 28), conditionVariable).start();
            conditionVariable.block();
            return;
        }
        throw new IllegalStateException(A04(4, 46, 9) + file);
    }

    @Deprecated
    public C3861ir(File file, InterfaceC3866iw interfaceC3866iw, byte[] bArr, boolean z) {
        this(file, interfaceC3866iw, null, bArr, z, true);
    }

    public static long A00(File file) throws IOException {
        long jNextLong = new SecureRandom().nextLong();
        long jAbs = jNextLong == Long.MIN_VALUE ? 0L : Math.abs(jNextLong);
        File file2 = new File(file, Long.toString(jAbs, 16) + A04(0, 4, 107));
        if (file2.createNewFile()) {
            return jAbs;
        }
        throw new IOException(A04(75, 27, 78) + file2);
    }

    public static long A01(String str) {
        return Long.parseLong(str.substring(0, str.indexOf(46)), 16);
    }

    public static long A02(File[] fileArr) {
        for (File file : fileArr) {
            String fileName = file.getName();
            if (fileName.endsWith(A04(0, 4, 107))) {
                try {
                    return A01(fileName);
                } catch (NumberFormatException unused) {
                    AnonymousClass44.A05(A04(297, 11, 30), A04(277, 20, 94) + file);
                    file.delete();
                }
            }
        }
        return -1L;
    }

    private C3860iq A03(String str, long j, long j2) {
        C3860iq c3860iqA04;
        M4 m4A0C = this.A06.A0C(str);
        if (m4A0C == null) {
            return C3860iq.A04(str, j, j2);
        }
        while (true) {
            c3860iqA04 = m4A0C.A04(j, j2);
            if (!c3860iqA04.A05 || c3860iqA04.A03.length() == c3860iqA04.A01) {
                break;
            }
            A06();
        }
        return c3860iqA04;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A05() {
        if (!this.A07.exists()) {
            try {
                A0F(this.A07);
            } catch (C2961Lk e) {
                this.A02 = e;
                return;
            }
        }
        File file = this.A07;
        String[] strArr = A0C;
        if (strArr[6].charAt(20) == strArr[7].charAt(20)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0C;
        strArr2[1] = "a7bsaZYeTJGewaTpvlEBtyxkDQTMEU8W";
        strArr2[5] = "kn4PmWwOChlyCy8qyQNRjkcz1fm49U24";
        File[] fileArrListFiles = file.listFiles();
        String strA04 = A04(297, 11, 30);
        if (fileArrListFiles == null) {
            String str = A04(200, 38, 70) + this.A07;
            AnonymousClass44.A05(strA04, str);
            this.A02 = new C2961Lk(str);
            return;
        }
        this.A01 = A02(fileArrListFiles);
        if (this.A01 == -1) {
            try {
                this.A01 = A00(this.A07);
            } catch (IOException e2) {
                String str2 = A04(102, 28, 114) + this.A07;
                AnonymousClass44.A08(strA04, str2, e2);
                this.A02 = new C2961Lk(str2, e2);
                return;
            }
        }
        try {
            this.A06.A0J(this.A01);
            if (this.A05 != null) {
                this.A05.A06(this.A01);
                Map<String, C2969Ls> mapA05 = this.A05.A05();
                A0G(this.A07, true, fileArrListFiles, mapA05);
                this.A05.A09(mapA05.keySet());
            } else {
                A0G(this.A07, true, fileArrListFiles, null);
            }
            this.A06.A0H();
            try {
                this.A06.A0I();
            } catch (IOException e3) {
                AnonymousClass44.A08(strA04, A04(308, 25, 25), e3);
            }
        } catch (IOException e4) {
            String str3 = A04(164, 36, 29) + this.A07;
            AnonymousClass44.A08(strA04, str3, e4);
            this.A02 = new C2961Lk(str3, e4);
        }
    }

    private void A06() {
        ArrayList arrayList = new ArrayList();
        Iterator<M4> it = this.A06.A0G().iterator();
        while (it.hasNext()) {
            for (C3860iq c3860iq : it.next().A06()) {
                if (c3860iq.A03.length() != c3860iq.A01) {
                    arrayList.add(c3860iq);
                }
            }
        }
        int i = 0;
        while (true) {
            int size = arrayList.size();
            String[] strArr = A0C;
            String str = strArr[1];
            String str2 = strArr[5];
            int i2 = str.charAt(29);
            if (i2 != str2.charAt(29)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0C;
            strArr2[1] = "aqjjwslhzF6rAKukFAflKhlVTVCMUUBi";
            strArr2[5] = "oi6ATHfePUfqMvf6S7GQLdSJgMPLAUWw";
            if (i < size) {
                A0A((C2974Lx) arrayList.get(i));
                i++;
            } else {
                return;
            }
        }
    }

    private final synchronized void A08() throws C2961Lk {
        if (this.A02 != null) {
            throw this.A02;
        }
    }

    private void A09(C2974Lx c2974Lx) {
        ArrayList<InterfaceC2963Lm> arrayList = this.A08.get(c2974Lx.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AFK(this, c2974Lx);
            }
        }
        this.A04.AFK(this, c2974Lx);
    }

    private void A0A(C2974Lx c2974Lx) {
        M4 m4A0C = this.A06.A0C(c2974Lx.A04);
        if (m4A0C == null || !m4A0C.A0D(c2974Lx)) {
            return;
        }
        this.A00 -= c2974Lx.A01;
        if (this.A05 != null) {
            String name = c2974Lx.A03.getName();
            try {
                this.A05.A07(name);
            } catch (IOException unused) {
                AnonymousClass44.A07(A04(297, 11, 30), A04(238, 39, 93) + name);
            }
        }
        this.A06.A0K(m4A0C.A02);
        A09(c2974Lx);
    }

    private void A0C(C3860iq c3860iq) {
        this.A06.A0D(c3860iq.A04).A08(c3860iq);
        this.A00 += c3860iq.A01;
        A0D(c3860iq);
    }

    private void A0D(C3860iq c3860iq) {
        ArrayList<InterfaceC2963Lm> arrayList = this.A08.get(c3860iq.A04);
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                InterfaceC2963Lm interfaceC2963Lm = arrayList.get(size);
                int i = A0C[0].length();
                if (i == 2) {
                    throw new RuntimeException();
                }
                A0C[0] = "Z81vyiSZneiyPRnyPjjjzGlAG4UB";
                interfaceC2963Lm.AFJ(this, c3860iq);
            }
        }
        this.A04.AFJ(this, c3860iq);
    }

    private void A0E(C3860iq c3860iq, C2974Lx c2974Lx) {
        ArrayList<InterfaceC2963Lm> arrayList = this.A08.get(c3860iq.A04);
        if (arrayList != null) {
            for (int i = arrayList.size() - 1; i >= 0; i--) {
                arrayList.get(i).AFL(this, c3860iq, c2974Lx);
            }
        }
        this.A04.AFL(this, c3860iq, c2974Lx);
    }

    public static void A0F(File file) throws C2961Lk {
        if (file.mkdirs() || file.isDirectory()) {
            return;
        }
        String str = A04(130, 34, 1) + file;
        String message = A04(297, 11, 30);
        AnonymousClass44.A05(message, str);
        throw new C2961Lk(str);
    }

    public static synchronized boolean A0H(File file) {
        return A0D.add(file.getAbsoluteFile());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized void A46(String str, M9 m9) throws C2961Lk {
        C3M.A08(!this.A03);
        A08();
        this.A06.A0L(str, m9);
        try {
            this.A06.A0I();
        } catch (IOException e) {
            throw new C2961Lk(e);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized void A4x(File file, long j) throws C2961Lk {
        C3M.A08(!this.A03);
        if (file.exists()) {
            if (j == 0) {
                file.delete();
                return;
            }
            C3860iq c3860iq = (C3860iq) C3M.A01(C3860iq.A02(file, j, this.A06));
            M4 m4 = (M4) C3M.A01(this.A06.A0C(c3860iq.A04));
            C3M.A08(m4.A0B(c3860iq.A02, c3860iq.A01));
            long jA00 = M7.A00(m4.A03());
            if (jA00 != -1) {
                C3M.A08(c3860iq.A02 + c3860iq.A01 <= jA00);
            }
            if (this.A05 != null) {
                try {
                    this.A05.A08(file.getName(), c3860iq.A01, c3860iq.A00);
                    A0C(c3860iq);
                    try {
                        this.A06.A0I();
                        notifyAll();
                        return;
                    } catch (IOException e) {
                        throw new C2961Lk(e);
                    }
                } catch (IOException e2) {
                    throw new C2961Lk(e2);
                }
            }
            A0C(c3860iq);
            this.A06.A0I();
            notifyAll();
            return;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized long A72() {
        C3M.A08(!this.A03);
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    @MetaExoPlayerCustomization
    public final synchronized long A74(String str, long j, long j2) {
        M4 cachedContent;
        C3M.A08(!this.A03);
        if (j2 == -1) {
            j2 = Long.MAX_VALUE;
        }
        cachedContent = this.A06.A0C(str);
        return cachedContent != null ? cachedContent.A02(j, j2) : -j2;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized M8 A7K(String str) {
        C3M.A08(!this.A03);
        return this.A06.A0E(str);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized void AGw(C2974Lx c2974Lx) {
        C3M.A08(!this.A03);
        M4 m4 = (M4) C3M.A01(this.A06.A0C(c2974Lx.A04));
        m4.A07(c2974Lx.A02);
        this.A06.A0K(m4.A02);
        notifyAll();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized void AHk(String str) {
        C3M.A08(!this.A03);
        Iterator<C2974Lx> it = A0I(str).iterator();
        while (it.hasNext()) {
            A0A(it.next());
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized void AHl(C2974Lx c2974Lx) {
        C3M.A08(!this.A03);
        A0A(c2974Lx);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized File AJN(String str, long lastTouchTimestamp, long j) throws C2961Lk {
        M4 m4A0C;
        File file;
        C3M.A08(!this.A03);
        A08();
        m4A0C = this.A06.A0C(str);
        C3M.A01(m4A0C);
        C3M.A08(m4A0C.A0B(lastTouchTimestamp, j));
        if (!this.A07.exists()) {
            A0F(this.A07);
            A06();
        }
        this.A04.AFM(this, str, lastTouchTimestamp, j);
        file = new File(this.A07, Integer.toString(this.A09.nextInt(10)));
        if (!file.exists()) {
            A0F(file);
        }
        return C3860iq.A05(file, m4A0C.A01, lastTouchTimestamp, System.currentTimeMillis());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized C2974Lx AJP(String str, long j, long j2, EnumC2962Ll enumC2962Ll) throws InterruptedException, C2961Lk {
        C2974Lx span;
        C3M.A08(!this.A03);
        A08();
        while (true) {
            span = AJQ(str, j, j2, enumC2962Ll);
            if (span == null) {
                wait();
            }
        }
        return span;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2964Ln
    public final synchronized C3860iq AJQ(String str, long j, long j2, EnumC2962Ll enumC2962Ll) throws C2961Lk {
        C3M.A08(!this.A03);
        A08();
        C3860iq c3860iqA03 = A03(str, j, j2);
        if (c3860iqA03.A05) {
            C3860iq span = this.A06.A0C(str).A05(c3860iqA03, c3860iqA03.A00, false);
            A0E(c3860iqA03, span);
            return span;
        }
        if (this.A06.A0D(str).A0C(j, c3860iqA03.A01)) {
            return c3860iqA03;
        }
        return null;
    }
}
