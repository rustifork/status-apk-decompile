package com.inmobi.media;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dispatcher;

/* JADX INFO: renamed from: com.inmobi.media.kg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4612kg {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4493ga f6533a;

    public C4612kg(AdConfig.PingsV2Config pingsConfig) {
        Intrinsics.checkNotNullParameter(pingsConfig, "pingsConfig");
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequests(pingsConfig.getMaxBatchSize().getHigh());
        dispatcher.setMaxRequestsPerHost(pingsConfig.getMaxBatchSize().getHigh());
        Unit unit = Unit.INSTANCE;
        this.f6533a = C4436ea.a(null, dispatcher, null, new Cm(pingsConfig.getConnectTimeout(), pingsConfig.getReadTimeout(), pingsConfig.getCallTimeout()), 5);
    }

    public final Object a(Vg vg, ContinuationImpl continuationImpl) {
        HashMap map = new HashMap(vg.c);
        map.put("User-Agent", AbstractC4674mk.b());
        return this.f6533a.f6446a.a(new Kf(vg.f6230a, Li.a((Map) map), null, null, null, vg.d, 28), continuationImpl);
    }
}
