package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J\u0017\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0003JK\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001f\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/posthog/internal/LocalEvaluationResponse;", "", "flags", "", "Lcom/posthog/internal/FlagDefinition;", "groupTypeMapping", "", "", "cohorts", "Lcom/posthog/internal/PropertyGroup;", "<init>", "(Ljava/util/List;Ljava/util/Map;Ljava/util/Map;)V", "getFlags", "()Ljava/util/List;", "getGroupTypeMapping", "()Ljava/util/Map;", "getCohorts", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class LocalEvaluationResponse {
    private final Map<String, PropertyGroup> cohorts;
    private final List<FlagDefinition> flags;

    @SerializedName("group_type_mapping")
    private final Map<String, String> groupTypeMapping;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LocalEvaluationResponse copy$default(LocalEvaluationResponse localEvaluationResponse, List list, Map map, Map map2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = localEvaluationResponse.flags;
        }
        if ((i & 2) != 0) {
            map = localEvaluationResponse.groupTypeMapping;
        }
        if ((i & 4) != 0) {
            map2 = localEvaluationResponse.cohorts;
        }
        return localEvaluationResponse.copy(list, map, map2);
    }

    public final List<FlagDefinition> component1() {
        return this.flags;
    }

    public final Map<String, String> component2() {
        return this.groupTypeMapping;
    }

    public final Map<String, PropertyGroup> component3() {
        return this.cohorts;
    }

    public final LocalEvaluationResponse copy(List<FlagDefinition> flags, Map<String, String> groupTypeMapping, Map<String, PropertyGroup> cohorts) {
        return new LocalEvaluationResponse(flags, groupTypeMapping, cohorts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocalEvaluationResponse)) {
            return false;
        }
        LocalEvaluationResponse localEvaluationResponse = (LocalEvaluationResponse) other;
        return Intrinsics.areEqual(this.flags, localEvaluationResponse.flags) && Intrinsics.areEqual(this.groupTypeMapping, localEvaluationResponse.groupTypeMapping) && Intrinsics.areEqual(this.cohorts, localEvaluationResponse.cohorts);
    }

    public int hashCode() {
        List<FlagDefinition> list = this.flags;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.groupTypeMapping;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, PropertyGroup> map2 = this.cohorts;
        return iHashCode2 + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        return "LocalEvaluationResponse(flags=" + this.flags + ", groupTypeMapping=" + this.groupTypeMapping + ", cohorts=" + this.cohorts + ')';
    }

    public LocalEvaluationResponse(List<FlagDefinition> list, Map<String, String> map, Map<String, PropertyGroup> map2) {
        this.flags = list;
        this.groupTypeMapping = map;
        this.cohorts = map2;
    }

    public final List<FlagDefinition> getFlags() {
        return this.flags;
    }

    public final Map<String, String> getGroupTypeMapping() {
        return this.groupTypeMapping;
    }

    public final Map<String, PropertyGroup> getCohorts() {
        return this.cohorts;
    }
}
