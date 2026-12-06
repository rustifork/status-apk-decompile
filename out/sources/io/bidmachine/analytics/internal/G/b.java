package io.bidmachine.analytics.internal.G;

import io.bidmachine.analytics.internal.g.C6101c;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.g.EnumC6105g;
import java.util.Date;
import kotlin.NoWhenBranchMatchedException;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes4.dex */
public abstract class b {

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[EnumC6099a.values().length];
            try {
                iArr[EnumC6099a.BANNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6099a.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6099a.REWARDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6099a.NATIVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[EnumC6105g.values().length];
            try {
                iArr2[EnumC6105g.PRECISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC6105g.ESTIMATED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private static final long a(C6101c c6101c) {
        return (c6101c.c() - (c6101c.c() % ((long) 1000))) - MathKt.roundToLong(c6101c.d() * 1000000000000L);
    }

    public static final io.bidmachine.analytics.internal.G.a b(C6101c c6101c) {
        return new io.bidmachine.analytics.internal.G.a(c6101c.b(), c6101c.f(), io.bidmachine.analytics.internal.I.g.a(new Date(c6101c.c())), a(c6101c.a()), a(c6101c), a(c6101c.e()));
    }

    private static final int a(EnumC6099a enumC6099a) {
        int i = a.$EnumSwitchMapping$0[enumC6099a.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    if (i == 4) {
                        return 4;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return i2;
    }

    private static final int a(EnumC6105g enumC6105g) {
        int i = a.$EnumSwitchMapping$1[enumC6105g.ordinal()];
        if (i == 1) {
            return 1;
        }
        if (i == 2) {
            return 2;
        }
        throw new NoWhenBranchMatchedException();
    }
}
