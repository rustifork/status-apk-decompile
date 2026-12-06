package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import io.bidmachine.rendering.internal.meanbackground.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class j implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f11091a;
    private final o b;
    private final io.bidmachine.rendering.internal.meanbackground.a c;
    private final i d;
    private final l e;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11092a;
        Object b;
        /* synthetic */ Object c;
        int e;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.e |= Integer.MIN_VALUE;
            return j.this.a(null, null, this);
        }
    }

    static final class b extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11093a;
        final /* synthetic */ Bitmap c;
        final /* synthetic */ Rect d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Bitmap bitmap, Rect rect, Continuation continuation) {
            super(1, continuation);
            this.c = bitmap;
            this.d = rect;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return j.this.new b(this.c, this.d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f11093a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxInt(j.this.d.a(this.c, this.d));
        }
    }

    static final class c extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11094a;
        final /* synthetic */ Bitmap c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Bitmap bitmap, Continuation continuation) {
            super(1, continuation);
            this.c = bitmap;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return ((c) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return j.this.new c(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11094a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            io.bidmachine.rendering.internal.meanbackground.a aVar = j.this.c;
            Bitmap bitmap = this.c;
            this.f11094a = 1;
            Object objA = io.bidmachine.rendering.internal.meanbackground.a.a(aVar, bitmap, (Rect) null, this, 2, (Object) null);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
    }

    static final class d extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11095a;
        final /* synthetic */ View c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(View view, Continuation continuation) {
            super(1, continuation);
            this.c = view;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return ((d) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return j.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11095a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            o oVar = j.this.b;
            View viewA = j.this.f11091a.a(this.c);
            this.f11095a = 1;
            Object objB = oVar.b(viewA, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    public j(n viewExtractor, o viewScreenshot, io.bidmachine.rendering.internal.meanbackground.a contentBoundsScanner, i meanColorCalculator, l performanceMeasurer) {
        Intrinsics.checkNotNullParameter(viewExtractor, "viewExtractor");
        Intrinsics.checkNotNullParameter(viewScreenshot, "viewScreenshot");
        Intrinsics.checkNotNullParameter(contentBoundsScanner, "contentBoundsScanner");
        Intrinsics.checkNotNullParameter(meanColorCalculator, "meanColorCalculator");
        Intrinsics.checkNotNullParameter(performanceMeasurer, "performanceMeasurer");
        this.f11091a = viewExtractor;
        this.b = viewScreenshot;
        this.c = contentBoundsScanner;
        this.d = meanColorCalculator;
        this.e = performanceMeasurer;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // io.bidmachine.rendering.internal.meanbackground.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(CoroutineContext coroutineContext, View view, Continuation continuation) {
        a aVar;
        j jVar;
        Bitmap bitmap;
        Rect rect;
        Bitmap bitmap2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.e = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objA = aVar.c;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.e;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            l lVar = this.e;
            d dVar = new d(view, null);
            aVar.f11092a = this;
            aVar.e = 1;
            objA = lVar.a("Screenshot", dVar, aVar);
            if (objA != coroutine_suspended) {
                jVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap2 = (Bitmap) aVar.f11092a;
                ResultKt.throwOnFailure(objA);
                return new f.a(Boxing.boxInt(((Number) objA).intValue()), bitmap2);
            }
            bitmap = (Bitmap) aVar.b;
            jVar = (j) aVar.f11092a;
            ResultKt.throwOnFailure(objA);
            rect = (Rect) objA;
            if (rect != null) {
                return new f.a(null, bitmap, 1, null);
            }
            l lVar2 = jVar.e;
            b bVar = jVar.new b(bitmap, rect, null);
            aVar.f11092a = bitmap;
            aVar.b = null;
            aVar.e = 3;
            objA = lVar2.a("Mean color", bVar, aVar);
            if (objA != coroutine_suspended) {
                bitmap2 = bitmap;
                return new f.a(Boxing.boxInt(((Number) objA).intValue()), bitmap2);
            }
            return coroutine_suspended;
        }
        j jVar2 = (j) aVar.f11092a;
        ResultKt.throwOnFailure(objA);
        jVar = jVar2;
        Bitmap bitmap3 = (Bitmap) objA;
        if (bitmap3 == null) {
            return new f.a(null, null, 3, null);
        }
        l lVar3 = jVar.e;
        c cVar = jVar.new c(bitmap3, null);
        aVar.f11092a = jVar;
        aVar.b = bitmap3;
        aVar.e = 2;
        Object objA2 = lVar3.a("Scan bounds", cVar, aVar);
        if (objA2 != coroutine_suspended) {
            objA = objA2;
            bitmap = bitmap3;
            rect = (Rect) objA;
            if (rect != null) {
            }
        }
        return coroutine_suspended;
    }
}
