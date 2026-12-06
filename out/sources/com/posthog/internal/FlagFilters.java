package com.posthog.internal;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rR\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R!\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/posthog/internal/FlagFilters;", "", "groups", "", "Lcom/posthog/internal/FlagConditionGroup;", "multivariate", "Lcom/posthog/internal/MultiVariateConfig;", "payloads", "", "", "aggregationGroupTypeIndex", "", "<init>", "(Ljava/util/List;Lcom/posthog/internal/MultiVariateConfig;Ljava/util/Map;Ljava/lang/Integer;)V", "getGroups", "()Ljava/util/List;", "getMultivariate", "()Lcom/posthog/internal/MultiVariateConfig;", "getPayloads", "()Ljava/util/Map;", "getAggregationGroupTypeIndex", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlagFilters {

    @SerializedName("aggregation_group_type_index")
    private final Integer aggregationGroupTypeIndex;
    private final List<FlagConditionGroup> groups;
    private final MultiVariateConfig multivariate;
    private final Map<String, Object> payloads;

    public FlagFilters(List<FlagConditionGroup> list, MultiVariateConfig multiVariateConfig, Map<String, ? extends Object> map, Integer num) {
        this.groups = list;
        this.multivariate = multiVariateConfig;
        this.payloads = map;
        this.aggregationGroupTypeIndex = num;
    }

    public final List<FlagConditionGroup> getGroups() {
        return this.groups;
    }

    public final MultiVariateConfig getMultivariate() {
        return this.multivariate;
    }

    public final Map<String, Object> getPayloads() {
        return this.payloads;
    }

    public final Integer getAggregationGroupTypeIndex() {
        return this.aggregationGroupTypeIndex;
    }
}
