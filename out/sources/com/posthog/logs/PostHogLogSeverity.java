package com.posthog.logs;

import app.notifee.core.event.LogEvent;
import com.posthog.internal.errortracking.ThrowableCoercer;
import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogLogSeverity.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/posthog/logs/PostHogLogSeverity;", "", "severityNumber", "", "severityText", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getSeverityNumber", "()I", "getSeverityText", "()Ljava/lang/String;", "TRACE", "DEBUG", "INFO", "WARN", HybridPurchaseLogicBridge.RESULT_ERROR, "FATAL", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogLogSeverity {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PostHogLogSeverity[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int severityNumber;
    private final String severityText;
    public static final PostHogLogSeverity TRACE = new PostHogLogSeverity("TRACE", 0, 1, "trace");
    public static final PostHogLogSeverity DEBUG = new PostHogLogSeverity("DEBUG", 1, 5, "debug");
    public static final PostHogLogSeverity INFO = new PostHogLogSeverity("INFO", 2, 9, LogEvent.LEVEL_INFO);
    public static final PostHogLogSeverity WARN = new PostHogLogSeverity("WARN", 3, 13, LogEvent.LEVEL_WARN);
    public static final PostHogLogSeverity ERROR = new PostHogLogSeverity(HybridPurchaseLogicBridge.RESULT_ERROR, 4, 17, "error");
    public static final PostHogLogSeverity FATAL = new PostHogLogSeverity("FATAL", 5, 21, ThrowableCoercer.EXCEPTION_LEVEL_FATAL);

    private static final /* synthetic */ PostHogLogSeverity[] $values() {
        return new PostHogLogSeverity[]{TRACE, DEBUG, INFO, WARN, ERROR, FATAL};
    }

    @JvmStatic
    public static final PostHogLogSeverity from(String str) {
        return INSTANCE.from(str);
    }

    public static EnumEntries<PostHogLogSeverity> getEntries() {
        return $ENTRIES;
    }

    private PostHogLogSeverity(String str, int i, int i2, String str2) {
        this.severityNumber = i2;
        this.severityText = str2;
    }

    public final int getSeverityNumber() {
        return this.severityNumber;
    }

    public final String getSeverityText() {
        return this.severityText;
    }

    static {
        PostHogLogSeverity[] postHogLogSeverityArr$values = $values();
        $VALUES = postHogLogSeverityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(postHogLogSeverityArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PostHogLogSeverity.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/posthog/logs/PostHogLogSeverity$Companion;", "", "<init>", "()V", "from", "Lcom/posthog/logs/PostHogLogSeverity;", "name", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final PostHogLogSeverity from(String name) {
            PostHogLogSeverity next;
            Intrinsics.checkNotNullParameter(name, "name");
            String lowerCase = StringsKt.trim((CharSequence) name).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Iterator<PostHogLogSeverity> it = PostHogLogSeverity.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(next.getSeverityText(), lowerCase)) {
                    break;
                }
            }
            return next;
        }
    }

    public static PostHogLogSeverity valueOf(String str) {
        return (PostHogLogSeverity) Enum.valueOf(PostHogLogSeverity.class, str);
    }

    public static PostHogLogSeverity[] values() {
        return (PostHogLogSeverity[]) $VALUES.clone();
    }
}
