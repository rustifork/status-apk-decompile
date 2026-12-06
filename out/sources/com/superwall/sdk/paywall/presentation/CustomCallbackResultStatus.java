package com.superwall.sdk.paywall.presentation;

import com.facebook.login.LoginLogger;
import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CustomCallback.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/superwall/sdk/paywall/presentation/CustomCallbackResultStatus;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", HybridPurchaseLogicBridge.RESULT_SUCCESS, "FAILURE", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CustomCallbackResultStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CustomCallbackResultStatus[] $VALUES;
    private final String rawValue;
    public static final CustomCallbackResultStatus SUCCESS = new CustomCallbackResultStatus(HybridPurchaseLogicBridge.RESULT_SUCCESS, 0, "success");
    public static final CustomCallbackResultStatus FAILURE = new CustomCallbackResultStatus("FAILURE", 1, LoginLogger.EVENT_EXTRAS_FAILURE);

    private static final /* synthetic */ CustomCallbackResultStatus[] $values() {
        return new CustomCallbackResultStatus[]{SUCCESS, FAILURE};
    }

    public static EnumEntries<CustomCallbackResultStatus> getEntries() {
        return $ENTRIES;
    }

    private CustomCallbackResultStatus(String str, int i, String str2) {
        this.rawValue = str2;
    }

    public final String getRawValue() {
        return this.rawValue;
    }

    static {
        CustomCallbackResultStatus[] customCallbackResultStatusArr$values = $values();
        $VALUES = customCallbackResultStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(customCallbackResultStatusArr$values);
    }

    public static CustomCallbackResultStatus valueOf(String str) {
        return (CustomCallbackResultStatus) Enum.valueOf(CustomCallbackResultStatus.class, str);
    }

    public static CustomCallbackResultStatus[] values() {
        return (CustomCallbackResultStatus[]) $VALUES.clone();
    }
}
