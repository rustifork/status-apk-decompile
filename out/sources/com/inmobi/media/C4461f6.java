package com.inmobi.media;

import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.File;

/* JADX INFO: renamed from: com.inmobi.media.f6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4461f6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f6427a;
    public final long[] b;
    public boolean c;
    public C4432e6 d;
    public final /* synthetic */ C4546i6 e;

    public C4461f6(C4546i6 c4546i6, String str) {
        this.e = c4546i6;
        this.f6427a = str;
        this.b = new long[c4546i6.h];
    }

    public final File a(int i) {
        return new File(this.e.b, this.f6427a + "." + i);
    }

    public final File b(int i) {
        return new File(this.e.b, this.f6427a + "." + i + DefaultDiskStorage.FileType.TEMP);
    }
}
