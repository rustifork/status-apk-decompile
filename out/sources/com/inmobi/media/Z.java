package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
public class Z extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InMobiAdRequestStatus f6303a;
    public final W b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(InMobiAdRequestStatus status, W adFetchError) {
        super(status.getMessage());
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(adFetchError, "adFetchError");
        this.f6303a = status;
        this.b = adFetchError;
    }

    @Override // java.lang.Throwable
    public final String toString() {
        return "AdFetchFailureException(statusCode=" + this.f6303a.getStatusCode() + ", statusMessage=" + this.f6303a.getMessage() + ", adFetchError=" + this.b + ")";
    }
}
