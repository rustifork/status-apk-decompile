package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.fk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4475fk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6436a;
    public final String b;

    public C4475fk(String sourceId, String renderViewId) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(renderViewId, "renderViewId");
        this.f6436a = sourceId;
        this.b = renderViewId;
    }
}
