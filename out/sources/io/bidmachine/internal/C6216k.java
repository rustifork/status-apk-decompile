package io.bidmachine.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6216k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f10807a;
    private final float b;

    public C6216k(String text, float f) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.f10807a = text;
        this.b = f;
    }

    public final float a() {
        return this.b;
    }

    public final String b() {
        return this.f10807a;
    }
}
