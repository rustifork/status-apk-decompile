package io.bidmachine.protobuf.rendering;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.MessageOrBuilder;

/* JADX INFO: loaded from: classes5.dex */
public interface WatermarkConfigurationOrBuilder extends MessageOrBuilder {
    WatermarkAlgorithm getAlgorithm();

    int getAlgorithmValue();

    String getBaseColorRgb();

    ByteString getBaseColorRgbBytes();

    WatermarkLocation getLocation();

    int getLocationValue();

    WatermarkPayloadType getPayloadType();

    int getPayloadTypeValue();
}
