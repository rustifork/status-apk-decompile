package com.superwall.sdk.paywall.presentation.rule_logic.cel;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.dependencies.RuleAttributesFactory;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.misc.IOScope;
import com.superwall.sdk.misc.ScopesKt;
import com.superwall.sdk.models.events.EventData;
import com.superwall.sdk.models.triggers.TriggerRule;
import com.superwall.sdk.models.triggers.TriggerRuleOutcome;
import com.superwall.sdk.models.triggers.UnmatchedRule;
import com.superwall.sdk.paywall.presentation.rule_logic.UtilsKt;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.CELResult;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ExecutionContext;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.PassableMap;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.PassableValue;
import com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating;
import com.superwall.sdk.storage.core_data.CoreDataManager;
import com.superwall.sdk.utilities.ErrorTrackingKt;
import com.superwall.supercel.CELKt;
import com.superwall.supercel.InternalException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: SuperscriptEvaluator.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0015B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/superwall/sdk/paywall/presentation/rule_logic/cel/SuperscriptEvaluator;", "Lcom/superwall/sdk/paywall/presentation/rule_logic/expression_evaluator/ExpressionEvaluating;", "json", "Lkotlinx/serialization/json/Json;", "ioScope", "Lcom/superwall/sdk/misc/IOScope;", "storage", "Lcom/superwall/sdk/storage/core_data/CoreDataManager;", "factory", "Lcom/superwall/sdk/dependencies/RuleAttributesFactory;", "hostContext", "Lcom/superwall/sdk/paywall/presentation/rule_logic/cel/SuperscriptHostContext;", "<init>", "(Lkotlinx/serialization/json/Json;Lcom/superwall/sdk/misc/IOScope;Lcom/superwall/sdk/storage/core_data/CoreDataManager;Lcom/superwall/sdk/dependencies/RuleAttributesFactory;Lcom/superwall/sdk/paywall/presentation/rule_logic/cel/SuperscriptHostContext;)V", "evaluateExpression", "Lcom/superwall/sdk/models/triggers/TriggerRuleOutcome;", "rule", "Lcom/superwall/sdk/models/triggers/TriggerRule;", "eventData", "Lcom/superwall/sdk/models/events/EventData;", "(Lcom/superwall/sdk/models/triggers/TriggerRule;Lcom/superwall/sdk/models/events/EventData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "NotError", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class SuperscriptEvaluator implements ExpressionEvaluating {
    private final RuleAttributesFactory factory;
    private final SuperscriptHostContext hostContext;
    private final IOScope ioScope;
    private final Json json;
    private final CoreDataManager storage;

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.rule_logic.cel.SuperscriptEvaluator$evaluateExpression$1, reason: invalid class name */
    /* JADX INFO: compiled from: SuperscriptEvaluator.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.rule_logic.cel.SuperscriptEvaluator", f = "SuperscriptEvaluator.kt", i = {1, 1, 2, 2}, l = {61, 65, 113}, m = "evaluateExpression", n = {"this", "rule", "this", "rule"}, s = {"L$0", "L$1", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SuperscriptEvaluator.this.evaluateExpression(null, null, this);
        }
    }

    public SuperscriptEvaluator(Json json, IOScope ioScope, CoreDataManager storage, RuleAttributesFactory factory, SuperscriptHostContext hostContext) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(ioScope, "ioScope");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.json = json;
        this.ioScope = ioScope;
        this.storage = storage;
        this.factory = factory;
        this.hostContext = hostContext;
    }

    public /* synthetic */ SuperscriptEvaluator(Json json, IOScope iOScope, CoreDataManager coreDataManager, RuleAttributesFactory ruleAttributesFactory, SuperscriptHostContext superscriptHostContext, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(json, iOScope, coreDataManager, ruleAttributesFactory, (i & 16) != 0 ? new SuperscriptHostContext(json, coreDataManager) : superscriptHostContext);
    }

    /* JADX INFO: compiled from: SuperscriptEvaluator.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/superwall/sdk/paywall/presentation/rule_logic/cel/SuperscriptEvaluator$NotError;", "", TypedValues.Custom.S_STRING, "", "<init>", "(Ljava/lang/String;)V", "getString", "()Ljava/lang/String;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class NotError extends Throwable {
        private final String string;

        public final String getString() {
            return this.string;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotError(String string) {
            super(string);
            Intrinsics.checkNotNullParameter(string, "string");
            this.string = string;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x008b, code lost:
    
        if (r9 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object evaluateExpression(TriggerRule triggerRule, EventData eventData, Continuation<? super TriggerRuleOutcome> continuation) {
        AnonymousClass1 anonymousClass1;
        SuperscriptEvaluator superscriptEvaluator;
        NotError notError;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objAsyncWithTracking = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objAsyncWithTracking);
            if (triggerRule.getExpressionCEL() == null) {
                CoreDataManager coreDataManager = this.storage;
                anonymousClass1.label = 1;
                Object objTryToMatchOccurrence = UtilsKt.tryToMatchOccurrence(triggerRule, coreDataManager, true, anonymousClass1);
                if (objTryToMatchOccurrence != coroutine_suspended) {
                    return objTryToMatchOccurrence;
                }
            } else {
                IOScope iOScope = this.ioScope;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(eventData, triggerRule, null);
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = triggerRule;
                anonymousClass1.label = 2;
                objAsyncWithTracking = ScopesKt.asyncWithTracking(iOScope, anonymousClass2, anonymousClass1);
                if (objAsyncWithTracking != coroutine_suspended) {
                    superscriptEvaluator = this;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(objAsyncWithTracking);
            return objAsyncWithTracking;
        }
        if (i != 2) {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            triggerRule = (TriggerRule) anonymousClass1.L$1;
            superscriptEvaluator = (SuperscriptEvaluator) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objAsyncWithTracking);
            Either either = (Either) objAsyncWithTracking;
            TriggerRuleOutcome triggerRuleOutcome = (TriggerRuleOutcome) either.getSuccess();
            if (triggerRuleOutcome != null) {
                return triggerRuleOutcome;
            }
            if (either.getThrowable() != null) {
                notError = either.getThrowable();
                Intrinsics.checkNotNull(notError, "null cannot be cast to non-null type kotlin.Throwable");
            } else {
                notError = new NotError("Unknown error " + either.getThrowable());
            }
            ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), notError);
            return TriggerRuleOutcome.INSTANCE.noMatch(UnmatchedRule.Source.EXPRESSION, triggerRule.getExperiment().getId());
        }
        triggerRule = (TriggerRule) anonymousClass1.L$1;
        superscriptEvaluator = (SuperscriptEvaluator) anonymousClass1.L$0;
        ResultKt.throwOnFailure(objAsyncWithTracking);
        anonymousClass1.L$0 = superscriptEvaluator;
        anonymousClass1.L$1 = triggerRule;
        anonymousClass1.label = 3;
        objAsyncWithTracking = ((Deferred) objAsyncWithTracking).await(anonymousClass1);
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.rule_logic.cel.SuperscriptEvaluator$evaluateExpression$2, reason: invalid class name */
    /* JADX INFO: compiled from: SuperscriptEvaluator.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "Lcom/superwall/sdk/models/triggers/TriggerRuleOutcome;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.rule_logic.cel.SuperscriptEvaluator$evaluateExpression$2", f = "SuperscriptEvaluator.kt", i = {}, l = {66, 104}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super TriggerRuleOutcome>, Object> {
        final /* synthetic */ EventData $eventData;
        final /* synthetic */ TriggerRule $rule;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(EventData eventData, TriggerRule triggerRule, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$eventData = eventData;
            this.$rule = triggerRule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SuperscriptEvaluator.this.new AnonymousClass2(this.$eventData, this.$rule, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super TriggerRuleOutcome> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: E */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0192, code lost:
        
            if (r14 == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws E, InternalException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SuperscriptEvaluator.this.factory.makeRuleAttributes(this.$eventData, this.$rule.getComputedPropertyRequests(), this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return (TriggerRuleOutcome) obj;
            }
            ResultKt.throwOnFailure(obj);
            PassableValue.MapValue passableValue = SuperscriptEvaluatorKt.toPassableValue((Map) obj);
            String expressionCEL = this.$rule.getExpressionCEL();
            PassableMap passableMap = new PassableMap(MapsKt.toMap(passableValue.getValue()));
            List<String> availableDeviceProperties = SuperscriptHostContext.INSTANCE.getAvailableDeviceProperties();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(availableDeviceProperties, 10)), 16));
            Iterator<T> it = availableDeviceProperties.iterator();
            while (it.hasNext()) {
                Pair pair = TuplesKt.to((String) it.next(), CollectionsKt.listOf(new PassableValue.StringValue("event_name")));
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            List<String> availableComputedProperties = SuperscriptHostContext.INSTANCE.getAvailableComputedProperties();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(availableComputedProperties, 10)), 16));
            Iterator<T> it2 = availableComputedProperties.iterator();
            while (it2.hasNext()) {
                Pair pair2 = TuplesKt.to((String) it2.next(), CollectionsKt.listOf(new PassableValue.StringValue("event_name")));
                linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
            }
            ExecutionContext executionContext = new ExecutionContext(passableMap, expressionCEL, linkedHashMap2, linkedHashMap);
            Json json = SuperscriptEvaluator.this.json;
            json.getSerializersModule();
            String strEvaluateWithContext = CELKt.evaluateWithContext(json.encodeToString(ExecutionContext.INSTANCE.serializer(), executionContext), SuperscriptEvaluator.this.hostContext);
            Json json2 = SuperscriptEvaluator.this.json;
            json2.getSerializersModule();
            CELResult cELResult = (CELResult) json2.decodeFromString(CELResult.INSTANCE.serializer(), strEvaluateWithContext);
            if (cELResult instanceof CELResult.Err) {
                Logger.debug$default(Logger.INSTANCE, LogLevel.error, LogScope.jsEvaluator, "Superscript evaluation failed for expression " + strEvaluateWithContext + ": " + ((CELResult.Err) cELResult).getMessage(), null, null, 24, null);
                return TriggerRuleOutcome.INSTANCE.noMatch(UnmatchedRule.Source.EXPRESSION, this.$rule.getExperiment().getId());
            }
            if (!(cELResult instanceof CELResult.Ok)) {
                throw new NoWhenBranchMatchedException();
            }
            CELResult.Ok ok = (CELResult.Ok) cELResult;
            if ((ok.getValue() instanceof PassableValue.BoolValue) && ((PassableValue.BoolValue) ok.getValue()).getValue()) {
                this.label = 2;
                obj = UtilsKt.tryToMatchOccurrence(this.$rule, SuperscriptEvaluator.this.storage, true, this);
            } else {
                return TriggerRuleOutcome.INSTANCE.noMatch(UnmatchedRule.Source.EXPRESSION, this.$rule.getExperiment().getId());
            }
        }
    }
}
