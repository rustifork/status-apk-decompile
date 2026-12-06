package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4478fn {
    public static void a(boolean z) {
        AbstractC4674mk.d.set(z);
        if (z) {
            ((C4974xd) AbstractC4674mk.f.getValue()).b(new C4458f3(101, 6, (String) null));
        } else {
            ((C4974xd) AbstractC4674mk.f.getValue()).b(new C4458f3(102, 6, (String) null));
        }
        C4450en runnable = new C4450en(z, null);
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        BuildersKt__Builders_commonKt.launch$default(AbstractC4674mk.i, null, null, new C4646lk(runnable, null), 3, null);
    }
}
