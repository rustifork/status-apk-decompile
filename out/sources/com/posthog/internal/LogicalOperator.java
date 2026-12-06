package com.posthog.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/posthog/internal/LogicalOperator;", "", "<init>", "(Ljava/lang/String;I)V", "AND", "OR", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogicalOperator {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogicalOperator[] $VALUES;
    public static final LogicalOperator AND = new LogicalOperator("AND", 0);
    public static final LogicalOperator OR = new LogicalOperator("OR", 1);

    private static final /* synthetic */ LogicalOperator[] $values() {
        return new LogicalOperator[]{AND, OR};
    }

    public static EnumEntries<LogicalOperator> getEntries() {
        return $ENTRIES;
    }

    private LogicalOperator(String str, int i) {
    }

    static {
        LogicalOperator[] logicalOperatorArr$values = $values();
        $VALUES = logicalOperatorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logicalOperatorArr$values);
    }

    public static LogicalOperator valueOf(String str) {
        return (LogicalOperator) Enum.valueOf(LogicalOperator.class, str);
    }

    public static LogicalOperator[] values() {
        return (LogicalOperator[]) $VALUES.clone();
    }
}
