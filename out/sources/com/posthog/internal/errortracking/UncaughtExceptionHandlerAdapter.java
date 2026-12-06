package com.posthog.internal.errortracking;

import com.unity3d.services.core.fid.Constants;
import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UncaughtExceptionHandlerAdapter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001:\u0001\u0007J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003H&¨\u0006\b"}, d2 = {"Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter;", "", "getDefaultUncaughtExceptionHandler", "Ljava/lang/Thread$UncaughtExceptionHandler;", "setDefaultUncaughtExceptionHandler", "", "exceptionHandler", "Adapter", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface UncaughtExceptionHandlerAdapter {
    Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler();

    void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler exceptionHandler);

    /* JADX INFO: compiled from: UncaughtExceptionHandlerAdapter.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0001\tB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\n"}, d2 = {"Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter$Adapter;", "Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter;", "<init>", "()V", "getDefaultUncaughtExceptionHandler", "Ljava/lang/Thread$UncaughtExceptionHandler;", "setDefaultUncaughtExceptionHandler", "", "exceptionHandler", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Adapter implements UncaughtExceptionHandlerAdapter {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Adapter INSTANCE = new Adapter();

        /* JADX INFO: compiled from: UncaughtExceptionHandlerAdapter.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter$Adapter$Companion;", "", "<init>", "()V", Constants.GET_INSTANCE, "Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter;", "INSTANCE", "Lcom/posthog/internal/errortracking/UncaughtExceptionHandlerAdapter$Adapter;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final UncaughtExceptionHandlerAdapter getInstance() {
                return Adapter.INSTANCE;
            }
        }

        private Adapter() {
        }

        @Override // com.posthog.internal.errortracking.UncaughtExceptionHandlerAdapter
        public Thread.UncaughtExceptionHandler getDefaultUncaughtExceptionHandler() {
            return Thread.getDefaultUncaughtExceptionHandler();
        }

        @Override // com.posthog.internal.errortracking.UncaughtExceptionHandlerAdapter
        public void setDefaultUncaughtExceptionHandler(Thread.UncaughtExceptionHandler exceptionHandler) {
            Thread.setDefaultUncaughtExceptionHandler(exceptionHandler);
        }
    }
}
