package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.qc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4779qc {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6657a;
    public final long b;
    public final int c;
    public final long d;
    public final boolean e;
    public final int f;

    public C4779qc(String fileName, long j, int i, long j2, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        this.f6657a = fileName;
        this.b = j;
        this.c = i;
        this.d = j2;
        this.e = z;
        this.f = i2;
    }

    public /* synthetic */ C4779qc(String str, long j, int i, long j2, boolean z, int i2, int i3) {
        this(str, j, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0L : j2, (i3 & 16) != 0 ? false : z, (i3 & 32) != 0 ? 0 : i2);
    }
}
