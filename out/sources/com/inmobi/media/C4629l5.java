package com.inmobi.media;

import android.content.Context;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.inmobi.media.l5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4629l5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4629l5 f6545a;
    public static final Lazy b;
    public static LinkedList c;
    public static LinkedList d;
    public static byte[] e;
    public static String f;

    static {
        C4629l5 c4629l5 = new C4629l5();
        f6545a = c4629l5;
        b = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.l5$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4629l5.b();
            }
        });
        LinkedList linkedList = new LinkedList();
        c = linkedList;
        Object objClone = linkedList.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        d = (LinkedList) objClone;
        C4545i5 c4545i5 = new C4545i5();
        C4460f5 c4460f5 = new C4460f5();
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
        J4 j42 = AbstractC5020z4.f6856a;
        e = AbstractC4994y6.a(((SignalsConfig) j42.a(SignalsConfig.class)).getKA());
        List<String> skipFields = c().getContextualData().getSkipFields();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(C4659m5.j);
        arrayList.removeAll(skipFields);
        f = CollectionsKt.joinToString$default(arrayList, com.amazon.a.a.o.b.f.f4369a, null, null, 0, null, null, 62, null);
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db dbA = Cb.a(context, "c_data_store");
            Context context2 = AbstractC4674mk.f6581a;
            int i = 1;
            if (context2 != null) {
                Db dbA2 = Cb.a(context2, "c_data_store");
                Intrinsics.checkNotNullParameter("akv", "key");
                i = dbA2.f5821a.getInt("akv", 1);
            }
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            if (((SignalsConfig) j42.a(SignalsConfig.class)).getVAK() != i) {
                Intrinsics.checkNotNullExpressionValue("l5", "TAG");
                Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                dbA.a("akv", ((SignalsConfig) j42.a(SignalsConfig.class)).getVAK(), false);
                c4629l5.f();
            }
        }
        AbstractC5020z4.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, c4460f5);
        AbstractC5020z4.a("signals", c4545i5);
    }

    public static final C4404d5 b() {
        return new C4404d5(T9.b());
    }

    public static AdConfig c() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        return (AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class);
    }

    public static String d() {
        Intrinsics.checkNotNullExpressionValue("l5", "TAG");
        if (f.length() == 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) c().getContextualData().getExpiryTime()) * 1000);
        LinkedList linkedList = d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((C4967x6) obj).b >= jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            jSONArray.put(StringsKt.trim((CharSequence) ((C4967x6) it.next()).f6810a).toString());
        }
        String string = jSONArray.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static boolean e() {
        boolean z;
        AdConfig.ContextualDataConfig contextualData;
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Db.b;
            Db dbA = Cb.a(context, "c_data_store");
            Intrinsics.checkNotNullParameter("isEnabled", "key");
            z = dbA.f5821a.getBoolean("isEnabled", true);
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            String str = "isEnabled 1 " + z;
            return false;
        }
        AdConfig adConfigC = c();
        boolean z2 = ((adConfigC == null || (contextualData = adConfigC.getContextualData()) == null) ? 1 : contextualData.getMaxAdRecords()) > 0;
        Intrinsics.checkNotNullExpressionValue("l5", "TAG");
        String str2 = "isEnabled 2 " + z2;
        return z2;
    }

    public final void a(boolean z) {
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            String str = "setEnabled " + z;
            if (z != e()) {
                Intrinsics.checkNotNullExpressionValue("l5", "TAG");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db.a(Cb.a(context, "c_data_store"), "isEnabled", z);
                if (z) {
                    return;
                }
                f();
            }
        }
    }

    public final void f() {
        synchronized (this) {
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            BuildersKt__BuildersKt.runBlocking$default(null, new C4516h5(null), 1, null);
            LinkedList linkedList = new LinkedList();
            c = linkedList;
            Object objClone = linkedList.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            d = (LinkedList) objClone;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void a() throws InterruptedException {
        Intrinsics.checkNotNullExpressionValue("l5", "TAG");
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) c().getContextualData().getExpiryTime()) * 1000);
        a(jCurrentTimeMillis, c().getContextualData().getMaxAdRecords());
        Object objClone = c.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        d = (LinkedList) objClone;
        BuildersKt__BuildersKt.runBlocking$default(null, new C4600k5(jCurrentTimeMillis, null), 1, null);
    }

    public static void a(long j, int i) {
        Intrinsics.checkNotNullExpressionValue("l5", "TAG");
        for (int size = c.size(); size > i; size--) {
            c.remove();
        }
        Intrinsics.checkNotNullExpressionValue("l5", "TAG");
        Iterator it = c.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            if (((C4967x6) next).b >= j) {
                return;
            } else {
                it.remove();
            }
        }
    }
}
