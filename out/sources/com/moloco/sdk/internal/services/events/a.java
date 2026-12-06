package com.moloco.sdk.internal.services.events;

import android.net.Uri;
import com.moloco.sdk.UserIntent;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.A;
import com.moloco.sdk.internal.services.AbstractC5127c;
import com.moloco.sdk.internal.services.B;
import com.moloco.sdk.internal.services.C5134j;
import com.moloco.sdk.internal.services.E;
import com.moloco.sdk.internal.services.F;
import com.moloco.sdk.internal.services.InterfaceC5128d;
import com.moloco.sdk.internal.services.InterfaceC5135k;
import com.moloco.sdk.internal.services.proto.a;
import com.moloco.sdk.internal.services.usertracker.f;
import com.moloco.sdk.internal.services.x;
import com.moloco.sdk.internal.services.y;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
public final class a implements com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a {
    public static final int j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC5135k f8995a;
    public final B b;
    public final y c;
    public final F d;
    public final f e;
    public final InterfaceC5128d f;
    public final com.moloco.sdk.internal.services.proto.a g;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c h;
    public final String i;

    /* JADX INFO: renamed from: com.moloco.sdk.internal.services.events.a$a, reason: collision with other inner class name */
    @DebugMetadata(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0, 0, 0, 0}, l = {67}, m = "userAdInteractionExt", n = {"this", "interaction", "$this$userAdInteractionExt_u24lambda_u240", "eventTimestamp"}, s = {"L$0", "L$1", "L$3", "J$0"})
    public static final class C1529a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8996a;
        public Object b;
        public Object c;
        public Object d;
        public Object e;
        public long f;
        public /* synthetic */ Object g;
        public int i;

        public C1529a(Continuation<? super C1529a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.g = obj;
            this.i |= Integer.MIN_VALUE;
            return a.this.a(0L, (a.AbstractC1650a) null, this);
        }
    }

    @DebugMetadata(c = "com.moloco.sdk.internal.services.events.CustomUserEventBuilderServiceImpl", f = "CustomUserEventBuilderServiceImpl.kt", i = {0}, l = {52}, m = "userAdInteractionExtAsQueryParameter", n = {"url"}, s = {"L$0"})
    public static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f8997a;
        public /* synthetic */ Object b;
        public int d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return a.this.a(0L, (a.AbstractC1650a) null, (String) null, this);
        }
    }

    public a(InterfaceC5135k appInfoService, B networkInfoService, y deviceInfoService, F screenInfoService, f userIdentifierService, InterfaceC5128d adDataService, com.moloco.sdk.internal.services.proto.a encoderService, com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c userEventConfigService, String sdkVersion) {
        Intrinsics.checkNotNullParameter(appInfoService, "appInfoService");
        Intrinsics.checkNotNullParameter(networkInfoService, "networkInfoService");
        Intrinsics.checkNotNullParameter(deviceInfoService, "deviceInfoService");
        Intrinsics.checkNotNullParameter(screenInfoService, "screenInfoService");
        Intrinsics.checkNotNullParameter(userIdentifierService, "userIdentifierService");
        Intrinsics.checkNotNullParameter(adDataService, "adDataService");
        Intrinsics.checkNotNullParameter(encoderService, "encoderService");
        Intrinsics.checkNotNullParameter(userEventConfigService, "userEventConfigService");
        Intrinsics.checkNotNullParameter(sdkVersion, "sdkVersion");
        this.f8995a = appInfoService;
        this.b = networkInfoService;
        this.c = deviceInfoService;
        this.d = screenInfoService;
        this.e = userIdentifierService;
        this.f = adDataService;
        this.g = encoderService;
        this.h = userEventConfigService;
        this.i = sdkVersion;
    }

    public final InterfaceC5135k b() {
        return this.f8995a;
    }

    public final y c() {
        return this.c;
    }

    public final com.moloco.sdk.internal.services.proto.a d() {
        return this.g;
    }

    public final B e() {
        return this.b;
    }

    public final F f() {
        return this.d;
    }

    public final String g() {
        return this.i;
    }

    public final com.moloco.sdk.xenoss.sdkdevkit.android.core.services.c h() {
        return this.h;
    }

    public final f i() {
        return this.e;
    }

    public final InterfaceC5128d a() {
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(long j2, a.AbstractC1650a abstractC1650a, String str, Continuation<? super String> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        }
        Object objA = bVar.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objA);
            if (!this.h.c()) {
                MolocoLogger.debug$default(MolocoLogger.INSTANCE, com.moloco.sdk.internal.services.events.b.f8998a, "Event reporting config disabled, UserAdInteractionExt not reporting", false, 4, null);
                return str;
            }
            bVar.f8997a = str;
            bVar.d = 1;
            objA = a(j2, abstractC1650a, bVar);
            if (objA == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) bVar.f8997a;
            ResultKt.throwOnFailure(objA);
        }
        String string = Uri.parse(str).buildUpon().appendQueryParameter(com.moloco.sdk.internal.services.events.b.b, (String) objA).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j2, a.AbstractC1650a abstractC1650a, Continuation<? super String> continuation) {
        C1529a c1529a;
        UserIntent.UserAdInteractionExt.Builder builderNewBuilder;
        a aVar;
        UserIntent.UserAdInteractionExt.Builder builder;
        a.AbstractC1650a abstractC1650a2;
        UserIntent.UserAdInteractionExt.Builder builder2;
        UserIntent.UserAdInteractionExt.Builder builder3;
        AbstractC5127c abstractC5127cA;
        if (continuation instanceof C1529a) {
            c1529a = (C1529a) continuation;
            int i = c1529a.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                c1529a.i = i - Integer.MIN_VALUE;
            } else {
                c1529a = new C1529a(continuation);
            }
        }
        Object obj = c1529a.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c1529a.i;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            builderNewBuilder = UserIntent.UserAdInteractionExt.newBuilder();
            if (this.h.b()) {
                f fVar = this.e;
                c1529a.f8996a = this;
                c1529a.b = abstractC1650a;
                c1529a.c = builderNewBuilder;
                c1529a.d = builderNewBuilder;
                c1529a.e = builderNewBuilder;
                c1529a.f = j2;
                c1529a.i = 1;
                Object objB = fVar.b(c1529a);
                if (objB == coroutine_suspended) {
                    return coroutine_suspended;
                }
                abstractC1650a2 = abstractC1650a;
                builder2 = builderNewBuilder;
                builder3 = builder2;
                builder = builder3;
                obj = objB;
                aVar = this;
            } else {
                aVar = this;
                builder = builderNewBuilder;
                abstractC5127cA = aVar.f.a();
                if (!(abstractC5127cA instanceof AbstractC5127c.a)) {
                    builderNewBuilder.setAdvertisingId(((AbstractC5127c.a) abstractC5127cA).b());
                } else if (!(abstractC5127cA instanceof AbstractC5127c.b)) {
                    throw new NoWhenBranchMatchedException();
                }
                builderNewBuilder.setClientTimestamp(j2);
                Intrinsics.checkNotNull(builderNewBuilder);
                aVar.a(builderNewBuilder);
                aVar.a(builderNewBuilder, abstractC1650a, aVar.d.invoke());
                aVar.a(builderNewBuilder, aVar.f8995a.invoke());
                aVar.a(builderNewBuilder, aVar.c.invoke());
                aVar.a(builderNewBuilder, aVar.b.invoke());
                UserIntent.UserAdInteractionExt userAdInteractionExtBuild = builder.build();
                MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
                MolocoLogger.debug$default(molocoLogger, com.moloco.sdk.internal.services.events.b.f8998a, "Encoding protobuf UserAdInteractionExt: " + userAdInteractionExtBuild, false, 4, null);
                com.moloco.sdk.internal.services.proto.a aVar2 = aVar.g;
                Intrinsics.checkNotNull(userAdInteractionExtBuild);
                String strA = a.C1530a.a(aVar2, userAdInteractionExtBuild, 0, 2, null);
                MolocoLogger.debug$default(molocoLogger, com.moloco.sdk.internal.services.events.b.f8998a, "Successfully built userAdInteractionExt as base64 string: " + strA, false, 4, null);
                return strA;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = c1529a.f;
            builder2 = (UserIntent.UserAdInteractionExt.Builder) c1529a.e;
            builder3 = (UserIntent.UserAdInteractionExt.Builder) c1529a.d;
            builder = (UserIntent.UserAdInteractionExt.Builder) c1529a.c;
            abstractC1650a2 = (a.AbstractC1650a) c1529a.b;
            aVar = (a) c1529a.f8996a;
            ResultKt.throwOnFailure(obj);
        }
        builder2.setMref((String) obj);
        builderNewBuilder = builder3;
        abstractC1650a = abstractC1650a2;
        abstractC5127cA = aVar.f.a();
        if (!(abstractC5127cA instanceof AbstractC5127c.a)) {
        }
        builderNewBuilder.setClientTimestamp(j2);
        Intrinsics.checkNotNull(builderNewBuilder);
        aVar.a(builderNewBuilder);
        aVar.a(builderNewBuilder, abstractC1650a, aVar.d.invoke());
        aVar.a(builderNewBuilder, aVar.f8995a.invoke());
        aVar.a(builderNewBuilder, aVar.c.invoke());
        aVar.a(builderNewBuilder, aVar.b.invoke());
        UserIntent.UserAdInteractionExt userAdInteractionExtBuild2 = builder.build();
        MolocoLogger molocoLogger2 = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger2, com.moloco.sdk.internal.services.events.b.f8998a, "Encoding protobuf UserAdInteractionExt: " + userAdInteractionExtBuild2, false, 4, null);
        com.moloco.sdk.internal.services.proto.a aVar22 = aVar.g;
        Intrinsics.checkNotNull(userAdInteractionExtBuild2);
        String strA2 = a.C1530a.a(aVar22, userAdInteractionExtBuild2, 0, 2, null);
        MolocoLogger.debug$default(molocoLogger2, com.moloco.sdk.internal.services.events.b.f8998a, "Successfully built userAdInteractionExt as base64 string: " + strA2, false, 4, null);
        return strA2;
    }

    public final UserIntent.UserAdInteractionExt.Builder a(UserIntent.UserAdInteractionExt.Builder builder) {
        UserIntent.UserAdInteractionExt.MolocoSDK.Builder builderNewBuilder = UserIntent.UserAdInteractionExt.MolocoSDK.newBuilder();
        builderNewBuilder.setCoreVer(this.i);
        builder.setSdk(builderNewBuilder.build());
        return builder;
    }

    public final UserIntent.UserAdInteractionExt.Builder a(UserIntent.UserAdInteractionExt.Builder builder, x xVar) {
        UserIntent.UserAdInteractionExt.Device.Builder builderNewBuilder = UserIntent.UserAdInteractionExt.Device.newBuilder();
        builderNewBuilder.setOsVer(xVar.x());
        builderNewBuilder.setModel(xVar.v());
        builderNewBuilder.setOs(UserIntent.UserAdInteractionExt.Device.OsType.ANDROID);
        builderNewBuilder.setScreenScale(xVar.y());
        builder.setDevice(builderNewBuilder.build());
        return builder;
    }

    public final UserIntent.UserAdInteractionExt.Builder a(UserIntent.UserAdInteractionExt.Builder builder, A a2) {
        UserIntent.UserAdInteractionExt.Network.Builder builderNewBuilder = UserIntent.UserAdInteractionExt.Network.newBuilder();
        if (a2 instanceof A.a) {
            builderNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.CELLULAR);
            builderNewBuilder.setCarrier(((A.a) a2).a());
        } else if (Intrinsics.areEqual(a2, A.b.b)) {
            builderNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.UNKNOWN);
        } else if (Intrinsics.areEqual(a2, A.c.b)) {
            builderNewBuilder.setConnectionType(UserIntent.UserAdInteractionExt.Network.ConnectionType.WIFI);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        builder.setNetwork(builderNewBuilder.build());
        return builder;
    }

    public final UserIntent.UserAdInteractionExt.Builder a(UserIntent.UserAdInteractionExt.Builder builder, C5134j c5134j) {
        UserIntent.UserAdInteractionExt.App.Builder builderNewBuilder = UserIntent.UserAdInteractionExt.App.newBuilder();
        builderNewBuilder.setId(c5134j.b());
        builderNewBuilder.setVer(c5134j.c());
        builder.setApp(builderNewBuilder.build());
        return builder;
    }

    public final UserIntent.UserAdInteractionExt.Builder a(UserIntent.UserAdInteractionExt.Builder builder, a.AbstractC1650a abstractC1650a, E e) {
        if (abstractC1650a instanceof a.AbstractC1650a.e) {
            builder.setImpInteraction(UserIntent.UserAdInteractionExt.ImpressionInteraction.newBuilder().build());
            return builder;
        }
        if (abstractC1650a instanceof a.AbstractC1650a.d) {
            UserIntent.UserAdInteractionExt.ClickInteraction.Builder builderNewBuilder = UserIntent.UserAdInteractionExt.ClickInteraction.newBuilder();
            a.AbstractC1650a.d dVar = (a.AbstractC1650a.d) abstractC1650a;
            builderNewBuilder.setClickPos(com.moloco.sdk.internal.services.events.b.a(dVar.b()));
            builderNewBuilder.setScreenSize(com.moloco.sdk.internal.services.events.b.a(e));
            a.AbstractC1650a.g gVarD = dVar.d();
            if (gVarD != null) {
                builderNewBuilder.setViewSize(com.moloco.sdk.internal.services.events.b.a(gVarD));
            }
            a.AbstractC1650a.f fVarC = dVar.c();
            if (fVarC != null) {
                builderNewBuilder.setViewPos(com.moloco.sdk.internal.services.events.b.a(fVarC));
            }
            List<a.AbstractC1650a.c> listA = dVar.a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listA, 10));
            for (a.AbstractC1650a.c cVar : listA) {
                UserIntent.UserAdInteractionExt.Button.Builder builderNewBuilder2 = UserIntent.UserAdInteractionExt.Button.newBuilder();
                builderNewBuilder2.setType(com.moloco.sdk.internal.services.events.b.a(cVar.d()));
                builderNewBuilder2.setPos(com.moloco.sdk.internal.services.events.b.a(cVar.e()));
                builderNewBuilder2.setSize(com.moloco.sdk.internal.services.events.b.a(cVar.f()));
                arrayList.add(builderNewBuilder2.build());
            }
            builderNewBuilder.addAllButtons(arrayList);
            builder.setClickInteraction((UserIntent.UserAdInteractionExt.ClickInteraction) builderNewBuilder.build());
            return builder;
        }
        if (abstractC1650a instanceof a.AbstractC1650a.b) {
            UserIntent.UserAdInteractionExt.AppForegroundingInteraction.Builder builderNewBuilder3 = UserIntent.UserAdInteractionExt.AppForegroundingInteraction.newBuilder();
            builderNewBuilder3.setBgTsMs(((a.AbstractC1650a.b) abstractC1650a).b());
            builder.setAppForegroundingInteraction(builderNewBuilder3.build());
            return builder;
        }
        if (abstractC1650a instanceof a.AbstractC1650a.C1651a) {
            builder.setAppBackgroundingInteraction(UserIntent.UserAdInteractionExt.AppBackgroundingInteraction.newBuilder().build());
            return builder;
        }
        throw new NoWhenBranchMatchedException();
    }
}
