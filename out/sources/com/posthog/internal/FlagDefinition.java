package com.posthog.internal;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationModels.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0016\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, d2 = {"Lcom/posthog/internal/FlagDefinition;", "", "id", "", "name", "", "key", "active", "", "filters", "Lcom/posthog/internal/FlagFilters;", "version", "ensureExperienceContinuity", "<init>", "(ILjava/lang/String;Ljava/lang/String;ZLcom/posthog/internal/FlagFilters;IZ)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getKey", "getActive", "()Z", "getFilters", "()Lcom/posthog/internal/FlagFilters;", "getVersion", "getEnsureExperienceContinuity", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FlagDefinition {
    private final boolean active;

    @SerializedName("ensure_experience_continuity")
    private final boolean ensureExperienceContinuity;
    private final FlagFilters filters;
    private final int id;
    private final String key;
    private final String name;
    private final int version;

    public FlagDefinition(int i, String name, String key, boolean z, FlagFilters filters, int i2, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(filters, "filters");
        this.id = i;
        this.name = name;
        this.key = key;
        this.active = z;
        this.filters = filters;
        this.version = i2;
        this.ensureExperienceContinuity = z2;
    }

    public /* synthetic */ FlagDefinition(int i, String str, String str2, boolean z, FlagFilters flagFilters, int i2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, str2, z, flagFilters, i2, (i3 & 64) != 0 ? false : z2);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getKey() {
        return this.key;
    }

    public final boolean getActive() {
        return this.active;
    }

    public final FlagFilters getFilters() {
        return this.filters;
    }

    public final int getVersion() {
        return this.version;
    }

    public final boolean getEnsureExperienceContinuity() {
        return this.ensureExperienceContinuity;
    }
}
