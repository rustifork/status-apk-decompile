package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.RuleController;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: renamed from: com.inmobi.media.in, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4562in extends SuspendLambda implements Function1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6496a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4562in(Context context, Continuation continuation) {
        super(1, continuation);
        this.b = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new C4562in(this.b, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return new C4562in(this.b, (Continuation) obj).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v17, types: [java.util.ArrayList] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws InterruptedException {
        String string;
        ?? EmptyList;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.f6496a;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Lazy lazy = T9.f6182a;
            Context context = AbstractC4674mk.f6581a;
            if (context != null) {
                String[] strArrDatabaseList = context.databaseList();
                if (strArrDatabaseList != null) {
                    EmptyList = new ArrayList();
                    for (String str : strArrDatabaseList) {
                        Intrinsics.checkNotNull(str);
                        if (new Regex("com\\.im_([0-9]+\\.){2}[0-9]+([-.\\w]*).db(-wal)?(-shm)?").matches(str) && !Intrinsics.areEqual(str, "com.im_11.4.0.db")) {
                            EmptyList.add(str);
                        }
                    }
                } else {
                    EmptyList = CollectionsKt.emptyList();
                }
                for (String str2 : EmptyList) {
                    File databasePath = context.getDatabasePath(str2);
                    if (databasePath != null && databasePath.exists()) {
                        context.deleteDatabase(str2);
                    }
                }
            }
            C4629l5 c4629l5 = C4629l5.f6545a;
            Intrinsics.checkNotNullExpressionValue("l5", "TAG");
            BuildersKt__BuildersKt.runBlocking$default(null, new C4488g5(null), 1, null);
            if (G0.b == null) {
                G0.b = new C0();
            }
            J4 j4 = AbstractC5020z4.f6856a;
            AbstractC5020z4.a(com.mbridge.msdk.foundation.entity.b.JSON_KEY_ADS, G0.d);
            C0 c0 = G0.b;
            if (c0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("executor");
                c0 = null;
            }
            if (!c0.f5795a.get()) {
                C0 c02 = G0.b;
                if (c02 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("executor");
                    c02 = null;
                }
                if (!c02.f5795a.get()) {
                    Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
                    if (((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getAdQuality().getEnabled()) {
                        c02.a();
                    }
                }
            }
            AbstractC4805ra.b();
            AbstractC4805ra.a();
            C4660m6 c4660m6 = AbstractC4601k6.f6525a;
            Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
            J4 j42 = AbstractC5020z4.f6856a;
            AdConfig adConfig = (AdConfig) j42.a(AdConfig.class);
            P0 adReqDeprecateChecker = adConfig.getAdReqDeprecateChecker();
            boolean zA = adReqDeprecateChecker != null ? adReqDeprecateChecker.a(true) : true;
            AbstractC4601k6.e = zA;
            if (!zA && AbstractC4601k6.c == null) {
                Context context2 = AbstractC4674mk.f6581a;
                if (context2 == null) {
                    string = null;
                } else {
                    ConcurrentHashMap concurrentHashMap = Db.b;
                    Db dbA = Cb.a(context2, "display_info_store");
                    Intrinsics.checkNotNullParameter("gesture_margin", "key");
                    string = dbA.f5821a.getString("gesture_margin", null);
                }
                AbstractC4601k6.c = string;
            }
            if (adConfig.getRendering().getEnableImmersive()) {
                AbstractC4601k6.j();
                AbstractC4601k6.i();
            }
            AbstractC4757pi.b();
            Ml ml = Ml.f6036a;
            Context appContext = this.b.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(appContext, "getApplicationContext(...)");
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(SignalsConfig.class, "clazz");
            SignalsConfig signalsConfig = (SignalsConfig) j42.a(SignalsConfig.class);
            if (!signalsConfig.getSynapse().isEnabled()) {
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                HashMap mapHashMapOf = MapsKt.hashMapOf(TuplesKt.to("errorCode", (short) 2501));
                C4589jm c4589jm = C4589jm.f6516a;
                C4589jm.b("SynapseInit", mapHashMapOf, EnumC4704nm.f6602a);
            } else if (Ml.f.compareAndSet(false, true)) {
                HashMap mapHashMapOf2 = MapsKt.hashMapOf(TuplesKt.to("errorCode", (short) 0));
                C4589jm c4589jm2 = C4589jm.f6516a;
                C4589jm.b("SynapseInit", mapHashMapOf2, EnumC4704nm.f6602a);
                BuildersKt__Builders_commonKt.launch$default(Ml.c, null, null, new Ll(appContext, signalsConfig, null), 3, null);
            } else {
                Intrinsics.checkNotNullExpressionValue("Ml", "TAG");
                HashMap mapHashMapOf3 = MapsKt.hashMapOf(TuplesKt.to("errorCode", (short) 2516));
                C4589jm c4589jm3 = C4589jm.f6516a;
                C4589jm.b("SynapseInit", mapHashMapOf3, EnumC4704nm.f6602a);
            }
            C4619kn c4619kn = C4619kn.f6536a;
            this.f6496a = 1;
            if (c4619kn.b(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Context context3 = this.b;
        Intrinsics.checkNotNullParameter(context3, "context");
        try {
            Reflection.getOrCreateKotlinClass(ActivityFilter.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(ActivityRule.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(RuleController.class).getSimpleName();
            RuleController.INSTANCE.getInstance(context3).addRule(new ActivityRule.Builder(SetsKt.setOf(new ActivityFilter(new ComponentName(context3, (Class<?>) InMobiAdActivity.class), (String) null))).setAlwaysExpand(true).build());
        } catch (NoClassDefFoundError unused) {
        }
        Context context4 = this.b;
        Intrinsics.checkNotNullParameter(context4, "context");
        ConcurrentHashMap concurrentHashMap2 = Db.b;
        Cb.a(context4, "sdk_version_store").a("sdk_version", "11.4.0", false);
        C4619kn.b = true;
        return Unit.INSTANCE;
    }
}
