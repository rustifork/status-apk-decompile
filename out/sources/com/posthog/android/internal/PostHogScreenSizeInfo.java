package com.posthog.android.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;

/* JADX INFO: compiled from: PostHogScreenSizeInfo.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/posthog/android/internal/PostHogScreenSizeInfo;", "", "width", "", "height", "density", "", "<init>", "(IIF)V", "getWidth", "()I", "getHeight", "getDensity", "()F", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "", "posthog-android_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class PostHogScreenSizeInfo {
    private final float density;
    private final int height;
    private final int width;

    public static /* synthetic */ PostHogScreenSizeInfo copy$default(PostHogScreenSizeInfo postHogScreenSizeInfo, int i, int i2, float f, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = postHogScreenSizeInfo.width;
        }
        if ((i3 & 2) != 0) {
            i2 = postHogScreenSizeInfo.height;
        }
        if ((i3 & 4) != 0) {
            f = postHogScreenSizeInfo.density;
        }
        return postHogScreenSizeInfo.copy(i, i2, f);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getDensity() {
        return this.density;
    }

    public final PostHogScreenSizeInfo copy(int width, int height, float density) {
        return new PostHogScreenSizeInfo(width, height, density);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostHogScreenSizeInfo)) {
            return false;
        }
        PostHogScreenSizeInfo postHogScreenSizeInfo = (PostHogScreenSizeInfo) other;
        return this.width == postHogScreenSizeInfo.width && this.height == postHogScreenSizeInfo.height && Float.compare(this.density, postHogScreenSizeInfo.density) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.width) * 31) + Integer.hashCode(this.height)) * 31) + Float.hashCode(this.density);
    }

    public String toString() {
        return "PostHogScreenSizeInfo(width=" + this.width + ", height=" + this.height + ", density=" + this.density + ')';
    }

    public PostHogScreenSizeInfo(int i, int i2, float f) {
        this.width = i;
        this.height = i2;
        this.density = f;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getHeight() {
        return this.height;
    }

    public final float getDensity() {
        return this.density;
    }
}
