package io.bidmachine.analytics.internal.v;

import io.bidmachine.analytics.internal.u.a;
import io.bidmachine.analytics.internal.v.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f10542a = new b();
    private static final Lazy b = LazyKt.lazy(C1793b.f10544a);
    private static final Lazy c = LazyKt.lazy(c.f10545a);
    private static final Lazy d = LazyKt.lazy(d.f10546a);
    private static final Lazy e = LazyKt.lazy(a.f10543a);

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f10543a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YXV0b1JlbmV3aW5n");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.v.b$b, reason: collision with other inner class name */
    static final class C1793b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C1793b f10544a = new C1793b();

        C1793b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHJvZHVjdElk");
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f10545a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHVyY2hhc2VUaW1l");
        }
    }

    static final class d extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f10546a = new d();

        d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cXVhbnRpdHk=");
        }
    }

    public static final class e implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ComparisonsKt.compareValues(((io.bidmachine.analytics.internal.v.a) obj2).a(), ((io.bidmachine.analytics.internal.v.a) obj).a());
        }
    }

    static final class f extends Lambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final f f10547a = new f();

        f() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z) {
            return b.f10542a.a(jSONObject, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    static final class g extends Lambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final g f10548a = new g();

        g() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z) {
            return b.f10542a.b(jSONObject, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    private b() {
    }

    public final String c() {
        return (String) c.getValue();
    }

    public final String d() {
        return (String) d.getValue();
    }

    public final String a() {
        return (String) e.getValue();
    }

    public final String b() {
        return (String) b.getValue();
    }

    private final List b(a.C1787a c1787a) {
        return a(c1787a, g.f10548a);
    }

    public final List a(io.bidmachine.analytics.internal.u.a aVar) {
        return CollectionsKt.sortedWith(CollectionsKt.plus((Collection) b(aVar.e()), (Iterable) a(aVar.c())), new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List b(JSONObject jSONObject, boolean z) throws JSONException {
        a.EnumC1792a enumC1792a;
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        if (jSONObject.optBoolean(a(), false)) {
            enumC1792a = a.EnumC1792a.SUBS_AUTO_RENEWABLE;
        } else {
            enumC1792a = a.EnumC1792a.SUBS_NON_AUTO_RENEWABLE;
        }
        io.bidmachine.analytics.internal.v.a aVar = new io.bidmachine.analytics.internal.v.a(string, enumC1792a, date, z);
        IntRange intRangeUntil = RangesKt.until(0, iOptInt);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(io.bidmachine.analytics.internal.v.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }

    private final List a(a.C1787a c1787a) {
        return a(c1787a, f.f10547a);
    }

    private final List a(a.C1787a c1787a, Function2 function2) {
        List list;
        JSONObject jSONObject;
        List list2;
        List listA = c1787a.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            JSONObject jSONObject2 = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                jSONObject2 = new JSONObject((String) it.next());
            } catch (Throwable unused) {
            }
            if (jSONObject2 != null) {
                arrayList.add(jSONObject2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            try {
                list2 = (List) function2.invoke((JSONObject) it2.next(), Boolean.TRUE);
            } catch (Throwable unused2) {
                list2 = null;
            }
            if (list2 != null) {
                arrayList2.add(list2);
            }
        }
        List listC = c1787a.c();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = listC.iterator();
        while (it3.hasNext()) {
            try {
                jSONObject = new JSONObject((String) it3.next());
            } catch (Throwable unused3) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                arrayList3.add(jSONObject);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = arrayList3.iterator();
        while (it4.hasNext()) {
            try {
                list = (List) function2.invoke((JSONObject) it4.next(), Boolean.FALSE);
            } catch (Throwable unused4) {
                list = null;
            }
            if (list != null) {
                arrayList4.add(list);
            }
        }
        return CollectionsKt.plus((Collection) CollectionsKt.flatten(arrayList2), (Iterable) CollectionsKt.flatten(arrayList4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List a(JSONObject jSONObject, boolean z) throws JSONException {
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        io.bidmachine.analytics.internal.v.a aVar = new io.bidmachine.analytics.internal.v.a(string, a.EnumC1792a.INAPP_CONSUMABLE, date, z);
        IntRange intRangeUntil = RangesKt.until(0, iOptInt);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            ((IntIterator) it).nextInt();
            arrayList.add(io.bidmachine.analytics.internal.v.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }
}
