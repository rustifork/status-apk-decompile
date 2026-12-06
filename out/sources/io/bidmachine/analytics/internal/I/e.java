package io.bidmachine.analytics.internal.I;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes4.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap f10115a = new ConcurrentHashMap();
    private final ConcurrentHashMap b = new ConcurrentHashMap();
    private final ConcurrentHashMap c = new ConcurrentHashMap();
    private final ConcurrentHashMap d = new ConcurrentHashMap();
    private final ConcurrentHashMap e = new ConcurrentHashMap();

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f10116a;
        private final String b;
        private final boolean c;

        public a(Class cls, String str, boolean z) {
            this.f10116a = cls;
            this.b = str;
            this.c = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f10116a, aVar.f10116a) && Intrinsics.areEqual(this.b, aVar.b) && this.c == aVar.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = ((this.f10116a.hashCode() * 31) + this.b.hashCode()) * 31;
            boolean z = this.c;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "FieldKey(owner=" + this.f10116a + ", name=" + this.b + ", isStatic=" + this.c + ')';
        }
    }

    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f10117a;
        private final String b;
        private final List c;

        public b(Class cls, String str, List list) {
            this.f10117a = cls;
            this.b = str;
            this.c = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f10117a, bVar.f10117a) && Intrinsics.areEqual(this.b, bVar.b) && Intrinsics.areEqual(this.c, bVar.c);
        }

        public int hashCode() {
            return (((this.f10117a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        public String toString() {
            return "MethodKey(owner=" + this.f10117a + ", name=" + this.b + ", parameterTypes=" + this.c + ')';
        }
    }

    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10118a = new c();

        private c() {
        }
    }

    static final class d extends Lambda implements Function1 {
        d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            return SequencesKt.plus(SequencesKt.sequenceOf(cls), e.this.a(cls));
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.I.e$e, reason: collision with other inner class name */
    static final class C1754e extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1754e f10120a = new C1754e();

        C1754e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke(Class cls) {
            return cls.getSuperclass();
        }
    }

    static final class f extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10121a = new f();

        f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class cls) {
            return Boolean.valueOf(!Intrinsics.areEqual(cls, Object.class));
        }
    }

    static final class g extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10122a = new g();

        g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            return ArraysKt.asSequence(cls.getDeclaredFields());
        }
    }

    static final class h extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final h f10123a = new h();

        h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Field field) {
            return Boolean.valueOf(!Modifier.isStatic(field.getModifiers()));
        }
    }

    static final class i extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final i f10124a = new i();

        i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Field field) {
            return Boolean.valueOf((field.getType().isPrimitive() || field.getType().isEnum() || Intrinsics.areEqual(field.getType(), String.class)) ? false : true);
        }
    }

    static final class j extends Lambda implements Function1 {
        j() {
            super(1);
        }

        public final void a(Field field) {
            try {
                Result.Companion companion = Result.INSTANCE;
                field.setAccessible(true);
                Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Field) obj);
            return Unit.INSTANCE;
        }
    }

    static final class k extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final k f10126a = new k();

        k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class invoke(Class cls) {
            return cls.getSuperclass();
        }
    }

    static final class l extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final l f10127a = new l();

        l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Class cls) {
            return Boolean.valueOf(!Intrinsics.areEqual(cls, Object.class));
        }
    }

    static final class m extends Lambda implements Function1 {
        m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Sequence invoke(Class cls) {
            return e.this.a(cls);
        }
    }

    public final Method b(Class cls, String str, List list) {
        b bVar = new b(cls, str, list);
        ConcurrentHashMap concurrentHashMap = this.b;
        Object obj = concurrentHashMap.get(bVar);
        if (obj == null) {
            Object objC = c(cls, str, list);
            if (objC == null) {
                objC = c.f10118a;
            }
            obj = objC;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(bVar, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        if (obj instanceof Method) {
            return (Method) obj;
        }
        return null;
    }

    public final Set c(Class cls) {
        Object objM15024constructorimpl;
        ConcurrentHashMap concurrentHashMap = this.e;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(SequencesKt.toSet(SequencesKt.flatMap(SequencesKt.takeWhile(SequencesKt.generateSequence(cls, k.f10126a), l.f10127a), new m())));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Set setEmptySet = SetsKt.emptySet();
            if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                objM15024constructorimpl = setEmptySet;
            }
            obj = (Set) objM15024constructorimpl;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        return (Set) obj;
    }

    public static /* synthetic */ Object a(e eVar, Object obj, String str, List list, int i2, Object obj2) {
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return eVar.a(obj, str, list);
    }

    public final Object a(Object obj, String str, List list) {
        Class<?> cls = obj.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Class) ((Pair) it.next()).getFirst());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Pair) it2.next()).getSecond());
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        Method methodB = b(cls, str, arrayList);
        if (methodB == null) {
            return null;
        }
        try {
            return methodB.invoke(obj, Arrays.copyOf(array, array.length));
        } catch (Throwable unused) {
            return null;
        }
    }

    private final Method c(Class cls, String str, List list) {
        Method method;
        Method declaredMethod;
        Class[] clsArr = (Class[]) list.toArray(new Class[0]);
        try {
            method = cls.getMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (Throwable unused) {
            method = null;
        }
        if (method != null) {
            return method;
        }
        while (cls != null && !Intrinsics.areEqual(cls, Object.class)) {
            try {
                declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            } catch (Throwable unused2) {
                declaredMethod = null;
            }
            if (declaredMethod != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    declaredMethod.setAccessible(true);
                    Result.m15024constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m15024constructorimpl(ResultKt.createFailure(th));
                }
                return declaredMethod;
            }
            cls = cls.getSuperclass();
        }
        return null;
    }

    public final Field[] b(Class cls) {
        Object objM15024constructorimpl;
        ConcurrentHashMap concurrentHashMap = this.c;
        Object obj = concurrentHashMap.get(cls);
        if (obj == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl((Field[]) SequencesKt.toList(SequencesKt.onEach(SequencesKt.filter(SequencesKt.filter(SequencesKt.flatMap(SequencesKt.takeWhile(SequencesKt.generateSequence(cls, C1754e.f10120a), f.f10121a), g.f10122a), h.f10123a), i.f10124a), new j())).toArray(new Field[0]));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            Field[] fieldArr = new Field[0];
            if (Result.m15030isFailureimpl(objM15024constructorimpl)) {
                objM15024constructorimpl = fieldArr;
            }
            obj = (Field[]) objM15024constructorimpl;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(cls, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        return (Field[]) obj;
    }

    public static /* synthetic */ Object a(e eVar, Class cls, String str, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return eVar.a(cls, str, list);
    }

    public final Class a(String str) {
        ConcurrentHashMap concurrentHashMap = this.f10115a;
        Object cls = concurrentHashMap.get(str);
        if (cls == null) {
            try {
                cls = Class.forName(str);
            } catch (Throwable unused) {
                cls = null;
            }
            if (cls == null) {
                cls = c.f10118a;
            }
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(str, cls);
            if (objPutIfAbsent != null) {
                cls = objPutIfAbsent;
            }
        }
        if (cls instanceof Class) {
            return (Class) cls;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Field b(Class cls, String str, boolean z) {
        while (true) {
            Field declaredField = null;
            if (cls == null || Intrinsics.areEqual(cls, Object.class)) {
                break;
            }
            try {
                declaredField = cls.getDeclaredField(str);
            } catch (Throwable unused) {
            }
            if (declaredField != null) {
                if (Modifier.isStatic(declaredField.getModifiers()) != z) {
                    cls = cls.getSuperclass();
                } else {
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        declaredField.setAccessible(true);
                        Result.m15024constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.INSTANCE;
                        Result.m15024constructorimpl(ResultKt.createFailure(th));
                    }
                    return declaredField;
                }
            } else {
                cls = cls.getSuperclass();
            }
        }
    }

    public final Field a(Class cls, String str, boolean z) {
        a aVar = new a(cls, str, z);
        ConcurrentHashMap concurrentHashMap = this.d;
        Object obj = concurrentHashMap.get(aVar);
        if (obj == null) {
            Object objB = b(cls, str, z);
            if (objB == null) {
                objB = c.f10118a;
            }
            obj = objB;
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(aVar, obj);
            if (objPutIfAbsent != null) {
                obj = objPutIfAbsent;
            }
        }
        if (obj instanceof Field) {
            return (Field) obj;
        }
        return null;
    }

    public final Object a(Class cls, Object obj, String str, boolean z) {
        Field fieldA;
        if ((!z && obj == null) || (fieldA = a(cls, str, z)) == null) {
            return null;
        }
        try {
            return z ? fieldA.get(null) : fieldA.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Sequence a(Class cls) {
        return SequencesKt.flatMap(ArraysKt.asSequence(cls.getInterfaces()), new d());
    }

    public final Object a(Class cls, String str, List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((Class) ((Pair) it.next()).getFirst());
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Pair) it2.next()).getSecond());
        }
        Object[] array = arrayList2.toArray(new Object[0]);
        Method methodB = b(cls, str, arrayList);
        if (methodB == null) {
            return null;
        }
        try {
            return methodB.invoke(null, Arrays.copyOf(array, array.length));
        } catch (Throwable unused) {
            return null;
        }
    }
}
