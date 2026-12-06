package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogFlagsResponse.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\u0019\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005HÆ\u0003J\u0017\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\fHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001dJ\u008c\u0001\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00052\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001f\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\n\n\u0002\u0010\u001e\u001a\u0004\b\u001c\u0010\u001d¨\u0006-"}, d2 = {"Lcom/posthog/internal/PostHogFlagsResponse;", "Lcom/posthog/internal/PostHogRemoteConfigResponse;", "errorsWhileComputingFlags", "", "featureFlags", "", "", "", "featureFlagPayloads", "flags", "Lcom/posthog/internal/FeatureFlag;", "quotaLimited", "", "requestId", "evaluatedAt", "", "<init>", "(ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)V", "getErrorsWhileComputingFlags", "()Z", "getFeatureFlags", "()Ljava/util/Map;", "getFeatureFlagPayloads", "getFlags", "getQuotaLimited", "()Ljava/util/List;", "getRequestId", "()Ljava/lang/String;", "getEvaluatedAt", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(ZLjava/util/Map;Ljava/util/Map;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)Lcom/posthog/internal/PostHogFlagsResponse;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogFlagsResponse extends PostHogRemoteConfigResponse {
    private final boolean errorsWhileComputingFlags;
    private final Long evaluatedAt;
    private final Map<String, Object> featureFlagPayloads;
    private final Map<String, Object> featureFlags;
    private final Map<String, FeatureFlag> flags;
    private final List<String> quotaLimited;
    private final String requestId;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PostHogFlagsResponse copy$default(PostHogFlagsResponse postHogFlagsResponse, boolean z, Map map, Map map2, Map map3, List list, String str, Long l, int i, Object obj) {
        if ((i & 1) != 0) {
            z = postHogFlagsResponse.errorsWhileComputingFlags;
        }
        if ((i & 2) != 0) {
            map = postHogFlagsResponse.featureFlags;
        }
        if ((i & 4) != 0) {
            map2 = postHogFlagsResponse.featureFlagPayloads;
        }
        if ((i & 8) != 0) {
            map3 = postHogFlagsResponse.flags;
        }
        if ((i & 16) != 0) {
            list = postHogFlagsResponse.quotaLimited;
        }
        if ((i & 32) != 0) {
            str = postHogFlagsResponse.requestId;
        }
        if ((i & 64) != 0) {
            l = postHogFlagsResponse.evaluatedAt;
        }
        String str2 = str;
        Long l2 = l;
        List list2 = list;
        Map map4 = map2;
        return postHogFlagsResponse.copy(z, map, map4, map3, list2, str2, l2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getErrorsWhileComputingFlags() {
        return this.errorsWhileComputingFlags;
    }

    public final Map<String, Object> component2() {
        return this.featureFlags;
    }

    public final Map<String, Object> component3() {
        return this.featureFlagPayloads;
    }

    public final Map<String, FeatureFlag> component4() {
        return this.flags;
    }

    public final List<String> component5() {
        return this.quotaLimited;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Long getEvaluatedAt() {
        return this.evaluatedAt;
    }

    public final PostHogFlagsResponse copy(boolean errorsWhileComputingFlags, Map<String, ? extends Object> featureFlags, Map<String, ? extends Object> featureFlagPayloads, Map<String, FeatureFlag> flags, List<String> quotaLimited, String requestId, Long evaluatedAt) {
        return new PostHogFlagsResponse(errorsWhileComputingFlags, featureFlags, featureFlagPayloads, flags, quotaLimited, requestId, evaluatedAt);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogFlagsResponse)) {
            return false;
        }
        PostHogFlagsResponse postHogFlagsResponse = (PostHogFlagsResponse) other;
        return this.errorsWhileComputingFlags == postHogFlagsResponse.errorsWhileComputingFlags && Intrinsics.areEqual(this.featureFlags, postHogFlagsResponse.featureFlags) && Intrinsics.areEqual(this.featureFlagPayloads, postHogFlagsResponse.featureFlagPayloads) && Intrinsics.areEqual(this.flags, postHogFlagsResponse.flags) && Intrinsics.areEqual(this.quotaLimited, postHogFlagsResponse.quotaLimited) && Intrinsics.areEqual(this.requestId, postHogFlagsResponse.requestId) && Intrinsics.areEqual(this.evaluatedAt, postHogFlagsResponse.evaluatedAt);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.errorsWhileComputingFlags) * 31;
        Map<String, Object> map = this.featureFlags;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, Object> map2 = this.featureFlagPayloads;
        int iHashCode3 = (iHashCode2 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Map<String, FeatureFlag> map3 = this.flags;
        int iHashCode4 = (iHashCode3 + (map3 == null ? 0 : map3.hashCode())) * 31;
        List<String> list = this.quotaLimited;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.requestId;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.evaluatedAt;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        return "PostHogFlagsResponse(errorsWhileComputingFlags=" + this.errorsWhileComputingFlags + ", featureFlags=" + this.featureFlags + ", featureFlagPayloads=" + this.featureFlagPayloads + ", flags=" + this.flags + ", quotaLimited=" + this.quotaLimited + ", requestId=" + this.requestId + ", evaluatedAt=" + this.evaluatedAt + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ PostHogFlagsResponse(boolean r2, java.util.Map r3, java.util.Map r4, java.util.Map r5, java.util.List r6, java.lang.String r7, java.lang.Long r8, int r9, kotlin.jvm.internal.DefaultConstructorMarker r10) {
        /*
            r1 = this;
            r10 = r9 & 1
            if (r10 == 0) goto L5
            r2 = 0
        L5:
            r10 = r9 & 8
            r0 = 0
            if (r10 == 0) goto Lb
            r5 = r0
        Lb:
            r9 = r9 & 16
            r10 = r8
            if (r9 == 0) goto L18
            r8 = r0
            r6 = r4
            r9 = r7
            r4 = r2
            r7 = r5
            r5 = r3
            r3 = r1
            goto L1f
        L18:
            r8 = r6
            r9 = r7
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L1f:
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.posthog.internal.PostHogFlagsResponse.<init>(boolean, java.util.Map, java.util.Map, java.util.Map, java.util.List, java.lang.String, java.lang.Long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    public final boolean getErrorsWhileComputingFlags() {
        return this.errorsWhileComputingFlags;
    }

    public final Map<String, Object> getFeatureFlags() {
        return this.featureFlags;
    }

    public final Map<String, Object> getFeatureFlagPayloads() {
        return this.featureFlagPayloads;
    }

    public final Map<String, FeatureFlag> getFlags() {
        return this.flags;
    }

    public final List<String> getQuotaLimited() {
        return this.quotaLimited;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Long getEvaluatedAt() {
        return this.evaluatedAt;
    }

    public PostHogFlagsResponse(boolean z, Map<String, ? extends Object> map, Map<String, ? extends Object> map2, Map<String, FeatureFlag> map3, List<String> list, String str, Long l) {
        super(null, null, null, null, null, 31, null);
        this.errorsWhileComputingFlags = z;
        this.featureFlags = map;
        this.featureFlagPayloads = map2;
        this.flags = map3;
        this.quotaLimited = list;
        this.requestId = str;
        this.evaluatedAt = l;
    }
}
