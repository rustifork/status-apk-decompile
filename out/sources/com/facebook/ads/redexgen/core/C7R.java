package com.facebook.ads.redexgen.core;

import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.Comparator;
import java.util.TreeSet;
import kotlin.io.encoding.Base64;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
@MetaExoPlayerCustomization("Exo version is final but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
public final class C7R implements InterfaceC3866iw {
    public static byte[] A03;
    public static String[] A04 = {"jtWHdC1JS00IQCACyTEvOJEMPrvoo3Ob", "eCCt1HwS4IToKXyi1WzLFL1R4PlgsDM4", "yXgy4dLxj37Ni2Ba12KifyhgeRBIXCXp", "5p7nRT0g4n3u8StY", "28aCkGMBHBRgMUJ0i4knnGO", "XAmyqmpuCXa4X38XkweYk7F1knbiAlXr", "krkFdswQPRExlipS29WIEjh8hbH7SBjj", "jb"};

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public long A00;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final long A01;

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public final TreeSet<C2974Lx> A02 = new TreeSet<>(new Comparator() { // from class: com.facebook.ads.redexgen.X.MB
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return C7R.A00((C2974Lx) obj, (C2974Lx) obj2);
        }
    });

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] ^ i3) ^ 28);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A03 = new byte[]{46, Base64.padSymbol, 34, 40, 63, 8, 42, 40, 35, 46};
    }

    static {
        A02();
    }

    public C7R(long j) {
        this.A01 = j;
    }

    @MetaExoPlayerCustomization("Exo version is private but in Meta code HeroLeastRecentlyUsedCacheEvictor extends this")
    public static int A00(C2974Lx c2974Lx, C2974Lx c2974Lx2) {
        if (c2974Lx.A00 - c2974Lx2.A00 == 0) {
            return c2974Lx.compareTo(c2974Lx2);
        }
        return c2974Lx.A00 < c2974Lx2.A00 ? -1 : 1;
    }

    private void A03(InterfaceC2964Ln interfaceC2964Ln, long j) {
        C4S.A02(A01(0, 10, 87));
        while (this.A00 + j > this.A01 && !this.A02.isEmpty()) {
            C2974Lx c2974LxFirst = this.A02.first();
            if (A04[1].charAt(10) != 'T') {
                throw new RuntimeException();
            }
            A04[4] = "DjrmhsDHxGC2SVigK1e7Rl2";
            interfaceC2964Ln.AHl(c2974LxFirst);
        }
        C4S.A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2963Lm
    public final void AFJ(InterfaceC2964Ln interfaceC2964Ln, C2974Lx c2974Lx) {
        this.A02.add(c2974Lx);
        this.A00 += c2974Lx.A01;
        A03(interfaceC2964Ln, 0L);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2963Lm
    public final void AFK(InterfaceC2964Ln interfaceC2964Ln, C2974Lx c2974Lx) {
        this.A02.remove(c2974Lx);
        this.A00 -= c2974Lx.A01;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC2963Lm
    public final void AFL(InterfaceC2964Ln interfaceC2964Ln, C2974Lx c2974Lx, C2974Lx c2974Lx2) {
        AFK(interfaceC2964Ln, c2974Lx);
        AFJ(interfaceC2964Ln, c2974Lx2);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3866iw
    public final void AFM(InterfaceC2964Ln interfaceC2964Ln, String str, long j, long j2) {
        if (j2 != -1) {
            A03(interfaceC2964Ln, j2);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3866iw
    public final boolean AHz() {
        return true;
    }
}
