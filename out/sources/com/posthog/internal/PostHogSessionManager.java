package com.posthog.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSessionManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001a\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0010J\r\u0010\u0019\u001a\u00020\u0010H\u0000¢\u0006\u0002\b\u001aJ\u001d\u0010\u001b\u001a\u00020\u000b2\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016H\u0000¢\u0006\u0002\b\u001dJ\u0006\u0010\u001e\u001a\u00020\u000bJ\u0006\u0010\u001f\u001a\u00020\u000bJ\r\u0010 \u001a\u00020\rH\u0000¢\u0006\u0002\b!J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\rJ\u0010\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\rH\u0002J\u0010\u0010(\u001a\u00020\u00102\u0006\u0010'\u001a\u00020\rH\u0002J\u0010\u0010)\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\rH\u0002J\b\u0010*\u001a\u00020\u000bH\u0002J\b\u0010+\u001a\u0004\u0018\u00010\u0006J\u0006\u0010,\u001a\u00020\u000bJ\u000e\u0010-\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006J\u0006\u0010.\u001a\u00020\u0010J\b\u0010/\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\rX\u0082T¢\u0006\u0002\n\u0000¨\u00060"}, d2 = {"Lcom/posthog/internal/PostHogSessionManager;", "", "<init>", "()V", "sessionLock", "sessionIdNone", "Ljava/util/UUID;", "sessionId", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "setDateProvider", "", "sessionStartedAt", "", "sessionActivityTimestamp", "isReactNative", "", "()Z", "setReactNative", "(Z)V", "isAppInBackground", "onSessionIdChangedListener", "Lkotlin/Function0;", "setAppInBackground", "inBackground", "isAppInBackgroundSnapshot", "isAppInBackgroundSnapshot$posthog", "setOnSessionIdChangedListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setOnSessionIdChangedListener$posthog", "startSession", "endSession", "getSessionStartedAt", "getSessionStartedAt$posthog", "isSessionExceedingMaxDuration", "currentTimeMillis", "SESSION_MAX_DURATION", "SESSION_INACTIVITY_DURATION", "isIdle", "now", "isMaxExpired", "rotateLocked", "clearLocked", "getActiveSessionId", "touchSession", "setSessionId", "isSessionActive", "peekSessionId", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSessionManager {
    private static final long SESSION_INACTIVITY_DURATION = 1800000;
    private static final long SESSION_MAX_DURATION = 86400000;
    private static volatile PostHogDateProvider dateProvider;
    private static volatile boolean isAppInBackground;
    private static volatile boolean isReactNative;
    private static volatile Function0<Unit> onSessionIdChangedListener;
    private static long sessionActivityTimestamp;
    private static UUID sessionId;
    private static final UUID sessionIdNone;
    private static long sessionStartedAt;
    public static final PostHogSessionManager INSTANCE = new PostHogSessionManager();
    private static final Object sessionLock = new Object();

    private PostHogSessionManager() {
    }

    static {
        UUID uuid = new UUID(0L, 0L);
        sessionIdNone = uuid;
        sessionId = uuid;
    }

    public final void setDateProvider(PostHogDateProvider dateProvider2) {
        Intrinsics.checkNotNullParameter(dateProvider2, "dateProvider");
        dateProvider = dateProvider2;
    }

    public final boolean isReactNative() {
        return isReactNative;
    }

    public final void setReactNative(boolean z) {
        isReactNative = z;
    }

    public final void setAppInBackground(boolean inBackground) {
        isAppInBackground = inBackground;
    }

    public final boolean isAppInBackgroundSnapshot$posthog() {
        return isAppInBackground;
    }

    public final void setOnSessionIdChangedListener$posthog(Function0<Unit> listener) {
        onSessionIdChangedListener = listener;
    }

    public final void startSession() {
        boolean z;
        Function0<Unit> function0;
        synchronized (sessionLock) {
            if (isReactNative || !Intrinsics.areEqual(sessionId, sessionIdNone)) {
                z = false;
            } else {
                PostHogDateProvider postHogDateProvider = dateProvider;
                long jCurrentTimeMillis = postHogDateProvider != null ? postHogDateProvider.currentTimeMillis() : System.currentTimeMillis();
                sessionId = TimeBasedEpochGenerator.INSTANCE.generate();
                sessionStartedAt = jCurrentTimeMillis;
                sessionActivityTimestamp = jCurrentTimeMillis;
                z = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z || (function0 = onSessionIdChangedListener) == null) {
            return;
        }
        function0.invoke();
    }

    public final void endSession() {
        boolean z;
        Function0<Unit> function0;
        synchronized (sessionLock) {
            PostHogSessionManager postHogSessionManager = INSTANCE;
            if (isReactNative || Intrinsics.areEqual(sessionId, sessionIdNone)) {
                z = false;
            } else {
                postHogSessionManager.clearLocked();
                z = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z || (function0 = onSessionIdChangedListener) == null) {
            return;
        }
        function0.invoke();
    }

    public final long getSessionStartedAt$posthog() {
        long j;
        synchronized (sessionLock) {
            j = sessionStartedAt;
        }
        return j;
    }

    public final boolean isSessionExceedingMaxDuration(long currentTimeMillis) {
        synchronized (sessionLock) {
            PostHogSessionManager postHogSessionManager = INSTANCE;
            if (isReactNative) {
                return false;
            }
            return postHogSessionManager.isMaxExpired(currentTimeMillis);
        }
    }

    private final boolean isIdle(long now) {
        long j = sessionActivityTimestamp;
        return j > 0 && j + SESSION_INACTIVITY_DURATION <= now;
    }

    private final boolean isMaxExpired(long now) {
        long j = sessionStartedAt;
        return j > 0 && j + 86400000 <= now;
    }

    private final UUID rotateLocked(long now) {
        UUID uuidGenerate = TimeBasedEpochGenerator.INSTANCE.generate();
        sessionId = uuidGenerate;
        sessionStartedAt = now;
        sessionActivityTimestamp = now;
        return uuidGenerate;
    }

    private final void clearLocked() {
        sessionId = sessionIdNone;
        sessionStartedAt = 0L;
        sessionActivityTimestamp = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049 A[Catch: all -> 0x0059, TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000f, B:9:0x0016, B:11:0x001a, B:13:0x0023, B:15:0x0029, B:18:0x0030, B:28:0x004c, B:19:0x0033, B:21:0x0037, B:22:0x003b, B:12:0x001f, B:24:0x0041, B:26:0x0049), top: B:38:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final UUID getActiveSessionId() {
        boolean z;
        UUID uuid;
        Function0<Unit> function0;
        synchronized (sessionLock) {
            UUID uuid2 = sessionId;
            UUID uuid3 = sessionIdNone;
            UUID uuidRotateLocked = null;
            z = false;
            if (Intrinsics.areEqual(uuid2, uuid3)) {
                if (!Intrinsics.areEqual(sessionId, uuid3)) {
                }
                uuid = uuidRotateLocked;
                Unit unit = Unit.INSTANCE;
            } else {
                PostHogSessionManager postHogSessionManager = INSTANCE;
                if (isReactNative) {
                    if (!Intrinsics.areEqual(sessionId, uuid3)) {
                        uuidRotateLocked = sessionId;
                    }
                    uuid = uuidRotateLocked;
                    Unit unit2 = Unit.INSTANCE;
                } else {
                    PostHogDateProvider postHogDateProvider = dateProvider;
                    long jCurrentTimeMillis = postHogDateProvider != null ? postHogDateProvider.currentTimeMillis() : System.currentTimeMillis();
                    if (!postHogSessionManager.isIdle(jCurrentTimeMillis) && !postHogSessionManager.isMaxExpired(jCurrentTimeMillis)) {
                        uuid = sessionId;
                        Unit unit22 = Unit.INSTANCE;
                    }
                    if (isAppInBackground) {
                        postHogSessionManager.clearLocked();
                    } else {
                        uuidRotateLocked = postHogSessionManager.rotateLocked(jCurrentTimeMillis);
                    }
                    z = true;
                    uuid = uuidRotateLocked;
                    Unit unit222 = Unit.INSTANCE;
                }
            }
        }
        if (z && (function0 = onSessionIdChangedListener) != null) {
            function0.invoke();
        }
        return uuid;
    }

    public final void touchSession() {
        boolean z;
        Function0<Unit> function0;
        synchronized (sessionLock) {
            PostHogSessionManager postHogSessionManager = INSTANCE;
            z = false;
            if (!isReactNative && !isAppInBackground && !Intrinsics.areEqual(sessionId, sessionIdNone)) {
                PostHogDateProvider postHogDateProvider = dateProvider;
                long jCurrentTimeMillis = postHogDateProvider != null ? postHogDateProvider.currentTimeMillis() : System.currentTimeMillis();
                if (postHogSessionManager.isIdle(jCurrentTimeMillis)) {
                    postHogSessionManager.rotateLocked(jCurrentTimeMillis);
                    z = true;
                } else {
                    sessionActivityTimestamp = jCurrentTimeMillis;
                }
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z || (function0 = onSessionIdChangedListener) == null) {
            return;
        }
        function0.invoke();
    }

    public final void setSessionId(UUID sessionId2) {
        boolean z;
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
        synchronized (sessionLock) {
            if (Intrinsics.areEqual(sessionId, sessionId2)) {
                z = false;
            } else {
                PostHogDateProvider postHogDateProvider = dateProvider;
                long jCurrentTimeMillis = postHogDateProvider != null ? postHogDateProvider.currentTimeMillis() : System.currentTimeMillis();
                sessionId = sessionId2;
                sessionStartedAt = jCurrentTimeMillis;
                sessionActivityTimestamp = jCurrentTimeMillis;
                z = true;
            }
            Unit unit = Unit.INSTANCE;
        }
        if (!z || (function0 = onSessionIdChangedListener) == null) {
            return;
        }
        function0.invoke();
    }

    public final boolean isSessionActive() {
        boolean z;
        synchronized (sessionLock) {
            z = !Intrinsics.areEqual(sessionId, sessionIdNone);
            Unit unit = Unit.INSTANCE;
        }
        return z;
    }

    public final UUID peekSessionId() {
        UUID uuid;
        synchronized (sessionLock) {
            uuid = Intrinsics.areEqual(sessionId, sessionIdNone) ? null : sessionId;
        }
        return uuid;
    }
}
