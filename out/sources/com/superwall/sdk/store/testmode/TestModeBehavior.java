package com.superwall.sdk.store.testmode;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: TestModeBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/store/testmode/TestModeBehavior;", "", "<init>", "(Ljava/lang/String;I)V", "AUTOMATIC", "WHEN_ENABLED_FOR_USER", "NEVER", "ALWAYS", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TestModeBehavior {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TestModeBehavior[] $VALUES;
    public static final TestModeBehavior AUTOMATIC = new TestModeBehavior("AUTOMATIC", 0);
    public static final TestModeBehavior WHEN_ENABLED_FOR_USER = new TestModeBehavior("WHEN_ENABLED_FOR_USER", 1);
    public static final TestModeBehavior NEVER = new TestModeBehavior("NEVER", 2);
    public static final TestModeBehavior ALWAYS = new TestModeBehavior("ALWAYS", 3);

    private static final /* synthetic */ TestModeBehavior[] $values() {
        return new TestModeBehavior[]{AUTOMATIC, WHEN_ENABLED_FOR_USER, NEVER, ALWAYS};
    }

    public static EnumEntries<TestModeBehavior> getEntries() {
        return $ENTRIES;
    }

    private TestModeBehavior(String str, int i) {
    }

    static {
        TestModeBehavior[] testModeBehaviorArr$values = $values();
        $VALUES = testModeBehaviorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(testModeBehaviorArr$values);
    }

    public static TestModeBehavior valueOf(String str) {
        return (TestModeBehavior) Enum.valueOf(TestModeBehavior.class, str);
    }

    public static TestModeBehavior[] values() {
        return (TestModeBehavior[]) $VALUES.clone();
    }
}
