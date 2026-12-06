package com.posthog.internal.errortracking;

import com.facebook.react.devsupport.StackTraceHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogThrowable.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\nX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u000fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/posthog/internal/errortracking/PostHogThrowable;", "", "throwable", "thread", "Ljava/lang/Thread;", "<init>", "(Ljava/lang/Throwable;Ljava/lang/Thread;)V", "getThread", "()Ljava/lang/Thread;", "handled", "", "getHandled", "()Z", StackTraceHelper.IS_FATAL_KEY, "mechanism", "", "getMechanism", "()Ljava/lang/String;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogThrowable extends Throwable {
    private final boolean handled;
    private final boolean isFatal;
    private final String mechanism;
    private final Thread thread;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogThrowable(Throwable throwable, Thread thread) {
        super(throwable);
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(thread, "thread");
        this.thread = thread;
        this.isFatal = true;
        this.mechanism = "UncaughtExceptionHandler";
    }

    public /* synthetic */ PostHogThrowable(Throwable th, Thread thread, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i & 2) != 0 ? Thread.currentThread() : thread);
    }

    public final Thread getThread() {
        return this.thread;
    }

    public final boolean getHandled() {
        return this.handled;
    }

    /* JADX INFO: renamed from: isFatal, reason: from getter */
    public final boolean getIsFatal() {
        return this.isFatal;
    }

    public final String getMechanism() {
        return this.mechanism;
    }
}
