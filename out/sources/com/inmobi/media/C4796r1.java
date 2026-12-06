package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.r1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4796r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4360bi f6672a;
    public final AdConfig b;

    public C4796r1(Gd gd, C4360bi c4360bi) {
        gd.getClass();
        this.f6672a = c4360bi;
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        this.b = (AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class);
    }
}
