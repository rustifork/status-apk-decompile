package com.inmobi.media;

import java.util.BitSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.j7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AbstractC4574j7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4317a3 f6504a;

    public AbstractC4574j7(String b64feature) {
        Intrinsics.checkNotNullParameter(b64feature, "b64feature");
        C4317a3 c4317a3 = new C4317a3();
        this.f6504a = c4317a3;
        c4317a3.a(b64feature);
    }

    public final boolean a(boolean z) {
        BitSet bitSet = this.f6504a.f6323a;
        return bitSet != null ? bitSet.get(0) : z;
    }
}
