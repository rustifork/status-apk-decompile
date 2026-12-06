package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.acm.CountEvent;
import com.moloco.sdk.acm.TimerEvent;
import java.util.Locale;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.moloco.sdk.internal.publisher.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes14.dex */
public final class C5118h {
    public static final String a(Function0<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> function0) {
        String strName;
        if (function0 == null) {
            return null;
        }
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j jVarInvoke = function0.invoke();
        if (jVarInvoke != null && (strName = jVarInvoke.name()) != null) {
            String lowerCase = strName.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        String lowerCase2 = "UNKNOWN".toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    public static final CountEvent a(CountEvent countEvent, Function0<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> function0) {
        CountEvent countEventWithTag;
        Intrinsics.checkNotNullParameter(countEvent, "<this>");
        String strA = a(function0);
        return (strA == null || (countEventWithTag = countEvent.withTag(com.moloco.sdk.internal.client_metrics_data.d.h.c(), strA)) == null) ? countEvent : countEventWithTag;
    }

    public static final TimerEvent a(TimerEvent timerEvent, Function0<? extends com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.j> function0) {
        TimerEvent timerEventWithTag;
        Intrinsics.checkNotNullParameter(timerEvent, "<this>");
        String strA = a(function0);
        return (strA == null || (timerEventWithTag = timerEvent.withTag(com.moloco.sdk.internal.client_metrics_data.d.h.c(), strA)) == null) ? timerEvent : timerEventWithTag;
    }
}
