package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.google.common.base.Ascii;
import io.bidmachine.displays.NativePlacementBuilder;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.hD, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3771hD implements InterfaceC3020Ns {
    public static byte[] A06;
    public final InterfaceC3002Na A00;
    public final HandlerC3009Nh A01;
    public final C3537dL A02;
    public final Handler A03;
    public final String A04;
    public final InterfaceC3014Nm A05;

    static {
        A02();
    }

    public static String A01(int i, int i2, int i3) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i, i + i2);
        for (int i4 = 0; i4 < bArrCopyOfRange.length; i4++) {
            bArrCopyOfRange[i4] = (byte) ((bArrCopyOfRange[i4] - i3) - 70);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A06 = new byte[]{-104, -85, -92, -102, -94, -101, -75, -101, -82, -86, -88, -105, -87, -75, -95, -101, -81, -25, -20, -14, -3, -29, -16, -16, -19, -16, -3, -31, -19, -30, -29, -3, -23, -29, -9, -6, -5, -7, 6, -24, -21, 6, -16, -21, 6, -14, -20, 0, Ascii.NAK, Ascii.SYN, Ascii.DC4, 33, 7, Ascii.DC4, Ascii.DC4, 17, Ascii.DC4, 33, Ascii.SI, 7, Ascii.NAK, Ascii.NAK, 3, 9, 7, 33, Ascii.CR, 7, Ascii.ESC};
    }

    public abstract void A08();

    public abstract void A09();

    public abstract void A0D(boolean z);

    public AbstractC3771hD(C3537dL c3537dL, String str, InterfaceC3015Nn interfaceC3015Nn) {
        this.A02 = c3537dL;
        this.A04 = str;
        DynamicLoaderFactory.makeLoader(this.A02).getInitApi().onAdLoadInvoked(this.A02);
        this.A00 = new C3774hG(c3537dL, this);
        this.A01 = new HandlerC3009Nh(c3537dL, this);
        this.A03 = new Handler(Looper.getMainLooper());
        this.A05 = interfaceC3015Nn.A5K(this.A00, this, this.A01);
    }

    public final InterfaceC3002Na A03() {
        return this.A00;
    }

    public final String A04() {
        return this.A04;
    }

    public final void A05() {
        if (this.A01.A01) {
            this.A02.A0F().AHG();
            A06();
        } else {
            this.A02.A0F().AH8();
            this.A01.A02 = true;
            this.A01.A0E(UA.A02.get());
        }
    }

    public final void A06() {
        this.A02.A0F().AHM();
        if (!this.A01.A0F(this.A05.A8H(), this.A05.A5J(this.A04))) {
            A09();
            this.A02.A0F().AHE();
        }
    }

    public final void A07() {
        if (!U7.A0u(this.A02)) {
            return;
        }
        XJ.A00(new C3772hE(this));
    }

    public final void A0A(int i) {
        this.A01.A0D(this.A02, i);
    }

    public final void A0B(int i, AdErrorType adErrorType, String str) {
        Bundle bundle = new Bundle();
        String strA01 = A01(48, 21, NativePlacementBuilder.ICON_ASSET_ID);
        if (str != null) {
            bundle.putString(strA01, str);
        } else {
            bundle.putString(strA01, adErrorType.getDefaultErrorMessage());
        }
        bundle.putInt(A01(17, 18, 88), adErrorType.getErrorCode());
        AED(i, this.A04, bundle);
    }

    public final void A0C(Message message) {
        this.A05.A9b(message);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3020Ns
    public final void AED(int i, String str, Bundle bundle) {
        Message messageObtain = Message.obtain((Handler) null, i);
        messageObtain.getData().putString(A01(35, 13, 97), str);
        if (bundle != null) {
            messageObtain.getData().putBundle(A01(0, 17, 16), bundle);
        }
        Runnable callbackApiRunnable = new C3773hF(this, messageObtain);
        this.A03.post(callbackApiRunnable);
    }
}
