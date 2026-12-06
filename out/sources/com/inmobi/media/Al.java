package com.inmobi.media;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public final class Al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f5770a = new LinkedHashMap();

    public final void a(InterfaceC4955wl collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        if (!this.f5770a.containsKey(collector.a())) {
            this.f5770a.put(collector.a(), collector);
        } else {
            String str = "Duplicate collector ID '" + collector.a() + "'. Ignoring registration.";
        }
    }
}
