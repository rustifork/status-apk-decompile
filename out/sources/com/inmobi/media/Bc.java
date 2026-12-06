package com.inmobi.media;

import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Bc {
    public static final Ac a(String logLevel) {
        Intrinsics.checkNotNullParameter(logLevel, "logLevel");
        return StringsKt.equals(logLevel, "DEBUG", true) ? Ac.b : StringsKt.equals(logLevel, HybridPurchaseLogicBridge.RESULT_ERROR, true) ? Ac.c : StringsKt.equals(logLevel, "INFO", true) ? Ac.f5764a : StringsKt.equals(logLevel, "STATE", true) ? Ac.d : Ac.c;
    }
}
