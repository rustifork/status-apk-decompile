package com.posthog.internal;

import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDeviceDateProvider.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016¨\u0006\f"}, d2 = {"Lcom/posthog/internal/PostHogDeviceDateProvider;", "Lcom/posthog/internal/PostHogDateProvider;", "<init>", "()V", "currentDate", "Ljava/util/Date;", "addSecondsToCurrentDate", "seconds", "", "currentTimeMillis", "", "nanoTime", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogDeviceDateProvider implements PostHogDateProvider {
    @Override // com.posthog.internal.PostHogDateProvider
    public Date currentDate() {
        Date time = Calendar.getInstance().getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public Date addSecondsToCurrentDate(int seconds) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(13, seconds);
        Date time = calendar.getTime();
        Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
        return time;
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // com.posthog.internal.PostHogDateProvider
    public long nanoTime() {
        return System.nanoTime();
    }
}
