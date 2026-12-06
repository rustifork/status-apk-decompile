package com.posthog.internal;

import com.posthog.PostHogConfig;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PostHogQueue.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a>\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0000¨\u0006\u000f"}, d2 = {"initialBatchLimits", "Lcom/posthog/internal/BatchLimits;", "config", "Lcom/posthog/PostHogConfig;", "deleteFilesIfAPIError", "", "e", "Lcom/posthog/internal/PostHogApiError;", "batchLimits", "actualBatchSize", "", "logger", "Lcom/posthog/internal/PostHogLogger;", "isRetriableStatusCode", "Lkotlin/Function1;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogQueueKt {
    public static final BatchLimits initialBatchLimits(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new BatchLimits(RangesKt.coerceAtLeast(config.getMaxBatchSize(), 1), RangesKt.coerceAtLeast(config.getFlushAt(), 1));
    }

    /* JADX INFO: renamed from: com.posthog.internal.PostHogQueueKt$deleteFilesIfAPIError$1, reason: invalid class name */
    /* JADX INFO: compiled from: PostHogQueue.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, EndpointSpecKt.class, "isEventsRetriableStatusCode", "isEventsRetriableStatusCode(I)Z", 1);
        }

        public final Boolean invoke(int i) {
            return Boolean.valueOf(EndpointSpecKt.isEventsRetriableStatusCode(i));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
            return invoke(num.intValue());
        }
    }

    public static /* synthetic */ boolean deleteFilesIfAPIError$default(PostHogApiError postHogApiError, BatchLimits batchLimits, int i, PostHogLogger postHogLogger, Function1 function1, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            function1 = AnonymousClass1.INSTANCE;
        }
        return deleteFilesIfAPIError(postHogApiError, batchLimits, i, postHogLogger, function1);
    }

    public static final boolean deleteFilesIfAPIError(PostHogApiError e, BatchLimits batchLimits, int i, PostHogLogger logger, Function1<? super Integer, Boolean> isRetriableStatusCode) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(batchLimits, "batchLimits");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(isRetriableStatusCode, "isRetriableStatusCode");
        if (e.getStatusCode() < 400) {
            logger.log("Flushing failed with " + e.getStatusCode() + ", let's try again soon.");
            return false;
        }
        if (e.getStatusCode() == 413 && batchLimits.getCap() > 1) {
            batchLimits.halve(i);
            logger.log("Flushing failed with " + e.getStatusCode() + ", let's try again with a smaller batch.");
            return false;
        }
        if (!isRetriableStatusCode.invoke(Integer.valueOf(e.getStatusCode())).booleanValue()) {
            return true;
        }
        logger.log("Flushing failed with " + e.getStatusCode() + ", let's try again soon.");
        return false;
    }
}
