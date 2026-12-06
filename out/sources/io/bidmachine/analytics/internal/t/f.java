package io.bidmachine.analytics.internal.t;

import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f10480a;
    private final String b;
    private final String c;
    private final String d;
    private final String e;

    public f() {
        Result.Companion companion = Result.INSTANCE;
        this.f10480a = Result.m15024constructorimpl(ResultKt.createFailure(new NullPointerException()));
        this.b = "amF2YS5sYW5nLlByb2Nlc3NCdWlsZGVy";
        this.c = "c3RhcnQ=";
        this.d = "Z2V0SW5wdXRTdHJlYW0=";
        this.e = "ZGVzdHJveQ==";
    }

    public final InputStream a(List list) {
        Object objM15024constructorimpl;
        Object objM15024constructorimpl2;
        Method method;
        try {
            Result.Companion companion = Result.INSTANCE;
            Class<?> cls = Class.forName(io.bidmachine.analytics.internal.I.g.a(this.b));
            objM15024constructorimpl = Result.m15024constructorimpl(cls.getMethod(io.bidmachine.analytics.internal.I.g.a(this.c), null).invoke(cls.getConstructor(List.class).newInstance(CollectionsKt.toList(list)), null));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        this.f10480a = objM15024constructorimpl;
        if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
            try {
                Result.Companion companion3 = Result.INSTANCE;
                objM15024constructorimpl2 = Result.m15024constructorimpl((InputStream) ((objM15024constructorimpl == null || (method = objM15024constructorimpl.getClass().getMethod(io.bidmachine.analytics.internal.I.g.a(this.d), null)) == null) ? null : method.invoke(objM15024constructorimpl, null)));
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM15024constructorimpl = ResultKt.createFailure(th2);
                objM15024constructorimpl2 = Result.m15024constructorimpl(objM15024constructorimpl);
            }
        } else {
            objM15024constructorimpl2 = Result.m15024constructorimpl(objM15024constructorimpl);
        }
        return (InputStream) (Result.m15030isFailureimpl(objM15024constructorimpl2) ? null : objM15024constructorimpl2);
    }

    public final void a() {
        Method method;
        Object obj = this.f10480a;
        if (!Result.m15031isSuccessimpl(obj)) {
            Result.m15024constructorimpl(obj);
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            Object objInvoke = null;
            if (obj != null && (method = obj.getClass().getMethod(io.bidmachine.analytics.internal.I.g.a(this.e), null)) != null) {
                objInvoke = method.invoke(obj, null);
            }
            Result.m15024constructorimpl(objInvoke);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }
}
