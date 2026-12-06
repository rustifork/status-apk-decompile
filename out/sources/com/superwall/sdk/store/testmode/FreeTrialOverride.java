package com.superwall.sdk.store.testmode;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: FreeTrialOverride.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/superwall/sdk/store/testmode/FreeTrialOverride;", "", "displayName", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "UseDefault", "ForceAvailable", "ForceUnavailable", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class FreeTrialOverride {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FreeTrialOverride[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String displayName;
    public static final FreeTrialOverride UseDefault = new FreeTrialOverride("UseDefault", 0, "Use Default");
    public static final FreeTrialOverride ForceAvailable = new FreeTrialOverride("ForceAvailable", 1, "Force Available");
    public static final FreeTrialOverride ForceUnavailable = new FreeTrialOverride("ForceUnavailable", 2, "Force Unavailable");

    private static final /* synthetic */ FreeTrialOverride[] $values() {
        return new FreeTrialOverride[]{UseDefault, ForceAvailable, ForceUnavailable};
    }

    public static EnumEntries<FreeTrialOverride> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: FreeTrialOverride.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/store/testmode/FreeTrialOverride$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/store/testmode/FreeTrialOverride;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) FreeTrialOverride.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<FreeTrialOverride> serializer() {
            return get$cachedSerializer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createSimpleEnumSerializer("com.superwall.sdk.store.testmode.FreeTrialOverride", values());
    }

    private FreeTrialOverride(String str, int i, String str2) {
        this.displayName = str2;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    static {
        FreeTrialOverride[] freeTrialOverrideArr$values = $values();
        $VALUES = freeTrialOverrideArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(freeTrialOverrideArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.store.testmode.FreeTrialOverride$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FreeTrialOverride._init_$_anonymous_();
            }
        });
    }

    public static FreeTrialOverride valueOf(String str) {
        return (FreeTrialOverride) Enum.valueOf(FreeTrialOverride.class, str);
    }

    public static FreeTrialOverride[] values() {
        return (FreeTrialOverride[]) $VALUES.clone();
    }
}
