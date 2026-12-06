package com.inmobi.media;

import com.inmobi.media.core.config.models.SignalsConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Kk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Oi f5990a = new Oi();
    public static final String b = "Kk";

    public static SignalsConfig.IceConfig a() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getIce();
    }
}
