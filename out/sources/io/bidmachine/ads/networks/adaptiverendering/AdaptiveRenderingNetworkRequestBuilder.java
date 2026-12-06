package io.bidmachine.ads.networks.adaptiverendering;

import com.explorestack.protobuf.InvalidProtocolBufferException;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.sun.jna.Callback;
import io.bidmachine.internal.AbstractC6213h;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingTaskPermission;
import io.bidmachine.rendering.model.EventTaskParams;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.utils.NetworkRequestBuilder;
import io.bidmachine.util.network.ByteResponseProcessor;
import io.bidmachine.util.network.Method;
import io.bidmachine.util.network.NetworkError;
import io.bidmachine.util.network.NetworkRequest;
import io.bidmachine.util.network.ProtoRequestProcessor;
import io.bidmachine.util.network.ResponseProcessor;
import java.net.URLConnection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0003\u0013\u0014\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J_\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\f\u001a\u00020\u00042\u001a\u0010\u000f\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, d2 = {"Lio/bidmachine/ads/networks/adaptiverendering/AdaptiveRenderingNetworkRequestBuilder;", "Lio/bidmachine/rendering/utils/NetworkRequestBuilder;", "<init>", "()V", "", "sourceName", "Lio/bidmachine/rendering/model/EventType;", "eventType", "eventValue", "", "Lio/bidmachine/rendering/model/EventTaskParams;", "eventTaskParamsList", "url", "Lkotlin/Function1;", "", Callback.METHOD_NAME, "Lio/bidmachine/util/network/NetworkRequest;", "createRequestPermissionRequest", "(Ljava/lang/String;Lio/bidmachine/rendering/model/EventType;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lio/bidmachine/util/network/NetworkRequest;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdaptiveRenderingNetworkRequestBuilder implements NetworkRequestBuilder {

    private static final class a implements NetworkRequest.Listener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Function1 f9990a;

        public a(Function1 callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.f9990a = callback;
        }

        @Override // io.bidmachine.util.network.NetworkRequest.Listener
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(RenderingTaskPermission renderingTaskPermission) {
            RenderingTaskPermission.Response response;
            List<Rendering.Phase.Event.Task> eventTasksList;
            this.f9990a.invoke((renderingTaskPermission == null || (response = renderingTaskPermission.getResponse()) == null || (eventTasksList = response.getEventTasksList()) == null) ? null : AbstractC6213h.b(eventTasksList));
        }

        @Override // io.bidmachine.util.network.NetworkRequest.Listener
        public void onError(NetworkError networkError) {
            Intrinsics.checkNotNullParameter(networkError, "networkError");
            this.f9990a.invoke(null);
        }
    }

    private static final class b implements ProtoRequestProcessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final EventType f9991a;
        private final String b;
        private final String c;
        private final List d;

        public b(EventType eventType, String sourceName, String str, List eventTaskParamsList) {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(sourceName, "sourceName");
            Intrinsics.checkNotNullParameter(eventTaskParamsList, "eventTaskParamsList");
            this.f9991a = eventType;
            this.b = sourceName;
            this.c = str;
            this.d = eventTaskParamsList;
        }

        @Override // io.bidmachine.util.network.RequestProcessor
        public byte[] getBody() {
            RenderingTaskPermission.Request.Builder builderAddAllEventTasks = RenderingTaskPermission.Request.newBuilder().setEventName(AbstractC6213h.a(this.f9991a)).setEventSource(this.b).addAllEventTasks(AbstractC6213h.a(this.d));
            Intrinsics.checkNotNullExpressionValue(builderAddAllEventTasks, "newBuilder()\n           …ist.mapToEventTaskList())");
            String str = this.c;
            if (str != null) {
                builderAddAllEventTasks.setEventValue(str);
            }
            return RenderingTaskPermission.newBuilder().setRequest(builderAddAllEventTasks).build().toByteArray();
        }

        @Override // io.bidmachine.util.network.ProtoRequestProcessor
        public String getMessageType() {
            return "bidmachine.protobuf.RenderingTaskPermission";
        }
    }

    private static final class c implements ResponseProcessor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ByteResponseProcessor f9992a = new ByteResponseProcessor();

        @Override // io.bidmachine.util.network.ResponseProcessor
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public RenderingTaskPermission process(URLConnection urlConnection) throws InvalidProtocolBufferException {
            Intrinsics.checkNotNullParameter(urlConnection, "urlConnection");
            RenderingTaskPermission from = RenderingTaskPermission.parseFrom(this.f9992a.process(urlConnection));
            Intrinsics.checkNotNullExpressionValue(from, "parseFrom(byteResponsePr…r.process(urlConnection))");
            return from;
        }
    }

    @Override // io.bidmachine.rendering.utils.NetworkRequestBuilder
    public NetworkRequest<?> createRequestPermissionRequest(String sourceName, EventType eventType, String eventValue, List<EventTaskParams> eventTaskParamsList, String url, Function1<? super List<EventTaskParams>, Unit> callback) {
        Intrinsics.checkNotNullParameter(sourceName, "sourceName");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventTaskParamsList, "eventTaskParamsList");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new NetworkRequest.Builder(url, Method.Post).setRequestProcessor(new b(eventType, sourceName, eventValue, eventTaskParamsList)).setResponseProcessor(new c()).setListener(new a(callback)).build();
    }
}
