package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.internal.ortb.model.C5107e;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
public final class u {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a a(C5107e c5107e, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j creativeType) {
        com.moloco.sdk.internal.ortb.model.m onCreativeRenderingCheck;
        String strE;
        float fFloatValue;
        Float fB;
        Intrinsics.checkNotNullParameter(c5107e, "<this>");
        Intrinsics.checkNotNullParameter(creativeType, "creativeType");
        com.moloco.sdk.internal.ortb.model.D sdkEvents = c5107e.getExt().getSdkEvents();
        if (sdkEvents == null || (onCreativeRenderingCheck = sdkEvents.getOnCreativeRenderingCheck()) == null || (strE = onCreativeRenderingCheck.e()) == null) {
            return null;
        }
        if (StringsKt.isBlank(strE)) {
            strE = null;
        }
        if (strE == null) {
            return null;
        }
        String lowerCase = creativeType.name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        com.moloco.sdk.internal.ortb.model.l lVarC = onCreativeRenderingCheck.c();
        if (lVarC == null || (fB = lVarC.b()) == null) {
            fFloatValue = 0.9f;
        } else {
            Float f = fB.floatValue() > 0.0f ? fB : null;
            if (f != null) {
                fFloatValue = f.floatValue();
            }
        }
        return new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.a(strE, lowerCase, fFloatValue);
    }
}
