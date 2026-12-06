package io.bidmachine.internal;

import io.bidmachine.AdProcessCallback;
import io.bidmachine.ExpirationHandler;
import io.bidmachine.utils.BMError;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6215j implements ExpirationHandler.Listener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdProcessCallback f10806a;

    public C6215j(AdProcessCallback adProcessCallback) {
        Intrinsics.checkNotNullParameter(adProcessCallback, "adProcessCallback");
        this.f10806a = adProcessCallback;
    }

    @Override // io.bidmachine.ExpirationHandler.Listener
    public void onExpired() {
        this.f10806a.processLoadFail(new BMError(BMError.TimeoutError, -1, "Creative loading timeout reached"));
    }
}
