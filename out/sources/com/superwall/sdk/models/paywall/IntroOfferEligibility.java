package com.superwall.sdk.models.paywall;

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
/* JADX INFO: compiled from: IntroOfferEligibility.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/models/paywall/IntroOfferEligibility;", "", "<init>", "(Ljava/lang/String;I)V", "ELIGIBLE", "INELIGIBLE", "AUTOMATIC", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@Serializable
public final class IntroOfferEligibility {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ IntroOfferEligibility[] $VALUES;
    private static final Lazy<KSerializer<Object>> $cachedSerializer$delegate;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;

    @SerialName("eligible")
    public static final IntroOfferEligibility ELIGIBLE = new IntroOfferEligibility("ELIGIBLE", 0);

    @SerialName("ineligible")
    public static final IntroOfferEligibility INELIGIBLE = new IntroOfferEligibility("INELIGIBLE", 1);

    @SerialName("automatic")
    public static final IntroOfferEligibility AUTOMATIC = new IntroOfferEligibility("AUTOMATIC", 2);

    private static final /* synthetic */ IntroOfferEligibility[] $values() {
        return new IntroOfferEligibility[]{ELIGIBLE, INELIGIBLE, AUTOMATIC};
    }

    public static EnumEntries<IntroOfferEligibility> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: compiled from: IntroOfferEligibility.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/superwall/sdk/models/paywall/IntroOfferEligibility$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/superwall/sdk/models/paywall/IntroOfferEligibility;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) IntroOfferEligibility.$cachedSerializer$delegate.getValue();
        }

        public final KSerializer<IntroOfferEligibility> serializer() {
            return get$cachedSerializer();
        }
    }

    private IntroOfferEligibility(String str, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ KSerializer _init_$_anonymous_() {
        return EnumsKt.createAnnotatedEnumSerializer("com.superwall.sdk.models.paywall.IntroOfferEligibility", values(), new String[]{"eligible", "ineligible", "automatic"}, new Annotation[][]{null, null, null}, null);
    }

    static {
        IntroOfferEligibility[] introOfferEligibilityArr$values = $values();
        $VALUES = introOfferEligibilityArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(introOfferEligibilityArr$values);
        INSTANCE = new Companion(null);
        $cachedSerializer$delegate = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.superwall.sdk.models.paywall.IntroOfferEligibility$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IntroOfferEligibility._init_$_anonymous_();
            }
        });
    }

    public static IntroOfferEligibility valueOf(String str) {
        return (IntroOfferEligibility) Enum.valueOf(IntroOfferEligibility.class, str);
    }

    public static IntroOfferEligibility[] values() {
        return (IntroOfferEligibility[]) $VALUES.clone();
    }
}
