package com.reactnativeavoidsoftinput.events;

import kotlin.Metadata;

/* JADX INFO: compiled from: AvoidSoftInputHeightChangedEvent.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016¨\u0006\u000b"}, d2 = {"Lcom/reactnativeavoidsoftinput/events/AvoidSoftInputHeightChangedEvent;", "Lcom/reactnativeavoidsoftinput/events/BaseAvoidSoftInputEvent;", "surfaceId", "", "viewTag", "height", "<init>", "(III)V", "getEventName", "", "Companion", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AvoidSoftInputHeightChangedEvent extends BaseAvoidSoftInputEvent {
    public static final String NAME = "topSoftInputHeightChange";

    public AvoidSoftInputHeightChangedEvent(int i, int i2, int i3) {
        super(i, i2, i3);
    }

    @Override // com.facebook.react.uimanager.events.Event
    public String getEventName() {
        return NAME;
    }
}
