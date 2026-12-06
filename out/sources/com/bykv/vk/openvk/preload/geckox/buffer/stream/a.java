package com.bykv.vk.openvk.preload.geckox.buffer.stream;

import androidx.collection.SieveCacheKt;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: BufferInputStream.java */
/* JADX INFO: loaded from: classes9.dex */
public final class a extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private com.bykv.vk.openvk.preload.geckox.buffer.a f5288a;
    private long b;

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    public a(com.bykv.vk.openvk.preload.geckox.buffer.a aVar) {
        this.f5288a = aVar;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr) throws IOException {
        return this.f5288a.b(bArr);
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        return this.f5288a.b(bArr, i, i2);
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        return this.f5288a.a(j);
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        long jB = this.f5288a.b() - this.f5288a.c();
        if (jB > SieveCacheKt.NodeLinkMask) {
            return Integer.MAX_VALUE;
        }
        return (int) jB;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.b = i;
    }

    @Override // java.io.InputStream
    public final synchronized void reset() throws IOException {
        this.f5288a.b(this.b);
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        return this.f5288a.d();
    }
}
