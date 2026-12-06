package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.c7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4378c7 extends AbstractC4406d7 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4957wn f6368a;

    public C4378c7() {
        this.f6368a = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4378c7) && Intrinsics.areEqual(this.f6368a, ((C4378c7) obj).f6368a);
    }

    public final int hashCode() {
        C4957wn c4957wn = this.f6368a;
        if (c4957wn == null) {
            return 0;
        }
        return c4957wn.hashCode();
    }

    public final String toString() {
        return "UnAvailable(vastBeaconData=" + this.f6368a + ")";
    }

    public C4378c7(C4957wn c4957wn) {
        this.f6368a = c4957wn;
    }
}
