package io.bidmachine.protobuf.sdk;

import com.explorestack.protobuf.MessageOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface MeasurementOrBuilder extends MessageOrBuilder {
    int getCount();

    int getFailureTimeoutMs();

    int getIntervalMs();

    boolean hasFailureTimeoutMs();
}
