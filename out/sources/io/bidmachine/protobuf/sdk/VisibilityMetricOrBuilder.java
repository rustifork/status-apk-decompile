package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.VisibilityMetric;

/* JADX INFO: loaded from: classes5.dex */
public interface VisibilityMetricOrBuilder extends MessageOrBuilder {
    double getMinVisiblePercentage();

    VisibilityMetric.VisibilityScope getScope();

    int getScopeValue();
}
