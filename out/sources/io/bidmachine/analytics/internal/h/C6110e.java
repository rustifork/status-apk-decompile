package io.bidmachine.analytics.internal.h;

import android.content.Context;
import io.bidmachine.analytics.AnalyticsConfig;
import io.bidmachine.analytics.Filter;
import io.bidmachine.analytics.MonitorConfig;
import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.g.AbstractC6104f;
import io.bidmachine.analytics.internal.g.C6102d;
import io.bidmachine.analytics.internal.g.C6103e;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.g.h;
import io.bidmachine.analytics.internal.h.InterfaceC6108c;
import io.bidmachine.analytics.internal.i.AbstractC6112a;
import io.bidmachine.analytics.internal.i.C6113b;
import io.bidmachine.analytics.internal.m.a;
import io.bidmachine.analytics.internal.r.a;
import io.bidmachine.util.conversion.StringTypeConversion;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.bidmachine.analytics.internal.h.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C6110e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C6110e f10176a = new C6110e();
    private static final AtomicBoolean b = new AtomicBoolean(false);
    private static final AtomicBoolean c = new AtomicBoolean(false);
    private static final io.bidmachine.analytics.internal.a.e d = new io.bidmachine.analytics.internal.a.e();
    private static Map e = MapsKt.emptyMap();
    private static List f = new ArrayList();

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.h.e$b */
    private static final class b implements InterfaceC6108c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C6090a f10178a;
        private final String b;

        public b(C6090a c6090a, String str) {
            this.f10178a = c6090a;
            this.b = str;
        }

        @Override // io.bidmachine.analytics.internal.h.InterfaceC6108c
        public void a(List list) {
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                InterfaceC6108c.a aVar = (InterfaceC6108c.a) it.next();
                String str = this.b;
                long jCurrentTimeMillis = this.f10178a.e().currentTimeMillis();
                String strA = aVar.a();
                if (strA == null) {
                    strA = "";
                }
                arrayList.add(new C6103e(null, str, jCurrentTimeMillis, strA, AbstractC6104f.a(aVar.c()), aVar.b(), false, 65, null));
            }
            io.bidmachine.analytics.internal.z.a.f10549a.a(this.b, arrayList);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.h.e$c */
    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10179a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.f10179a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            return this.f10179a.getFilesDir().getParentFile();
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.h.e$d */
    static final class d extends Lambda implements Function1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10180a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.f10180a = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC6106a interfaceC6106a) {
            return interfaceC6106a.a(this.f10180a);
        }
    }

    private C6110e() {
    }

    public final void c(C6090a c6090a) {
        if (b.compareAndSet(false, true) && !io.bidmachine.analytics.internal.I.g.a(c6090a.a())) {
            e = a(c6090a);
        }
    }

    public final void d(C6090a c6090a) {
        if (c.compareAndSet(false, true) && !io.bidmachine.analytics.internal.I.g.a(c6090a.a())) {
            e = MapsKt.plus(e, b(c6090a));
            Iterator it = f.iterator();
            while (it.hasNext()) {
                ((Function0) it.next()).invoke();
            }
            f = new ArrayList();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map b(C6090a c6090a) {
        Object objM15024constructorimpl;
        Object objM15024constructorimpl2;
        C6090a c6090a2;
        Object objM15024constructorimpl3;
        Object objM15024constructorimpl4;
        Object objM15024constructorimpl5;
        Object objM15024constructorimpl6;
        Object objM15024constructorimpl7;
        Object objM15024constructorimpl8;
        Object objM15024constructorimpl9;
        Object objM15024constructorimpl10;
        Context contextA = c6090a.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.INSTANCE;
            io.bidmachine.analytics.internal.p.a aVar = new io.bidmachine.analytics.internal.p.a(c6090a);
            aVar.a(c6090a.a());
            linkedHashMap.put(aVar.a(), aVar);
            objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
        if (thM15027exceptionOrNullimpl != null) {
            f.add(new C6111f(c6090a, "mimp", thM15027exceptionOrNullimpl));
        }
        int i = 2;
        Function1 function1 = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        try {
            Result.Companion companion3 = Result.INSTANCE;
            io.bidmachine.analytics.internal.o.a aVar2 = new io.bidmachine.analytics.internal.o.a(c6090a, function1, i, objArr5 == true ? 1 : 0);
            aVar2.a(c6090a.a());
            linkedHashMap.put(aVar2.a(), aVar2);
            objM15024constructorimpl2 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            objM15024constructorimpl2 = Result.m15024constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM15027exceptionOrNullimpl2 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl2);
        if (thM15027exceptionOrNullimpl2 != null) {
            f.add(new C6111f(c6090a, "isimp", thM15027exceptionOrNullimpl2));
        }
        try {
            Result.Companion companion5 = Result.INSTANCE;
            c6090a2 = c6090a;
            try {
                io.bidmachine.analytics.internal.n.a aVar3 = new io.bidmachine.analytics.internal.n.a(c6090a2, null, null, 6, null);
                aVar3.a(c6090a2.a());
                linkedHashMap.put(aVar3.a(), aVar3);
                objM15024constructorimpl3 = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th3) {
                th = th3;
                Throwable th4 = th;
                Result.Companion companion6 = Result.INSTANCE;
                objM15024constructorimpl3 = Result.m15024constructorimpl(ResultKt.createFailure(th4));
            }
        } catch (Throwable th5) {
            th = th5;
            c6090a2 = c6090a;
        }
        Throwable thM15027exceptionOrNullimpl3 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl3);
        if (thM15027exceptionOrNullimpl3 != null) {
            f.add(new C6111f(c6090a2, "bic", thM15027exceptionOrNullimpl3));
        }
        try {
            Result.Companion companion7 = Result.INSTANCE;
            io.bidmachine.analytics.internal.k.a aVar4 = new io.bidmachine.analytics.internal.k.a(c6090a2);
            aVar4.a(c6090a2.a());
            linkedHashMap.put(aVar4.a(), aVar4);
            objM15024constructorimpl4 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th6) {
            Result.Companion companion8 = Result.INSTANCE;
            objM15024constructorimpl4 = Result.m15024constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM15027exceptionOrNullimpl4 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl4);
        if (thM15027exceptionOrNullimpl4 != null) {
            f.add(new C6111f(c6090a2, "mia", thM15027exceptionOrNullimpl4));
        }
        try {
            Result.Companion companion9 = Result.INSTANCE;
            io.bidmachine.analytics.internal.l.a aVar5 = new io.bidmachine.analytics.internal.l.a(c6090a2);
            aVar5.a(c6090a2.a());
            linkedHashMap.put(aVar5.a(), aVar5);
            objM15024constructorimpl5 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th7) {
            Result.Companion companion10 = Result.INSTANCE;
            objM15024constructorimpl5 = Result.m15024constructorimpl(ResultKt.createFailure(th7));
        }
        Throwable thM15027exceptionOrNullimpl5 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl5);
        if (thM15027exceptionOrNullimpl5 != null) {
            f.add(new C6111f(c6090a2, "mip", thM15027exceptionOrNullimpl5));
        }
        try {
            Result.Companion companion11 = Result.INSTANCE;
            io.bidmachine.analytics.internal.y.a aVar6 = new io.bidmachine.analytics.internal.y.a(new c(contextA));
            aVar6.a(c6090a2.a());
            linkedHashMap.put(aVar6.a(), aVar6);
            objM15024constructorimpl6 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th8) {
            Result.Companion companion12 = Result.INSTANCE;
            objM15024constructorimpl6 = Result.m15024constructorimpl(ResultKt.createFailure(th8));
        }
        Throwable thM15027exceptionOrNullimpl6 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl6);
        if (thM15027exceptionOrNullimpl6 != null) {
            f.add(new g(c6090a2, "aints", thM15027exceptionOrNullimpl6));
        }
        try {
            Result.Companion companion13 = Result.INSTANCE;
            io.bidmachine.analytics.internal.x.a aVar7 = new io.bidmachine.analytics.internal.x.a();
            aVar7.a(c6090a2.a());
            linkedHashMap.put(aVar7.a(), aVar7);
            objM15024constructorimpl7 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th9) {
            Result.Companion companion14 = Result.INSTANCE;
            objM15024constructorimpl7 = Result.m15024constructorimpl(ResultKt.createFailure(th9));
        }
        Throwable thM15027exceptionOrNullimpl7 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl7);
        if (thM15027exceptionOrNullimpl7 != null) {
            f.add(new g(c6090a2, "aexs", thM15027exceptionOrNullimpl7));
        }
        try {
            Result.Companion companion15 = Result.INSTANCE;
            io.bidmachine.analytics.internal.t.c cVar = new io.bidmachine.analytics.internal.t.c(c6090a2, objArr4 == true ? 1 : 0, i, objArr3 == true ? 1 : 0);
            cVar.a(c6090a2.a());
            linkedHashMap.put(cVar.a(), cVar);
            objM15024constructorimpl8 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th10) {
            Result.Companion companion16 = Result.INSTANCE;
            objM15024constructorimpl8 = Result.m15024constructorimpl(ResultKt.createFailure(th10));
        }
        Throwable thM15027exceptionOrNullimpl8 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl8);
        if (thM15027exceptionOrNullimpl8 != null) {
            f.add(new g(c6090a2, "alog", thM15027exceptionOrNullimpl8));
        }
        try {
            Result.Companion companion17 = Result.INSTANCE;
            io.bidmachine.analytics.internal.u.f fVar = new io.bidmachine.analytics.internal.u.f(c6090a2, objArr2 == true ? 1 : 0, i, objArr == true ? 1 : 0);
            fVar.a(c6090a2.a());
            linkedHashMap.put(fVar.a(), fVar);
            objM15024constructorimpl9 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th11) {
            Result.Companion companion18 = Result.INSTANCE;
            objM15024constructorimpl9 = Result.m15024constructorimpl(ResultKt.createFailure(th11));
        }
        Throwable thM15027exceptionOrNullimpl9 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl9);
        if (thM15027exceptionOrNullimpl9 != null) {
            f.add(new g(c6090a2, "apur", thM15027exceptionOrNullimpl9));
        }
        try {
            Result.Companion companion19 = Result.INSTANCE;
            io.bidmachine.analytics.internal.s.a aVar8 = new io.bidmachine.analytics.internal.s.a(c6090a2);
            aVar8.a(c6090a2.a());
            linkedHashMap.put(aVar8.a(), aVar8);
            objM15024constructorimpl10 = Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th12) {
            Result.Companion companion20 = Result.INSTANCE;
            objM15024constructorimpl10 = Result.m15024constructorimpl(ResultKt.createFailure(th12));
        }
        Throwable thM15027exceptionOrNullimpl10 = Result.m15027exceptionOrNullimpl(objM15024constructorimpl10);
        if (thM15027exceptionOrNullimpl10 != null) {
            f.add(new g(c6090a2, "aapp", thM15027exceptionOrNullimpl10));
        }
        return linkedHashMap;
    }

    public final Map a(C6090a c6090a) {
        return MapsKt.emptyMap();
    }

    public final void a(C6090a c6090a, AnalyticsConfig analyticsConfig) {
        a(c6090a, analyticsConfig.getSessionId(), e.keySet());
        HashSet hashSet = new HashSet();
        a(c6090a, analyticsConfig.getSessionId(), analyticsConfig.getMonitorConfigList(), hashSet);
        a(c6090a, analyticsConfig.getReaderConfigList(), hashSet);
        b(c6090a, analyticsConfig.getSessionId(), hashSet);
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.h.e$a */
    private static final class a implements InterfaceC6107b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C6090a f10177a;
        private final String b;
        private final String c;
        private final Filter d;

        public a(C6090a c6090a, String str, String str2, Filter filter) {
            this.f10177a = c6090a;
            this.b = str;
            this.c = str2;
            this.d = filter;
        }

        @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
        public void a(Map map) {
            Filter filter = this.d;
            if (filter == null || C6110e.d.a(filter, map)) {
                io.bidmachine.analytics.internal.z.a.f10549a.a(new C6102d(null, this.b, this.c, this.f10177a.e().currentTimeMillis(), map, null, 33, null));
            }
        }

        @Override // io.bidmachine.analytics.internal.h.InterfaceC6107b
        public void a(h hVar) {
            io.bidmachine.analytics.internal.z.a.f10549a.a(new C6102d(null, this.b, this.c, this.f10177a.e().currentTimeMillis(), null, hVar, 17, null));
        }
    }

    public final Map a(EnumC6099a enumC6099a) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : e.entrySet()) {
            String str = (String) entry.getKey();
            AbstractC6109d abstractC6109d = (AbstractC6109d) entry.getValue();
            if (abstractC6109d instanceof io.bidmachine.analytics.internal.m.a) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                io.bidmachine.analytics.internal.m.a aVar = (io.bidmachine.analytics.internal.m.a) abstractC6109d;
                a.b bVarB = aVar.b();
                if (bVarB != null) {
                    linkedHashMap2.put("imd", Integer.valueOf(bVarB.b()));
                    Float fC = bVarB.c();
                    if (fC != null) {
                        linkedHashMap2.put("wp", Float.valueOf(fC.floatValue()));
                    }
                    String strE = bVarB.e();
                    if (strE != null) {
                        if (!StringsKt.isBlank(strE)) {
                            linkedHashMap2.put("agency", strE);
                        }
                        List listEmptyList = CollectionsKt.emptyList();
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : listEmptyList) {
                            if (obj instanceof StringTypeConversion) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    String strA = bVarB.a();
                    if (strA != null) {
                        if (!StringsKt.isBlank(strA)) {
                            linkedHashMap2.put("imcurl", strA);
                            if (bVarB.i()) {
                                linkedHashMap2.put("clcurl", strA);
                            }
                        }
                        List listEmptyList2 = CollectionsKt.emptyList();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : listEmptyList2) {
                            if (obj2 instanceof StringTypeConversion) {
                                arrayList2.add(obj2);
                            }
                        }
                    }
                }
                a.b bVarA = aVar.a(enumC6099a);
                if (bVarA != null) {
                    linkedHashMap2.put("imimd", Integer.valueOf(bVarA.b()));
                    Float fC2 = bVarA.c();
                    if (fC2 != null) {
                        linkedHashMap2.put("imwp", Float.valueOf(fC2.floatValue()));
                    }
                    String strE2 = bVarA.e();
                    if (strE2 != null) {
                        if (!StringsKt.isBlank(strE2)) {
                            linkedHashMap2.put("imagency", strE2);
                        }
                        List listEmptyList3 = CollectionsKt.emptyList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj3 : listEmptyList3) {
                            if (obj3 instanceof StringTypeConversion) {
                                arrayList3.add(obj3);
                            }
                        }
                    }
                }
                linkedHashMap.put(str, linkedHashMap2);
            }
        }
        return linkedHashMap;
    }

    public final Object a(String str) {
        return SequencesKt.firstOrNull(SequencesKt.mapNotNull(SequencesKt.filterIsInstance(CollectionsKt.asSequence(e.values()), InterfaceC6106a.class), new d(str)));
    }

    private final void a(C6090a c6090a, String str, List list, Set set) {
        Object objM15024constructorimpl;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MonitorConfig monitorConfig = (MonitorConfig) it.next();
            String name = monitorConfig.getName();
            try {
                Result.Companion companion = Result.INSTANCE;
                AbstractC6109d abstractC6109d = (AbstractC6109d) e.get(name);
                Unit unit = null;
                filter = null;
                Filter filter = null;
                if (abstractC6109d != null) {
                    if (abstractC6109d instanceof AbstractC6112a) {
                        Filter filter2 = monitorConfig.getCom.facebook.react.uimanager.ViewProps.FILTER java.lang.String();
                        if (filter2 != null && d.a(filter2)) {
                            filter = filter2;
                        }
                        if (filter == null) {
                            monitorConfig.getCom.facebook.react.uimanager.ViewProps.FILTER java.lang.String();
                        }
                        ((AbstractC6112a) abstractC6109d).a(new AbstractC6112a.b(str, new a(c6090a, name, str, filter), a(monitorConfig.getConfigExtension())));
                    }
                    unit = Unit.INSTANCE;
                }
                objM15024constructorimpl = Result.m15024constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                set.add(name);
            }
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
            if (thM15027exceptionOrNullimpl != null) {
                f10176a.a(c6090a, name, str, thM15027exceptionOrNullimpl);
            }
        }
    }

    private final AbstractC6112a.InterfaceC1761a a(MonitorConfig.ConfigExtension configExtension) {
        String config;
        if (configExtension == null) {
            return null;
        }
        if (configExtension instanceof MonitorConfig.ImpConfigExtension) {
            MonitorConfig.ImpConfigExtension impConfigExtension = (MonitorConfig.ImpConfigExtension) configExtension;
            return new a.C1765a(impConfigExtension.getIaaQuery(), impConfigExtension.getRecordsTtl(), null);
        }
        if (!(configExtension instanceof MonitorConfig.GenericConfigExtension) || (config = ((MonitorConfig.GenericConfigExtension) configExtension).getConfig()) == null) {
            return null;
        }
        return C6113b.f.a(io.bidmachine.analytics.internal.I.g.b(config));
    }

    private final void a(C6090a c6090a, List list, Set set) {
        Object objM15024constructorimpl;
        Unit unit;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ReaderConfig readerConfig = (ReaderConfig) it.next();
            String name = readerConfig.getName();
            try {
                Result.Companion companion = Result.INSTANCE;
                AbstractC6109d abstractC6109d = (AbstractC6109d) e.get(name);
                if (abstractC6109d != null) {
                    if (abstractC6109d instanceof io.bidmachine.analytics.internal.r.a) {
                        ((io.bidmachine.analytics.internal.r.a) abstractC6109d).a((Object) new a.C1782a(readerConfig.getInterval(), readerConfig.getRules(), new b(c6090a, name)));
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM15024constructorimpl = Result.m15024constructorimpl(unit);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
                set.add(name);
            }
            Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
            if (thM15027exceptionOrNullimpl != null) {
                f10176a.a(c6090a, name, thM15027exceptionOrNullimpl);
            }
        }
    }

    private final void a(C6090a c6090a, AbstractC6109d abstractC6109d, String str, Throwable th) {
        if (abstractC6109d instanceof AbstractC6112a) {
            a(c6090a, abstractC6109d.a(), str, th);
        } else if (abstractC6109d instanceof io.bidmachine.analytics.internal.r.a) {
            a(c6090a, abstractC6109d.a(), th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(C6090a c6090a, String str, String str2, Throwable th) {
        io.bidmachine.analytics.internal.z.a.f10549a.a(new C6102d(null, str, str2, c6090a.e().currentTimeMillis(), null, new h(str, h.a.MONITOR_INVALID, io.bidmachine.analytics.internal.I.g.a(th)), 17, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(C6090a c6090a, String str, Throwable th) {
        io.bidmachine.analytics.internal.z.a.f10549a.a(new C6103e(null, str, c6090a.e().currentTimeMillis(), "", new C6103e.a.C1760a("", ""), new h(str, h.a.READER_INVALID, io.bidmachine.analytics.internal.I.g.a(th)), false, 65, null));
    }

    private final void a(C6090a c6090a, String str, Set set) {
        Object objM15024constructorimpl;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC6109d abstractC6109d = (AbstractC6109d) e.get((String) it.next());
            if (abstractC6109d != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    abstractC6109d.b(c6090a.a());
                    objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                if (thM15027exceptionOrNullimpl != null) {
                    f10176a.a(c6090a, abstractC6109d, str, thM15027exceptionOrNullimpl);
                }
            }
        }
    }

    private final void b(C6090a c6090a, String str, Set set) {
        Object objM15024constructorimpl;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            AbstractC6109d abstractC6109d = (AbstractC6109d) e.get((String) it.next());
            if (abstractC6109d != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    abstractC6109d.c(c6090a.a());
                    objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
                }
                Throwable thM15027exceptionOrNullimpl = Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
                if (thM15027exceptionOrNullimpl != null) {
                    f10176a.a(c6090a, abstractC6109d, str, thM15027exceptionOrNullimpl);
                }
            }
        }
    }
}
