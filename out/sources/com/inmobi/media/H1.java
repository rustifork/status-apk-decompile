package com.inmobi.media;

import android.app.Application;
import android.content.Context;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class H1 implements InterfaceC4955wl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5905a;
    public final P1 b = new P1(new B1());
    public final Lazy c = LazyKt.lazy(new Function0() { // from class: com.inmobi.media.H1$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return H1.a(this.f$0);
        }
    });

    @Override // com.inmobi.media.InterfaceC4955wl
    public final String a(SignalsConfig.SynapseCollectorConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    @Override // com.inmobi.media.InterfaceC4955wl
    public final void b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.inmobi.media.InterfaceC4955wl
    public final void a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(AbstractC4664ma.d, null, null, new G1(this, context, null), 3, null);
    }

    @Override // com.inmobi.media.InterfaceC4955wl
    public final String a() {
        return "act";
    }

    public static final F1 a(H1 h1) {
        return new F1(h1);
    }

    @Override // com.inmobi.media.InterfaceC4955wl
    public final SignalsConfig.SynapseCollectorConfig a(SignalsConfig signalsConfig) {
        Intrinsics.checkNotNullParameter(signalsConfig, "signalsConfig");
        return signalsConfig.getAppActivityAnalytics();
    }

    /* JADX WARN: Code restructure failed: missing block: B:70:0x0166, code lost:
    
        if (r2 != r4) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a0, code lost:
    
        if (r0 == r4) goto L83;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // com.inmobi.media.InterfaceC4955wl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, SignalsConfig.SynapseCollectorConfig synapseCollectorConfig, Continuation continuation) {
        E1 e1;
        Map mapEmptyMap;
        Object objWithContext;
        if (continuation instanceof E1) {
            e1 = (E1) continuation;
            int i = e1.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                e1.c = i - Integer.MIN_VALUE;
            } else {
                e1 = new E1(this, (ContinuationImpl) continuation);
            }
        }
        Object objWithContext2 = e1.f5835a;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = e1.c;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext2);
            if (!(synapseCollectorConfig instanceof SignalsConfig.AppActivityAnalyticsConfig)) {
                return new Cl("act", (short) 2508, "Activity analytics config type is invalid.", null, 8);
            }
            if (synapseCollectorConfig.isEnabled()) {
                SignalsConfig.AppActivityAnalyticsConfig appActivityAnalyticsConfig = (SignalsConfig.AppActivityAnalyticsConfig) synapseCollectorConfig;
                if (!StringsKt.isBlank(appActivityAnalyticsConfig.getEncPayload())) {
                    if (!this.f5905a) {
                        Context applicationContext = context.getApplicationContext();
                        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
                        if (application != null) {
                            application.registerActivityLifecycleCallbacks((F1) this.c.getValue());
                            this.f5905a = true;
                        } else {
                            a(this, (short) 2522, null, 2);
                        }
                    }
                    Context applicationContext2 = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    e1.c = 2;
                    try {
                        String encPayload = appActivityAnalyticsConfig.getEncPayload();
                        J4 j4 = AbstractC5020z4.f6856a;
                        Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
                        String strA = AbstractC4994y6.a(encPayload, AbstractC4994y6.a(((SignalsConfig) AbstractC5020z4.f6856a.a(SignalsConfig.class)).getKA()));
                        if (strA != null && !StringsKt.isBlank(strA)) {
                            try {
                                mapEmptyMap = D1.a(new JSONObject(strA));
                            } catch (JSONException unused) {
                                mapEmptyMap = MapsKt.emptyMap();
                            }
                        } else {
                            mapEmptyMap = MapsKt.emptyMap();
                        }
                    } catch (Exception e) {
                        a(this, (short) 2523, e.getClass().getSimpleName(), 4);
                        mapEmptyMap = MapsKt.emptyMap();
                    }
                    if (mapEmptyMap.isEmpty()) {
                        P1 p1 = this.b;
                        Context applicationContext3 = applicationContext2.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                        p1.getClass();
                        objWithContext = BuildersKt.withContext(AbstractC4664ma.c, new K1(p1, applicationContext3, null), e1);
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                    } else {
                        P1 p12 = this.b;
                        Context applicationContext4 = applicationContext2.getApplicationContext();
                        Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                        p12.getClass();
                        objWithContext = BuildersKt.withContext(AbstractC4664ma.c, new I1(applicationContext4, mapEmptyMap, p12, null), e1);
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                        if (objWithContext != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objWithContext = Unit.INSTANCE;
                        }
                    }
                    if (objWithContext != coroutine_suspended) {
                        P1 p13 = this.b;
                        e1.c = 3;
                        p13.getClass();
                        objWithContext2 = BuildersKt.withContext(AbstractC4664ma.c, new J1(p13, null), e1);
                    }
                }
                return coroutine_suspended;
            }
            P1 p14 = this.b;
            Context applicationContext5 = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
            e1.c = 1;
            p14.getClass();
            Object objWithContext3 = BuildersKt.withContext(AbstractC4664ma.c, new K1(p14, applicationContext5, null), e1);
            if (objWithContext3 != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext3 = Unit.INSTANCE;
            }
        } else {
            if (i2 == 1) {
                ResultKt.throwOnFailure(objWithContext2);
                return new Dl("act");
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objWithContext2);
                JSONArray jSONArray = (JSONArray) objWithContext2;
                if (jSONArray == null) {
                    return new Dl("act");
                }
                return new Bl("act", new C4982xl(jSONArray));
            }
            ResultKt.throwOnFailure(objWithContext2);
            P1 p132 = this.b;
            e1.c = 3;
            p132.getClass();
            objWithContext2 = BuildersKt.withContext(AbstractC4664ma.c, new J1(p132, null), e1);
        }
    }

    public static void a(H1 h1, short s, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        String str2 = (i & 4) == 0 ? "Application context unavailable" : null;
        h1.getClass();
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("source", "act"), TuplesKt.to("errorCode", Short.valueOf(s)));
        if (str != null) {
            mapMutableMapOf.put("trigger", str);
        }
        if (str2 != null) {
            mapMutableMapOf.put("reason", str2);
        }
        C4589jm c4589jm = C4589jm.f6516a;
        C4589jm.b("AppActivityAnalyticsFailure", mapMutableMapOf, EnumC4704nm.f6602a);
    }
}
