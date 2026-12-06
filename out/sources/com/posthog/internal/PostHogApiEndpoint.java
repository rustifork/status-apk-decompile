package com.posthog.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogApiEndpoint.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/PostHogApiEndpoint;", "", "<init>", "(Ljava/lang/String;I)V", "BATCH", "SNAPSHOT", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogApiEndpoint {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostHogApiEndpoint[] $VALUES;
    public static final PostHogApiEndpoint BATCH = new PostHogApiEndpoint("BATCH", 0);
    public static final PostHogApiEndpoint SNAPSHOT = new PostHogApiEndpoint("SNAPSHOT", 1);

    private static final /* synthetic */ PostHogApiEndpoint[] $values() {
        return new PostHogApiEndpoint[]{BATCH, SNAPSHOT};
    }

    public static EnumEntries<PostHogApiEndpoint> getEntries() {
        return $ENTRIES;
    }

    private PostHogApiEndpoint(String str, int i) {
    }

    static {
        PostHogApiEndpoint[] postHogApiEndpointArr$values = $values();
        $VALUES = postHogApiEndpointArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postHogApiEndpointArr$values);
    }

    public static PostHogApiEndpoint valueOf(String str) {
        return (PostHogApiEndpoint) Enum.valueOf(PostHogApiEndpoint.class, str);
    }

    public static PostHogApiEndpoint[] values() {
        return (PostHogApiEndpoint[]) $VALUES.clone();
    }
}
