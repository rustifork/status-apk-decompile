package com.inmobi.media;

import android.content.Context;
import android.webkit.WebView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public abstract class V2 extends WebView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lazy f6220a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f6220a = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.V2$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return V2.a(this.f$0);
            }
        });
    }

    public static final Ub a(V2 v2) {
        return v2.d();
    }

    public abstract Ub d();

    public final Ub getLandingPageHandler() {
        return (Ub) this.f6220a.getValue();
    }
}
