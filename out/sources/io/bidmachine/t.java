package io.bidmachine;

import android.content.Context;
import android.text.TextUtils;
import com.explorestack.protobuf.ListValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.OS;
import io.bidmachine.ApiRequest;
import io.bidmachine.ads.networks.adaptiverendering.AdaptiveRenderingAdapter;
import io.bidmachine.ads.networks.nast.NastAdapter;
import io.bidmachine.ads.networks.vast.VastAdapter;
import io.bidmachine.core.Logger;
import io.bidmachine.core.NetworkRequest;
import io.bidmachine.core.TimeManager;
import io.bidmachine.core.Utils;
import io.bidmachine.internal.C6225u;
import io.bidmachine.internal.I;
import io.bidmachine.internal.J;
import io.bidmachine.protobuf.InitRequest;
import io.bidmachine.protobuf.InitResponse;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.t;
import io.bidmachine.tracking.TrackingObject;
import io.bidmachine.utils.BMError;
import io.bidmachine.utils.DeviceUtils;
import io.bidmachine.utils.ProtoSerializerKt;
import io.bidmachine.utils.ProtoUtils;
import io.bidmachine.utils.ProtoUtilsKt;
import io.bidmachine.utils.lazy.LazyValue;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
class t {
    private static final long k;
    private static final long l;
    private static final long m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f11283a;
    private final String b;
    private final Queue e;
    private final Queue f;
    private c g;
    private ApiRequest h;
    private final J j;
    private long i = 0;
    private final TrackingObject c = new BidMachineTrackingObject();
    private final Runnable d = new b(this);

    class a implements Runnable {

        /* JADX INFO: renamed from: io.bidmachine.t$a$a, reason: collision with other inner class name */
        class C1842a implements NetworkRequest.Callback {
            C1842a() {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ String a(long j) {
                return String.format("reschedule init request (%s)", Long.valueOf(j));
            }

            @Override // io.bidmachine.core.NetworkRequest.Callback
            public void onFail(BMError bMError) {
                final long jA;
                t.this.h = null;
                if (t.this.f.isEmpty()) {
                    jA = t.this.a();
                    Logger.d((LazyValue<String>) new LazyValue() { // from class: io.bidmachine.t$a$a$$ExternalSyntheticLambda0
                        @Override // io.bidmachine.utils.lazy.LazyValue
                        public final Object get() {
                            return t.a.C1842a.a(jA);
                        }
                    });
                    if (t.this.g != null) {
                        t.this.g.onFail(bMError);
                    }
                } else {
                    jA = 0;
                }
                Utils.onBackgroundThread(t.this.d, jA);
                t.this.c.eventFinish(TrackEventType.InitLoading, null, null, bMError);
            }

            @Override // io.bidmachine.core.NetworkRequest.Callback
            public void onSuccess(InitResponse initResponse) {
                t.this.h = null;
                t.this.i = 0L;
                Utils.cancelBackgroundThreadTask(t.this.d);
                if (t.this.g != null) {
                    t.this.g.onSuccess(initResponse);
                }
                t.this.c.eventFinish(TrackEventType.InitLoading, null, null, null);
                t.this.j.a();
            }
        }

        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            t.this.h = new ApiRequest.Builder().url(t.this.d()).setDataBinder(new ApiRequest.ApiInitDataBinder()).setRequestData(t.this.b()).setCallback(new C1842a()).request();
        }
    }

    private static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference f11286a;

        public b(t tVar) {
            this.f11286a = new WeakReference(tVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            t tVar = (t) this.f11286a.get();
            if (tVar != null) {
                tVar.e();
            }
        }
    }

