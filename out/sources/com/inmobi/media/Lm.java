package com.inmobi.media;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Lm {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6013a;
    public final int b;
    public final int c;
    public final Function0 d;

    public Lm(int i, int i2, int i3, Function0 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.f6013a = i;
        this.b = i2;
        this.c = i3;
        this.d = action;
    }
}
