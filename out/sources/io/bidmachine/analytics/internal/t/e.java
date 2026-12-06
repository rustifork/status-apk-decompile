package io.bidmachine.analytics.internal.t;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class e {
    private static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f10479a;
    private final Map b;
    private final Object c;

    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public e(int i) {
        this.f10479a = i;
        this.b = new LinkedHashMap();
        this.c = new Object();
    }

    public final InputStream a(String str) {
        Object objM15024constructorimpl;
        synchronized (this.c) {
            try {
                Result.Companion companion = Result.INSTANCE;
                g gVar = (g) this.b.remove(str);
                objM15024constructorimpl = Result.m15024constructorimpl(new ByteArrayInputStream(gVar != null ? h.a(gVar) : null));
            } finally {
            }
        }
        return (InputStream) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }

    public final String b(String str) {
        Object objM15024constructorimpl;
        Long lA;
        synchronized (this.c) {
            try {
                Result.Companion companion = Result.INSTANCE;
                g gVar = (g) this.b.get(str);
                objM15024constructorimpl = Result.m15024constructorimpl((gVar == null || (lA = gVar.a()) == null) ? null : lA.toString());
            } finally {
            }
        }
        return (String) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }

    public /* synthetic */ e(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 2097152 : i);
    }

    public final void a(String str, String str2) {
        synchronized (this.c) {
            try {
                Result.Companion companion = Result.INSTANCE;
                Map map = this.b;
                Object objA = map.get(str);
                if (objA == null) {
                    objA = a();
                    map.put(str, objA);
                }
                ((g) objA).a(str2);
                Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    private final g a() {
        int i = this.f10479a;
        return new g(i / 2, i);
    }
}
