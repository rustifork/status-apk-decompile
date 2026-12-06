package io.bidmachine.analytics.internal.C;

import com.explorestack.protobuf.BytesValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Timestamp;
import io.bidmachine.analytics.internal.A.b;
import io.bidmachine.analytics.internal.A.c;
import io.bidmachine.analytics.internal.I.d;
import io.bidmachine.analytics.internal.I.f;
import io.bidmachine.analytics.internal.I.g;
import io.bidmachine.analytics.internal.g.C6100b;
import io.bidmachine.analytics.internal.g.C6103e;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.protobuf.sdk.Error;
import io.bidmachine.protobuf.sdk.Event;
import io.bidmachine.protobuf.sdk.Reader;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: loaded from: classes4.dex */
public final class a extends io.bidmachine.analytics.internal.A.a {
    private final String f;
    private final Struct g;
    private final List h;
    private final InterfaceC1748a i;

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.C.a$a, reason: collision with other inner class name */
    public interface InterfaceC1748a {
        BytesValue a(C6103e.a aVar);
    }

    public /* synthetic */ a(String str, String str2, Struct struct, List list, InterfaceC1748a interfaceC1748a, f fVar, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, struct, list, interfaceC1748a, (i & 32) != 0 ? f.g.a() : fVar);
    }

    @Override // io.bidmachine.analytics.internal.A.a
    public byte[] b() {
        Object next;
        Timestamp timestampA;
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Reader.Builder name = Reader.newBuilder().setName(this.f);
            List<C6103e> list = this.h;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (C6103e c6103e : list) {
                Reader.Record.Builder rule = Reader.Record.newBuilder().setRule(a(c6103e.e()));
                h hVarB = c6103e.b();
                if (hVarB == null) {
                    try {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM15024constructorimpl = Result.m15024constructorimpl(rule.setRawData(this.i.a(c6103e.e())));
                    } catch (Throwable th) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                    if (thM15027exceptionOrNullimpl != null) {
                        hVarB = new h(this.f, thM15027exceptionOrNullimpl instanceof C6100b ? true : thM15027exceptionOrNullimpl instanceof FileNotFoundException ? h.a.READER_NO_CONTENT : thM15027exceptionOrNullimpl instanceof SecurityException ? h.a.READER_NO_ACCESS : h.a.READER_INVALID, g.a(thM15027exceptionOrNullimpl));
                    }
                }
                if (hVarB != null) {
                    rule.setError(Error.newBuilder().setName(hVarB.a()).setError(Error.Data.newBuilder().setCode(b.a(hVarB.c()).getNumber()).setDescription(hVarB.b()).build()).build());
                }
                arrayList.add(rule.build());
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                name.addRecords((Reader.Record) it.next());
            }
            Iterator it2 = this.h.iterator();
            if (it2.hasNext()) {
                next = it2.next();
                if (it2.hasNext()) {
                    long jF = ((C6103e) next).f();
                    do {
                        Object next2 = it2.next();
                        long jF2 = ((C6103e) next2).f();
                        if (jF < jF2) {
                            next = next2;
                            jF = jF2;
                        }
                    } while (it2.hasNext());
                }
            } else {
                next = null;
            }
            C6103e c6103e2 = (C6103e) next;
            if (c6103e2 != null && (timestampA = d.a(c6103e2.f())) != null) {
                name.setTimestamp(timestampA);
            }
            return Event.newBuilder().setReader(name.build()).setExtrasPrivate(this.g).build().toByteArray();
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            Result.m15024constructorimpl(ResultKt.createFailure(th2));
            return null;
        }
    }

    @Override // io.bidmachine.analytics.internal.A.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a() {
        return this;
    }

    private final Reader.Rule.Builder a(C6103e.a aVar) {
        Reader.Rule.Builder builderNewBuilder = Reader.Rule.newBuilder();
        if (aVar instanceof C6103e.a.C1760a) {
            C6103e.a.C1760a c1760a = (C6103e.a.C1760a) aVar;
            builderNewBuilder.setGeneralRule(Reader.Rule.GeneralRule.newBuilder().setTag(d.c(c1760a.b())).setPath(d.c(c1760a.a())).build());
            return builderNewBuilder;
        }
        if (aVar instanceof C6103e.a.b) {
            C6103e.a.b bVar = (C6103e.a.b) aVar;
            Reader.Rule.PurRule.Builder shouldReport = Reader.Rule.PurRule.newBuilder().setTag(d.c(bVar.d())).setPath(d.c(bVar.a())).setShouldReport(d.a(bVar.c()));
            String strB = bVar.b();
            if (strB != null) {
                shouldReport.setQuery(d.c(strB));
            }
            builderNewBuilder.setPurRule(shouldReport.build());
        }
        return builderNewBuilder;
    }

    public a(String str, String str2, Struct struct, List list, InterfaceC1748a interfaceC1748a, f fVar) {
        super(c.Post, str, fVar, null, 8, null);
        this.f = str2;
        this.g = struct;
        this.h = list;
        this.i = interfaceC1748a;
    }
}
