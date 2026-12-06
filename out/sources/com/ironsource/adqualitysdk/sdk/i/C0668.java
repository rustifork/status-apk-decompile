package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.پ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0668 extends AdListener implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f1780;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f1781;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final AdListener f1782;

    public C0668(C0642 c0642, AdListener adListener, C0765 c0765) {
        this.f1780 = c0642;
        this.f1782 = adListener;
        this.f1781 = c0765;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdClosed() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("YYmyhWNkEHtFn9CDflERVkyCjYl0\n", "IO3+7BAQdRU=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdClosed();
        }
    }

    public final void onAdFailedToLoad(int i) {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("jV01BEBkP16pS1cCXVE+dq1QFQhXRDV8o1gd\n", "zDl5bTMQWjA=\n"), Integer.valueOf(i));
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdFailedToLoad(i);
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdImpression() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("BHCPKCzN5uAgZu0uMfjnxyhksSQsyurhKw==\n", "RRTDQV+5g44=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdImpression();
        }
    }

    public final void onAdLeftApplication() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("PsN1KHMcYoQa1RcubiljphrBTQBwGGuDHMZNKG8G\n", "f6c5QQBoB+o=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdLeftApplication();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdLoaded() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("L+JjDgrkpiwL9AEIF9GnDgHnSwId\n", "boYvZ3mQw0I=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdLoaded();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdOpened() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("kV5eAndlZa21SDwEalBkjKBffA5g\n", "0DoSawQRAMM=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdOpened();
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdSwipeGestureClicked() {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("SRt7cxSRgg5tDRl1CaSDM38WR38ggJQUfQ1SWQuMhAttGw==\n", "CH83Gmfl52A=\n"), new Object[0]);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdSwipeGestureClicked();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this.f1782;
    }

    @Override // com.google.android.gms.ads.AdListener
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        this.f1780.m10932(this, this.f1781, StringFog.decrypt("1+2hl6iEqWrz+8ORtbGoQvfggZu/pKNI+eiJqbKEpEXyzJ+MtII=\n", "lont/tvwzAQ=\n"), loadAdError);
        AdListener adListener = this.f1782;
        if (adListener != null) {
            adListener.onAdFailedToLoad(loadAdError);
        }
    }
}
