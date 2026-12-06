package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes13.dex */
public abstract class V1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static AppSetIdInfo f6219a;

    static {
        b();
    }

    public static final void a(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    public static void b() {
        Context context = AbstractC4674mk.f6581a;
        if (context != null && a()) {
            AppSetIdClient client = AppSet.getClient(context);
            Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
            Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
            Intrinsics.checkNotNullExpressionValue(appSetIdInfo, "getAppSetIdInfo(...)");
            final Function1 function1 = new Function1() { // from class: com.inmobi.media.V1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return V1.a((AppSetIdInfo) obj);
                }
            };
            appSetIdInfo.addOnSuccessListener(new OnSuccessListener() { // from class: com.inmobi.media.V1$$ExternalSyntheticLambda1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    V1.a(function1, obj);
                }
            });
        }
    }

    public static final Unit a(AppSetIdInfo appSetIdInfo) {
        f6219a = appSetIdInfo;
        return Unit.INSTANCE;
    }

    public static boolean a() {
        try {
            Reflection.getOrCreateKotlinClass(AppSetIdInfo.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(Task.class).getSimpleName();
            return true;
        } catch (NoClassDefFoundError e) {
            Intrinsics.checkNotNullExpressionValue("V1", "tag");
            String str = "AppSet SDK not available: " + e;
            return false;
        }
    }

    public static void a(LinkedHashMap mutableMap) {
        AppSetIdInfo appSetIdInfo;
        Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
        if (a() && (appSetIdInfo = f6219a) != null) {
            mutableMap.put("d-app-set-id", appSetIdInfo.getId());
        }
    }
}
