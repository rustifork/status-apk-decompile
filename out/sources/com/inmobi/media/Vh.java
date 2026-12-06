package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Vh {
    public static final void a(Sh priority, Function1 block) {
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(block, "block");
        int iOrdinal = priority.ordinal();
        if (iOrdinal == 0) {
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.e, null, null, new Th(block, null), 3, null);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new Uh(block, null), 3, null);
        }
    }
}
