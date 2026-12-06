package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ad, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4327ad implements Zc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Zc f6328a;
    public final AtomicBoolean b;

    public C4327ad(Zc mediaChangeReceiver) {
        Intrinsics.checkNotNullParameter(mediaChangeReceiver, "mediaChangeReceiver");
        this.f6328a = mediaChangeReceiver;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.Zc
    public final void a() {
        if (this.b.getAndSet(false)) {
            this.f6328a.a();
        }
    }

    @Override // com.inmobi.media.Zc
    public final void b() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.f6328a.b();
    }
}
