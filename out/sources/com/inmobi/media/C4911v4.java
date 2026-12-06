package com.inmobi.media;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4911v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f6765a;
    public final Z9 b;

    public C4911v4(Context context, Z9 z9) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6765a = context;
        this.b = z9;
    }

    public final Zk a(Xj resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        resource.getClass();
        return new Zk(this.f6765a, this.b);
    }
}
