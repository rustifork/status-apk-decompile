package com.superwall.sdk.store.abstractions.product.receipt;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: EntitlementTransaction.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/store/abstractions/product/receipt/EntitlementTransactionType;", "", "<init>", "(Ljava/lang/String;I)V", "CONSUMABLE", "NON_CONSUMABLE", "AUTO_RENEWABLE", "NON_RENEWABLE", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EntitlementTransactionType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EntitlementTransactionType[] $VALUES;
    public static final EntitlementTransactionType CONSUMABLE = new EntitlementTransactionType("CONSUMABLE", 0);
    public static final EntitlementTransactionType NON_CONSUMABLE = new EntitlementTransactionType("NON_CONSUMABLE", 1);
    public static final EntitlementTransactionType AUTO_RENEWABLE = new EntitlementTransactionType("AUTO_RENEWABLE", 2);
    public static final EntitlementTransactionType NON_RENEWABLE = new EntitlementTransactionType("NON_RENEWABLE", 3);

    private static final /* synthetic */ EntitlementTransactionType[] $values() {
        return new EntitlementTransactionType[]{CONSUMABLE, NON_CONSUMABLE, AUTO_RENEWABLE, NON_RENEWABLE};
    }

    public static EnumEntries<EntitlementTransactionType> getEntries() {
        return $ENTRIES;
    }

    private EntitlementTransactionType(String str, int i) {
    }

    static {
        EntitlementTransactionType[] entitlementTransactionTypeArr$values = $values();
        $VALUES = entitlementTransactionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(entitlementTransactionTypeArr$values);
    }

    public static EntitlementTransactionType valueOf(String str) {
        return (EntitlementTransactionType) Enum.valueOf(EntitlementTransactionType.class, str);
    }

    public static EntitlementTransactionType[] values() {
        return (EntitlementTransactionType[]) $VALUES.clone();
    }
}
