package com.posthog.internal;

import java.util.Date;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogDateProvider.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\bH&J\b\u0010\t\u001a\u00020\bH&¨\u0006\n"}, d2 = {"Lcom/posthog/internal/PostHogDateProvider;", "", "currentDate", "Ljava/util/Date;", "addSecondsToCurrentDate", "seconds", "", "currentTimeMillis", "", "nanoTime", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface PostHogDateProvider {
    Date addSecondsToCurrentDate(int seconds);

    Date currentDate();

    long currentTimeMillis();

    long nanoTime();
}
