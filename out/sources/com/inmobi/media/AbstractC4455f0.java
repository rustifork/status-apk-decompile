package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: renamed from: com.inmobi.media.f0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4455f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4796r1 f6422a;
    public final CoroutineScope b;
    public final AdConfig c;
    public final C4360bi d;
    public final Z9 e;
    public final C4399d0 f;
    public final C4682n0 g;

    public AbstractC4455f0(C4768q1 adManagerComponent) {
        Intrinsics.checkNotNullParameter(adManagerComponent, "adManagerComponent");
        Intrinsics.checkNotNullExpressionValue(adManagerComponent.b.getApplicationContext(), "getApplicationContext(...)");
        C4796r1 c4796r1 = adManagerComponent.f6648a;
        this.f6422a = c4796r1;
        this.b = adManagerComponent.e;
        this.c = c4796r1.b;
        this.d = c4796r1.f6672a;
        this.e = adManagerComponent.c;
        this.f = adManagerComponent.d;
        this.g = adManagerComponent.f;
    }
}
