package com.superwall.sdk.logger;

import com.amazon.a.a.o.b;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.devicerequests.internal.DeviceRequestsHelper;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: LogScope.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010 \u001a\u00020!H\u0016j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006\""}, d2 = {"Lcom/superwall/sdk/logger/LogScope;", "", "<init>", "(Ljava/lang/String;I)V", "localizationManager", "bounceButton", "webEntitlements", "customerInfo", "coreData", "configManager", "identityManager", "debugManager", "debugView", "localizationView", "gameControllerManager", DeviceRequestsHelper.DEVICE_INFO_DEVICE, "network", "paywallEvents", "productsManager", "storeKitManager", "placements", b.G, "superwallCore", "transactions", "jsEvaluator", "paywallPresentation", "paywallTransactions", "paywallView", "nativePurchaseController", "cache", "deepLinks", "all", InAppPurchaseConstants.METHOD_TO_STRING, "", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LogScope {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LogScope[] $VALUES;
    public static final LogScope localizationManager = new LogScope("localizationManager", 0);
    public static final LogScope bounceButton = new LogScope("bounceButton", 1);
    public static final LogScope webEntitlements = new LogScope("webEntitlements", 2);
    public static final LogScope customerInfo = new LogScope("customerInfo", 3);
    public static final LogScope coreData = new LogScope("coreData", 4);
    public static final LogScope configManager = new LogScope("configManager", 5);
    public static final LogScope identityManager = new LogScope("identityManager", 6);
    public static final LogScope debugManager = new LogScope("debugManager", 7);
    public static final LogScope debugView = new LogScope("debugView", 8);
    public static final LogScope localizationView = new LogScope("localizationView", 9);
    public static final LogScope gameControllerManager = new LogScope("gameControllerManager", 10);
    public static final LogScope device = new LogScope(DeviceRequestsHelper.DEVICE_INFO_DEVICE, 11);
    public static final LogScope network = new LogScope("network", 12);
    public static final LogScope paywallEvents = new LogScope("paywallEvents", 13);
    public static final LogScope productsManager = new LogScope("productsManager", 14);
    public static final LogScope storeKitManager = new LogScope("storeKitManager", 15);
    public static final LogScope placements = new LogScope("placements", 16);
    public static final LogScope receipts = new LogScope(b.G, 17);
    public static final LogScope superwallCore = new LogScope("superwallCore", 18);
    public static final LogScope transactions = new LogScope("transactions", 19);
    public static final LogScope jsEvaluator = new LogScope("jsEvaluator", 20);
    public static final LogScope paywallPresentation = new LogScope("paywallPresentation", 21);
    public static final LogScope paywallTransactions = new LogScope("paywallTransactions", 22);
    public static final LogScope paywallView = new LogScope("paywallView", 23);
    public static final LogScope nativePurchaseController = new LogScope("nativePurchaseController", 24);
    public static final LogScope cache = new LogScope("cache", 25);
    public static final LogScope deepLinks = new LogScope("deepLinks", 26);
    public static final LogScope all = new LogScope("all", 27);

    private static final /* synthetic */ LogScope[] $values() {
        return new LogScope[]{localizationManager, bounceButton, webEntitlements, customerInfo, coreData, configManager, identityManager, debugManager, debugView, localizationView, gameControllerManager, device, network, paywallEvents, productsManager, storeKitManager, placements, receipts, superwallCore, transactions, jsEvaluator, paywallPresentation, paywallTransactions, paywallView, nativePurchaseController, cache, deepLinks, all};
    }

    public static EnumEntries<LogScope> getEntries() {
        return $ENTRIES;
    }

    private LogScope(String str, int i) {
    }

    static {
        LogScope[] logScopeArr$values = $values();
        $VALUES = logScopeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(logScopeArr$values);
    }

    @Override // java.lang.Enum
    public String toString() {
        return name();
    }

    public static LogScope valueOf(String str) {
        return (LogScope) Enum.valueOf(LogScope.class, str);
    }

    public static LogScope[] values() {
        return (LogScope[]) $VALUES.clone();
    }
}
