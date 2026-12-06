package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes14.dex */
public final class o {
    public static final int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Function0<Unit> f9671a;
    public final Function0<Unit> b;
    public final Function0<Unit> c;

    public o() {
        this(null, null, null, 7, null);
    }

    public final Function0<Unit> a() {
        return this.b;
    }

    public final Function0<Unit> b() {
        return this.c;
    }

    public final Function0<Unit> c() {
        return this.f9671a;
    }

    public o(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
        this.f9671a = function0;
        this.b = function02;
        this.c = function03;
    }

    public /* synthetic */ o(Function0 function0, Function0 function02, Function0 function03, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : function0, (i & 2) != 0 ? null : function02, (i & 4) != 0 ? null : function03);
    }
}
