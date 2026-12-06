package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.exoplayer.offline.DownloadRequest;
import com.google.common.base.Ascii;
import java.io.File;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3596eJ {
    public static InterfaceC25384m A06;
    public static BT A07;
    public static InterfaceC2964Ln A08;
    public static C3596eJ A09;
    public static File A0A;
    public static byte[] A0B;
    public static String[] A0C = {"4y", "AwMrvrZaA3qCUMe4DaWf", "nMell2jjCxhf1iVkS1T4", "JoDZxKxhXC6KTCYPanywHJvOgx3oSz2Q", "c4TvbpAtmy9oRzm3BRhbekxSipSfphPN", "JNxty2uNXQJQugnl9tUmEGg4l4lnFcO6", "Bo5IZ2fGdsUyi7NqIQl4cfXztCU0TldF", "nOSbM9ZPEjvtyh7HAXbSWFPDuf7zpKmZ"};
    public boolean A00;
    public final C3511cu A04;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final SparseArray<C3594eH> A02 = new SparseArray<>();
    public final Runnable A05 = new RunnableC3593eG(this);
    public final BS A03 = new CN(this);

    public static String A08(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0B, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 5);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0D() {
        A0B = new byte[]{Ascii.VT, 6, Ascii.VT, 73, 82, 95, 78, 88, 116, 79, 68, 92, 69, 71, 68, 74, 79, 78, 79, 17, 55, 58, 55, 103, 114, 101, 116, 114, 121, 99, 118, 112, 114, 55, 115, 120, 96, 121, 123, 120, 118, 115, 114, 115, 45, 123, 118, 123, 40, 47, 58, 47, 62, 97, 35, 65, 122, 119, 102, 112, 57, 35, 33, 99, 120, 117, 100, 114, 33, 4, 4, 4, 4, 9, 91, 76, 88, 92, 76, 90, 93, 96, 77, 19, Ascii.EM, 50, 42, 51, 49, 50, 60, 57, 56, 57, 115, 125, Ascii.SO, 41, 60, 41, 56, 103, 125, 62, 9, 9, Ascii.DC4, 9, 85, 91, 40, Ascii.SI, Ascii.SUB, Ascii.SI, Ascii.RS, 65, 91, 110, 91, 73, 81, 126, 123, 113, 104, 50, 123, 112, 104, 113, 115, 112, 126, 123, 108, 37, 32, 55, 84, 86, 84, 95, 82};
    }

    static {
        A0D();
    }

    public C3596eJ(C3511cu c3511cu, BT bt) {
        this.A04 = c3511cu;
        if (bt != null) {
            A07 = bt;
            bt.A0F(this.A03);
        }
        A03().A0E();
    }

    public static synchronized InterfaceC25384m A01(Context context) {
        if (A06 == null) {
            A06 = new C4152no(context);
        }
        return A06;
    }

    private C26529j A02() {
        return new C26529j().A01(A08(135, 3, 65)).A00(null);
    }

    private synchronized BT A03() {
        A0E();
        return A07;
    }

    public static synchronized InterfaceC2964Ln A04(Context context) {
        if (A08 == null) {
            A08 = new C3861ir(new File(A07(context), A08(121, 14, 26)), new C7R(U7.A0T(context)));
        }
        return A08;
    }

    public static C3867ix A05(C4148nk c4148nk, InterfaceC2964Ln interfaceC2964Ln) {
        return new C3867ix().A06(interfaceC2964Ln).A05(c4148nk).A04(new C4142ne()).A03(2);
    }

    public static synchronized C3596eJ A06(C3511cu c3511cu) {
        if (A09 == null) {
            A09 = new C3596eJ(c3511cu, null);
        }
        return A09;
    }

    public static synchronized File A07(Context context) {
        if (A0A == null) {
            A0A = context.getCacheDir();
            if (A0A == null) {
                A0A = context.getFilesDir();
            }
        }
        return A0A;
    }

    public static String A09(C3511cu c3511cu, Uri uri) {
        try {
            if (!U7.A1r(c3511cu)) {
                return null;
            }
            return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), null, uri.getFragment()).toString();
        } catch (URISyntaxException e) {
            c3511cu.A08().AAy(A08(138, 5, 50), AbstractC3150Sv.A0u, new C3151Sw(e));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A() {
        for (B8 b8 : A03().A0D()) {
            int requestId = b8.A07.A02.hashCode();
            C3594eH c3594eH = this.A02.get(requestId);
            boolean z = b8.A02 == 2 && b8.A01() > 0;
            String str = A08(69, 15, 44) + requestId + A08(20, 25, 18) + b8.A00() + A08(0, 20, 46) + b8.A01() + A08(45, 9, 94) + b8.A02;
            if (c3594eH != null) {
                int state = b8.A02;
                if (state != 3 && !z && b8.A00() < 100.0f) {
                    long jA01 = b8.A01();
                    String[] strArr = A0C;
                    if (strArr[7].charAt(29) == strArr[4].charAt(29)) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0C;
                    strArr2[3] = "Dot6Q3Penl8IgXRyTYIqC6CBr4bXo7x7";
                    strArr2[6] = "9ocSvY8ybipVJ0ZgVUYrz9Eev0RZQ1px";
                    if (jA01 <= c3594eH.A00) {
                        if (state == 4 || state == 1) {
                            String str2 = A08(103, 14, 126) + state;
                            c3594eH.A01.ADD(new Throwable(String.valueOf(b8.A01)));
                            this.A02.remove(requestId);
                        }
                    }
                } else {
                    String str3 = A08(84, 19, 88) + state + A08(54, 8, 6) + b8.A01();
                    c3594eH.A01.AD5(c3594eH.A02);
                    this.A02.remove(requestId);
                }
            }
            String str4 = A08(117, 4, 63) + requestId + A08(62, 7, 4) + b8.A01();
        }
    }

    private void A0B() {
        if (!this.A00) {
            this.A00 = true;
            this.A01.post(this.A05);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0C() {
        this.A01.removeCallbacks(this.A05);
        this.A00 = false;
    }

    private synchronized void A0E() {
        if (A07 == null) {
            A07 = new BT(this.A04, A01(this.A04), A04(this.A04), A0H(this.A04), Executors.newFixedThreadPool(6));
            A07.A0F(this.A03);
        }
    }

    public final InterfaceC25484w A0H(Context context) {
        return A05(new C4148nk(context, (C5H) null, A02()), A04(context));
    }

    public final void A0I(Uri uri, InterfaceC3595eI interfaceC3595eI, long j) {
        String cacheKey = A09(this.A04, uri);
        if (cacheKey == null) {
            cacheKey = uri.toString();
        }
        boolean zA0J = A0J(cacheKey);
        DownloadRequest downloadRequestA05 = new BW(uri.toString(), uri).A00(cacheKey).A05();
        A03().A0G(downloadRequestA05);
        this.A02.put(downloadRequestA05.A02.hashCode(), new C3594eH(interfaceC3595eI, j, zA0J, null));
        A0B();
    }

    public final boolean A0J(String str) {
        return A04(this.A04).A74(str, 0L, 1L) > 0;
    }
}