    interface c extends NetworkRequest.Callback {
    }

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        k = timeUnit.toMillis(2L);
        l = timeUnit.toMillis(128L);
        m = TimeUnit.DAYS.toMillis(7L);
    }

    public t(Context context, String str, Queue queue) {
        this.f11283a = context;
        this.b = str;
        this.e = new LinkedList(queue);
        this.f = new LinkedList(queue);
        this.j = new J(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InitRequest b() {
        final k kVarB = k.b();
        C6225u c6225uB = kVarB.b(this.f11283a);
        final io.bidmachine.internal.v vVarC = c6225uB.c();
        TargetingParams targetingParamsQ = kVarB.q();
        final InitRequest.Builder builderNewBuilder = InitRequest.newBuilder();
        final MaskedSignals.Builder builderNewBuilder2 = MaskedSignals.newBuilder();
        io.bidmachine.internal.w wVarD = c6225uB.d();
        builderNewBuilder.setBmIfv(kVarB.g(this.f11283a));
        wVarD.a(new Runnable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(builderNewBuilder, kVarB);
            }
        }, new Runnable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(builderNewBuilder, builderNewBuilder2, vVarC, kVarB);
            }
        }, new Runnable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                builderNewBuilder.setIfa("00000000-0000-0000-0000-000000000000");
            }
        });
        String packageName = this.f11283a.getPackageName();
        if (packageName != null) {
            builderNewBuilder.setBundle(packageName);
        }
        builderNewBuilder.setSellerId(this.b);
        builderNewBuilder.setOs(OS.OS_ANDROID);
        builderNewBuilder.setOsv(DeviceUtils.getOsVersion());
        String appVersion = Utils.getAppVersion(this.f11283a);
        if (appVersion != null) {
            builderNewBuilder.setAppVer(appVersion);
        }
        builderNewBuilder.setSdk(BidMachine.NAME);
        builderNewBuilder.setSdkver("3.7.1");
        builderNewBuilder.setSessionId(c6225uB.h());
        final DeviceInfo deviceInfoObtain = DeviceInfo.obtain(this.f11283a);
        wVarD.a(new Runnable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                t.a(deviceInfoObtain, builderNewBuilder);
            }
        }, new Runnable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                t.a(deviceInfoObtain, builderNewBuilder2, vVarC);
            }
        });
        builderNewBuilder.setMake(deviceInfoObtain.getManufacturer());
        builderNewBuilder.setDeviceType(DeviceInfoKt.toProtobufDeviceType(deviceInfoObtain.getDeviceType()));
        ConnectionType connectionType = DeviceUtils.getConnectionType(this.f11283a);
        builderNewBuilder.setContype(connectionType);
        builderNewBuilder.setContext(RequestDataRetriever.createContext(this.f11283a, kVarB, c6225uB, targetingParamsQ, builderNewBuilder2, connectionType, null));
        builderNewBuilder.setAndroid(c(this.f11283a));
        builderNewBuilder.setExt(a(this.f11283a));
        return builderNewBuilder.build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d() {
        if (this.f.isEmpty()) {
            this.f.addAll(this.e);
        }
        return (String) this.f.poll();
    }

    void c() {
        this.g = null;
        this.h = null;
    }

    void e() {
        this.c.eventStart(TrackEventType.InitLoading, null);
        Utils.onBackgroundThread(new a());
    }

    private InitRequest.AndroidPlatformData c(Context context) {
        PlatformData platformData = PlatformData.get(context);
        final InitRequest.AndroidPlatformData.Builder builderNewBuilder = InitRequest.AndroidPlatformData.newBuilder();
        Integer minSdkVersion = platformData.getMinSdkVersion();
        Objects.requireNonNull(builderNewBuilder);
        Utils.ifNotNull(minSdkVersion, new Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda0
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builderNewBuilder.setMinApiLevel(((Integer) obj).intValue());
            }
        });
        Utils.ifNotNull(platformData.kotlinVersion, new Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda2
            @Override // io.bidmachine.Executable
            public final void execute(Object obj) {
                builderNewBuilder.setKotlinVersion((String) obj);
            }
        });
        for (I i : this.j.a(TimeManager.currentTimeMillis() - m)) {
            builderNewBuilder.addContentProviderStartupMetrics(InitRequest.AndroidPlatformData.ContentProviderStartupMetrics.newBuilder().setStartInitTime(ProtoUtils.msToTimestamp(i.b())).setInitDuration(i.a()).setInitCompleted(i.c()).build());
        }
        return builderNewBuilder.build();
    }

    void a(c cVar) {
        this.g = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InitRequest.Builder builder, k kVar) {
        AdvertisingDataManager.c(this.f11283a);
        builder.setIfa(AdvertisingDataManager.a(this.f11283a));
        String strG = kVar.g();
        if (TextUtils.isEmpty(strG)) {
            return;
        }
        builder.setIfv(strG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(InitRequest.Builder builder, MaskedSignals.Builder builder2, io.bidmachine.internal.v vVar, k kVar) {
        AdvertisingDataManager.c(this.f11283a);
        builder.setIfa("00000000-0000-0000-0000-000000000000");
        builder2.setIfa(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(AdvertisingDataManager.a(this.f11283a)))));
        String strG = kVar.g();
        if (TextUtils.isEmpty(strG)) {
            return;
        }
        builder2.setIfv(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(strG))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DeviceInfo deviceInfo, final InitRequest.Builder builder) {
        String model = deviceInfo.getModel();
        Objects.requireNonNull(builder);
        io.bidmachine.util.Utils.ifNotNull(model, new io.bidmachine.util.Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda3
            @Override // io.bidmachine.util.Executable
            public final void execute(Object obj) {
                builder.setModel((String) obj);
            }
        });
        io.bidmachine.util.Utils.ifNotNull(deviceInfo.getHWV(), new io.bidmachine.util.Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda4
            @Override // io.bidmachine.util.Executable
            public final void execute(Object obj) {
                builder.setHwv((String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(DeviceInfo deviceInfo, final MaskedSignals.Builder builder, final io.bidmachine.internal.v vVar) {
        io.bidmachine.util.Utils.ifNotNull(deviceInfo.getModel(), new io.bidmachine.util.Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda10
            @Override // io.bidmachine.util.Executable
            public final void execute(Object obj) {
                t.a(builder, vVar, (String) obj);
            }
        });
        io.bidmachine.util.Utils.ifNotNull(deviceInfo.getHWV(), new io.bidmachine.util.Executable() { // from class: io.bidmachine.t$$ExternalSyntheticLambda1
            @Override // io.bidmachine.util.Executable
            public final void execute(Object obj) {
                t.b(builder, vVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(MaskedSignals.Builder builder, io.bidmachine.internal.v vVar, String str) {
        builder.setModel(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(str))));
    }

    private Struct a(Context context) {
        Struct.Builder builderNewBuilder = Struct.newBuilder();
        builderNewBuilder.putFields("networks_info", Value.newBuilder().setListValue(b(context)).build());
        return builderNewBuilder.build();
    }

    private Value a(String str, String str2, String str3) {
        Value valueBuild = Value.newBuilder().setStringValue(str).build();
        Value valueBuild2 = Value.newBuilder().setStringValue(str2).build();
        return Value.newBuilder().setStructValue(Struct.newBuilder().putFields("network", valueBuild).putFields("network_version", valueBuild2).putFields("network_adapter_version", Value.newBuilder().setStringValue(str3).build()).build()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a() {
        long j = this.i;
        if (j <= 0) {
            this.i = k;
        } else {
            long j2 = j * 2;
            this.i = j2;
            long j3 = l;
            if (j2 >= j3) {
                this.i = j3;
            }
        }
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void b(MaskedSignals.Builder builder, io.bidmachine.internal.v vVar, String str) {
        builder.setHwv(ProtoUtilsKt.toProtoStringValue(vVar.a(ProtoSerializerKt.protoSerialize(str))));
    }

    private ListValue.Builder b(Context context) {
        ListValue.Builder builderNewBuilder = ListValue.newBuilder();
        for (x xVar : w.b(context).values()) {
            builderNewBuilder.addValues(a(xVar.c(), xVar.d(), xVar.a()));
        }
        builderNewBuilder.addValues(a("mraid", "3.7.1", "3.7.1.1"));
        builderNewBuilder.addValues(a(VastAdapter.KEY, "3.7.1", "3.7.1.1"));
        builderNewBuilder.addValues(a(NastAdapter.KEY, "1.0", "3.7.1.1"));
        builderNewBuilder.addValues(a(AdaptiveRenderingAdapter.KEY, "3.7.1", "3.7.1.1"));
        return builderNewBuilder;
    }
}
