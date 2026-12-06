package io.bidmachine.analytics.internal.H;

import android.database.sqlite.SQLiteDatabase;
import io.bidmachine.analytics.internal.g.C6103e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SQLiteDatabase f10111a;
    private final Lazy b = LazyKt.lazy(new a());

    static final class a extends Lambda implements Function0 {
        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.analytics.internal.F.c invoke() {
            return new io.bidmachine.analytics.internal.F.c(f.this.f10111a);
        }
    }

    public f(SQLiteDatabase sQLiteDatabase) {
        this.f10111a = sQLiteDatabase;
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object b(C6103e c6103e) {
        return a().c(io.bidmachine.analytics.internal.G.f.a(c6103e));
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object c(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((C6103e) it.next()));
        }
        return cVarA.d(arrayList);
    }

    private final io.bidmachine.analytics.internal.F.c a() {
        return (io.bidmachine.analytics.internal.F.c) this.b.getValue();
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object b(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((C6103e) it.next()));
        }
        return cVarA.a(arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(C6103e c6103e) {
        return a().a(io.bidmachine.analytics.internal.G.f.a(c6103e));
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str, C6103e.a aVar) {
        Object objA = a().a(str, io.bidmachine.analytics.internal.G.f.a(aVar).toString());
        try {
            Result.Companion companion = Result.INSTANCE;
            ResultKt.throwOnFailure(objA);
            io.bidmachine.analytics.internal.G.e eVar = (io.bidmachine.analytics.internal.G.e) objA;
            return Result.m15024constructorimpl(eVar != null ? io.bidmachine.analytics.internal.G.f.a(eVar) : null);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str) {
        return a(a().a(str));
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((C6103e) it.next()));
        }
        return cVarA.e(arrayList);
    }

    public final Object b() {
        return a().b();
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(String str, List list) {
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((C6103e.a) it.next()).toString());
        }
        return cVarA.a(str, arrayList);
    }

    @Override // io.bidmachine.analytics.internal.H.e
    public Object a(List list, List list2) {
        a().b(list);
        io.bidmachine.analytics.internal.F.c cVarA = a();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(io.bidmachine.analytics.internal.G.f.a((C6103e.a) it.next()).toString());
        }
        cVarA.c(arrayList);
        Result.Companion companion = Result.INSTANCE;
        return Result.m15024constructorimpl(Unit.INSTANCE);
    }

    private final Object a(Object obj) {
        try {
            Result.Companion companion = Result.INSTANCE;
            ResultKt.throwOnFailure(obj);
            Iterable iterable = (Iterable) obj;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(io.bidmachine.analytics.internal.G.f.a((io.bidmachine.analytics.internal.G.e) it.next()));
            }
            return Result.m15024constructorimpl(arrayList);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }
}
