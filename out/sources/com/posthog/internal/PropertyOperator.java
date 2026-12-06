package com.posthog.internal;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001e\b\u0087\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/posthog/internal/PropertyOperator;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "EXACT", "IS_NOT", "IS_SET", "IS_NOT_SET", "ICONTAINS", "NOT_ICONTAINS", "REGEX", "NOT_REGEX", "IN", "GT", "GTE", "LT", "LTE", "IS_DATE_BEFORE", "IS_DATE_AFTER", "FLAG_EVALUATES_TO", "SEMVER_EQ", "SEMVER_NEQ", "SEMVER_GT", "SEMVER_GTE", "SEMVER_LT", "SEMVER_LTE", "SEMVER_TILDE", "SEMVER_CARET", "SEMVER_WILDCARD", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PropertyOperator {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PropertyOperator[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final PropertyOperator UNKNOWN = new PropertyOperator("UNKNOWN", 0);
    public static final PropertyOperator EXACT = new PropertyOperator("EXACT", 1);
    public static final PropertyOperator IS_NOT = new PropertyOperator("IS_NOT", 2);
    public static final PropertyOperator IS_SET = new PropertyOperator("IS_SET", 3);
    public static final PropertyOperator IS_NOT_SET = new PropertyOperator("IS_NOT_SET", 4);
    public static final PropertyOperator ICONTAINS = new PropertyOperator("ICONTAINS", 5);
    public static final PropertyOperator NOT_ICONTAINS = new PropertyOperator("NOT_ICONTAINS", 6);
    public static final PropertyOperator REGEX = new PropertyOperator("REGEX", 7);
    public static final PropertyOperator NOT_REGEX = new PropertyOperator("NOT_REGEX", 8);
    public static final PropertyOperator IN = new PropertyOperator("IN", 9);
    public static final PropertyOperator GT = new PropertyOperator("GT", 10);
    public static final PropertyOperator GTE = new PropertyOperator("GTE", 11);
    public static final PropertyOperator LT = new PropertyOperator("LT", 12);
    public static final PropertyOperator LTE = new PropertyOperator("LTE", 13);
    public static final PropertyOperator IS_DATE_BEFORE = new PropertyOperator("IS_DATE_BEFORE", 14);
    public static final PropertyOperator IS_DATE_AFTER = new PropertyOperator("IS_DATE_AFTER", 15);
    public static final PropertyOperator FLAG_EVALUATES_TO = new PropertyOperator("FLAG_EVALUATES_TO", 16);
    public static final PropertyOperator SEMVER_EQ = new PropertyOperator("SEMVER_EQ", 17);
    public static final PropertyOperator SEMVER_NEQ = new PropertyOperator("SEMVER_NEQ", 18);
    public static final PropertyOperator SEMVER_GT = new PropertyOperator("SEMVER_GT", 19);
    public static final PropertyOperator SEMVER_GTE = new PropertyOperator("SEMVER_GTE", 20);
    public static final PropertyOperator SEMVER_LT = new PropertyOperator("SEMVER_LT", 21);
    public static final PropertyOperator SEMVER_LTE = new PropertyOperator("SEMVER_LTE", 22);
    public static final PropertyOperator SEMVER_TILDE = new PropertyOperator("SEMVER_TILDE", 23);
    public static final PropertyOperator SEMVER_CARET = new PropertyOperator("SEMVER_CARET", 24);
    public static final PropertyOperator SEMVER_WILDCARD = new PropertyOperator("SEMVER_WILDCARD", 25);

    private static final /* synthetic */ PropertyOperator[] $values() {
        return new PropertyOperator[]{UNKNOWN, EXACT, IS_NOT, IS_SET, IS_NOT_SET, ICONTAINS, NOT_ICONTAINS, REGEX, NOT_REGEX, IN, GT, GTE, LT, LTE, IS_DATE_BEFORE, IS_DATE_AFTER, FLAG_EVALUATES_TO, SEMVER_EQ, SEMVER_NEQ, SEMVER_GT, SEMVER_GTE, SEMVER_LT, SEMVER_LTE, SEMVER_TILDE, SEMVER_CARET, SEMVER_WILDCARD};
    }

    public static EnumEntries<PropertyOperator> getEntries() {
        return $ENTRIES;
    }

    private PropertyOperator(String str, int i) {
    }

    static {
        PropertyOperator[] propertyOperatorArr$values = $values();
        $VALUES = propertyOperatorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(propertyOperatorArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/posthog/internal/PropertyOperator$Companion;", "", "<init>", "()V", "fromString", "Lcom/posthog/internal/PropertyOperator;", "value", "", "fromStringOrNull", "str", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final PropertyOperator fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            switch (value.hashCode()) {
                case -1949715007:
                    if (value.equals("semver_gte")) {
                        return PropertyOperator.SEMVER_GTE;
                    }
                    break;
                case -1949710202:
                    if (value.equals("semver_lte")) {
                        return PropertyOperator.SEMVER_LTE;
                    }
                    break;
                case -1949708733:
                    if (value.equals("semver_neq")) {
                        return PropertyOperator.SEMVER_NEQ;
                    }
                    break;
                case -1619757284:
                    if (value.equals("not_icontains")) {
                        return PropertyOperator.NOT_ICONTAINS;
                    }
                    break;
                case -1371603576:
                    if (value.equals("icontains")) {
                        return PropertyOperator.ICONTAINS;
                    }
                    break;
                case -1179762114:
                    if (value.equals("is_not")) {
                        return PropertyOperator.IS_NOT;
                    }
                    break;
                case -1179757619:
                    if (value.equals("is_set")) {
                        return PropertyOperator.IS_SET;
                    }
                    break;
                case -1131894720:
                    if (value.equals("is_date_after")) {
                        return PropertyOperator.IS_DATE_AFTER;
                    }
                    break;
                case -1074625044:
                    if (value.equals("semver_caret")) {
                        return PropertyOperator.SEMVER_CARET;
                    }
                    break;
                case -1058692671:
                    if (value.equals("semver_tilde")) {
                        return PropertyOperator.SEMVER_TILDE;
                    }
                    break;
                case -733525037:
                    if (value.equals("flag_evaluates_to")) {
                        return PropertyOperator.FLAG_EVALUATES_TO;
                    }
                    break;
                case -701699685:
                    if (value.equals("is_date_before")) {
                        return PropertyOperator.IS_DATE_BEFORE;
                    }
                    break;
                case -665592095:
                    if (value.equals("is_not_set")) {
                        return PropertyOperator.IS_NOT_SET;
                    }
                    break;
                case -635006255:
                    if (value.equals("semver_wildcard")) {
                        return PropertyOperator.SEMVER_WILDCARD;
                    }
                    break;
                case -339988765:
                    if (value.equals("semver_eq")) {
                        return PropertyOperator.SEMVER_EQ;
                    }
                    break;
                case -339988700:
                    if (value.equals("semver_gt")) {
                        return PropertyOperator.SEMVER_GT;
                    }
                    break;
                case -339988545:
                    if (value.equals("semver_lt")) {
                        return PropertyOperator.SEMVER_LT;
                    }
                    break;
                case 3309:
                    if (value.equals("gt")) {
                        return PropertyOperator.GT;
                    }
                    break;
                case 3365:
                    if (value.equals("in")) {
                        return PropertyOperator.IN;
                    }
                    break;
                case 3464:
                    if (value.equals("lt")) {
                        return PropertyOperator.LT;
                    }
                    break;
                case 102680:
                    if (value.equals("gte")) {
                        return PropertyOperator.GTE;
                    }
                    break;
                case 107485:
                    if (value.equals("lte")) {
                        return PropertyOperator.LTE;
                    }
                    break;
                case 96946943:
                    if (value.equals("exact")) {
                        return PropertyOperator.EXACT;
                    }
                    break;
                case 108392519:
                    if (value.equals("regex")) {
                        return PropertyOperator.REGEX;
                    }
                    break;
                case 1626297307:
                    if (value.equals("not_regex")) {
                        return PropertyOperator.NOT_REGEX;
                    }
                    break;
            }
            return PropertyOperator.UNKNOWN;
        }

        public final PropertyOperator fromStringOrNull(String str) {
            if (str != null) {
                return PropertyOperator.INSTANCE.fromString(str);
            }
            return null;
        }
    }

    public static PropertyOperator valueOf(String str) {
        return (PropertyOperator) Enum.valueOf(PropertyOperator.class, str);
    }

    public static PropertyOperator[] values() {
        return (PropertyOperator[]) $VALUES.clone();
    }
}
