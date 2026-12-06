package com.inmobi.media;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.OutputStream;

/* JADX INFO: renamed from: com.inmobi.media.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4432e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4461f6 f6408a;
    public final boolean[] b;
    public boolean c;
    public final /* synthetic */ C4546i6 d;

    public C4432e6(C4546i6 c4546i6, C4461f6 c4461f6) {
        this.d = c4546i6;
        this.f6408a = c4461f6;
        this.b = c4461f6.c ? null : new boolean[c4546i6.h];
    }

    public final OutputStream a(int i) {
        FileOutputStream fileOutputStream;
        C4405d6 c4405d6;
        synchronized (this.d) {
            C4461f6 c4461f6 = this.f6408a;
            if (c4461f6.d != this) {
                throw new IllegalStateException();
            }
            if (!c4461f6.c) {
                this.b[i] = true;
            }
            File fileB = c4461f6.b(i);
            try {
                fileOutputStream = new FileOutputStream(fileB);
            } catch (FileNotFoundException unused) {
                this.d.b.mkdirs();
                try {
                    fileOutputStream = new FileOutputStream(fileB);
                } catch (FileNotFoundException unused2) {
                    return C4546i6.q;
                }
            }
            c4405d6 = new C4405d6(this, fileOutputStream);
        }
        return c4405d6;
    }
}
