package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.b.d;
import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: ReflectionAccessor.java */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final b f5229a;

    public abstract void a(AccessibleObject accessibleObject);

    static {
        f5229a = d.a() < 9 ? new a() : new c();
    }

    public static b a() {
        return f5229a;
    }
}
