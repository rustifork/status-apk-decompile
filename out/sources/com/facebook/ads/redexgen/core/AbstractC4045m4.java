package com.facebook.ads.redexgen.core;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC4045m4 {
    public static final AbstractC4045m4 A00 = new B0();
    public static final AbstractC4045m4 A02 = new C2685Aq(-1);
    public static final AbstractC4045m4 A01 = new C2685Aq(1);

    public abstract int A05();

    public abstract AbstractC4045m4 A06(int left, int right);

    public abstract AbstractC4045m4 A07(long left, long right);

    public abstract <T> AbstractC4045m4 A08(@ParametricNullness T left, @ParametricNullness T right, Comparator<T> comparator);

    public abstract AbstractC4045m4 A09(boolean left, boolean right);

    public abstract AbstractC4045m4 A0A(boolean left, boolean right);

    public AbstractC4045m4() {
    }

    public /* synthetic */ AbstractC4045m4(B0 b0) {
        this();
    }

    public static AbstractC4045m4 A01() {
        return A00;
    }
}
