package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import com.posthog.PostHogEvent;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogBatchEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J/\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR \u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/posthog/internal/PostHogBatchEvent;", "", "apiKey", "", "batch", "", "Lcom/posthog/PostHogEvent;", "sentAt", "Ljava/util/Date;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/Date;)V", "getApiKey", "()Ljava/lang/String;", "getBatch", "()Ljava/util/List;", "getSentAt", "()Ljava/util/Date;", "setSentAt", "(Ljava/util/Date;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogBatchEvent {

    @SerializedName("api_key")
    private final String apiKey;
    private final List<PostHogEvent> batch;

    @SerializedName("sent_at")
    private Date sentAt;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogBatchEvent copy$default(PostHogBatchEvent postHogBatchEvent, String str, List list, Date date, int i, Object obj) {
        if ((i & 1) != 0) {
            str = postHogBatchEvent.apiKey;
        }
        if ((i & 2) != 0) {
            list = postHogBatchEvent.batch;
        }
        if ((i & 4) != 0) {
            date = postHogBatchEvent.sentAt;
        }
        return postHogBatchEvent.copy(str, list, date);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getApiKey() {
        return this.apiKey;
    }

    public final List<PostHogEvent> component2() {
        return this.batch;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Date getSentAt() {
        return this.sentAt;
    }

    public final PostHogBatchEvent copy(String apiKey, List<PostHogEvent> batch, Date sentAt) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(batch, "batch");
        return new PostHogBatchEvent(apiKey, batch, sentAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogBatchEvent)) {
            return false;
        }
        PostHogBatchEvent postHogBatchEvent = (PostHogBatchEvent) other;
        return Intrinsics.areEqual(this.apiKey, postHogBatchEvent.apiKey) && Intrinsics.areEqual(this.batch, postHogBatchEvent.batch) && Intrinsics.areEqual(this.sentAt, postHogBatchEvent.sentAt);
    }

    public int hashCode() {
        int iHashCode = ((this.apiKey.hashCode() * 31) + this.batch.hashCode()) * 31;
        Date date = this.sentAt;
        return iHashCode + (date == null ? 0 : date.hashCode());
    }

    public String toString() {
        return "PostHogBatchEvent(apiKey=" + this.apiKey + ", batch=" + this.batch + ", sentAt=" + this.sentAt + ')';
    }

    public PostHogBatchEvent(String apiKey, List<PostHogEvent> batch, Date date) {
        Intrinsics.checkNotNullParameter(apiKey, "apiKey");
        Intrinsics.checkNotNullParameter(batch, "batch");
        this.apiKey = apiKey;
        this.batch = batch;
        this.sentAt = date;
    }

    public /* synthetic */ PostHogBatchEvent(String str, List list, Date date, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, list, (i & 4) != 0 ? null : date);
    }

    public final String getApiKey() {
        return this.apiKey;
    }

    public final List<PostHogEvent> getBatch() {
        return this.batch;
    }

    public final Date getSentAt() {
        return this.sentAt;
    }

    public final void setSentAt(Date date) {
        this.sentAt = date;
    }
}
