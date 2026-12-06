package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.MetricRequirement;

/* JADX INFO: loaded from: classes5.dex */
public interface MetricRequirementOrBuilder extends MessageOrBuilder {
    GeometryMetric getGeometry();

    GeometryMetricOrBuilder getGeometryOrBuilder();

    LifecycleMetric getLifecycle();

    LifecycleMetricOrBuilder getLifecycleOrBuilder();

    int getMeasurementIndex();

    MetricRequirement.MetricCase getMetricCase();

    OverlapMetric getOverlap();

    OverlapMetricOrBuilder getOverlapOrBuilder();

    VisibilityMetric getVisibility();

    VisibilityMetricOrBuilder getVisibilityOrBuilder();

    boolean hasGeometry();

    boolean hasLifecycle();

    boolean hasOverlap();

    boolean hasVisibility();
}
