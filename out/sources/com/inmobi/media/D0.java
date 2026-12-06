package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.Config;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes13.dex */
public final class D0 implements T4 {
    @Override // com.inmobi.media.T4
    public final void a(Config config) {
        C0 c0;
        Intrinsics.checkNotNullParameter(config, "config");
        if ((config instanceof AdConfig) && (c0 = G0.b) != null) {
            AdConfig adConfig = (AdConfig) config;
            Intrinsics.checkNotNullParameter(adConfig, "adConfig");
            if (c0.f5795a.get()) {
                if (adConfig.getAdQuality().getEnabled()) {
                    return;
                }
                c0.f5795a.set(false);
                CoroutineScope coroutineScope = G0.f;
                if (coroutineScope != null) {
                    CoroutineScopeKt.cancel(coroutineScope, new CancellationException("Shutdown"));
                }
                G0.f = null;
                return;
            }
            if (!adConfig.getAdQuality().getEnabled() || c0.f5795a.get()) {
                return;
            }
            J4 j4 = AbstractC5020z4.f6856a;
            Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
            if (((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getAdQuality().getEnabled()) {
                c0.a();
            }
        }
    }
}
