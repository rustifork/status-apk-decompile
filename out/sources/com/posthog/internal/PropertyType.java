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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/posthog/internal/PropertyType;", "", "<init>", "(Ljava/lang/String;I)V", "COHORT", "FLAG", "PERSON", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PropertyType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PropertyType[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    public static final PropertyType COHORT = new PropertyType("COHORT", 0);
    public static final PropertyType FLAG = new PropertyType("FLAG", 1);
    public static final PropertyType PERSON = new PropertyType("PERSON", 2);

    private static final /* synthetic */ PropertyType[] $values() {
        return new PropertyType[]{COHORT, FLAG, PERSON};
    }

    public static EnumEntries<PropertyType> getEntries() {
        return $ENTRIES;
    }

    private PropertyType(String str, int i) {
    }

    static {
        PropertyType[] propertyTypeArr$values = $values();
        $VALUES = propertyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(propertyTypeArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007¨\u0006\n"}, d2 = {"Lcom/posthog/internal/PropertyType$Companion;", "", "<init>", "()V", "fromString", "Lcom/posthog/internal/PropertyType;", "value", "", "fromStringOrNull", "str", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PropertyType fromString(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            int iHashCode = value.hashCode();
            if (iHashCode != -1354961931) {
                if (iHashCode != -991716523) {
                    if (iHashCode == 3145580 && value.equals("flag")) {
                        return PropertyType.FLAG;
                    }
                } else if (value.equals("person")) {
                    return PropertyType.PERSON;
                }
            } else if (value.equals("cohort")) {
                return PropertyType.COHORT;
            }
            return PropertyType.PERSON;
        }

        public final PropertyType fromStringOrNull(String str) {
            if (str != null) {
                return PropertyType.INSTANCE.fromString(str);
            }
            return null;
        }
    }

    public static PropertyType valueOf(String str) {
        return (PropertyType) Enum.valueOf(PropertyType.class, str);
    }

    public static PropertyType[] values() {
        return (PropertyType[]) $VALUES.clone();
    }
}
