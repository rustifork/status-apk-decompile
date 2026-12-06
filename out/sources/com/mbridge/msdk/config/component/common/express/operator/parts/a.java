package com.mbridge.msdk.config.component.common.express.operator.parts;

/* JADX INFO: compiled from: ExpressionResult.java */
/* JADX INFO: loaded from: classes13.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7023a;
    private final Object b;

    private a(boolean z, Object obj) {
        this.f7023a = z;
        this.b = obj;
    }

    public static a a(Object obj) {
        return new a(true, obj);
    }

    public static a c() {
        return new a(false, null);
    }

    public boolean b() {
        return this.f7023a;
    }

    public Object a() {
        Object obj = this.b;
        return obj instanceof Boolean ? Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0) : obj instanceof Integer ? String.valueOf(obj) : obj;
    }
}
