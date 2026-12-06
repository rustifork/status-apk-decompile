package com.superwall.sdk.store.abstractions.product.receipt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ReceiptManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/store/abstractions/product/receipt/LatestSubscriptionOfferType;", "", "<init>", "(Ljava/lang/String;I)V", "TRIAL", "CODE", "PROMOTIONAL", "WINBACK", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LatestSubscriptionOfferType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LatestSubscriptionOfferType[] $VALUES;
    public static final LatestSubscriptionOfferType TRIAL = new LatestSubscriptionOfferType("TRIAL", 0);
    public static final LatestSubscriptionOfferType CODE = new LatestSubscriptionOfferType("CODE", 1);
    public static final LatestSubscriptionOfferType PROMOTIONAL = new LatestSubscriptionOfferType("PROMOTIONAL", 2);
    public static final LatestSubscriptionOfferType WINBACK = new LatestSubscriptionOfferType("WINBACK", 3);

    private static final /* synthetic */ LatestSubscriptionOfferType[] $values() {
        return new LatestSubscriptionOfferType[]{TRIAL, CODE, PROMOTIONAL, WINBACK};
    }

    public static EnumEntries<LatestSubscriptionOfferType> getEntries() {
        return $ENTRIES;
    }

    private LatestSubscriptionOfferType(String str, int i) {
    }

    static {
        LatestSubscriptionOfferType[] latestSubscriptionOfferTypeArr$values = $values();
        $VALUES = latestSubscriptionOfferTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(latestSubscriptionOfferTypeArr$values);
    }

    public static LatestSubscriptionOfferType valueOf(String str) {
        return (LatestSubscriptionOfferType) Enum.valueOf(LatestSubscriptionOfferType.class, str);
    }

    public static LatestSubscriptionOfferType[] values() {
        return (LatestSubscriptionOfferType[]) $VALUES.clone();
    }
}
