package com.posthog;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.facebook.hermes.intl.Constants;
import com.posthog.internal.PostHogGson;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureFlagResult.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0006\b\u0000\u0010\u0014\u0018\u0001H\u0086\b¢\u0006\u0002\u0010\u0010J!\u0010\u0013\u001a\u0004\u0018\u0001H\u0014\"\u0004\b\u0000\u0010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00140\u0016¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00018F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/posthog/FeatureFlagResult;", "", "key", "", "enabled", "", Constants.SENSITIVITY_VARIANT, "payload", "<init>", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "getEnabled", "()Z", "getVariant", "getPayload", "()Ljava/lang/Object;", "value", "getValue", "getPayloadAs", "T", "clazz", "Ljava/lang/Class;", "(Ljava/lang/Class;)Ljava/lang/Object;", "equals", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FeatureFlagResult {
    private final boolean enabled;
    private final String key;
    private final Object payload;
    private final String variant;

    public FeatureFlagResult(String key, boolean z, String str, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.key = key;
        this.enabled = z;
        this.variant = str;
        this.payload = obj;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final String getVariant() {
        return this.variant;
    }

    public final Object getPayload() {
        return this.payload;
    }

    public final /* synthetic */ Object getValue() {
        String str = this.variant;
        return str == null ? Boolean.valueOf(this.enabled) : str;
    }

    public final /* synthetic */ <T> T getPayloadAs() {
        Intrinsics.reifiedOperationMarker(4, "T");
        return (T) getPayloadAs(Object.class);
    }

    public final <T> T getPayloadAs(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Object obj = this.payload;
        if (obj == null) {
            return null;
        }
        if (clazz.isInstance(obj)) {
            return (T) this.payload;
        }
        try {
            return (T) PostHogGson.INSTANCE.getGson().fromJson(PostHogGson.INSTANCE.getGson().toJsonTree(this.payload), (Class) clazz);
        } catch (Exception unused) {
            return null;
        }
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureFlagResult)) {
            return false;
        }
        FeatureFlagResult featureFlagResult = (FeatureFlagResult) other;
        return Intrinsics.areEqual(this.key, featureFlagResult.key) && this.enabled == featureFlagResult.enabled && Intrinsics.areEqual(this.variant, featureFlagResult.variant) && Intrinsics.areEqual(this.payload, featureFlagResult.payload);
    }

    public int hashCode() {
        int iHashCode = ((this.key.hashCode() * 31) + (this.enabled ? 1231 : 1237)) * 31;
        String str = this.variant;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Object obj = this.payload;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "FeatureFlagResult(key='" + this.key + "', enabled=" + this.enabled + ", variant=" + this.variant + ", payload=" + this.payload + ')';
    }
}
