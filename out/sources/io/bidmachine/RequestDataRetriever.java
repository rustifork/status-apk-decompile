package io.bidmachine;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.adcom.ConnectionType;
import com.explorestack.protobuf.adcom.Context;
import io.bidmachine.internal.C6225u;
import io.bidmachine.internal.L;
import io.bidmachine.internal.M;
import io.bidmachine.protobuf.sdk.App;
import io.bidmachine.protobuf.sdk.MaskedSignals;
import io.bidmachine.utils.ProtoUtils;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/bidmachine/RequestDataRetriever;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lio/bidmachine/k;", "bidMachineImpl", "Lio/bidmachine/internal/u;", "privacyContext", "Lio/bidmachine/TargetingParams;", "targetingParams", "Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;", "maskedSignalsBuilder", "Lcom/explorestack/protobuf/adcom/ConnectionType;", "connectionType", "Lio/bidmachine/AdsType;", "adsType", "Lcom/explorestack/protobuf/adcom/Context;", "createContext", "(Landroid/content/Context;Lio/bidmachine/k;Lio/bidmachine/internal/u;Lio/bidmachine/TargetingParams;Lio/bidmachine/protobuf/sdk/MaskedSignals$Builder;Lcom/explorestack/protobuf/adcom/ConnectionType;Lio/bidmachine/AdsType;)Lcom/explorestack/protobuf/adcom/Context;", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class RequestDataRetriever {
    public static final RequestDataRetriever INSTANCE = new RequestDataRetriever();

    private RequestDataRetriever() {
    }

    @JvmStatic
    public static final Context createContext(android.content.Context context, k bidMachineImpl, C6225u privacyContext, TargetingParams targetingParams, MaskedSignals.Builder maskedSignalsBuilder, ConnectionType connectionType, AdsType adsType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bidMachineImpl, "bidMachineImpl");
        Intrinsics.checkNotNullParameter(privacyContext, "privacyContext");
        Intrinsics.checkNotNullParameter(targetingParams, "targetingParams");
        Intrinsics.checkNotNullParameter(maskedSignalsBuilder, "maskedSignalsBuilder");
        io.bidmachine.internal.w wVarD = privacyContext.d();
        io.bidmachine.internal.v vVarC = privacyContext.c();
        Context.Builder builderNewBuilder = Context.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder, "newBuilder()");
        Context.App.Builder builderNewBuilder2 = Context.App.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder2, "newBuilder()");
        Publisher publisherL = bidMachineImpl.l();
        if (publisherL != null) {
            publisherL.build(builderNewBuilder2);
        }
        bidMachineImpl.e().build(context, builderNewBuilder2);
        M.a(builderNewBuilder2, targetingParams);
        App.Builder builderNewBuilder3 = App.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder3, "newBuilder()");
        M.a(builderNewBuilder3, targetingParams);
        bidMachineImpl.h().fill(builderNewBuilder3);
        long jH = bidMachineImpl.h(context);
        if (jH > 0) {
            builderNewBuilder3.setFirstLaunchTime(ProtoUtils.msToTimestamp(jH));
        }
        long jC = bidMachineImpl.c(context);
        if (jC > 0) {
            builderNewBuilder3.setSdkInstallTime(ProtoUtils.msToTimestamp(jC));
        }
        builderNewBuilder2.addExtProto(Any.pack(builderNewBuilder3.build()));
        builderNewBuilder.setApp(builderNewBuilder2);
        BlockedParams blockedParams = targetingParams.getBlockedParams();
        if (blockedParams != null) {
            Context.Restrictions.Builder builderNewBuilder4 = Context.Restrictions.newBuilder();
            blockedParams.build(builderNewBuilder4);
            builderNewBuilder.setRestrictions(builderNewBuilder4);
        }
        Context.User.Builder builderNewBuilder5 = Context.User.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder5, "newBuilder()");
        L.a(targetingParams, builderNewBuilder5, maskedSignalsBuilder, wVarD, vVarC);
        bidMachineImpl.o().a(context, builderNewBuilder5, privacyContext.h(), adsType);
        builderNewBuilder.setUser(builderNewBuilder5);
        bidMachineImpl.f().build(context, builderNewBuilder, wVarD, maskedSignalsBuilder, vVarC, connectionType);
        Context.Regs.Builder builderNewBuilder6 = Context.Regs.newBuilder();
        Intrinsics.checkNotNullExpressionValue(builderNewBuilder6, "newBuilder()");
        RequestDataRetrieverKt.fill(builderNewBuilder6, privacyContext, maskedSignalsBuilder);
        builderNewBuilder.setRegs(builderNewBuilder6);
        Context contextBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(contextBuild, "contextBuilder.build()");
        return contextBuild;
    }
}
