package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.utils;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpKt;
import androidx.compose.ui.unit.TextUnit;

/* JADX INFO: loaded from: classes14.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f9423a;
    public static final float b;
    public static final long c;
    public static final long d;
    public static final long e;
    public static final RoundedCornerShape f;
    public static final RoundedCornerShape g;

    static {
        float fM7925constructorimpl = Dp.m7925constructorimpl(24);
        f9423a = fM7925constructorimpl;
        b = Dp.m7925constructorimpl(4);
        c = TextUnit.INSTANCE.m8130getUnspecifiedXSAIIZE();
        d = DpKt.m7947DpSizeYgX7TsA(fM7925constructorimpl, fM7925constructorimpl);
        e = Color.m5175copywmQWz5c$default(Color.INSTANCE.m5206getGray0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null);
        f = RoundedCornerShapeKt.getCircleShape();
        g = RoundedCornerShapeKt.m1533RoundedCornerShape0680j_4(Dp.m7925constructorimpl(8));
    }

    public static final float a() {
        return b;
    }

    public static final long b() {
        return d;
    }

    public static final float c() {
        return f9423a;
    }

    public static final long d() {
        return c;
    }

    public static final long e() {
        return e;
    }

    public static final RoundedCornerShape f() {
        return f;
    }

    public static final RoundedCornerShape g() {
        return g;
    }
}
