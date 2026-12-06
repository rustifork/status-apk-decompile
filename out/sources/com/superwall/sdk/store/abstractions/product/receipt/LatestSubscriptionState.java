package com.superwall.sdk.store.abstractions.product.receipt;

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
/* JADX INFO: compiled from: LatestSubscriptionState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0087\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u000b"}, d2 = {"Lcom/superwall/sdk/store/abstractions/product/receipt/LatestSubscriptionState;", "", "<init>", "(Ljava/lang/String;I)V", "GRACE_PERIOD", "EXPIRED", "SUBSCRIBED", "BILLING_RETRY", "REVOKED", "UNKNOWN", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class LatestSubscriptionState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LatestSubscriptionState[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerialName("grace_period")
    public static final LatestSubscriptionState GRACE_PERIOD = new LatestSubscriptionState("GRACE_PERIOD", 0);

    @SerialName("expired")
    public static final LatestSubscriptionState EXPIRED = new LatestSubscriptionState("EXPIRED", 1);

    @SerialName("subscribed")
    public static final LatestSubscriptionState SUBSCRIBED = new LatestSubscriptionState("SUBSCRIBED", 2);

    @SerialName("billing_retry")
    public static final LatestSubscriptionState BILLING_RETRY = new LatestSubscriptionState("BILLING_RETRY", 3);

    @SerialName("revoked")
    public static final LatestSubscriptionState REVOKED = new LatestSubscriptionState("REVOKED", 4);

    @SerialName("unknown")
    public static final LatestSubscriptionState UNKNOWN = new LatestSubscriptionState("UNKNOWN", 5);

    private static final /* synthetic */ LatestSubscriptionState[] $values() {
        return new LatestSubscriptionState[]{GRACE_PERIOD, EXPIRED, SUBSCRIBED, BILLING_RETRY, REVOKED, UNKNOWN};
    }

    public static EnumEntries<LatestSubscriptionState> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: LatestSubscriptionState.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/store/abstractions/product/receipt/LatestSubscriptionState$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/store/abstractions/product/receipt/LatestSubscriptionState;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) LatestSubscriptionState.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<LatestSubscriptionState> serializer() {
            return get$cachedSerializer();
        }
    }

    private LatestSubscriptionState(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.superwall.sdk.store.abstractions.product.receipt.LatestSubscriptionState", values(), new String[]{"grace_period", "expired", "subscribed", "billing_retry", "revoked", "unknown"}, new Annotation[][]{null, null, null, null, null, null}, null);
    }

    static {
        LatestSubscriptionState[] latestSubscriptionStateArr$values = $values();
        $VALUES = latestSubscriptionStateArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(latestSubscriptionStateArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.store.abstractions.product.receipt.LatestSubscriptionState$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LatestSubscriptionState._init_$_anonymous_();
            }
        });
    }

    public static LatestSubscriptionState valueOf(String str) {
        return (LatestSubscriptionState) Enum.valueOf(LatestSubscriptionState.class, str);
    }

    public static LatestSubscriptionState[] values() {
        return (LatestSubscriptionState[]) $VALUES.clone();
    }
}
