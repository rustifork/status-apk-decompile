package com.inmobi.media;

import android.graphics.Rect;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Yp implements InterfaceC4369bq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Xp f6302a;
    public final Mk b;

    public Yp(Xp visibilityConfig, Mk simpleViewHolder) {
        Intrinsics.checkNotNullParameter(visibilityConfig, "visibilityConfig");
        Intrinsics.checkNotNullParameter(simpleViewHolder, "simpleViewHolder");
        this.f6302a = visibilityConfig;
        this.b = simpleViewHolder;
    }

    @Override // com.inmobi.media.InterfaceC4369bq
    public final EnumC4340aq a() {
        I5 i5 = this.b.f6035a;
        Rect rect = new Rect();
        if (!i5.getGlobalVisibleRect(rect)) {
            return EnumC4340aq.f6344a;
        }
        Xp xp = this.f6302a;
        return (AbstractC4565iq.a(i5, rect, xp.f6278a, xp.b) && AbstractC4565iq.a(i5, rect, this.f6302a.f6278a, this.b.b)) ? EnumC4340aq.b : EnumC4340aq.f6344a;
    }
}
