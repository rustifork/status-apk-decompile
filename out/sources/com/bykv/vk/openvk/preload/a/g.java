package com.bykv.vk.openvk.preload.a;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: classes9.dex */
public final class g extends i implements Iterable<i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<i> f5254a = new ArrayList();

    public final void a(i iVar) {
        if (iVar == null) {
            iVar = k.f5255a;
        }
        this.f5254a.add(iVar);
    }

    @Override // java.lang.Iterable
    public final Iterator<i> iterator() {
        return this.f5254a.iterator();
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final Number a() {
        if (this.f5254a.size() == 1) {
            return this.f5254a.get(0).a();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final String b() {
        if (this.f5254a.size() == 1) {
            return this.f5254a.get(0).b();
        }
        throw new IllegalStateException();
    }

    @Override // com.bykv.vk.openvk.preload.a.i
    public final boolean c() {
        if (this.f5254a.size() == 1) {
            return this.f5254a.get(0).c();
        }
        throw new IllegalStateException();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof g) && ((g) obj).f5254a.equals(this.f5254a);
        }
        return true;
    }

    public final int hashCode() {
        return this.f5254a.hashCode();
    }
}
