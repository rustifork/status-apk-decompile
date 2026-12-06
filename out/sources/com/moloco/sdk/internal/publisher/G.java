package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.publisher.AdLoad;
import com.moloco.sdk.publisher.FullscreenAd;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.InterstitialAdShowListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class G implements InterstitialAd, s, FullscreenAd<InterstitialAdShowListener> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w<InterstitialAdShowListener> f8788a;

    /* JADX WARN: Multi-variable type inference failed */
    public G(w<? super InterstitialAdShowListener> fullscreenAd) {
        Intrinsics.checkNotNullParameter(fullscreenAd, "fullscreenAd");
        this.f8788a = fullscreenAd;
    }

    @Override // com.moloco.sdk.internal.publisher.s
    public void a(long j, long j2) {
        this.f8788a.a(j, j2);
    }

    @Override // com.moloco.sdk.publisher.Destroyable
    public void destroy() {
        this.f8788a.destroy();
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: getCreateAdObjectDuration-UwyO8pc, reason: not valid java name */
    public long mo12807getCreateAdObjectDurationUwyO8pc() {
        return this.f8788a.mo12807getCreateAdObjectDurationUwyO8pc();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public boolean isLoaded() {
        return this.f8788a.isLoaded();
    }

    @Override // com.moloco.sdk.publisher.AdLoad
    public void load(String bidResponseJson, AdLoad.Listener listener) {
        Intrinsics.checkNotNullParameter(bidResponseJson, "bidResponseJson");
        this.f8788a.load(bidResponseJson, listener);
    }

    @Override // com.moloco.sdk.internal.publisher.s
    /* JADX INFO: renamed from: setCreateAdObjectDuration-LRDsOJo, reason: not valid java name */
    public void mo12808setCreateAdObjectDurationLRDsOJo(long j) {
        this.f8788a.mo12808setCreateAdObjectDurationLRDsOJo(j);
    }

    @Override // com.moloco.sdk.publisher.FullscreenAd
    public void show(InterstitialAdShowListener interstitialAdShowListener) {
        this.f8788a.show(H.a(interstitialAdShowListener));
    }
}
