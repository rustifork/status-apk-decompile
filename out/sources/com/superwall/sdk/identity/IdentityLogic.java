package com.superwall.sdk.identity;

import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IdentityLogic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0007JD\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\t2\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000b2\u0006\u0010\r\u001a\u00020\u0005J\u001e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\u0005¨\u0006\u0016"}, d2 = {"Lcom/superwall/sdk/identity/IdentityLogic;", "", "<init>", "()V", "generateAlias", "", "generateSeed", "", "mergeAttributes", "", "newAttributes", "", "oldAttributes", "appInstalledAtString", "shouldGetAssignments", "", "isLoggedIn", "neverCalledStaticConfig", "isFirstAppOpen", "sanitize", "userId", "IdentityConfigurationAction", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class IdentityLogic {
    public static final IdentityLogic INSTANCE = new IdentityLogic();

    public final boolean shouldGetAssignments(boolean isLoggedIn, boolean neverCalledStaticConfig, boolean isFirstAppOpen) {
        if (neverCalledStaticConfig) {
            return isLoggedIn || !isFirstAppOpen;
        }
        return false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: IdentityLogic.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/superwall/sdk/identity/IdentityLogic$IdentityConfigurationAction;", "", "<init>", "(Ljava/lang/String;I)V", "RESET", "LOAD_ASSIGNMENTS", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class IdentityConfigurationAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ IdentityConfigurationAction[] $VALUES;
        public static final IdentityConfigurationAction RESET = new IdentityConfigurationAction("RESET", 0);
        public static final IdentityConfigurationAction LOAD_ASSIGNMENTS = new IdentityConfigurationAction("LOAD_ASSIGNMENTS", 1);

        private static final /* synthetic */ IdentityConfigurationAction[] $values() {
            return new IdentityConfigurationAction[]{RESET, LOAD_ASSIGNMENTS};
        }

        public static EnumEntries<IdentityConfigurationAction> getEntries() {
            return $ENTRIES;
        }

        private IdentityConfigurationAction(String str, int i) {
        }

        static {
            IdentityConfigurationAction[] identityConfigurationActionArr$values = $values();
            $VALUES = identityConfigurationActionArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(identityConfigurationActionArr$values);
        }

        public static IdentityConfigurationAction valueOf(String str) {
            return (IdentityConfigurationAction) Enum.valueOf(IdentityConfigurationAction.class, str);
        }

        public static IdentityConfigurationAction[] values() {
            return (IdentityConfigurationAction[]) $VALUES.clone();
        }
    }

    private IdentityLogic() {
    }

    public final String generateAlias() {
        return "$SuperwallAlias:" + UUID.randomUUID();
    }

    public final int generateSeed() {
        return RangesKt.random(RangesKt.until(0, 100), Random.INSTANCE);
    }

    public final Map<String, Object> mergeAttributes(Map<String, ? extends Object> newAttributes, Map<String, ? extends Object> oldAttributes, String appInstalledAtString) {
        Intrinsics.checkNotNullParameter(newAttributes, "newAttributes");
        Intrinsics.checkNotNullParameter(oldAttributes, "oldAttributes");
        Intrinsics.checkNotNullParameter(appInstalledAtString, "appInstalledAtString");
        Map<String, Object> mutableMap = MapsKt.toMutableMap(oldAttributes);
        for (Map.Entry<String, ? extends Object> entry : newAttributes.entrySet()) {
            String key = entry.getKey();
            if (!Intrinsics.areEqual(key, "$is_standard_event") && !Intrinsics.areEqual(key, "$application_installed_at")) {
                if (StringsKt.startsWith$default(key, "$", false, 2, (Object) null)) {
                    key = StringsKt.replace$default(key, "$", "", false, 4, (Object) null);
                }
                Object value = entry.getValue();
                if (value != null) {
                    mutableMap.put(key, value);
                } else {
                    mutableMap.remove(key);
                }
            }
        }
        mutableMap.put("applicationInstalledAt", appInstalledAtString);
        return mutableMap;
    }

    public final String sanitize(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        String string = StringsKt.trim((CharSequence) userId).toString();
        if (string.length() == 0) {
            return null;
        }
        return string;
    }
}
