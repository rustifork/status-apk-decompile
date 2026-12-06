package com.inmobi.media;

/* JADX INFO: loaded from: classes13.dex */
public final class Nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6059a;

    public Nj(int i) {
        this.f6059a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Nj) && this.f6059a == ((Nj) obj).f6059a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f6059a);
    }

    public final String toString() {
        return "RenderViewTelemetryData(maxTemplateEvents=" + this.f6059a + ")";
    }
}
