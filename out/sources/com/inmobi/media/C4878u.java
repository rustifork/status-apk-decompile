package com.inmobi.media;

import com.squareup.picasso.Picasso;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: renamed from: com.inmobi.media.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4878u implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4960x f6740a;

    public C4878u(C4960x c4960x) {
        this.f6740a = c4960x;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Z9 z9 = this.f6740a.d;
        if (z9 != null) {
            z9.a("AdChoiceViewManager", "invokeOnCancellation Called");
        }
        C4960x c4960x = this.f6740a;
        Z9 z92 = c4960x.d;
        if (z92 != null) {
            z92.a("AdChoiceViewManager", "destroy called");
        }
        Picasso picasso = Ug.f6208a;
        Ug.b(c4960x.f6806a).cancelTag(c4960x.e);
        return Unit.INSTANCE;
    }
}
