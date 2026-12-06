package io.bidmachine.internal;

import io.bidmachine.DataRestrictionsImpl;
import io.bidmachine.core.Logger;
import io.bidmachine.utils.lazy.LazyValue;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class x {
    public static final b c = new b(null);
    private static final List d = CollectionsKt.listOf((Object[]) new f[]{new c(), new e(), new d(), new a()});

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile G f10856a;
    private volatile A b = new A(null, null, null, null, null, null, null, null, 255, null);

    public static final class a implements f {
        @Override // io.bidmachine.internal.x.f
        public C a(A publisherPrivacySettings, C6224t platformPrivacySettings) {
            Intrinsics.checkNotNullParameter(publisherPrivacySettings, "publisherPrivacySettings");
            Intrinsics.checkNotNullParameter(platformPrivacySettings, "platformPrivacySettings");
            String strA = publisherPrivacySettings.a();
            return (strA == null && (strA = platformPrivacySettings.a()) == null) ? C.NONE : (strA.length() == 4 && CharsKt.equals(strA.charAt(2), GMTDateParser.YEAR, true)) ? C.CCPA_OPT_OUT : C.NONE;
        }
    }

    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    public static final class c implements f {
        @Override // io.bidmachine.internal.x.f
        public C a(A publisherPrivacySettings, C6224t platformPrivacySettings) {
            Intrinsics.checkNotNullParameter(publisherPrivacySettings, "publisherPrivacySettings");
            Intrinsics.checkNotNullParameter(platformPrivacySettings, "platformPrivacySettings");
            return Intrinsics.areEqual(publisherPrivacySettings.c(), Boolean.TRUE) ? C.COPPA : C.NONE;
        }
    }

    public static final class e implements f {
        @Override // io.bidmachine.internal.x.f
        public C a(A publisherPrivacySettings, C6224t platformPrivacySettings) {
            Intrinsics.checkNotNullParameter(publisherPrivacySettings, "publisherPrivacySettings");
            Intrinsics.checkNotNullParameter(platformPrivacySettings, "platformPrivacySettings");
            return Intrinsics.areEqual(publisherPrivacySettings.g(), Boolean.TRUE) ? C.NON_PERSONALIZED : C.NONE;
        }
    }

    public interface f {
        C a(A a2, C6224t c6224t);
    }

    private final C6224t c() {
        G g = this.f10856a;
        if (g != null) {
            return new C6224t(g.g(), g.e(), g.f(), g.b(), g.d(), g.a(), g.c());
        }
        Logger.w("PrivacyManager", (LazyValue<String>) new LazyValue() { // from class: io.bidmachine.internal.x$$ExternalSyntheticLambda0
            @Override // io.bidmachine.utils.lazy.LazyValue
            public final Object get() {
                return x.d();
            }
        });
        return new C6224t(null, null, null, null, null, null, null, 127, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String d() {
        return "Access to platform data before init";
    }

    public final void a(A a2) {
        Intrinsics.checkNotNullParameter(a2, "<set-?>");
        this.b = a2;
    }

    public final A b() {
        return this.b;
    }

    public final C6224t a() {
        return c();
    }

    public final void a(G restrictionsDataSource) {
        Intrinsics.checkNotNullParameter(restrictionsDataSource, "restrictionsDataSource");
        this.f10856a = restrictionsDataSource;
    }

    public final void a(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        a((A) action.invoke(b()));
    }

    public final C6225u a(String sessionId, y yVar) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        A a2 = this.b;
        C6224t c6224tA = a();
        List list = d;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((f) it.next()).a(a2, c6224tA));
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        List listMinus = CollectionsKt.minus(listDistinct, C.NONE);
        if (listMinus.isEmpty()) {
            listMinus = null;
        }
        List list2 = listMinus == null ? listDistinct : listMinus;
        if (yVar == null) {
            yVar = y.STRICT;
        }
        y yVar2 = yVar;
        w wVarA = z.a(yVar2, list2);
        return new C6225u(sessionId, yVar2, a2, c6224tA, list2, wVarA, new DataRestrictionsImpl(wVarA, a2, c6224tA), new v(sessionId));
    }

    public static final class d implements f {
        @Override // io.bidmachine.internal.x.f
        public C a(A publisherPrivacySettings, C6224t platformPrivacySettings) {
            Intrinsics.checkNotNullParameter(publisherPrivacySettings, "publisherPrivacySettings");
            Intrinsics.checkNotNullParameter(platformPrivacySettings, "platformPrivacySettings");
            Boolean boolH = publisherPrivacySettings.h();
            if (boolH == null) {
                boolH = platformPrivacySettings.h();
            }
            if (!Intrinsics.areEqual(boolH, Boolean.TRUE)) {
                return C.NONE;
            }
            if (publisherPrivacySettings.b() != null) {
                return a(publisherPrivacySettings.b().booleanValue());
            }
            O oD = platformPrivacySettings.d();
            if (oD == null) {
                return C.NONE;
            }
            return a(oD.b() && !oD.a());
        }

        private final C a(boolean z) {
            if (z) {
                return C.NONE;
            }
            return C.GDPR_NO_CONSENT;
        }
    }
}
