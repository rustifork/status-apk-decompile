package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes13.dex */
public final class Je implements InterfaceC4435e9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4368bp f5963a;
    public final AtomicBoolean b;
    public boolean c;
    public Long d;

    public Je(C4368bp videoMRC50Model) {
        Intrinsics.checkNotNullParameter(videoMRC50Model, "videoMRC50Model");
        this.f5963a = videoMRC50Model;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.InterfaceC4435e9
    public final void a() {
    }

    @Override // com.inmobi.media.InterfaceC4435e9
    public final Flow b() {
        return FlowKt.channelFlow(new Ie(this, null));
    }
}
