package com.posthog.vendor.uuid;

import com.google.common.base.Ascii;
import com.posthog.internal.PostHogDateProvider;
import java.security.SecureRandom;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TimeBasedEpochGenerator.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0013\u001a\u00020\u0014J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0002J\u0018\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0005H\u0002J\u0018\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\bH\u0002J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/posthog/vendor/uuid/TimeBasedEpochGenerator;", "", "<init>", "()V", "ENTROPY_BYTE_LENGTH", "", "TIME_BASED_EPOCH_RAW", "lastTimestamp", "", "lastEntropy", "", "numberGenerator", "Ljava/util/Random;", "lock", "Ljava/util/concurrent/locks/Lock;", "dateProvider", "Lcom/posthog/internal/PostHogDateProvider;", "setDateProvider", "", "generate", "Ljava/util/UUID;", "rawTimestamp", "toLong", "buffer", "offset", "toInt", "toShort", "constructUUID", "l1", "l2", "construct", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TimeBasedEpochGenerator {
    private static final int ENTROPY_BYTE_LENGTH = 10;
    private static final int TIME_BASED_EPOCH_RAW = 7;
    private static PostHogDateProvider dateProvider;
    public static final TimeBasedEpochGenerator INSTANCE = new TimeBasedEpochGenerator();
    private static long lastTimestamp = -1;
    private static final byte[] lastEntropy = new byte[10];
    private static final Random numberGenerator = new SecureRandom();
    private static final Lock lock = new ReentrantLock();

    private TimeBasedEpochGenerator() {
    }

    public final void setDateProvider(PostHogDateProvider dateProvider2) {
        Intrinsics.checkNotNullParameter(dateProvider2, "dateProvider");
        dateProvider = dateProvider2;
    }

    public final UUID generate() {
        PostHogDateProvider postHogDateProvider = dateProvider;
        return generate(postHogDateProvider != null ? postHogDateProvider.currentTimeMillis() : System.currentTimeMillis());
    }

    private final UUID generate(long rawTimestamp) throws IllegalStateException {
        return construct(rawTimestamp);
    }

    private final long toLong(byte[] buffer, int offset) {
        return (toInt(buffer, offset) << 32) + ((toInt(buffer, offset + 4) << 32) >>> 32);
    }

    private final long toInt(byte[] buffer, int offset) {
        return (buffer[offset] << Ascii.CAN) + ((buffer[offset + 1] & 255) << 16) + ((buffer[offset + 2] & 255) << 8) + (buffer[offset + 3] & 255);
    }

    private final long toShort(byte[] buffer, int offset) {
        return ((buffer[offset] & 255) << 8) + (buffer[offset + 1] & 255);
    }

    private final UUID constructUUID(long l1, long l2) {
        return new UUID((l1 & (-61441)) | 28672, ((l2 << 2) >>> 2) | Long.MIN_VALUE);
    }

    private final UUID construct(long rawTimestamp) throws IllegalStateException {
        lock.lock();
        try {
            if (rawTimestamp == lastTimestamp) {
                boolean z = true;
                for (int i = 9; -1 < i; i--) {
                    if (z) {
                        byte[] bArr = lastEntropy;
                        byte b = bArr[i];
                        byte b2 = (byte) (b + 1);
                        boolean z2 = b == -1;
                        bArr[i] = b2;
                        z = z2;
                    }
                }
                if (z) {
                    throw new IllegalStateException("overflow on same millisecond".toString());
                }
            } else {
                lastTimestamp = rawTimestamp;
                numberGenerator.nextBytes(lastEntropy);
            }
            byte[] bArr2 = lastEntropy;
            return constructUUID((rawTimestamp << 16) | toShort(bArr2, 0), toLong(bArr2, 2));
        } finally {
            lock.unlock();
        }
    }
}
