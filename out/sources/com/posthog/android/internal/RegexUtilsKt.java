package com.posthog.android.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: RegexUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¨\u0006\u0005"}, d2 = {"isMatchingRegex", "", "value", "", "pattern", "posthog-android_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class RegexUtilsKt {
    public static final boolean isMatchingRegex(String value, String pattern) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        try {
            return new Regex(pattern).containsMatchIn(value);
        } catch (Throwable unused) {
            return false;
        }
    }
}
