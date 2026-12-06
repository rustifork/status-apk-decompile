package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface ViewabilityRuleOrBuilder extends MessageOrBuilder {
    boolean getBillable();

    int getEvent();

    Measurement getMeasurement();

    MeasurementOrBuilder getMeasurementOrBuilder();

    MetricRequirement getRequiredMetrics(int i);

    int getRequiredMetricsCount();

    List<MetricRequirement> getRequiredMetricsList();

    MetricRequirementOrBuilder getRequiredMetricsOrBuilder(int i);

    List<? extends MetricRequirementOrBuilder> getRequiredMetricsOrBuilderList();

    boolean hasMeasurement();
}
