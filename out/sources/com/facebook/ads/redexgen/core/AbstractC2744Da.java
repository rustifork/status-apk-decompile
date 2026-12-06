package com.facebook.ads.redexgen.core;

import android.util.AttributeSet;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Da, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC2744Da extends RelativeLayout implements InterfaceC3554dc {
    public E1 A00;

    public AbstractC2744Da(C3537dL c3537dL) {
        super(c3537dL);
    }

    public AbstractC2744Da(C3537dL c3537dL, AttributeSet attributeSet, int i) {
        super(c3537dL, attributeSet, i);
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(-1, -1);
        setLayoutParams(params);
    }

    public void A07() {
    }

    public void A08() {
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3554dc
    public final void AAm(E1 e1) {
        this.A00 = e1;
        A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC3554dc
    public final void AJk(E1 e1) {
        A08();
        this.A00 = null;
    }

    public E1 getVideoView() {
        return this.A00;
    }
}
