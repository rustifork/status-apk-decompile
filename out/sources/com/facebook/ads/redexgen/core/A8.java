package com.facebook.ads.redexgen.core;

import android.view.View;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class A8 implements SharedViewpointManager {
    public static boolean A07;
    public static byte[] A08;
    public static String[] A09 = {"BoSaZzMMCoBoab6kFzr2tWGVTni5", "Vk9jbaVPkS6rtGXBWv67wEIKcLe3GnXQ", "GJsVZyBqNYZRU43kGmqANe", "Uv9MZIJr", "GbPwVrzkFOEMxWNTB1P9oG5CUgrItJXy", "gWutc4DO", "1FOrRj10jdO8", "rnakDij4LZYpzXru71B"};
    public InterfaceC4267q2 A00;
    public InterfaceC4256pp A01;
    public C4243pb A02;
    public final InterfaceC4257pq A04;
    public final ViewpointQeConfig A05;
    public final LinkedHashMap<Integer, Runnable> A06 = new LinkedHashMap<>();
    public final InterfaceC4256pp A03 = new A9(this);

    public static String A02(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 106);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A08 = new byte[]{-28};
    }

    static {
        A04();
        A07 = false;
    }

    public A8(ViewpointQeConfig viewpointQeConfig, InterfaceC4267q2 interfaceC4267q2, InterfaceC4257pq interfaceC4257pq) {
        this.A05 = viewpointQeConfig;
        this.A00 = interfaceC4267q2;
        this.A04 = interfaceC4257pq;
    }

    public static A8 A01() {
        return new A8(new ViewpointQeConfig(), new AC(), null);
    }

    private void A05(AbstractC4259ps abstractC4259ps, InterfaceC4264px interfaceC4264px, A6 a6) {
        this.A02 = C4243pb.A00(this.A05, abstractC4259ps, interfaceC4264px, a6);
        if (0 != 0) {
            this.A02.A01(null);
        }
        this.A02.A02(this.A03);
        String[] strArr = A09;
        if (strArr[4].charAt(11) == strArr[1].charAt(11)) {
            throw new RuntimeException();
        }
        A09[7] = "2MhPhimmgHBptxasGUILH2";
    }

    private void A06(DspViewableNode dspViewableNode, C4265q0 c4265q0) {
        C4243pb c4243pb = this.A02;
        if (c4243pb != null && dspViewableNode != null) {
            if (this.A05.A00 && c4265q0 != null) {
                c4243pb.A04(dspViewableNode, c4265q0);
            } else {
                c4243pb.A03(dspViewableNode);
            }
        }
    }

    private void A07(DspViewableNode dspViewableNode, C4265q0 c4265q0, C4261pu c4261pu) {
        C4243pb c4243pb = this.A02;
        if (c4243pb != null && dspViewableNode != null && c4261pu != null) {
            if (this.A05.A00 && c4265q0 != null) {
                c4261pu.A02 = dspViewableNode.hashCode() + A02(0, 1, 27) + c4261pu.A08 + c4265q0;
                c4243pb.A05(dspViewableNode, c4265q0, c4261pu);
            } else {
                c4243pb.A06(dspViewableNode, c4261pu);
            }
        }
    }

    public final void A08(View view) {
        A06(view != null ? ViewpointViewNode.A00(view) : null, null);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.pu != com.instagram.common.viewpoint.core.ViewpointData<?, ?> */
    public final void A09(View view, C4261pu<?, ?> c4261pu) {
        A07(view != null ? ViewpointViewNode.A00(view) : null, null, c4261pu);
    }

    public final void A0A(AbstractC4259ps abstractC4259ps, View view) {
        if (abstractC4259ps != null && view != null) {
            A05(abstractC4259ps, new AA(view, this.A00), new C1H(null));
        }
    }
}
