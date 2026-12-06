package com.inmobi.media;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Mk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I5 f6035a;
    public final List b;

    public Mk(I5 view, List friendlyViews) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(friendlyViews, "friendlyViews");
        this.f6035a = view;
        this.b = friendlyViews;
    }
}
