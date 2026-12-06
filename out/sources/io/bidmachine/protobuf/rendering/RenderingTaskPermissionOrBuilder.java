package io.bidmachine.protobuf.rendering;

import com.explorestack.protobuf.MessageOrBuilder;
import io.bidmachine.protobuf.rendering.RenderingTaskPermission;

/* JADX INFO: loaded from: classes5.dex */
public interface RenderingTaskPermissionOrBuilder extends MessageOrBuilder {
    RenderingTaskPermission.PayloadOneofCase getPayloadOneofCase();

    RenderingTaskPermission.Request getRequest();

    RenderingTaskPermission.RequestOrBuilder getRequestOrBuilder();

    RenderingTaskPermission.Response getResponse();

    RenderingTaskPermission.ResponseOrBuilder getResponseOrBuilder();

    boolean hasRequest();

    boolean hasResponse();
}
