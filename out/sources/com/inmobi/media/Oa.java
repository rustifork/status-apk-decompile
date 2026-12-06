package com.inmobi.media;

import com.revenuecat.purchases.hybridcommon.ui.HybridPurchaseLogicBridge;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class Oa implements La {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia f6073a;

    public Oa(Ia incompleteLogData) {
        Intrinsics.checkNotNullParameter(incompleteLogData, "incompleteLogData");
        this.f6073a = incompleteLogData;
    }

    public final void a(String message) {
        Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            JSONArray jSONArray = this.f6073a.b;
            Ac logLevel = Ac.c;
            SimpleDateFormat simpleDateFormat = Dc.f5822a;
            Intrinsics.checkNotNullParameter(logLevel, "logLevel");
            Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", "tag");
            Intrinsics.checkNotNullParameter(message, "message");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scope", HybridPurchaseLogicBridge.RESULT_ERROR);
            jSONObject.put("timestamp", Dc.f5822a.format(new Date()));
            jSONObject.put("tag", "IncompleteLogFinalizer");
            jSONObject.put("data", message);
            jSONArray.put(jSONObject);
        } catch (Exception unused) {
            String str = "failed to add - " + message;
        }
    }

    public final void b(String value) {
        Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", "tag");
        Intrinsics.checkNotNullParameter("exitReason", "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            this.f6073a.f5936a.put("exitReason", value);
        } catch (Exception unused) {
            String str = "failed to add vital - exitReason = " + value;
        }
    }

    public final Object b() {
        final String str = "IncompleteLogFinalizer";
        Intrinsics.checkNotNullParameter("IncompleteLogFinalizer", "tag");
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = this.f6073a.f5936a;
            Intrinsics.checkNotNullParameter(jSONObject, "<this>");
            if (!Intrinsics.areEqual(jSONObject.toString(), "{}")) {
                JSONArray jSONArray = this.f6073a.b;
                Intrinsics.checkNotNullParameter(jSONArray, "<this>");
                if (jSONArray.length() != 0) {
                    CoroutineScope coroutineScope = Sc.f6162a;
                    Rc.a(new Function0() { // from class: com.inmobi.media.Oa$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Oa.a(this.f$0, str);
                        }
                    });
                }
            }
            return Result.m15024constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final Unit a(Oa oa, String str) throws JSONException, InterruptedException {
        Ia ia = oa.f6073a;
        JSONObject jSONObject = ia.f5936a;
        JSONArray jSONArray = ia.b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String string = jSONObject2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Tc.a(str, string, oa.f6073a.c.f6657a);
        String str2 = oa.f6073a.c.f6657a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        C4779qc c4779qc = oa.f6073a.c;
        BuildersKt__BuildersKt.runBlocking$default(null, new Na(new C4779qc(str2, timeInMillis, 0, c4779qc.d, true, c4779qc.f), null), 1, null);
        return Unit.INSTANCE;
    }

    public final Object a() {
        try {
            Result.Companion companion = Result.INSTANCE;
            CoroutineScope coroutineScope = Sc.f6162a;
            return Result.m15024constructorimpl(Result.m15023boximpl(Rc.a(new Function0() { // from class: com.inmobi.media.Oa$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Oa.a(this.f$0);
                }
            })));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final Unit a(Oa oa) throws InterruptedException {
        Tc.a(oa.f6073a.c.f6657a);
        BuildersKt__BuildersKt.runBlocking$default(null, new Ma(oa, null), 1, null);
        return Unit.INSTANCE;
    }
}
