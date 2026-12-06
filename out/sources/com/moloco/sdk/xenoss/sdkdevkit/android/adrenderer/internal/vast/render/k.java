package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class k implements com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l {
    public static final int c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f9744a;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l b;

    public k(j resource, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.f9744a = resource;
        this.b = lVar;
    }

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l
    public void destroy() {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar = this.b;
        if (lVar != null) {
            lVar.destroy();
        }
    }

    public final j k() {
        return this.f9744a;
    }

    public /* synthetic */ k(j jVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.l lVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, (i & 2) != 0 ? null : lVar);
    }
}
