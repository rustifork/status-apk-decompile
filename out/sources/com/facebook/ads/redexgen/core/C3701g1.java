package com.facebook.ads.redexgen.core;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3701g1 extends AbstractC3033Oh {
    public final AbstractC3033Oh A00 = new C3702g2(this);
    public final C25846g A01;

    public C3701g1(C25846g c25846g) {
        this.A01 = c25846g;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3033Oh
    public final void A07(View view, AccessibilityEvent accessibilityEvent) {
        super.A07(view, accessibilityEvent);
        accessibilityEvent.setClassName(C25846g.class.getName());
        if ((view instanceof C25846g) && !A0B()) {
            C25846g c25846g = (C25846g) view;
            if (c25846g.getLayoutManager() != null) {
                c25846g.getLayoutManager().A1v(accessibilityEvent);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3033Oh
    public final void A08(View view, PS ps) {
        super.A08(view, ps);
        ps.A0O(C25846g.class.getName());
        if (!A0B() && this.A01.getLayoutManager() != null) {
            this.A01.getLayoutManager().A1H(ps);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC3033Oh
    public final boolean A09(View view, int i, Bundle bundle) {
        if (super.A09(view, i, bundle)) {
            return true;
        }
        if (!A0B() && this.A01.getLayoutManager() != null) {
            return this.A01.getLayoutManager().A1X(i, bundle);
        }
        return false;
    }

    public final AbstractC3033Oh A0A() {
        return this.A00;
    }

    public final boolean A0B() {
        return this.A01.A1r();
    }
}
