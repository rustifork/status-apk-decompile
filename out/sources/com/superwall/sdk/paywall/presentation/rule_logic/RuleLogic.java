package com.superwall.sdk.paywall.presentation.rule_logic;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.config.Assignments;
import com.superwall.sdk.dependencies.RuleAttributesFactory;
import com.superwall.sdk.misc.Either;
import com.superwall.sdk.models.assignment.ConfirmableAssignment;
import com.superwall.sdk.models.events.EventData;
import com.superwall.sdk.models.triggers.Experiment;
import com.superwall.sdk.models.triggers.InternalTriggerResult;
import com.superwall.sdk.models.triggers.MatchedItem;
import com.superwall.sdk.models.triggers.Trigger;
import com.superwall.sdk.models.triggers.TriggerRule;
import com.superwall.sdk.models.triggers.TriggerRuleOutcome;
import com.superwall.sdk.paywall.presentation.rule_logic.RuleMatchOutcome;
import com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating;
import com.superwall.sdk.storage.LocalStorage;
import com.superwall.sdk.utilities.ErrorTrackingKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RuleLogic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010\u0010\u001a\u00020\u00112\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u0013H\u0086@¢\u0006\u0002\u0010\u0016J\u001e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u0015H\u0082@¢\u0006\u0002\u0010\u001aR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleLogic;", "", "assignments", "Lcom/superwall/sdk/config/Assignments;", "storage", "Lcom/superwall/sdk/storage/LocalStorage;", "factory", "Lcom/superwall/sdk/dependencies/RuleAttributesFactory;", "ruleEvaluator", "Lcom/superwall/sdk/paywall/presentation/rule_logic/expression_evaluator/ExpressionEvaluating;", "<init>", "(Lcom/superwall/sdk/config/Assignments;Lcom/superwall/sdk/storage/LocalStorage;Lcom/superwall/sdk/dependencies/RuleAttributesFactory;Lcom/superwall/sdk/paywall/presentation/rule_logic/expression_evaluator/ExpressionEvaluating;)V", "evaluateRules", "Lcom/superwall/sdk/misc/Either;", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleEvaluationOutcome;", "", "event", "Lcom/superwall/sdk/models/events/EventData;", "triggers", "", "", "Lcom/superwall/sdk/models/triggers/Trigger;", "(Lcom/superwall/sdk/models/events/EventData;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findMatchingRule", "Lcom/superwall/sdk/paywall/presentation/rule_logic/RuleMatchOutcome;", "trigger", "(Lcom/superwall/sdk/models/events/EventData;Lcom/superwall/sdk/models/triggers/Trigger;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class RuleLogic {
    private final Assignments assignments;
    private final RuleAttributesFactory factory;
    private final ExpressionEvaluating ruleEvaluator;
    private final LocalStorage storage;

    /* JADX INFO: compiled from: RuleLogic.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Experiment.Variant.VariantType.values().length];
            try {
                iArr[Experiment.Variant.VariantType.HOLDOUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Experiment.Variant.VariantType.TREATMENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.rule_logic.RuleLogic$evaluateRules$1, reason: invalid class name */
    /* JADX INFO: compiled from: RuleLogic.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.rule_logic.RuleLogic", f = "RuleLogic.kt", i = {0}, l = {50}, m = "evaluateRules", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RuleLogic.this.evaluateRules(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.superwall.sdk.paywall.presentation.rule_logic.RuleLogic$findMatchingRule$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RuleLogic.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.paywall.presentation.rule_logic.RuleLogic", f = "RuleLogic.kt", i = {0, 0, 0}, l = {121}, m = "findMatchingRule", n = {"event", "expressionEvaluator", "unmatchedRules"}, s = {"L$0", "L$1", "L$2"})
    static final class C58011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C58011(Continuation<? super C58011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RuleLogic.this.findMatchingRule(null, null, this);
        }
    }

    public RuleLogic(Assignments assignments, LocalStorage storage, RuleAttributesFactory factory, ExpressionEvaluating ruleEvaluator) {
        Intrinsics.checkNotNullParameter(assignments, "assignments");
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(ruleEvaluator, "ruleEvaluator");
        this.assignments = assignments;
        this.storage = storage;
        this.factory = factory;
        this.ruleEvaluator = ruleEvaluator;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object evaluateRules(EventData eventData, Map<String, Trigger> map, Continuation<? super Either<RuleEvaluationOutcome, Throwable>> continuation) {
        AnonymousClass1 anonymousClass1;
        RuleLogic ruleLogic;
        RuleEvaluationOutcome ruleEvaluationOutcome;
        RuleEvaluationOutcome ruleEvaluationOutcome2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objFindMatchingRule = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objFindMatchingRule);
                Trigger trigger = map.get(eventData.getName());
                if (trigger == null) {
                    ruleEvaluationOutcome = new RuleEvaluationOutcome(null, null, InternalTriggerResult.PlacementNotFound.INSTANCE, 3, null);
                    return new Either.Success(ruleEvaluationOutcome);
                }
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objFindMatchingRule = findMatchingRule(eventData, trigger, anonymousClass1);
                if (objFindMatchingRule == coroutine_suspended) {
                    return coroutine_suspended;
                }
                ruleLogic = this;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ruleLogic = (RuleLogic) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objFindMatchingRule);
            }
            RuleMatchOutcome ruleMatchOutcome = (RuleMatchOutcome) objFindMatchingRule;
            if (!(ruleMatchOutcome instanceof RuleMatchOutcome.Matched)) {
                if (!(ruleMatchOutcome instanceof RuleMatchOutcome.NoMatchingRules)) {
                    throw new NoWhenBranchMatchedException();
                }
                ruleEvaluationOutcome2 = new RuleEvaluationOutcome(null, null, new InternalTriggerResult.NoAudienceMatch(((RuleMatchOutcome.NoMatchingRules) ruleMatchOutcome).getUnmatchedRules()), 3, null);
            } else {
                MatchedItem item = ((RuleMatchOutcome.Matched) ruleMatchOutcome).getItem();
                TriggerRule rule = item.getRule();
                Map<String, Experiment.Variant> confirmedAssignments = ruleLogic.storage.getConfirmedAssignments();
                Experiment.Variant variant = confirmedAssignments.get(rule.getExperiment().getId());
                if (variant == null && (variant = ruleLogic.assignments.getUnconfirmedAssignments().get(rule.getExperiment().getId())) == null) {
                    ruleEvaluationOutcome2 = new RuleEvaluationOutcome(null, null, new InternalTriggerResult.Error(new PaywallNotFoundException()), 3, null);
                } else {
                    ConfirmableAssignment confirmableAssignment = !confirmedAssignments.values().contains(variant) ? new ConfirmableAssignment(rule.getExperiment().getId(), variant) : null;
                    int i2 = WhenMappings.$EnumSwitchMapping$0[variant.getType().ordinal()];
                    if (i2 == 1) {
                        ruleEvaluationOutcome = new RuleEvaluationOutcome(confirmableAssignment, item.getUnsavedOccurrence(), new InternalTriggerResult.Holdout(new Experiment(rule.getExperiment().getId(), rule.getExperiment().getGroupId(), variant)));
                    } else {
                        if (i2 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ruleEvaluationOutcome = new RuleEvaluationOutcome(confirmableAssignment, item.getUnsavedOccurrence(), new InternalTriggerResult.Paywall(new Experiment(rule.getExperiment().getId(), rule.getExperiment().getGroupId(), variant)));
                    }
                    return new Either.Success(ruleEvaluationOutcome);
                }
            }
            ruleEvaluationOutcome = ruleEvaluationOutcome2;
            return new Either.Success(ruleEvaluationOutcome);
        } catch (Throwable th) {
            if (ErrorTrackingKt.shouldLog(th) && Superwall.INSTANCE.getInitialized()) {
                ErrorTrackingKt.trackError(Superwall.INSTANCE.getInstance(), th);
            }
            return new Either.Failure(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:21:0x007d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object findMatchingRule(EventData eventData, Trigger trigger, Continuation<? super RuleMatchOutcome> continuation) {
        C58011 c58011;
        ExpressionEvaluating expressionEvaluating;
        ArrayList arrayList;
        EventData eventData2;
        Iterator<TriggerRule> it;
        if (continuation instanceof C58011) {
            c58011 = (C58011) continuation;
            if ((c58011.label & Integer.MIN_VALUE) != 0) {
                c58011.label -= Integer.MIN_VALUE;
            } else {
                c58011 = new C58011(continuation);
            }
        }
        Object obj = c58011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c58011.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            expressionEvaluating = this.ruleEvaluator;
            arrayList = new ArrayList();
            Iterator<TriggerRule> it2 = trigger.getRules().iterator();
            eventData2 = eventData;
            it = it2;
            if (!it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) c58011.L$3;
            List list = (List) c58011.L$2;
            ExpressionEvaluating expressionEvaluating2 = (ExpressionEvaluating) c58011.L$1;
            EventData eventData3 = (EventData) c58011.L$0;
            ResultKt.throwOnFailure(obj);
            List list2 = list;
            eventData2 = eventData3;
            TriggerRuleOutcome triggerRuleOutcome = (TriggerRuleOutcome) obj;
            if (triggerRuleOutcome instanceof TriggerRuleOutcome.Match) {
                if (!(triggerRuleOutcome instanceof TriggerRuleOutcome.NoMatch)) {
                    throw new NoWhenBranchMatchedException();
                }
                list2.add(((TriggerRuleOutcome.NoMatch) triggerRuleOutcome).getUnmatchedRule());
                expressionEvaluating = expressionEvaluating2;
                arrayList = list2;
                if (!it.hasNext()) {
                    TriggerRule next = it.next();
                    c58011.L$0 = eventData2;
                    c58011.L$1 = expressionEvaluating;
                    c58011.L$2 = arrayList;
                    c58011.L$3 = it;
                    c58011.label = 1;
                    Object objEvaluateExpression = expressionEvaluating.evaluateExpression(next, eventData2, c58011);
                    if (objEvaluateExpression == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    List list3 = arrayList;
                    expressionEvaluating2 = expressionEvaluating;
                    obj = objEvaluateExpression;
                    list2 = list3;
                    TriggerRuleOutcome triggerRuleOutcome2 = (TriggerRuleOutcome) obj;
                    if (triggerRuleOutcome2 instanceof TriggerRuleOutcome.Match) {
                        return new RuleMatchOutcome.Matched(((TriggerRuleOutcome.Match) triggerRuleOutcome2).getMatchedItem());
                    }
                } else {
                    return new RuleMatchOutcome.NoMatchingRules(arrayList);
                }
            }
        }
    }
}
