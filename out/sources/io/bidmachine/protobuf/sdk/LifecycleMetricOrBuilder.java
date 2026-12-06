package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.sdk.LifecycleMetric;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public interface LifecycleMetricOrBuilder extends MessageOrBuilder {
    LifecycleMetric.LifecycleState getRequiredStates(int i);

    int getRequiredStatesCount();

    List<LifecycleMetric.LifecycleState> getRequiredStatesList();

    int getRequiredStatesValue(int i);

    List<Integer> getRequiredStatesValueList();
}
