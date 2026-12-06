package com.reactnativeavoidsoftinput.listeners;

import com.reactnativeavoidsoftinput.AvoidSoftInputView;
import kotlin.Metadata;

/* JADX INFO: compiled from: SoftInputListener.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0018\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J \u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\nH&¨\u0006\u000b"}, d2 = {"Lcom/reactnativeavoidsoftinput/listeners/SoftInputListener;", "", AvoidSoftInputView.ON_SOFT_INPUT_SHOWN, "", "from", "", "to", AvoidSoftInputView.ON_SOFT_INPUT_HIDDEN, AvoidSoftInputView.ON_SOFT_INPUT_HEIGHT_CHANGE, "isOrientationChanged", "", "react-native-avoid-softinput_reactnative81Release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SoftInputListener {
    void onSoftInputHeightChange(int from, int to, boolean isOrientationChanged);

    void onSoftInputHidden(int from, int to);

    void onSoftInputShown(int from, int to);
}
