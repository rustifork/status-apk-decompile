package com.posthog.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PostHogSampling.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000\u001a\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, d2 = {"simpleHash", "", "str", "", "sampleOnProperty", "", "prop", "percent", "", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogSamplingKt {
    public static final int simpleHash(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        int length = str.length();
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt = ((iCharAt << 5) - iCharAt) + str.charAt(i);
        }
        return Integer.MAX_VALUE & iCharAt;
    }

    public static final boolean sampleOnProperty(String prop, double d) {
        Intrinsics.checkNotNullParameter(prop, "prop");
        return ((double) (simpleHash(prop) % 100)) < RangesKt.coerceIn(d * ((double) 100), 0.0d, 100.0d);
    }
}
