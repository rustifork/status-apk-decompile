package com.superwall.sdk.store.testmode.models;

import java.lang.annotation.Annotation;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.SerialName;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SuperwallProduct.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0087\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, d2 = {"Lcom/superwall/sdk/store/testmode/models/SuperwallSubscriptionPeriod;", "", "<init>", "(Ljava/lang/String;I)V", "DAY", "WEEK", "MONTH", "YEAR", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class SuperwallSubscriptionPeriod {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SuperwallSubscriptionPeriod[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerialName("day")
    public static final SuperwallSubscriptionPeriod DAY = new SuperwallSubscriptionPeriod("DAY", 0);

    @SerialName("week")
    public static final SuperwallSubscriptionPeriod WEEK = new SuperwallSubscriptionPeriod("WEEK", 1);

    @SerialName("month")
    public static final SuperwallSubscriptionPeriod MONTH = new SuperwallSubscriptionPeriod("MONTH", 2);

    @SerialName("year")
    public static final SuperwallSubscriptionPeriod YEAR = new SuperwallSubscriptionPeriod("YEAR", 3);

    private static final /* synthetic */ SuperwallSubscriptionPeriod[] $values() {
        return new SuperwallSubscriptionPeriod[]{DAY, WEEK, MONTH, YEAR};
    }

    public static EnumEntries<SuperwallSubscriptionPeriod> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: SuperwallProduct.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/store/testmode/models/SuperwallSubscriptionPeriod$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/store/testmode/models/SuperwallSubscriptionPeriod;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) SuperwallSubscriptionPeriod.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<SuperwallSubscriptionPeriod> serializer() {
            return get$cachedSerializer();
        }
    }

    private SuperwallSubscriptionPeriod(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.superwall.sdk.store.testmode.models.SuperwallSubscriptionPeriod", values(), new String[]{"day", "week", "month", "year"}, new Annotation[][]{null, null, null, null}, null);
    }

    static {
        SuperwallSubscriptionPeriod[] superwallSubscriptionPeriodArr$values = $values();
        $VALUES = superwallSubscriptionPeriodArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(superwallSubscriptionPeriodArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.store.testmode.models.SuperwallSubscriptionPeriod$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SuperwallSubscriptionPeriod._init_$_anonymous_();
            }
        });
    }

    public static SuperwallSubscriptionPeriod valueOf(String str) {
        return (SuperwallSubscriptionPeriod) Enum.valueOf(SuperwallSubscriptionPeriod.class, str);
    }

    public static SuperwallSubscriptionPeriod[] values() {
        return (SuperwallSubscriptionPeriod[]) $VALUES.clone();
    }
}
