package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.OverlapMetric;

/* JADX INFO: loaded from: classes5.dex */
public interface OverlapMetricOrBuilder extends MessageOrBuilder {
    double getMaxOverlapPercentage();

    OverlapMetric.OverlapScope getScope();

    int getScopeValue();
}
