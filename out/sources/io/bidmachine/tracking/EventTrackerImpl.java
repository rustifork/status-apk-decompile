package io.bidmachine.tracking;

import com.explorestack.protobuf.Struct;
import io.bidmachine.AdsType;
import io.bidmachine.ApiRequest;
import io.bidmachine.TrackEventType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.core.TimeManager;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.analytics.events.SDKEvent;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.ProtoUtils;
import io.bidmachine.utils.ProtoUtilsKt;
import io.bidmachine.utils.lazy.LazyValue;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0013\b\u0016\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J@\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016Ji\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010!2\b\u0010\"\u001a\u0004\u0018\u00010#2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010$J\f\u0010%\u001a\u00020&*\u00020\u0012H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lio/bidmachine/tracking/EventTrackerImpl;", "Lio/bidmachine/tracking/EventTracker;", "()V", "defaultEventConfiguration", "Lio/bidmachine/protobuf/AdExtension$EventConfiguration;", "(Lio/bidmachine/protobuf/AdExtension$EventConfiguration;)V", "setDefaultEventConfiguration", "", "trackEvent", "trackingObject", "Lio/bidmachine/tracking/TrackingObject;", "trackEventType", "Lio/bidmachine/TrackEventType;", "trackEventInfo", "Lio/bidmachine/tracking/TrackEventInfo;", "adsType", "Lio/bidmachine/AdsType;", "bmError", "Lio/bidmachine/utils/BMError;", "eventData", "Lio/bidmachine/tracking/EventData;", "trySendEvent", "", "eventConfiguration", "action", "", "isBillable", "startTimeMs", "", "finishTimeMs", "networkName", "", "price", "", "customParams", "Lcom/explorestack/protobuf/Struct;", "(Lio/bidmachine/protobuf/AdExtension$EventConfiguration;IZJJLio/bidmachine/AdsType;Ljava/lang/String;Ljava/lang/Double;Lcom/explorestack/protobuf/Struct;Lio/bidmachine/utils/BMError;)Z", "toErrorData", "Lio/bidmachine/protobuf/sdk/Error$Data;", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class EventTrackerImpl implements EventTracker {
    private AdExtension.EventConfiguration defaultEventConfiguration;

    public EventTrackerImpl() {
        this(null);
    }

    private final Error.Data toErrorData(BMError bMError) {
        Error.Data dataBuild = Error.Data.newBuilder().setCode(bMError.getCode()).setDescription(bMError.getMessage()).build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "newBuilder()\n           …age)\n            .build()");
        return dataBuild;
    }

    private final boolean trySendEvent(AdExtension.EventConfiguration eventConfiguration, final int action, boolean isBillable, long startTimeMs, long finishTimeMs, AdsType adsType, String networkName, Double price, Struct customParams, final BMError bmError) {
        String url;
        if (eventConfiguration != null) {
            try {
                if (eventConfiguration.getActionsList().contains(Integer.valueOf(action)) && (url = eventConfiguration.getUrl()) != null && url.length() != 0) {
                    if (bmError == null) {
                        Logger.d((LazyValue<String>) new LazyValue() { // from class: io.bidmachine.tracking.EventTrackerImpl$$ExternalSyntheticLambda0
                            @Override // io.bidmachine.utils.lazy.LazyValue
                            public final Object get() {
                                return EventTrackerImpl.trySendEvent$lambda$0(action);
                            }
                        });
                    } else {
                        Logger.d((LazyValue<String>) new LazyValue() { // from class: io.bidmachine.tracking.EventTrackerImpl$$ExternalSyntheticLambda1
                            @Override // io.bidmachine.utils.lazy.LazyValue
                            public final Object get() {
                                return EventTrackerImpl.trySendEvent$lambda$1(action, bmError);
                            }
                        });
                    }
                    SDKEvent.Builder finishTime = SDKEvent.newBuilder().setAction(action).setBillable(isBillable).setContext(eventConfiguration.getContext()).setStartTime(ProtoUtils.msToTimestamp(startTimeMs)).setFinishTime(ProtoUtils.msToTimestamp(finishTimeMs));
                    if (adsType != null) {
                        finishTime.setAdType(ProtoUtilsKt.toProtoStringValue(adsType.name()));
                    }
                    if (networkName != null && networkName.length() != 0) {
                        finishTime.setNetwork(ProtoUtilsKt.toProtoStringValue(networkName));
                    }
                    if (price != null) {
                        finishTime.setPrice(price.doubleValue());
                    }
                    if (customParams != null) {
                        finishTime.setCustomParams(customParams);
                    }
                    if (bmError != null) {
                        Error.Builder error = Error.newBuilder().setError(toErrorData(bmError));
                        Intrinsics.checkNotNullExpressionValue(error, "newBuilder()\n           …or(bmError.toErrorData())");
                        BMError errorExtension = bmError.getErrorExtension();
                        if (errorExtension != null) {
                            error.setReason(toErrorData(errorExtension));
                        }
                        finishTime.setError(error);
                    }
                    new ApiRequest.Builder().url(url).setMethod(NetworkRequest.Method.Post).setDataBinder(new ApiRequest.ApiEventDataBinder()).setRequestData(finishTime.build()).request();
                    return true;
                }
                return false;
            } catch (Throwable th) {
                Logger.w(th);
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trySendEvent$lambda$0(int i) {
        return "Sending event to server - " + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String trySendEvent$lambda$1(int i, BMError bMError) {
        return "Sending error event to server - " + i + ", error - " + bMError;
    }

    public final void setDefaultEventConfiguration(AdExtension.EventConfiguration defaultEventConfiguration) {
        if (defaultEventConfiguration == AdExtension.EventConfiguration.getDefaultInstance()) {
            defaultEventConfiguration = null;
        }
        this.defaultEventConfiguration = defaultEventConfiguration;
    }

    @Override // io.bidmachine.tracking.EventTracker
    public void trackEvent(TrackingObject trackingObject, TrackEventType trackEventType, TrackEventInfo trackEventInfo, AdsType adsType, BMError bmError, EventData eventData) {
        long jCurrentTimeMillis;
        long finishTimeMs;
        boolean isBillable;
        String networkName;
        Double price;
        Struct customParams;
        Intrinsics.checkNotNullParameter(trackingObject, "trackingObject");
        Intrinsics.checkNotNullParameter(trackEventType, "trackEventType");
        if (bmError == null || bmError.isTrackError()) {
            if (trackEventInfo != null) {
                jCurrentTimeMillis = trackEventInfo.getStartTimeMs();
                finishTimeMs = trackEventInfo.getFinishTimeMs();
            } else {
                jCurrentTimeMillis = TimeManager.currentTimeMillis();
                finishTimeMs = jCurrentTimeMillis;
            }
            if (eventData != null) {
                isBillable = eventData.getIsBillable();
                networkName = eventData.getNetworkName();
                price = eventData.getPrice();
                customParams = eventData.getCustomParams();
            } else {
                isBillable = false;
                networkName = null;
                price = null;
                customParams = null;
            }
            boolean z = isBillable;
            int actionValue = trackEventType.getActionValue();
            if (trySendEvent(trackingObject.getEventConfiguration(), actionValue, z, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bmError)) {
                return;
            }
            trySendEvent(this.defaultEventConfiguration, actionValue, z, jCurrentTimeMillis, finishTimeMs, adsType, networkName, price, customParams, bmError);
        }
    }

    public EventTrackerImpl(AdExtension.EventConfiguration eventConfiguration) {
        setDefaultEventConfiguration(eventConfiguration);
    }

    public /* synthetic */ EventTrackerImpl(AdExtension.EventConfiguration eventConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : eventConfiguration);
    }
}
