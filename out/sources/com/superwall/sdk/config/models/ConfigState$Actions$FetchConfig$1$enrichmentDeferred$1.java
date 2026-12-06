package com.superwall.sdk.config.models;

import com.superwall.sdk.config.ConfigContext;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.EitherKt;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.models.config.FeatureFlags;
import com.superwall.sdk.models.enrichment.Enrichment;
import com.superwall.sdk.network.NetworkError;
import com.superwall.sdk.network.device.DeviceHelper;
import com.superwall.sdk.storage.LatestEnrichment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ConfigState.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/misc/Either;", "Lcom/superwall/sdk/models/enrichment/Enrichment;", "Lcom/superwall/sdk/network/NetworkError;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.superwall.sdk.config.models.ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1", f = "ConfigState.kt", i = {0, 1}, l = {135, 136, 147}, m = "invokeSuspend", n = {"cached", "cached"}, s = {"L$0", "L$0"})
final class ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends Enrichment, NetworkError>>, Object> {
    final /* synthetic */ ConfigContext $$this$exec;
    final /* synthetic */ long $cacheLimit;
    final /* synthetic */ Ref.BooleanRef $isEnrichmentFromCache;
    final /* synthetic */ Config $oldConfig;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1(ConfigContext configContext, Config config, long j, Ref.BooleanRef booleanRef, Continuation<? super ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1> continuation) {
        super(2, continuation);
        this.$$this$exec = configContext;
        this.$oldConfig = config;
        this.$cacheLimit = j;
        this.$isEnrichmentFromCache = booleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1(this.$$this$exec, this.$oldConfig, this.$cacheLimit, this.$isEnrichmentFromCache, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends Enrichment, NetworkError>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<Enrichment, NetworkError>>) continuation);
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<Enrichment, NetworkError>> continuation) {
        return ((ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bc, code lost:
    
        if (r10 == r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0085  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        FeatureFlags featureFlags;
        Enrichment enrichment;
        Enrichment enrichment2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Enrichment enrichment3 = (Enrichment) this.$$this$exec.getStorage().read(LatestEnrichment.INSTANCE);
            Config config = this.$oldConfig;
            if (config == null || (featureFlags = config.getFeatureFlags()) == null || !featureFlags.getEnableConfigRefresh()) {
                DeviceHelper deviceHelper = this.$$this$exec.getDeviceHelper();
                Duration.Companion companion = Duration.INSTANCE;
                this.label = 3;
                obj = deviceHelper.m13685getEnrichment8Mi8wO0(0, DurationKt.toDuration(1, DurationUnit.SECONDS), this);
            } else {
                this.L$0 = enrichment3;
                this.label = 1;
                Object objM13685getEnrichment8Mi8wO0 = this.$$this$exec.getDeviceHelper().m13685getEnrichment8Mi8wO0(0, this.$cacheLimit, this);
                if (objM13685getEnrichment8Mi8wO0 != coroutine_suspended) {
                    enrichment = enrichment3;
                    obj = objM13685getEnrichment8Mi8wO0;
                    this.L$0 = enrichment;
                    this.label = 2;
                    obj = EitherKt.then((Either) obj, new ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1$res$1(this.$$this$exec, null), this);
                    if (obj != coroutine_suspended) {
                    }
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            enrichment = (Enrichment) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = enrichment;
            this.label = 2;
            obj = EitherKt.then((Either) obj, new ConfigState$Actions$FetchConfig$1$enrichmentDeferred$1$res$1(this.$$this$exec, null), this);
            if (obj != coroutine_suspended) {
                enrichment2 = enrichment;
                Either either = (Either) obj;
                return either.getSuccess() != null ? either : either;
            }
            return coroutine_suspended;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Either) obj;
        }
        enrichment2 = (Enrichment) this.L$0;
        ResultKt.throwOnFailure(obj);
        Either either2 = (Either) obj;
        if (either2.getSuccess() != null && enrichment2 != null) {
            ConfigContext configContext = this.$$this$exec;
            Ref.BooleanRef booleanRef = this.$isEnrichmentFromCache;
            configContext.getDeviceHelper().setEnrichment$superwall_release(enrichment2);
            booleanRef.element = true;
            return new Either.Success(enrichment2);
        }
    }
}
