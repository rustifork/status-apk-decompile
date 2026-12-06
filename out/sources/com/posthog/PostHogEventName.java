package com.posthog;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogEventName.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/posthog/PostHogEventName;", "", "event", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "SNAPSHOT", "SET", "IDENTIFY", "SCREEN", "GROUP_IDENTIFY", "CREATE_ALIAS", "FEATURE_FLAG_CALLED", "FEATURE_VIEW", "FEATURE_INTERACTION", "EXCEPTION", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogEventName {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostHogEventName[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String event;
    public static final PostHogEventName SNAPSHOT = new PostHogEventName("SNAPSHOT", 0, "$snapshot");
    public static final PostHogEventName SET = new PostHogEventName("SET", 1, "$set");
    public static final PostHogEventName IDENTIFY = new PostHogEventName("IDENTIFY", 2, "$identify");
    public static final PostHogEventName SCREEN = new PostHogEventName("SCREEN", 3, "$screen");
    public static final PostHogEventName GROUP_IDENTIFY = new PostHogEventName("GROUP_IDENTIFY", 4, "$groupidentify");
    public static final PostHogEventName CREATE_ALIAS = new PostHogEventName("CREATE_ALIAS", 5, "$create_alias");
    public static final PostHogEventName FEATURE_FLAG_CALLED = new PostHogEventName("FEATURE_FLAG_CALLED", 6, "$feature_flag_called");
    public static final PostHogEventName FEATURE_VIEW = new PostHogEventName("FEATURE_VIEW", 7, "$feature_view");
    public static final PostHogEventName FEATURE_INTERACTION = new PostHogEventName("FEATURE_INTERACTION", 8, "$feature_interaction");
    public static final PostHogEventName EXCEPTION = new PostHogEventName("EXCEPTION", 9, "$exception");

    private static final /* synthetic */ PostHogEventName[] $values() {
        return new PostHogEventName[]{SNAPSHOT, SET, IDENTIFY, SCREEN, GROUP_IDENTIFY, CREATE_ALIAS, FEATURE_FLAG_CALLED, FEATURE_VIEW, FEATURE_INTERACTION, EXCEPTION};
    }

    public static EnumEntries<PostHogEventName> getEntries() {
        return $ENTRIES;
    }

    private PostHogEventName(String str, int i, String str2) {
        this.event = str2;
    }

    public final String getEvent() {
        return this.event;
    }

    static {
        PostHogEventName[] postHogEventNameArr$values = $values();
        $VALUES = postHogEventNameArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postHogEventNameArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PostHogEventName.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/PostHogEventName$Companion;", "", "<init>", "()V", "isUnsafeEditable", "", "event", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isUnsafeEditable(String event) {
            PostHogEventName postHogEventName;
            Intrinsics.checkNotNullParameter(event, "event");
            PostHogEventName[] postHogEventNameArrValues = PostHogEventName.values();
            int length = postHogEventNameArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    postHogEventName = null;
                    break;
                }
                postHogEventName = postHogEventNameArrValues[i];
                if (Intrinsics.areEqual(postHogEventName.getEvent(), event)) {
                    break;
                }
                i++;
            }
            return postHogEventName != null;
        }
    }

    public static PostHogEventName valueOf(String str) {
        return (PostHogEventName) Enum.valueOf(PostHogEventName.class, str);
    }

    public static PostHogEventName[] values() {
        return (PostHogEventName[]) $VALUES.clone();
    }
}
