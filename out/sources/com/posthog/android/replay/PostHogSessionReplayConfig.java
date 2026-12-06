package com.posthog.android.replay;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PostHogSessionReplayConfig.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u001e\u0018\u00002\u00020\u0001B]\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R$\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u000b\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001e\u0010\f\u001a\u0004\u0018\u00010\rX\u0086\u000e¢\u0006\u0010\n\u0002\u0010*\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)¨\u0006+"}, d2 = {"Lcom/posthog/android/replay/PostHogSessionReplayConfig;", "", "maskAllTextInputs", "", "maskAllImages", "captureLogcat", "drawableConverter", "Lcom/posthog/android/replay/PostHogDrawableConverter;", "screenshot", "debouncerDelayMs", "", "throttleDelayMs", "sampleRate", "", "<init>", "(ZZZLcom/posthog/android/replay/PostHogDrawableConverter;ZJJLjava/lang/Double;)V", "getMaskAllTextInputs", "()Z", "setMaskAllTextInputs", "(Z)V", "getMaskAllImages", "setMaskAllImages", "getCaptureLogcat", "setCaptureLogcat", "getDrawableConverter", "()Lcom/posthog/android/replay/PostHogDrawableConverter;", "setDrawableConverter", "(Lcom/posthog/android/replay/PostHogDrawableConverter;)V", "getScreenshot", "setScreenshot", "getDebouncerDelayMs$annotations", "()V", "getDebouncerDelayMs", "()J", "setDebouncerDelayMs", "(J)V", "getThrottleDelayMs", "setThrottleDelayMs", "getSampleRate", "()Ljava/lang/Double;", "setSampleRate", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSessionReplayConfig {
    private boolean captureLogcat;
    private long debouncerDelayMs;
    private PostHogDrawableConverter drawableConverter;
    private boolean maskAllImages;
    private boolean maskAllTextInputs;
    private Double sampleRate;
    private boolean screenshot;
    private long throttleDelayMs;

    public PostHogSessionReplayConfig() {
        this(false, false, false, null, false, 0L, 0L, null, 255, null);
    }

    public PostHogSessionReplayConfig(boolean z) {
        this(z, false, false, null, false, 0L, 0L, null, 254, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2) {
        this(z, z2, false, null, false, 0L, 0L, null, 252, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3) {
        this(z, z2, z3, null, false, 0L, 0L, null, 248, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter) {
        this(z, z2, z3, postHogDrawableConverter, false, 0L, 0L, null, 240, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter, boolean z4) {
        this(z, z2, z3, postHogDrawableConverter, z4, 0L, 0L, null, 224, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter, boolean z4, long j) {
        this(z, z2, z3, postHogDrawableConverter, z4, j, 0L, null, 192, null);
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter, boolean z4, long j, long j2) {
        this(z, z2, z3, postHogDrawableConverter, z4, j, j2, null, 128, null);
    }

    @Deprecated(message = "Use throttleDelayMs instead")
    public static /* synthetic */ void getDebouncerDelayMs$annotations() {
    }

    public PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter, boolean z4, long j, long j2, Double d) {
        this.maskAllTextInputs = z;
        this.maskAllImages = z2;
        this.captureLogcat = z3;
        this.drawableConverter = postHogDrawableConverter;
        this.screenshot = z4;
        this.debouncerDelayMs = j;
        this.throttleDelayMs = j2;
        this.sampleRate = d;
        if (j != 1000) {
            this.throttleDelayMs = j;
        }
    }

    public /* synthetic */ PostHogSessionReplayConfig(boolean z, boolean z2, boolean z3, PostHogDrawableConverter postHogDrawableConverter, boolean z4, long j, long j2, Double d, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? true : z, (i & 2) != 0 ? true : z2, (i & 4) != 0 ? true : z3, (i & 8) != 0 ? null : postHogDrawableConverter, (i & 16) != 0 ? false : z4, (i & 32) != 0 ? 1000L : j, (i & 64) != 0 ? 1000L : j2, (i & 128) != 0 ? null : d);
    }

    public final boolean getMaskAllTextInputs() {
        return this.maskAllTextInputs;
    }

    public final void setMaskAllTextInputs(boolean z) {
        this.maskAllTextInputs = z;
    }

    public final boolean getMaskAllImages() {
        return this.maskAllImages;
    }

    public final void setMaskAllImages(boolean z) {
        this.maskAllImages = z;
    }

    public final boolean getCaptureLogcat() {
        return this.captureLogcat;
    }

    public final void setCaptureLogcat(boolean z) {
        this.captureLogcat = z;
    }

    public final PostHogDrawableConverter getDrawableConverter() {
        return this.drawableConverter;
    }

    public final void setDrawableConverter(PostHogDrawableConverter postHogDrawableConverter) {
        this.drawableConverter = postHogDrawableConverter;
    }

    public final boolean getScreenshot() {
        return this.screenshot;
    }

    public final void setScreenshot(boolean z) {
        this.screenshot = z;
    }

    public final long getDebouncerDelayMs() {
        return this.debouncerDelayMs;
    }

    public final void setDebouncerDelayMs(long j) {
        this.debouncerDelayMs = j;
    }

    public final long getThrottleDelayMs() {
        return this.throttleDelayMs;
    }

    public final void setThrottleDelayMs(long j) {
        this.throttleDelayMs = j;
    }

    public final Double getSampleRate() {
        return this.sampleRate;
    }

    public final void setSampleRate(Double d) {
        this.sampleRate = d;
    }
}
