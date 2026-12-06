package com.posthog.android.internal;

import android.os.SystemClock;
import com.posthog.internal.PostHogDateProvider;
import java.time.Clock;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;

/* JADX INFO: compiled from: PostHogAndroidDateProvider.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016R\u001b\u0010\u0004\u001a\r\u0012\t\u0012\u00070\u0006¢\u0006\u0002\b\u00070\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/posthog/android/internal/PostHogAndroidDateProvider;", "Lcom/posthog/internal/PostHogDateProvider;", "<init>", "()V", "networkTimeClock", "Lkotlin/Result;", "Ljava/time/Clock;", "Lkotlin/jvm/internal/EnhancedNullability;", "Ljava/lang/Object;", "currentDate", "Ljava/util/Date;", "addSecondsToCurrentDate", "seconds", "", "currentTimeMillis", "", "nanoTime", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogAndroidDateProvider implements PostHogDateProvider {
    private final Object networkTimeClock;

    public PostHogAndroidDateProvider() {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            PostHogAndroidDateProvider postHogAndroidDateProvider = this;
            objM15024constructorimpl = Result.m15024constructorimpl(SystemClock.currentNetworkTimeClock());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        this.networkTimeClock = objM15024constructorimpl;
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public Date currentDate() {
        return new Date(currentTimeMillis());
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public Date addSecondsToCurrentDate(int seconds) {
        return new Date(currentTimeMillis() + ((long) (seconds * 1000)));
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public long currentTimeMillis() {
        Object objM15024constructorimpl;
        Object objCreateFailure = this.networkTimeClock;
        if (Result.m15031isSuccessimpl(objCreateFailure)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(Long.valueOf(((Clock) objCreateFailure).millis()));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objCreateFailure = ResultKt.createFailure(th);
                objM15024constructorimpl = Result.m15024constructorimpl(objCreateFailure);
            }
        } else {
            objM15024constructorimpl = Result.m15024constructorimpl(objCreateFailure);
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = lValueOf;
        }
        return ((Number) objM15024constructorimpl).longValue();
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public long nanoTime() {
        return System.nanoTime();
    }
}
