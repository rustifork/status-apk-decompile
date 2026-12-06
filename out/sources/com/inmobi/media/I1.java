package com.inmobi.media;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes13.dex */
public final class I1 extends SuspendLambda implements Function2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f5927a;
    public final /* synthetic */ Map b;
    public final /* synthetic */ P1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I1(Context context, Map map, P1 p1, Continuation continuation) {
        super(2, continuation);
        this.f5927a = context;
        this.b = map;
        this.c = p1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new I1(this.f5927a, this.b, this.c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((I1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Map mapEmptyMap;
        int iOptInt;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ResultKt.throwOnFailure(obj);
        Context context = this.f5927a.getApplicationContext();
        this.c.d = MapsKt.toMap(this.b);
        if (this.c.b.isEmpty()) {
            B1 b1 = this.c.f6085a;
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "context");
            ConcurrentHashMap concurrentHashMap = Db.b;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            Db dbA = Cb.a(applicationContext, "app_activity_counts");
            Intrinsics.checkNotNullParameter("activity_counts", "key");
            String string = dbA.f5821a.getString("activity_counts", null);
            if (string == null) {
                mapEmptyMap = MapsKt.emptyMap();
            } else {
                try {
                    JSONArray jSONArray = new JSONArray(string);
                    mapEmptyMap = new LinkedHashMap();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            String strOptString = jSONObjectOptJSONObject.optString("network_name");
                            Intrinsics.checkNotNull(strOptString);
                            if (StringsKt.isBlank(strOptString)) {
                                strOptString = null;
                            }
                            if (strOptString != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("format");
                                Intrinsics.checkNotNull(strOptString2);
                                if (StringsKt.isBlank(strOptString2)) {
                                    strOptString2 = null;
                                }
                                if (strOptString2 != null && (iOptInt = jSONObjectOptJSONObject.optInt("count", 0)) > 0) {
                                    mapEmptyMap.put(new C1(strOptString, strOptString2), Integer.valueOf(iOptInt));
                                }
                            }
                        }
                    }
                } catch (JSONException unused) {
                    mapEmptyMap = MapsKt.emptyMap();
                }
            }
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                C1 c1 = (C1) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                if (iIntValue > 0) {
                    this.c.b.put(c1, Boxing.boxInt(iIntValue));
                }
            }
        }
        B1 b12 = this.c.f6085a;
        Intrinsics.checkNotNull(context);
        B1.a(context, new LinkedHashMap(this.c.b));
        return Unit.INSTANCE;
    }
}
