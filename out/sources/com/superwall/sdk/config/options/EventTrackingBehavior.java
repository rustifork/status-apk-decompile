package com.superwall.sdk.config.options;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.apache.commons.codec.language.bm.Rule;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: EventTrackingBehavior.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000b\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/superwall/sdk/config/options/EventTrackingBehavior;", "", "description", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getDescription", "()Ljava/lang/String;", Rule.ALL, "SUPERWALL_ONLY", "NONE", InAppPurchaseConstants.METHOD_TO_STRING, "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EventTrackingBehavior {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ EventTrackingBehavior[] $VALUES;
    private final String description;
    public static final EventTrackingBehavior ALL = new EventTrackingBehavior(Rule.ALL, 0, "all");
    public static final EventTrackingBehavior SUPERWALL_ONLY = new EventTrackingBehavior("SUPERWALL_ONLY", 1, "superwallOnly");
    public static final EventTrackingBehavior NONE = new EventTrackingBehavior("NONE", 2, "none");

    private static final /* synthetic */ EventTrackingBehavior[] $values() {
        return new EventTrackingBehavior[]{ALL, SUPERWALL_ONLY, NONE};
    }

    public static EnumEntries<EventTrackingBehavior> getEntries() {
        return $ENTRIES;
    }

    private EventTrackingBehavior(String str, int i, String str2) {
        this.description = str2;
    }

    public final String getDescription() {
        return this.description;
    }

    static {
        EventTrackingBehavior[] eventTrackingBehaviorArr$values = $values();
        $VALUES = eventTrackingBehaviorArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eventTrackingBehaviorArr$values);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.description;
    }

    public static EventTrackingBehavior valueOf(String str) {
        return (EventTrackingBehavior) Enum.valueOf(EventTrackingBehavior.class, str);
    }

    public static EventTrackingBehavior[] values() {
        return (EventTrackingBehavior[]) $VALUES.clone();
    }
}
