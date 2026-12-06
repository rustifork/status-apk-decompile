package io.bidmachine.rendering.internal.meanbackground;

import android.graphics.Bitmap;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1825a f11061a;
    private final io.bidmachine.rendering.internal.meanbackground.c b;
    private final m c;
    private final CoroutineContext d;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.a$a, reason: collision with other inner class name */
    public static final class C1825a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11062a;
        private final io.bidmachine.rendering.internal.meanbackground.d b;

        public C1825a(int i, io.bidmachine.rendering.internal.meanbackground.d samplingStrategy) {
            Intrinsics.checkNotNullParameter(samplingStrategy, "samplingStrategy");
            this.f11062a = i;
            this.b = samplingStrategy;
        }

        public final int a(Rect rect) {
            Intrinsics.checkNotNullParameter(rect, "rect");
            return this.b.a(rect.width(), rect.height(), this.f11062a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C1825a)) {
                return false;
            }
            C1825a c1825a = (C1825a) obj;
            return this.f11062a == c1825a.f11062a && Intrinsics.areEqual(this.b, c1825a.b);
        }

        public int hashCode() {
            return (Integer.hashCode(this.f11062a) * 31) + this.b.hashCode();
        }

        public String toString() {
            return "Config(minContentDimensionPx=" + this.f11062a + ", samplingStrategy=" + this.b + ')';
        }
    }

    public enum b {
        Horizontal,
        Vertical
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'b' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:372)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:337)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:322)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:293)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:266)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class c {
        public static final c b;
        public static final c c;
        public static final c d;
        public static final c e;
        private static final /* synthetic */ c[] f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final b f11064a;

        static {
            b bVar = b.Horizontal;
            b = new c("Left", 0, bVar);
            b bVar2 = b.Vertical;
            c = new c("Top", 1, bVar2);
            d = new c("Right", 2, bVar);
            e = new c("Bottom", 3, bVar2);
            f = a();
        }

        private c(String str, int i, b bVar) {
            this.f11064a = bVar;
        }

        private static final /* synthetic */ c[] a() {
            return new c[]{b, c, d, e};
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) f.clone();
        }

        public final b b() {
            return this.f11064a;
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[c.b.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[c.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final class e extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f11065a;
        boolean b;
        int c;
        private /* synthetic */ Object d;
        final /* synthetic */ Bitmap f;
        final /* synthetic */ Rect g;

        /* JADX INFO: renamed from: io.bidmachine.rendering.internal.meanbackground.a$e$a, reason: collision with other inner class name */
        static final class C1826a extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11066a;
            final /* synthetic */ a b;
            final /* synthetic */ c c;
            final /* synthetic */ Rect d;
            final /* synthetic */ int[] e;
            final /* synthetic */ boolean f;
            final /* synthetic */ List g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C1826a(a aVar, c cVar, Rect rect, int[] iArr, boolean z, List list, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = cVar;
                this.d = rect;
                this.e = iArr;
                this.f = z;
                this.g = list;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((C1826a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C1826a(this.b, this.c, this.d, this.e, this.f, this.g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11066a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return this.b.a(this.c, this.d, this.e, this.f, new IntRange(((Number) this.g.get(0)).intValue(), ((Number) this.g.get(1)).intValue()));
            }
        }

        static final class b extends SuspendLambda implements Function2 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f11067a;
            final /* synthetic */ a b;
            final /* synthetic */ c c;
            final /* synthetic */ Rect d;
            final /* synthetic */ int[] e;
            final /* synthetic */ boolean f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(a aVar, c cVar, Rect rect, int[] iArr, boolean z, Continuation continuation) {
                super(2, continuation);
                this.b = aVar;
                this.c = cVar;
                this.d = rect;
                this.e = iArr;
                this.f = z;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
                return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new b(this.b, this.c, this.d, this.e, this.f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.f11067a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return a.a(this.b, this.c, this.d, this.e, this.f, null, 16, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Bitmap bitmap, Rect rect, Continuation continuation) {
            super(2, continuation);
            this.f = bitmap;
            this.g = rect;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            e eVar = a.this.new e(this.f, this.g, continuation);
            eVar.d = obj;
            return eVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x011c A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x011d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            int i;
            Object objAwaitAll;
            CoroutineScope coroutineScope;
            int[] iArr;
            boolean z;
            Object objAwaitAll2;
            List list;
            List listFilterNotNull;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            int i3 = 0;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope2 = (CoroutineScope) this.d;
                int[] iArrA = a.this.c.a(this.f, this.g);
                boolean zHasAlpha = this.f.hasAlpha();
                c[] cVarArr = {c.c, c.e};
                a aVar = a.this;
                Rect rect = this.g;
                ArrayList arrayList = new ArrayList(2);
                int i4 = 0;
                while (i4 < 2) {
                    ArrayList arrayList2 = arrayList;
                    arrayList2.add(BuildersKt__Builders_commonKt.async$default(coroutineScope2, aVar.d, null, new b(aVar, cVarArr[i4], rect, iArrA, zHasAlpha, null), 2, null));
                    i4++;
                    arrayList = arrayList2;
                    aVar = aVar;
                    rect = rect;
                    i3 = i3;
                }
                i = i3;
                this.d = coroutineScope2;
                this.f11065a = iArrA;
                this.b = zHasAlpha;
                this.c = 1;
                objAwaitAll = AwaitKt.awaitAll(arrayList, this);
                if (objAwaitAll != coroutine_suspended) {
                    coroutineScope = coroutineScope2;
                    iArr = iArrA;
                    z = zHasAlpha;
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.d;
                ResultKt.throwOnFailure(obj);
                objAwaitAll2 = obj;
                i = 0;
                listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll2);
                if (listFilterNotNull.size() == 2) {
                    return null;
                }
                int iA = a.this.f11061a.a(this.g);
                int i5 = i;
                Rect rect2 = new Rect(((Number) listFilterNotNull.get(i5)).intValue(), ((Number) list.get(i5)).intValue(), ((Number) listFilterNotNull.get(1)).intValue() + 1, ((Number) list.get(1)).intValue() + 1);
                if (rect2.width() < iA || rect2.height() < iA) {
                    return null;
                }
                return rect2;
            }
            boolean z2 = this.b;
            int[] iArr2 = (int[]) this.f11065a;
            CoroutineScope coroutineScope3 = (CoroutineScope) this.d;
            ResultKt.throwOnFailure(obj);
            z = z2;
            i = 0;
            iArr = iArr2;
            coroutineScope = coroutineScope3;
            objAwaitAll = obj;
            List listFilterNotNull2 = CollectionsKt.filterNotNull((Iterable) objAwaitAll);
            if (listFilterNotNull2.size() != 2) {
                return null;
            }
            c[] cVarArr2 = new c[2];
            cVarArr2[i] = c.b;
            cVarArr2[1] = c.d;
            a aVar2 = a.this;
            Rect rect3 = this.g;
            ArrayList arrayList3 = new ArrayList(2);
            int i6 = i;
            while (i6 < 2) {
                c cVar = cVarArr2[i6];
                CoroutineContext coroutineContext = aVar2.d;
                int i7 = i6;
                C1826a c1826a = new C1826a(aVar2, cVar, rect3, iArr, z, listFilterNotNull2, null);
                List list2 = listFilterNotNull2;
                ArrayList arrayList4 = arrayList3;
                CoroutineScope coroutineScope4 = coroutineScope;
                arrayList4.add(BuildersKt__Builders_commonKt.async$default(coroutineScope4, coroutineContext, null, c1826a, 2, null));
                i6 = i7 + 1;
                coroutineScope = coroutineScope4;
                listFilterNotNull2 = list2;
                arrayList3 = arrayList4;
            }
            List list3 = listFilterNotNull2;
            this.d = list3;
            this.f11065a = null;
            this.c = 2;
            objAwaitAll2 = AwaitKt.awaitAll(arrayList3, this);
            if (objAwaitAll2 != coroutine_suspended) {
                list = list3;
                listFilterNotNull = CollectionsKt.filterNotNull((Iterable) objAwaitAll2);
                if (listFilterNotNull.size() == 2) {
                }
            }
            return coroutine_suspended;
        }
    }

    public a(CoroutineContext coroutineContext, C1825a config, io.bidmachine.rendering.internal.meanbackground.c detector, m pixelsExtractor) {
        Intrinsics.checkNotNullParameter(coroutineContext, "coroutineContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(detector, "detector");
        Intrinsics.checkNotNullParameter(pixelsExtractor, "pixelsExtractor");
        this.f11061a = config;
        this.b = detector;
        this.c = pixelsExtractor;
        this.d = coroutineContext.plus(io.bidmachine.rendering.internal.f.i.a().b());
    }

    public static /* synthetic */ Object a(a aVar, Bitmap bitmap, Rect rect, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        }
        return aVar.a(bitmap, rect, continuation);
    }

    public final Object a(Bitmap bitmap, Rect rect, Continuation continuation) {
        return BuildersKt.withContext(this.d, new e(bitmap, rect, null), continuation);
    }

    static /* synthetic */ Integer a(a aVar, c cVar, Rect rect, int[] iArr, boolean z, IntProgression intProgression, int i, Object obj) {
        if ((i & 16) != 0) {
            intProgression = null;
        }
        return aVar.a(cVar, rect, iArr, z, intProgression);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Integer a(c cVar, Rect rect, int[] iArr, boolean z, IntProgression intProgression) {
        Integer numValueOf;
        Integer numValueOf2;
        Pair pairA = a(cVar, rect, intProgression);
        IntProgression intProgression2 = (IntProgression) pairA.component1();
        IntProgression intProgression3 = (IntProgression) pairA.component2();
        int iWidth = rect.width();
        int first = intProgression2.getFirst();
        int last = intProgression2.getLast();
        int step = intProgression2.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return null;
        }
        while (true) {
            int first2 = intProgression3.getFirst();
            int last2 = intProgression3.getLast();
            int step2 = intProgression3.getStep();
            if ((step2 > 0 && first2 <= last2) || (step2 < 0 && last2 <= first2)) {
                while (true) {
                    if (cVar.b() == b.Horizontal) {
                        numValueOf = Integer.valueOf(first);
                        numValueOf2 = Integer.valueOf(first2);
                    } else {
                        numValueOf = Integer.valueOf(first2);
                        numValueOf2 = Integer.valueOf(first);
                    }
                    Pair pair = TuplesKt.to(numValueOf, numValueOf2);
                    int iIntValue = ((Number) pair.component1()).intValue();
                    if (!this.b.a(iArr[((((Number) pair.component2()).intValue() - rect.top) * iWidth) + (iIntValue - rect.left)], z)) {
                        if (first2 == last2) {
                            break;
                        }
                        first2 += step2;
                    } else {
                        return Integer.valueOf(first);
                    }
                }
            }
            if (first == last) {
                return null;
            }
            first += step;
        }
    }

    private final Pair a(c cVar, Rect rect, IntProgression intProgression) {
        int i = d.$EnumSwitchMapping$0[cVar.ordinal()];
        if (i == 1) {
            return new Pair(RangesKt.until(rect.top, rect.bottom), RangesKt.until(rect.left, rect.right));
        }
        if (i == 2) {
            return new Pair(RangesKt.downTo(rect.bottom - 1, rect.top), RangesKt.until(rect.left, rect.right));
        }
        if (i == 3) {
            IntRange intRangeUntil = RangesKt.until(rect.left, rect.right);
            if (intProgression == null) {
                intProgression = RangesKt.until(rect.top, rect.bottom);
            }
            return new Pair(intRangeUntil, intProgression);
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        IntProgression intProgressionDownTo = RangesKt.downTo(rect.right - 1, rect.left);
        if (intProgression == null) {
            intProgression = RangesKt.until(rect.top, rect.bottom);
        }
        return new Pair(intProgressionDownTo, intProgression);
    }
}
