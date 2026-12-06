package com.posthog;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.messaging.Constants;
import com.google.gson.annotations.SerializedName;
import com.posthog.internal.errortracking.ThrowableCoercer;
import com.posthog.vendor.uuid.TimeBasedEpochGenerator;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsEntry;
import java.util.Date;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020&J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\u0017\u0010*\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006HÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0017\u0010/\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000eHÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0087\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\n2\u0016\b\u0002\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u00102\u001a\u00020&2\b\u00103\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00104\u001a\u000205HÖ\u0001J\t\u00106\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u001e\u0010\f\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u001aR*\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u0016R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0013\"\u0004\b#\u0010$¨\u00067"}, d2 = {"Lcom/posthog/PostHogEvent;", "", "event", "", "distinctId", DiagnosticsEntry.PROPERTIES_KEY, "", "timestamp", "Ljava/util/Date;", "uuid", "Ljava/util/UUID;", "type", "messageId", "set", "", "apiKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Date;Ljava/util/UUID;Ljava/lang/String;Ljava/util/UUID;Ljava/util/Map;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getDistinctId", "getProperties", "()Ljava/util/Map;", "getTimestamp", "()Ljava/util/Date;", "getUuid", "()Ljava/util/UUID;", "getType$annotations", "()V", "getType", "getMessageId$annotations", "getMessageId", "getSet$annotations", "getSet", "getApiKey", "setApiKey", "(Ljava/lang/String;)V", "isExceptionEvent", "", "isFatalExceptionEvent", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogEvent {

    @SerializedName("api_key")
    private String apiKey;

    @SerializedName("distinct_id")
    private final String distinctId;
    private final String event;

    @SerializedName(Constants.MessagePayloadKeys.MSGID_SERVER)
    private final UUID messageId;
    private final Map<String, Object> properties;

    @SerializedName("$set")
    private final Map<String, Object> set;
    private final Date timestamp;
    private final String type;
    private final UUID uuid;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogEvent copy$default(PostHogEvent postHogEvent, String str, String str2, Map map, Date date, UUID uuid, String str3, UUID uuid2, Map map2, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postHogEvent.event;
        }
        if ((i & 2) != 0) {
            str2 = postHogEvent.distinctId;
        }
        if ((i & 4) != 0) {
            map = postHogEvent.properties;
        }
        if ((i & 8) != 0) {
            date = postHogEvent.timestamp;
        }
        if ((i & 16) != 0) {
            uuid = postHogEvent.uuid;
        }
        if ((i & 32) != 0) {
            str3 = postHogEvent.type;
        }
        if ((i & 64) != 0) {
            uuid2 = postHogEvent.messageId;
        }
        if ((i & 128) != 0) {
            map2 = postHogEvent.set;
        }
        if ((i & 256) != 0) {
            str4 = postHogEvent.apiKey;
        }
        Map map3 = map2;
        String str5 = str4;
        String str6 = str3;
        UUID uuid3 = uuid2;
        UUID uuid4 = uuid;
        Map map4 = map;
        return postHogEvent.copy(str, str2, map4, date, uuid4, str6, uuid3, map3, str5);
    }

    @Deprecated(message = "Do not use it, prefer [uuid]")
    public static /* synthetic */ void getMessageId$annotations() {
    }

    @Deprecated(message = "Do not use it, prefer [properties]")
    public static /* synthetic */ void getSet$annotations() {
    }

    @Deprecated(message = "Do not use")
    public static /* synthetic */ void getType$annotations() {
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEvent() {
        return this.event;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDistinctId() {
        return this.distinctId;
    }

    public final Map<String, Object> component3() {
        return this.properties;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Date getTimestamp() {
        return this.timestamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final UUID getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final UUID getMessageId() {
        return this.messageId;
    }

    public final Map<String, Object> component8() {
        return this.set;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    public final PostHogEvent copy(String event, String distinctId, Map<String, Object> properties, Date timestamp, UUID uuid, String type, UUID messageId, Map<String, ? extends Object> set, String apiKey) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        return new PostHogEvent(event, distinctId, properties, timestamp, uuid, type, messageId, set, apiKey);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogEvent)) {
            return false;
        }
        PostHogEvent postHogEvent = (PostHogEvent) other;
        return Intrinsics.areEqual(this.event, postHogEvent.event) && Intrinsics.areEqual(this.distinctId, postHogEvent.distinctId) && Intrinsics.areEqual(this.properties, postHogEvent.properties) && Intrinsics.areEqual(this.timestamp, postHogEvent.timestamp) && Intrinsics.areEqual(this.uuid, postHogEvent.uuid) && Intrinsics.areEqual(this.type, postHogEvent.type) && Intrinsics.areEqual(this.messageId, postHogEvent.messageId) && Intrinsics.areEqual(this.set, postHogEvent.set) && Intrinsics.areEqual(this.apiKey, postHogEvent.apiKey);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.distinctId.hashCode()) * 31;
        Map<String, Object> map = this.properties;
        int iHashCode2 = (((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.timestamp.hashCode()) * 31;
        UUID uuid = this.uuid;
        int iHashCode3 = (iHashCode2 + (uuid == null ? 0 : uuid.hashCode())) * 31;
        String str = this.type;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        UUID uuid2 = this.messageId;
        int iHashCode5 = (iHashCode4 + (uuid2 == null ? 0 : uuid2.hashCode())) * 31;
        Map<String, Object> map2 = this.set;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.apiKey;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "PostHogEvent(event=" + this.event + ", distinctId=" + this.distinctId + ", properties=" + this.properties + ", timestamp=" + this.timestamp + ", uuid=" + this.uuid + ", type=" + this.type + ", messageId=" + this.messageId + ", set=" + this.set + ", apiKey=" + this.apiKey + ')';
    }

    public PostHogEvent(String event, String distinctId, Map<String, Object> map, Date timestamp, UUID uuid, String str, UUID uuid2, Map<String, ? extends Object> map2, String str2) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(distinctId, "distinctId");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        this.event = event;
        this.distinctId = distinctId;
        this.properties = map;
        this.timestamp = timestamp;
        this.uuid = uuid;
        this.type = str;
        this.messageId = uuid2;
        this.set = map2;
        this.apiKey = str2;
    }

    public final String getEvent() {
        return this.event;
    }

    public final String getDistinctId() {
        return this.distinctId;
    }

    public final Map<String, Object> getProperties() {
        return this.properties;
    }

    public /* synthetic */ PostHogEvent(String str, String str2, Map map, Date date, UUID uuid, String str3, UUID uuid2, Map map2, String str4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : map, (i & 8) != 0 ? new Date() : date, (i & 16) != 0 ? TimeBasedEpochGenerator.INSTANCE.generate() : uuid, (i & 32) != 0 ? null : str3, (i & 64) != 0 ? null : uuid2, (i & 128) != 0 ? null : map2, (i & 256) != 0 ? null : str4);
    }

    public final Date getTimestamp() {
        return this.timestamp;
    }

    public final UUID getUuid() {
        return this.uuid;
    }

    public final String getType() {
        return this.type;
    }

    public final UUID getMessageId() {
        return this.messageId;
    }

    public final Map<String, Object> getSet() {
        return this.set;
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final void setApiKey(String str) {
        this.apiKey = str;
    }

    public final boolean isExceptionEvent() {
        return Intrinsics.areEqual(this.event, PostHogEventName.EXCEPTION.getEvent());
    }

    public final boolean isFatalExceptionEvent() {
        if (!isExceptionEvent()) {
            return false;
        }
        Map<String, Object> map = this.properties;
        return Intrinsics.areEqual(map != null ? map.get(ThrowableCoercer.EXCEPTION_LEVEL_ATTRIBUTE) : null, ThrowableCoercer.EXCEPTION_LEVEL_FATAL);
    }
}
