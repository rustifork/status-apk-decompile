package com.ironsource.adqualitysdk.sdk.i;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.ironsource.adqualitysdk.sdk.StringFog;

/* JADX INFO: renamed from: com.ironsource.adqualitysdk.sdk.i.ث, reason: contains not printable characters */
/* JADX INFO: loaded from: classes13.dex */
public final class C0650 extends FullScreenContentCallback implements InterfaceC0685 {

    /* JADX INFO: renamed from: ｋ, reason: contains not printable characters */
    public final /* synthetic */ C0642 f1757;

    /* JADX INFO: renamed from: ﾇ, reason: contains not printable characters */
    public final C0765 f1758;

    /* JADX INFO: renamed from: ﾒ, reason: contains not printable characters */
    public final FullScreenContentCallback f1759;

    public C0650(C0642 c0642, FullScreenContentCallback fullScreenContentCallback, C0765 c0765) {
        this.f1757 = c0642;
        this.f1759 = fullScreenContentCallback;
        this.f1758 = c0765;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdClicked() {
        this.f1757.m10932(this, this.f1758, StringFog.decrypt("It11i87qAEwBxlqI8/0XRxDreIvx6xNKD4Z2idztMUUNy3KC+Q==\n", "ZKgZ552Jcik=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f1759;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdClicked();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdDismissedFullScreenContent() {
        this.f1757.m10932(this, this.f1758, StringFog.decrypt("W1/WjiZqp4p4RPmNG32wgWlp244Za7SMdgTVjDRtkYZuR9ORBmyxqWhG1rEWe7CKc2nVjAFsu5s=\n", "HSq64nUJ1e8=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f1759;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdDismissedFullScreenContent();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdFailedToShowFullScreenContent(AdError adError) {
        this.f1757.m10932(this, this.f1758, StringFog.decrypt("LnKh8wnq2y0NaY7wNP3MJhxErPM268grAymi8Rvt7ykBa6j7Dub6IAdwi+o25forGmKo8RnmxzwN\nabk=\n", "aAfNn1qJqUg=\n"), adError);
        FullScreenContentCallback fullScreenContentCallback = this.f1759;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdFailedToShowFullScreenContent(adError);
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdImpression() {
        this.f1757.m10932(this, this.f1758, StringFog.decrypt("gdswz87Ux62iwB/M88PQprPtPc/x1dSrrIAzzdzT/KW33DnQ7t7apg==\n", "x65co523tcg=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f1759;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdImpression();
        }
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void onAdShowedFullScreenContent() {
        this.f1757.m10932(this, this.f1758, StringFog.decrypt("bCS3SSZx4JVPP5hKG2b3nl4SukkZcPOTQX+0SzR2wZhFJr5BM2f+nHkyqUAQfNGfRCW+SwE=\n", "KlHbJXUSkvA=\n"), new Object[0]);
        FullScreenContentCallback fullScreenContentCallback = this.f1759;
        if (fullScreenContentCallback != null) {
            fullScreenContentCallback.onAdShowedFullScreenContent();
        }
    }

    @Override // com.ironsource.adqualitysdk.sdk.i.InterfaceC0685
    /* JADX INFO: renamed from: ﾒ */
    public final Object mo10773() {
        return this.f1759;
    }
}
