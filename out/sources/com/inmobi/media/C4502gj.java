package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.gj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4502gj implements T4 {
    @Override // com.inmobi.media.T4
    public final void a(Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Jc jc = AbstractC4531hj.b;
        if (jc != null) {
            jc.g.set(true);
        }
        AbstractC4531hj.b = null;
        AbstractC4903un.a(new C4474fj(null));
    }
}
