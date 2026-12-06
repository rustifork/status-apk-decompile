package com.inmobi.media;

import android.graphics.Bitmap;
import com.squareup.picasso.Picasso;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
public final class Xk extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f6273a;
    public final /* synthetic */ C4732ol b;
    public final /* synthetic */ Zk c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Bitmap.Config e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Xk(C4732ol c4732ol, Zk zk, String str, Bitmap.Config config, Continuation continuation) {
        super(2, continuation);
        this.b = c4732ol;
        this.c = zk;
        this.d = str;
        this.e = config;
    }

    public static final void a(C4732ol c4732ol, Bitmap bitmap) {
        c4732ol.setImageBitmap(bitmap);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        Xk xk = new Xk(this.b, this.c, this.d, this.e, continuation);
        xk.f6273a = obj;
        return xk;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Xk) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws C4384cd {
        Object objM15024constructorimpl;
        Z9 z9;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Zk zk = this.c;
        String str = this.d;
        Bitmap.Config config = this.e;
        try {
            Result.Companion companion = Result.INSTANCE;
            Picasso picasso = Ug.f6208a;
            objM15024constructorimpl = Result.m15024constructorimpl(Ug.b(zk.f6316a).load(str).tag(zk.c).transform(new Pg(config)).get());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Zk zk2 = this.c;
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (thM15027exceptionOrNullimpl != null && (z9 = zk2.b) != null) {
            z9.b("StaticCompanionLoader", "Companion Load Exception: " + thM15027exceptionOrNullimpl.getMessage());
        }
        if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
            objM15024constructorimpl = null;
        }
        final Bitmap bitmap = (Bitmap) objM15024constructorimpl;
        if (bitmap == null) {
            throw new C4384cd("Companion Load Error");
        }
        final C4732ol c4732ol = this.b;
        return Boxing.boxBoolean(c4732ol.post(new Runnable() { // from class: com.inmobi.media.Xk$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                Xk.a(c4732ol, bitmap);
            }
        }));
    }
}
