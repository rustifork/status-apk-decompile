package com.superwall.sdk.store.transactions;

import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: PlayBillingErrors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0081\u0002\u0018\u0000 \u00182\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0018B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0019"}, d2 = {"Lcom/superwall/sdk/store/transactions/PlayBillingErrors;", "", "code", "", "message", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getCode", "()I", "getMessage", "()Ljava/lang/String;", "NETWORK_ERROR", "SERVICE_TIMEOUT", "SERVICE_DISCONNECTED", "FEATURE_NOT_SUPPORTED", "SERVICE_UNAVAILABLE", "BILLING_UNAVAILABLE", "USER_CANCELED", "ITEM_UNAVAILABLE", "DEVELOPER_ERROR", HybridPurchaseLogicBridge.RESULT_ERROR, "ITEM_ALREADY_OWNED", "ITEM_NOT_OWNED", "Companion", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PlayBillingErrors {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PlayBillingErrors[] $VALUES;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final int code;
    private final String message;
    public static final PlayBillingErrors NETWORK_ERROR = new PlayBillingErrors("NETWORK_ERROR", 0, 12, "There was a problem with the network connection. Please check your connection and try again.");
    public static final PlayBillingErrors SERVICE_TIMEOUT = new PlayBillingErrors("SERVICE_TIMEOUT", 1, -3, "The request timed out. This is usually a temporary issue. Please try again.");
    public static final PlayBillingErrors SERVICE_DISCONNECTED = new PlayBillingErrors("SERVICE_DISCONNECTED", 2, -1, "The connection to the Google Play Store was lost. We are attempting to reconnect. Please try again in a few moments.");
    public static final PlayBillingErrors FEATURE_NOT_SUPPORTED = new PlayBillingErrors("FEATURE_NOT_SUPPORTED", 3, -2, "The requested feature is not supported on your device. You may need to update the Play Store app.");
    public static final PlayBillingErrors SERVICE_UNAVAILABLE = new PlayBillingErrors("SERVICE_UNAVAILABLE", 4, 2, "The Google Play Billing service is currently unavailable. This may be a temporary network issue. Please try again.");
    public static final PlayBillingErrors BILLING_UNAVAILABLE = new PlayBillingErrors("BILLING_UNAVAILABLE", 5, 3, "Billing is unavailable. This could be because the Play Store app is not available, you're in an unsupported country, or there's an issue with your payment method. Please check your Google Play account and try again.");
    public static final PlayBillingErrors USER_CANCELED = new PlayBillingErrors("USER_CANCELED", 6, 1, "You have canceled the purchase.");
    public static final PlayBillingErrors ITEM_UNAVAILABLE = new PlayBillingErrors("ITEM_UNAVAILABLE", 7, 4, "This item is not available for purchase. It may not be available in your country or the item is no longer for sale.");
    public static final PlayBillingErrors DEVELOPER_ERROR = new PlayBillingErrors("DEVELOPER_ERROR", 8, 5, "A developer error occurred. Please check the app's configuration.");
    public static final PlayBillingErrors ERROR = new PlayBillingErrors(HybridPurchaseLogicBridge.RESULT_ERROR, 9, 6, "An internal error occurred in the Google Play Store. This might be a temporary issue. Please try again later.");
    public static final PlayBillingErrors ITEM_ALREADY_OWNED = new PlayBillingErrors("ITEM_ALREADY_OWNED", 10, 7, "You already own this item. If you don't see your purchase, please check your purchase history in the Play Store.");
    public static final PlayBillingErrors ITEM_NOT_OWNED = new PlayBillingErrors("ITEM_NOT_OWNED", 11, 8, "You do not own the item you are trying to manage. Please check your purchase history in the Play Store.");

    private static final /* synthetic */ PlayBillingErrors[] $values() {
        return new PlayBillingErrors[]{NETWORK_ERROR, SERVICE_TIMEOUT, SERVICE_DISCONNECTED, FEATURE_NOT_SUPPORTED, SERVICE_UNAVAILABLE, BILLING_UNAVAILABLE, USER_CANCELED, ITEM_UNAVAILABLE, DEVELOPER_ERROR, ERROR, ITEM_ALREADY_OWNED, ITEM_NOT_OWNED};
    }

    public static EnumEntries<PlayBillingErrors> getEntries() {
        return $ENTRIES;
    }

    private PlayBillingErrors(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    static {
        PlayBillingErrors[] playBillingErrorsArr$values = $values();
        $VALUES = playBillingErrorsArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(playBillingErrorsArr$values);
        INSTANCE = new Companion(null);
    }

    /* JADX INFO: compiled from: PlayBillingErrors.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/superwall/sdk/store/transactions/PlayBillingErrors$Companion;", "", "<init>", "()V", "fromCode", "Lcom/superwall/sdk/store/transactions/PlayBillingErrors;", "code", "", "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PlayBillingErrors fromCode(int code) {
            for (PlayBillingErrors playBillingErrors : PlayBillingErrors.values()) {
                if (playBillingErrors.getCode() == code) {
                    return playBillingErrors;
                }
            }
            return null;
        }

        public final PlayBillingErrors fromCode(String code) {
            Integer intOrNull;
            if (code == null || (intOrNull = StringsKt.toIntOrNull(code)) == null) {
                return null;
            }
            return fromCode(intOrNull.intValue());
        }
    }

    public static PlayBillingErrors valueOf(String str) {
        return (PlayBillingErrors) Enum.valueOf(PlayBillingErrors.class, str);
    }

    public static PlayBillingErrors[] values() {
        return (PlayBillingErrors[]) $VALUES.clone();
    }
}
