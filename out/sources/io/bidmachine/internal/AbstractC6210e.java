package io.bidmachine.internal;

import io.bidmachine.AdProcessCallback;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.unified.UnifiedAdCallback;
import io.bidmachine.util.SystemComponent;
import io.bidmachine.util.viewabilitytracker.model.ActionEvent;
import io.bidmachine.utils.BMError;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.bidmachine.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6210e implements UnifiedAdCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AdProcessCallback f10801a;

    public AbstractC6210e(AdProcessCallback adProcessCallback) {
        Intrinsics.checkNotNullParameter(adProcessCallback, "adProcessCallback");
        this.f10801a = adProcessCallback;
    }

    public final AdProcessCallback a() {
        return this.f10801a;
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdClicked(SystemComponent systemComponent) {
        this.f10801a.processClicked(systemComponent);
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdExpired() {
        this.f10801a.processExpired();
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdLoadFailed(BMError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f10801a.processLoadFail(error);
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdShowFailed(BMError error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.f10801a.processShowFail(error);
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdShown() {
        this.f10801a.processShown();
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onAdViewabilityEvent(ActionEvent actionEvent, BMError bMError) {
        Intrinsics.checkNotNullParameter(actionEvent, "actionEvent");
        this.f10801a.onNetworkViewabilityEvent(actionEvent, bMError);
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void onBrokenCreativeEvent(Map map) {
        this.f10801a.onBrokenCreativeEvent(map);
    }

    @Override // io.bidmachine.unified.UnifiedAdCallback
    public void setVisibilitySource(VisibilitySource visibilitySource) {
        Intrinsics.checkNotNullParameter(visibilitySource, "visibilitySource");
        this.f10801a.setVisibilitySource(visibilitySource);
    }
}
