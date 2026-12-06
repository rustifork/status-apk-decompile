package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.view.View;
import io.bidmachine.rendering.internal.meanbackground.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n f11096a;
    private final o b;
    private final io.bidmachine.rendering.internal.meanbackground.a c;
    private final io.bidmachine.rendering.internal.meanbackground.b d;
    private final i e;
    private final l f;

    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11097a;
        Object b;
        Object c;
        /* synthetic */ Object d;
        int f;

        a(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= Integer.MIN_VALUE;
            return k.this.a(null, null, this);
        }
    }

    static final class b extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11098a;
        final /* synthetic */ CoroutineContext b;
        final /* synthetic */ k c;
        final /* synthetic */ Rect d;
        final /* synthetic */ Bitmap e;

        static final class a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11099a;
            private /* synthetic */ Object b;
            final /* synthetic */ k c;
            final /* synthetic */ Rect d;
            final /* synthetic */ CoroutineContext e;
            final /* synthetic */ Bitmap f;

            /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.k$b$a$a, reason: collision with other inner class name */
            static final class C1831a extends SuspendLambda implements Function2 {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f11100a;
                final /* synthetic */ k b;
                final /* synthetic */ Bitmap c;
                final /* synthetic */ Rect d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C1831a(k kVar, Bitmap bitmap, Rect rect, Continuation continuation) {
                    super(2, continuation);
                    this.b = kVar;
                    this.c = bitmap;
                    this.d = rect;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                    return ((C1831a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C1831a(this.b, this.c, this.d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.f11100a != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxInt(this.b.e.a(this.c, this.d));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k kVar, Rect rect, CoroutineContext coroutineContext, Bitmap bitmap, Continuation continuation) {
                super(2, continuation);
                this.c = kVar;
                this.d = rect;
                this.e = coroutineContext;
                this.f = bitmap;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                a aVar = new a(this.c, this.d, this.e, this.f, continuation);
                aVar.b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.f11099a;
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return obj;
                }
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.b;
                List listA = this.c.d.a(this.d);
                CoroutineContext coroutineContext = this.e;
                k kVar = this.c;
                Bitmap bitmap = this.f;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
                Iterator it = listA.iterator();
                while (it.hasNext()) {
                    arrayList.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, coroutineContext.plus(io.bidmachine.rendering.internal.f.i.a().b()), null, new C1831a(kVar, bitmap, (Rect) it.next(), null), 2, null));
                }
                this.f11099a = 1;
                Object objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                return objAwaitAll == coroutine_suspended ? coroutine_suspended : objAwaitAll;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(CoroutineContext coroutineContext, k kVar, Rect rect, Bitmap bitmap, Continuation continuation) {
            super(1, continuation);
            this.b = coroutineContext;
            this.c = kVar;
            this.d = rect;
            this.e = bitmap;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Continuation continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Continuation continuation) {
            return new b(this.b, this.c, this.d, this.e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11098a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            CoroutineContext coroutineContext = this.b;
            a aVar = new a(this.c, this.d, coroutineContext, this.e, null);
            this.f11098a = 1;
            Object objWithContext = BuildersKt.withContext(coroutineContext, aVar, this);
            return objWithContext == coroutine_suspended ? coroutine_suspended : objWithContext;
        }
    }

    static final class c extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11101a;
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
            return k.this.new c(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11101a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            io.bidmachine.rendering.internal.meanbackground.a aVar = k.this.c;
            Bitmap bitmap = this.c;
            this.f11101a = 1;
            Object objA = io.bidmachine.rendering.internal.meanbackground.a.a(aVar, bitmap, (Rect) null, this, 2, (Object) null);
            return objA == coroutine_suspended ? coroutine_suspended : objA;
        }
    }

    static final class d extends SuspendLambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f11102a;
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
            return k.this.new d(this.c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.f11102a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            o oVar = k.this.b;
            View viewA = k.this.f11096a.a(this.c);
            this.f11102a = 1;
            Object objB = oVar.b(viewA, this);
            return objB == coroutine_suspended ? coroutine_suspended : objB;
        }
    }

    public k(n viewExtractor, o viewScreenshot, io.bidmachine.rendering.internal.meanbackground.a contentBoundsScanner, io.bidmachine.rendering.internal.meanbackground.b contentCornerExtractor, i meanColorCalculator, l performanceMeasurer) {
        Intrinsics.checkNotNullParameter(viewExtractor, "viewExtractor");
        Intrinsics.checkNotNullParameter(viewScreenshot, "viewScreenshot");
        Intrinsics.checkNotNullParameter(contentBoundsScanner, "contentBoundsScanner");
        Intrinsics.checkNotNullParameter(contentCornerExtractor, "contentCornerExtractor");
        Intrinsics.checkNotNullParameter(meanColorCalculator, "meanColorCalculator");
        Intrinsics.checkNotNullParameter(performanceMeasurer, "performanceMeasurer");
        this.f11096a = viewExtractor;
        this.b = viewScreenshot;
        this.c = contentBoundsScanner;
        this.d = contentCornerExtractor;
        this.e = meanColorCalculator;
        this.f = performanceMeasurer;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // io.bidmachine.rendering.internal.meanbackground.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(CoroutineContext coroutineContext, View view, Continuation continuation) {
        a aVar;
        k kVar;
        CoroutineContext coroutineContext2;
        Bitmap bitmap;
        k kVar2;
        Rect rect;
        Bitmap bitmap2;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.f = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object objA = aVar.d;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = aVar.f;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            l lVar = this.f;
            d dVar = new d(view, null);
            aVar.f11097a = this;
            aVar.b = coroutineContext;
            aVar.f = 1;
            objA = lVar.a("Screenshot", dVar, aVar);
            if (objA != coroutine_suspended) {
                kVar = this;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bitmap2 = (Bitmap) aVar.f11097a;
                ResultKt.throwOnFailure(objA);
                return new f.a((List) objA, bitmap2);
            }
            Bitmap bitmap3 = (Bitmap) aVar.c;
            CoroutineContext coroutineContext3 = (CoroutineContext) aVar.b;
            k kVar3 = (k) aVar.f11097a;
            ResultKt.throwOnFailure(objA);
            bitmap = bitmap3;
            coroutineContext2 = coroutineContext3;
            kVar2 = kVar3;
            rect = (Rect) objA;
            if (rect != null) {
                return new f.a(null, bitmap, 1, null);
            }
            l lVar2 = kVar2.f;
            b bVar = new b(coroutineContext2, kVar2, rect, bitmap, null);
            aVar.f11097a = bitmap;
            aVar.b = null;
            aVar.c = null;
            aVar.f = 3;
            objA = lVar2.a("Extract content corners", bVar, aVar);
            if (objA != coroutine_suspended) {
                bitmap2 = bitmap;
                return new f.a((List) objA, bitmap2);
            }
            return coroutine_suspended;
        }
        coroutineContext = (CoroutineContext) aVar.b;
        kVar = (k) aVar.f11097a;
        ResultKt.throwOnFailure(objA);
        Bitmap bitmap4 = (Bitmap) objA;
        if (bitmap4 == null) {
            return new f.a(null, null, 3, null);
        }
        l lVar3 = kVar.f;
        c cVar = kVar.new c(bitmap4, null);
        aVar.f11097a = kVar;
        aVar.b = coroutineContext;
        aVar.c = bitmap4;
        aVar.f = 2;
        Object objA2 = lVar3.a("Scan bounds", cVar, aVar);
        if (objA2 != coroutine_suspended) {
            coroutineContext2 = coroutineContext;
            bitmap = bitmap4;
            kVar2 = kVar;
            objA = objA2;
            rect = (Rect) objA;
            if (rect != null) {
            }
        }
        return coroutine_suspended;
    }
}
