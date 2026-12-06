package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.vn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4930vn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6780a;
    public final Config b;

    public C4930vn(int i, Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.f6780a = i;
        this.b = config;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4930vn)) {
            return false;
        }
        C4930vn c4930vn = (C4930vn) obj;
        return this.f6780a == c4930vn.f6780a && Intrinsics.areEqual(this.b, c4930vn.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f6780a) * 31);
    }

    public final String toString() {
        return "ValidatedConfigResponseModel(configResponseCode=" + this.f6780a + ", config=" + this.b + ")";
    }
}
