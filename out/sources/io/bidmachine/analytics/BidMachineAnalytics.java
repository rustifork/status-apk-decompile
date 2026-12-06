package io.bidmachine.analytics;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.bidmachine.analytics.internal.a.C6090a;
import io.bidmachine.analytics.internal.b.C6093a;
import io.bidmachine.analytics.internal.c.C6094a;
import io.bidmachine.analytics.internal.d.C6095a;
import io.bidmachine.analytics.internal.g.EnumC6099a;
import io.bidmachine.analytics.internal.h.C6110e;
import java.util.Map;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\rJ)\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\f\u0010\u0010J/\u0010\u0015\u001a\u001a\u0012\u0004\u0012\u00020\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00130\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0017\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ)\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u0017\u0010\u001d\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010 R!\u0010&\u001a\u00020!8@X\u0081\u0084\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010\"\u0012\u0004\b%\u0010\u0003\u001a\u0004\b#\u0010$R$\u0010+\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u00148\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010*R$\u00102\u001a\u0004\u0018\u00010\u001c8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00066"}, d2 = {"Lio/bidmachine/analytics/BidMachineAnalytics;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "initialize", "(Landroid/content/Context;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/bidmachine/analytics/AnalyticsConfig;", "analyticsConfig", "configure", "(Landroid/content/Context;Lio/bidmachine/analytics/AnalyticsConfig;)V", "Lio/bidmachine/analytics/ConfigureListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "(Landroid/content/Context;Lio/bidmachine/analytics/AnalyticsConfig;Lio/bidmachine/analytics/ConfigureListener;)V", "", "typeId", "", "", "getImpData", "(I)Ljava/util/Map;", "key", "getProperty", "(Ljava/lang/String;)Ljava/lang/Object;", "", "outPublicKey", "Lio/bidmachine/analytics/internal/b/a;", "a", "([B)Lio/bidmachine/analytics/internal/b/a;", "Lio/bidmachine/analytics/internal/a/a;", "(Landroid/content/Context;)Lio/bidmachine/analytics/internal/a/a;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Lazy;", "getScope$bidmachine_android_sdk_j_3_7_1", "()Lkotlinx/coroutines/CoroutineScope;", "getScope$bidmachine_android_sdk_j_3_7_1$annotations", "scope", "<set-?>", "Ljava/lang/String;", "getSessionId$bidmachine_android_sdk_j_3_7_1", "()Ljava/lang/String;", "sessionId", "c", "Lio/bidmachine/analytics/internal/b/a;", "getEncryptionManager$bidmachine_android_sdk_j_3_7_1", "()Lio/bidmachine/analytics/internal/b/a;", "setEncryptionManager$bidmachine_android_sdk_j_3_7_1", "(Lio/bidmachine/analytics/internal/b/a;)V", "encryptionManager", "d", "Lio/bidmachine/analytics/internal/a/a;", "analyticsContext", "bidmachine-android-sdk_j_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BidMachineAnalytics {
    public static final BidMachineAnalytics INSTANCE = new BidMachineAnalytics();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private static final Lazy scope = LazyKt.lazy(b.f10070a);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static String sessionId = "";

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static C6093a encryptionManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static C6090a analyticsContext;

    static final class a extends SuspendLambda implements Function2 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f10069a;
        private /* synthetic */ Object b;
        final /* synthetic */ AnalyticsConfig c;
        final /* synthetic */ String d;
        final /* synthetic */ Context e;
        final /* synthetic */ ConfigureListener f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AnalyticsConfig analyticsConfig, String str, Context context, ConfigureListener configureListener, Continuation continuation) {
            super(2, continuation);
            this.c = analyticsConfig;
            this.d = str;
            this.e = context;
            this.f = configureListener;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            a aVar = new a(this.c, this.d, this.e, this.f, continuation);
            aVar.b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM15024constructorimpl;
            Object objM15024constructorimpl2;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.f10069a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            AnalyticsConfig analyticsConfig = this.c;
            try {
                Result.Companion companion = Result.INSTANCE;
                BidMachineAnalytics bidMachineAnalytics = BidMachineAnalytics.INSTANCE;
                bidMachineAnalytics.setEncryptionManager$bidmachine_android_sdk_j_3_7_1(bidMachineAnalytics.a(Base64.decode(analyticsConfig.getBpk(), 2)));
                objM15024constructorimpl = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m15031isSuccessimpl(objM15024constructorimpl)) {
            }
            Result.m15027exceptionOrNullimpl(objM15024constructorimpl);
            Context context = this.e;
            AnalyticsConfig analyticsConfig2 = this.c;
            ConfigureListener configureListener = this.f;
            try {
                Result.Companion companion3 = Result.INSTANCE;
                BidMachineAnalytics.INSTANCE.a(context, analyticsConfig2, configureListener);
                objM15024constructorimpl2 = Result.m15024constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion4 = Result.INSTANCE;
                objM15024constructorimpl2 = Result.m15024constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m15031isSuccessimpl(objM15024constructorimpl2)) {
            }
            Result.m15027exceptionOrNullimpl(objM15024constructorimpl2);
            return Unit.INSTANCE;
        }
    }

    static final class b extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f10070a = new b();

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CoroutineScope invoke() {
            return CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(ExecutorsKt.from(Executors.newSingleThreadExecutor())));
        }
    }

    private BidMachineAnalytics() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C6093a a(byte[] outPublicKey) {
        C6094a c6094a = new C6094a();
        return new C6093a(c6094a, new C6095a(outPublicKey, c6094a.getName(), null, false, 12, null));
    }

    private final void b(Context context) {
        C6110e.f10176a.d(a(context));
    }

    @JvmStatic
    public static final void configure(Context context, AnalyticsConfig analyticsConfig) {
        configure(context, analyticsConfig, null);
    }

    @JvmStatic
    public static final Map<String, Map<String, Object>> getImpData(int typeId) {
        EnumC6099a enumC6099a = (EnumC6099a) ArraysKt.getOrNull(EnumC6099a.values(), typeId);
        return enumC6099a == null ? MapsKt.emptyMap() : C6110e.f10176a.a(enumC6099a);
    }

    @JvmStatic
    public static final Object getProperty(String key) {
        return C6110e.f10176a.a(key);
    }

    public static /* synthetic */ void getScope$bidmachine_android_sdk_j_3_7_1$annotations() {
    }

    @JvmStatic
    public static final void initialize(Context context) {
        C6110e.f10176a.c(INSTANCE.a(context));
    }

    public final C6093a getEncryptionManager$bidmachine_android_sdk_j_3_7_1() {
        return encryptionManager;
    }

    public final CoroutineScope getScope$bidmachine_android_sdk_j_3_7_1() {
        return (CoroutineScope) scope.getValue();
    }

    public final String getSessionId$bidmachine_android_sdk_j_3_7_1() {
        return sessionId;
    }

    public final void setEncryptionManager$bidmachine_android_sdk_j_3_7_1(C6093a c6093a) {
        encryptionManager = c6093a;
    }

    @JvmStatic
    public static final void configure(Context context, AnalyticsConfig analyticsConfig, ConfigureListener listener) {
        String sessionId2 = analyticsConfig.getSessionId();
        sessionId = sessionId2;
        initialize(context);
        BidMachineAnalytics bidMachineAnalytics = INSTANCE;
        bidMachineAnalytics.b(context);
        BuildersKt__Builders_commonKt.launch$default(bidMachineAnalytics.getScope$bidmachine_android_sdk_j_3_7_1(), null, null, new a(analyticsConfig, sessionId2, context.getApplicationContext(), listener, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(Context context, AnalyticsConfig analyticsConfig, ConfigureListener listener) {
        C6090a c6090aA = a(context);
        io.bidmachine.analytics.internal.z.a.f10549a.a(c6090aA, analyticsConfig);
        C6110e.f10176a.a(c6090aA, analyticsConfig);
        if (listener != null) {
            listener.onConfigured();
        }
    }

    private final synchronized C6090a a(Context context) {
        C6090a c6090a;
        c6090a = analyticsContext;
        if (c6090a == null) {
            c6090a = new C6090a(context);
            analyticsContext = c6090a;
        }
        return c6090a;
    }
}
