package com.superwall.sdk.config;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.superwall.sdk.logger.LogLevel;
import com.superwall.sdk.logger.LogScope;
import com.superwall.sdk.logger.Logger;
import com.superwall.sdk.models.assignment.Assignment;
import com.superwall.sdk.models.assignment.ConfirmableAssignment;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.models.config.PreloadingDisabled;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.models.product.CrossplatformProduct;
import com.superwall.sdk.models.product.ProductItem;
import com.superwall.sdk.models.triggers.Experiment;
import com.superwall.sdk.models.triggers.RawExperiment;
import com.superwall.sdk.models.triggers.Trigger;
import com.superwall.sdk.models.triggers.TriggerPreloadBehavior;
import com.superwall.sdk.models.triggers.TriggerRule;
import com.superwall.sdk.models.triggers.TriggerRuleOutcome;
import com.superwall.sdk.models.triggers.VariantOption;
import com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ConfigLogic.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001:\u000267B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nJ \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00070\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eJ,\u0010\u0012\u001a\u00020\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0016\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u0016J>\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u001b2\u0016\u0010\u001c\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u00162\u0016\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u0016J\"\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0006\u0010\u001e\u001a\u00020\u001fJR\u0010 \u001a\u00020\u00132\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00072\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0016\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u00162\u0016\u0010\u001c\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u0016J$\u0010#\u001a\u0004\u0018\u00010$2\b\u0010%\u001a\u0004\u0018\u00010\u00172\b\u0010&\u001a\u0004\u0018\u00010'2\u0006\u0010(\u001a\u00020\u0017JR\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00050\u00162\u0006\u0010*\u001a\u00020+H\u0086@¢\u0006\u0002\u0010,JJ\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u000e2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00110\u000e2\u0016\u0010\u0015\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u00162\u0016\u0010\u001c\u001a\u0012\u0012\b\u0012\u00060\u0017j\u0002`\u0018\u0012\u0004\u0012\u00020\u00050\u0016J \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00110\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00110\u000eJ&\u00101\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u000e0\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u0002030\u0007J&\u00104\u001a\u0014\u0012\u0004\u0012\u00020\u0017\u0012\n\u0012\b\u0012\u0004\u0012\u0002020\u000e0\u00162\f\u00100\u001a\b\u0012\u0004\u0012\u0002050\u0007¨\u00068"}, d2 = {"Lcom/superwall/sdk/config/ConfigLogic;", "", "<init>", "()V", "chooseVariant", "Lcom/superwall/sdk/models/triggers/Experiment$Variant;", "variants", "", "Lcom/superwall/sdk/models/triggers/VariantOption;", "randomiser", "Lkotlin/Function1;", "Lkotlin/ranges/IntRange;", "", "getRulesPerCampaign", "", "Lcom/superwall/sdk/models/triggers/TriggerRule;", "triggers", "Lcom/superwall/sdk/models/triggers/Trigger;", "chooseAssignments", "Lcom/superwall/sdk/config/ConfigLogic$AssignmentOutcome;", "fromTriggers", "confirmedAssignments", "", "", "Lcom/superwall/sdk/models/triggers/ExperimentID;", "move", "newAssignment", "Lcom/superwall/sdk/models/assignment/ConfirmableAssignment;", "unconfirmedAssignments", "filterTriggers", "preloadingDisabled", "Lcom/superwall/sdk/models/config/PreloadingDisabled;", "transferAssignmentsFromServerToDisk", "assignments", "Lcom/superwall/sdk/models/assignment/Assignment;", "getStaticPaywall", "Lcom/superwall/sdk/models/paywall/Paywall;", "withId", "config", "Lcom/superwall/sdk/models/config/Config;", "deviceLocale", "getAllActiveTreatmentPaywallIds", "expressionEvaluator", "Lcom/superwall/sdk/paywall/presentation/rule_logic/expression_evaluator/ExpressionEvaluating;", "(Ljava/util/Set;Ljava/util/Map;Ljava/util/Map;Lcom/superwall/sdk/paywall/presentation/rule_logic/expression_evaluator/ExpressionEvaluating;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getActiveTreatmentPaywallIds", "forTriggers", "getTriggersByEventName", "from", "extractEntitlementsByProductId", "Lcom/superwall/sdk/models/entitlements/Entitlement;", "Lcom/superwall/sdk/models/product/ProductItem;", "extractEntitlementsByProductIdFromCrossplatform", "Lcom/superwall/sdk/models/product/CrossplatformProduct;", "TriggerRuleError", "AssignmentOutcome", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ConfigLogic {
    public static final ConfigLogic INSTANCE = new ConfigLogic();

    /* JADX INFO: renamed from: com.superwall.sdk.config.ConfigLogic$getAllActiveTreatmentPaywallIds$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConfigLogic.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "com.superwall.sdk.config.ConfigLogic", f = "ConfigLogic.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {254}, m = "getAllActiveTreatmentPaywallIds", n = {"unconfirmedAssignments", "expressionEvaluator", "confirmedAssignments", "confirmedExperimentIds", "allExperimentIds", "skippedExperimentIds", "campaignRules", "ifTrueRules", "element$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$7", "L$8", "L$10"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConfigLogic.this.getAllActiveTreatmentPaywallIds(null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: ConfigLogic.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "NoVariantsFound", "InvalidState", "Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError$InvalidState;", "Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError$NoVariantsFound;", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static abstract class TriggerRuleError extends Exception {
        public /* synthetic */ TriggerRuleError(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: compiled from: ConfigLogic.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError$NoVariantsFound;", "Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError;", "<init>", "()V", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class NoVariantsFound extends TriggerRuleError {
            public static final NoVariantsFound INSTANCE = new NoVariantsFound();

            private NoVariantsFound() {
                super(null);
            }
        }

        private TriggerRuleError() {
        }

        /* JADX INFO: compiled from: ConfigLogic.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError$InvalidState;", "Lcom/superwall/sdk/config/ConfigLogic$TriggerRuleError;", "<init>", "()V", "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class InvalidState extends TriggerRuleError {
            public static final InvalidState INSTANCE = new InvalidState();

            private InvalidState() {
                super(null);
            }
        }
    }

    private ConfigLogic() {
    }

    /* JADX INFO: compiled from: ConfigLogic.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0016\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u0019\u0010\u000e\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J=\u0010\u000f\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u00032\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001R!\u0010\u0002\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR!\u0010\u0007\u001a\u0012\u0012\b\u0012\u00060\u0004j\u0002`\u0005\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/superwall/sdk/config/ConfigLogic$AssignmentOutcome;", "", "confirmed", "", "", "Lcom/superwall/sdk/models/triggers/ExperimentID;", "Lcom/superwall/sdk/models/triggers/Experiment$Variant;", "unconfirmed", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "getConfirmed", "()Ljava/util/Map;", "getUnconfirmed", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", InAppPurchaseConstants.METHOD_TO_STRING, "superwall_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final /* data */ class AssignmentOutcome {
        private final Map<String, Experiment.Variant> confirmed;
        private final Map<String, Experiment.Variant> unconfirmed;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ AssignmentOutcome copy$default(AssignmentOutcome assignmentOutcome, Map map, Map map2, int i, Object obj) {
            if ((i & 1) != 0) {
                map = assignmentOutcome.confirmed;
            }
            if ((i & 2) != 0) {
                map2 = assignmentOutcome.unconfirmed;
            }
            return assignmentOutcome.copy(map, map2);
        }

        public final Map<String, Experiment.Variant> component1() {
            return this.confirmed;
        }

        public final Map<String, Experiment.Variant> component2() {
            return this.unconfirmed;
        }

        public final AssignmentOutcome copy(Map<String, Experiment.Variant> confirmed, Map<String, Experiment.Variant> unconfirmed) {
            Intrinsics.checkNotNullParameter(confirmed, "confirmed");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            return new AssignmentOutcome(confirmed, unconfirmed);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AssignmentOutcome)) {
                return false;
            }
            AssignmentOutcome assignmentOutcome = (AssignmentOutcome) other;
            return Intrinsics.areEqual(this.confirmed, assignmentOutcome.confirmed) && Intrinsics.areEqual(this.unconfirmed, assignmentOutcome.unconfirmed);
        }

        public int hashCode() {
            return (this.confirmed.hashCode() * 31) + this.unconfirmed.hashCode();
        }

        public String toString() {
            return "AssignmentOutcome(confirmed=" + this.confirmed + ", unconfirmed=" + this.unconfirmed + ")";
        }

        public AssignmentOutcome(Map<String, Experiment.Variant> confirmed, Map<String, Experiment.Variant> unconfirmed) {
            Intrinsics.checkNotNullParameter(confirmed, "confirmed");
            Intrinsics.checkNotNullParameter(unconfirmed, "unconfirmed");
            this.confirmed = confirmed;
            this.unconfirmed = unconfirmed;
        }

        public final Map<String, Experiment.Variant> getConfirmed() {
            return this.confirmed;
        }

        public final Map<String, Experiment.Variant> getUnconfirmed() {
            return this.unconfirmed;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Experiment.Variant chooseVariant$default(ConfigLogic configLogic, List list, Function1 function1, int i, Object obj) throws TriggerRuleError {
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.superwall.sdk.config.ConfigLogic$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Integer.valueOf(ConfigLogic.chooseVariant$lambda$0((IntRange) obj2));
                }
            };
        }
        return configLogic.chooseVariant(list, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int chooseVariant$lambda$0(IntRange it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return RangesKt.random(it, Random.INSTANCE);
    }

    public final Experiment.Variant chooseVariant(List<VariantOption> variants, Function1<? super IntRange, Integer> randomiser) throws TriggerRuleError {
        Intrinsics.checkNotNullParameter(variants, "variants");
        Intrinsics.checkNotNullParameter(randomiser, "randomiser");
        if (variants.isEmpty()) {
            throw TriggerRuleError.NoVariantsFound.INSTANCE;
        }
        if (variants.size() == 1) {
            VariantOption variantOption = (VariantOption) CollectionsKt.first((List) variants);
            return new Experiment.Variant(variantOption.getId(), variantOption.getType(), variantOption.getPaywallId());
        }
        Iterator<T> it = variants.iterator();
        int percentage = 0;
        int percentage2 = 0;
        while (it.hasNext()) {
            percentage2 += ((VariantOption) it.next()).getPercentage();
        }
        if (percentage2 == 0) {
            VariantOption variantOption2 = variants.get(randomiser.invoke(RangesKt.until(0, variants.size())).intValue());
            return new Experiment.Variant(variantOption2.getId(), variantOption2.getType(), variantOption2.getPaywallId());
        }
        int iIntValue = randomiser.invoke(RangesKt.until(0, percentage2)).intValue();
        for (VariantOption variantOption3 : variants) {
            percentage += variantOption3.getPercentage();
            if (iIntValue < percentage) {
                return new Experiment.Variant(variantOption3.getId(), variantOption3.getType(), variantOption3.getPaywallId());
            }
        }
        throw TriggerRuleError.InvalidState.INSTANCE;
    }

    public final Set<List<TriggerRule>> getRulesPerCampaign(Set<Trigger> triggers) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        for (Trigger trigger : triggers) {
            TriggerRule triggerRule = (TriggerRule) CollectionsKt.firstOrNull((List) trigger.getRules());
            if (triggerRule != null) {
                String groupId = triggerRule.getExperiment().getGroupId();
                if (!linkedHashSet.contains(groupId)) {
                    linkedHashSet.add(groupId);
                    linkedHashSet2.add(trigger.getRules());
                }
            }
        }
        Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.configManager, "!!! groupedTriggerRules", null, null, 24, null);
        Logger.debug$default(Logger.INSTANCE, LogLevel.debug, LogScope.configManager, linkedHashSet2.toString(), null, null, 24, null);
        return linkedHashSet2;
    }

    public final AssignmentOutcome chooseAssignments(Set<Trigger> fromTriggers, Map<String, Experiment.Variant> confirmedAssignments) {
        Intrinsics.checkNotNullParameter(fromTriggers, "fromTriggers");
        Intrinsics.checkNotNullParameter(confirmedAssignments, "confirmedAssignments");
        Map mutableMap = MapsKt.toMutableMap(confirmedAssignments);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<List<TriggerRule>> it = getRulesPerCampaign(fromTriggers).iterator();
        while (it.hasNext()) {
            for (TriggerRule triggerRule : it.next()) {
                List<VariantOption> variants = triggerRule.getExperiment().getVariants();
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(variants, 10));
                Iterator<T> it2 = variants.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((VariantOption) it2.next()).getId());
                }
                Set set = CollectionsKt.toSet(arrayList);
                Experiment.Variant variant = (Experiment.Variant) mutableMap.get(triggerRule.getExperiment().getId());
                if (variant != null) {
                    if (!set.contains(variant.getId())) {
                        try {
                            linkedHashMap.put(triggerRule.getExperiment().getId(), chooseVariant$default(this, triggerRule.getExperiment().getVariants(), null, 2, null));
                            mutableMap.remove(triggerRule.getExperiment().getId());
                        } catch (TriggerRuleError unused) {
                            mutableMap.remove(triggerRule.getExperiment().getId());
                        }
                    }
                } else {
                    try {
                        linkedHashMap.put(triggerRule.getExperiment().getId(), chooseVariant$default(this, triggerRule.getExperiment().getVariants(), null, 2, null));
                    } catch (TriggerRuleError unused2) {
                    }
                }
            }
        }
        return new AssignmentOutcome(mutableMap, linkedHashMap);
    }

    public final AssignmentOutcome move(ConfirmableAssignment newAssignment, Map<String, Experiment.Variant> unconfirmedAssignments, Map<String, Experiment.Variant> confirmedAssignments) {
        Intrinsics.checkNotNullParameter(newAssignment, "newAssignment");
        Intrinsics.checkNotNullParameter(unconfirmedAssignments, "unconfirmedAssignments");
        Intrinsics.checkNotNullParameter(confirmedAssignments, "confirmedAssignments");
        Map mutableMap = MapsKt.toMutableMap(confirmedAssignments);
        mutableMap.put(newAssignment.getExperimentId(), newAssignment.getVariant());
        Map mutableMap2 = MapsKt.toMutableMap(unconfirmedAssignments);
        mutableMap2.remove(newAssignment.getExperimentId());
        return new AssignmentOutcome(mutableMap, mutableMap2);
    }

    public final Set<Trigger> filterTriggers(Set<Trigger> triggers, PreloadingDisabled preloadingDisabled) {
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter(preloadingDisabled, "preloadingDisabled");
        if (preloadingDisabled.getAll()) {
            return SetsKt.emptySet();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : triggers) {
            if (!preloadingDisabled.getTriggers().contains(((Trigger) obj).getEventName())) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList);
    }

    public final AssignmentOutcome transferAssignmentsFromServerToDisk(List<Assignment> assignments, Set<Trigger> triggers, Map<String, Experiment.Variant> confirmedAssignments, Map<String, Experiment.Variant> unconfirmedAssignments) {
        Object next;
        Intrinsics.checkNotNullParameter(assignments, "assignments");
        Intrinsics.checkNotNullParameter(triggers, "triggers");
        Intrinsics.checkNotNullParameter(confirmedAssignments, "confirmedAssignments");
        Intrinsics.checkNotNullParameter(unconfirmedAssignments, "unconfirmedAssignments");
        Map mutableMap = MapsKt.toMutableMap(confirmedAssignments);
        Map mutableMap2 = MapsKt.toMutableMap(unconfirmedAssignments);
        for (Assignment assignment : assignments) {
            Iterator<T> it = triggers.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<TriggerRule> rules = ((Trigger) next).getRules();
                if (!(rules instanceof Collection) || !rules.isEmpty()) {
                    Iterator<T> it2 = rules.iterator();
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(((TriggerRule) it2.next()).getExperiment().getId(), assignment.getExperimentId())) {
                            break;
                        }
                    }
                }
            }
            Trigger trigger = (Trigger) next;
            if (trigger != null) {
                List<TriggerRule> rules2 = trigger.getRules();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it3 = rules2.iterator();
                while (it3.hasNext()) {
                    List<VariantOption> variants = ((TriggerRule) it3.next()).getExperiment().getVariants();
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : variants) {
                        if (Intrinsics.areEqual(((VariantOption) obj).getId(), assignment.getVariantId())) {
                            arrayList2.add(obj);
                        }
                    }
                    CollectionsKt.addAll(arrayList, arrayList2);
                }
                VariantOption variantOption = (VariantOption) CollectionsKt.firstOrNull((List) arrayList);
                if (variantOption != null) {
                    mutableMap.put(assignment.getExperimentId(), variantOption.toVariant());
                    mutableMap2.remove(assignment.getExperimentId());
                }
            }
        }
        return new AssignmentOutcome(mutableMap, mutableMap2);
    }

    public final Paywall getStaticPaywall(String withId, Config config, String deviceLocale) {
        String str;
        Intrinsics.checkNotNullParameter(deviceLocale, "deviceLocale");
        Object obj = null;
        if (withId == null || config == null || config.getLocales().contains(deviceLocale) || (str = (String) CollectionsKt.firstOrNull(StringsKt.split$default((CharSequence) deviceLocale, new String[]{"_"}, false, 0, 6, (Object) null))) == null) {
            return null;
        }
        if (!Intrinsics.areEqual(str, "en") && config.getLocales().contains(str)) {
            return null;
        }
        Iterator<T> it = config.getPaywalls().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((Paywall) next).getIdentifier(), withId)) {
                obj = next;
                break;
            }
        }
        return (Paywall) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0120 A[PHI: r1 r5 r6 r8 r9 r10 r11 r12 r13 r14 r15
      0x0120: PHI (r1v16 com.superwall.sdk.config.ConfigLogic$getAllActiveTreatmentPaywallIds$1) = 
      (r1v13 com.superwall.sdk.config.ConfigLogic$getAllActiveTreatmentPaywallIds$1)
      (r1v17 com.superwall.sdk.config.ConfigLogic$getAllActiveTreatmentPaywallIds$1)
     binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r5v12 java.util.Map<java.lang.String, com.superwall.sdk.models.triggers.Experiment$Variant>) = 
      (r5v9 java.util.Map<java.lang.String, com.superwall.sdk.models.triggers.Experiment$Variant>)
      (r5v13 java.util.Map<java.lang.String, com.superwall.sdk.models.triggers.Experiment$Variant>)
     binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r6v8 com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating) = 
      (r6v5 com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating)
      (r6v9 com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.ExpressionEvaluating)
     binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r8v6 java.util.Iterator) = (r8v4 java.util.Iterator), (r8v7 java.util.Iterator) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r9v21 java.util.List) = (r9v3 java.util.List), (r9v22 java.util.List) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r10v6 java.util.List) = (r10v3 java.util.List), (r10v7 java.util.List) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r11v11 java.util.Iterator) = (r11v3 java.util.Iterator), (r11v12 java.util.Iterator) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r12v13 java.util.Set) = (r12v4 java.util.Set), (r12v14 java.util.Set) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r13v9 java.util.Set) = (r13v7 java.util.Set), (r13v10 java.util.Set) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r14v10 java.util.Set) = (r14v3 java.util.Set), (r14v11 java.util.Set) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r15v11 kotlin.jvm.internal.Ref$ObjectRef) = (r15v1 kotlin.jvm.internal.Ref$ObjectRef), (r15v12 kotlin.jvm.internal.Ref$ObjectRef) binds: [B:28:0x010b, B:35:0x0150] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x010b -> B:29:0x0120). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x014b -> B:34:0x014e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getAllActiveTreatmentPaywallIds(Set<Trigger> set, Map<String, Experiment.Variant> map, Map<String, Experiment.Variant> map2, ExpressionEvaluating expressionEvaluating, Continuation<? super Set<String>> continuation) {
        AnonymousClass1 anonymousClass1;
        Set linkedHashSet;
        Set linkedHashSet2;
        Set set2;
        Iterator it;
        Ref.ObjectRef objectRef;
        AnonymousClass1 anonymousClass12;
        Map<String, Experiment.Variant> map3;
        ExpressionEvaluating expressionEvaluating2;
        Map<String, Experiment.Variant> map4;
        String id;
        RawExperiment experiment;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object objEvaluateExpression = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        int i2 = 10;
        if (i == 0) {
            ResultKt.throwOnFailure(objEvaluateExpression);
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = MapsKt.toMutableMap(map);
            Set set3 = CollectionsKt.toSet(((Map) objectRef2.element).keySet());
            Set<List<TriggerRule>> rulesPerCampaign = getRulesPerCampaign(set);
            linkedHashSet = new LinkedHashSet();
            linkedHashSet2 = new LinkedHashSet();
            set2 = set3;
            it = rulesPerCampaign.iterator();
            objectRef = objectRef2;
            anonymousClass12 = anonymousClass1;
            map3 = map2;
            expressionEvaluating2 = expressionEvaluating;
            if (!it.hasNext()) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object next = anonymousClass1.L$10;
            Iterator it2 = (Iterator) anonymousClass1.L$9;
            List list = (List) anonymousClass1.L$8;
            List list2 = (List) anonymousClass1.L$7;
            Iterator it3 = (Iterator) anonymousClass1.L$6;
            Set set4 = (Set) anonymousClass1.L$5;
            Set set5 = (Set) anonymousClass1.L$4;
            Set set6 = (Set) anonymousClass1.L$3;
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) anonymousClass1.L$2;
            ExpressionEvaluating expressionEvaluating3 = (ExpressionEvaluating) anonymousClass1.L$1;
            Map<String, Experiment.Variant> map5 = (Map) anonymousClass1.L$0;
            ResultKt.throwOnFailure(objEvaluateExpression);
            if (!(objEvaluateExpression instanceof TriggerRuleOutcome.Match)) {
                if (it2.hasNext()) {
                    next = null;
                } else {
                    next = it2.next();
                    anonymousClass1.L$0 = map5;
                    anonymousClass1.L$1 = expressionEvaluating3;
                    anonymousClass1.L$2 = objectRef3;
                    anonymousClass1.L$3 = set6;
                    anonymousClass1.L$4 = set5;
                    anonymousClass1.L$5 = set4;
                    anonymousClass1.L$6 = it3;
                    anonymousClass1.L$7 = list2;
                    anonymousClass1.L$8 = list;
                    anonymousClass1.L$9 = it2;
                    anonymousClass1.L$10 = next;
                    anonymousClass1.label = 1;
                    objEvaluateExpression = expressionEvaluating3.evaluateExpression((TriggerRule) next, null, anonymousClass1);
                    if (objEvaluateExpression == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    if (!(objEvaluateExpression instanceof TriggerRuleOutcome.Match)) {
                    }
                }
            }
            Map<String, Experiment.Variant> map6 = map5;
            it = it3;
            anonymousClass12 = anonymousClass1;
            expressionEvaluating2 = expressionEvaluating3;
            List list3 = list2;
            linkedHashSet2 = set4;
            set2 = set6;
            TriggerRule triggerRule = (TriggerRule) next;
            List list4 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                arrayList.add(((TriggerRule) it4.next()).getExperiment().getId());
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                String str = (String) obj;
                if (triggerRule == null || (experiment = triggerRule.getExperiment()) == null) {
                    map4 = map6;
                    id = null;
                } else {
                    map4 = map6;
                    id = experiment.getId();
                }
                if (!Intrinsics.areEqual(str, id)) {
                    arrayList2.add(obj);
                }
                map6 = map4;
            }
            Map<String, Experiment.Variant> map7 = map6;
            ArrayList arrayList3 = arrayList2;
            ArrayList arrayList4 = new ArrayList();
            for (Object obj2 : list3) {
                if (((TriggerRule) obj2).getPreload().getBehavior() == TriggerPreloadBehavior.NEVER) {
                    arrayList4.add(obj2);
                }
            }
            ArrayList arrayList5 = arrayList4;
            ArrayList arrayList6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList5, 10));
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                arrayList6.add(((TriggerRule) it5.next()).getExperiment().getId());
            }
            linkedHashSet2.addAll(CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList6));
            map3 = map7;
            linkedHashSet = set5;
            i2 = 10;
            objectRef = objectRef3;
            if (!it.hasNext()) {
                List list5 = (List) it.next();
                List list6 = list5;
                ArrayList arrayList7 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, i2));
                Iterator it6 = list6.iterator();
                while (it6.hasNext()) {
                    arrayList7.add(((TriggerRule) it6.next()).getExperiment().getId());
                }
                linkedHashSet.addAll(arrayList7);
                ArrayList arrayList8 = new ArrayList();
                for (Object obj3 : list6) {
                    if (((TriggerRule) obj3).getPreload().getBehavior() == TriggerPreloadBehavior.IF_TRUE) {
                        arrayList8.add(obj3);
                    }
                }
                ArrayList arrayList9 = arrayList8;
                Iterator it7 = arrayList9.iterator();
                set5 = linkedHashSet;
                list = arrayList9;
                objectRef3 = objectRef;
                set6 = set2;
                set4 = linkedHashSet2;
                list2 = list5;
                expressionEvaluating3 = expressionEvaluating2;
                anonymousClass1 = anonymousClass12;
                it3 = it;
                map5 = map3;
                it2 = it7;
                if (it2.hasNext()) {
                }
            } else {
                Iterator it8 = CollectionsKt.subtract(set2, linkedHashSet).iterator();
                while (it8.hasNext()) {
                    ((Map) objectRef.element).remove((String) it8.next());
                }
                Map mutableMap = MapsKt.toMutableMap(MapsKt.plus((Map) objectRef.element, map3));
                Iterator it9 = linkedHashSet2.iterator();
                while (it9.hasNext()) {
                    mutableMap.remove((String) it9.next());
                }
                Collection<Experiment.Variant> collectionValues = mutableMap.values();
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                for (Experiment.Variant variant : collectionValues) {
                    if (variant.getType() == Experiment.Variant.VariantType.TREATMENT && variant.getPaywallId() != null) {
                        linkedHashSet3.add(variant.getPaywallId());
                    }
                }
                return linkedHashSet3;
            }
        }
    }

    public final Set<String> getActiveTreatmentPaywallIds(Set<Trigger> forTriggers, Map<String, Experiment.Variant> confirmedAssignments, Map<String, Experiment.Variant> unconfirmedAssignments) {
        String paywallId;
        Intrinsics.checkNotNullParameter(forTriggers, "forTriggers");
        Intrinsics.checkNotNullParameter(confirmedAssignments, "confirmedAssignments");
        Intrinsics.checkNotNullParameter(unconfirmedAssignments, "unconfirmedAssignments");
        Map mapPlus = MapsKt.plus(confirmedAssignments, unconfirmedAssignments);
        Set<List<TriggerRule>> rulesPerCampaign = getRulesPerCampaign(forTriggers);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = rulesPerCampaign.iterator();
        while (it.hasNext()) {
            List list = (List) it.next();
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TriggerRule) it2.next()).getExperiment().getId());
            }
            CollectionsKt.addAll(arrayList, arrayList2);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Experiment.Variant variant = (Experiment.Variant) mapPlus.get((String) it3.next());
            if (variant != null && variant.getType() == Experiment.Variant.VariantType.TREATMENT && (paywallId = variant.getPaywallId()) != null) {
                linkedHashSet.add(paywallId);
            }
        }
        return linkedHashSet;
    }

    public final Map<String, Trigger> getTriggersByEventName(Set<Trigger> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Set<Trigger> set = from;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
        for (Object obj : set) {
            linkedHashMap.put(((Trigger) obj).getEventName(), obj);
        }
        return linkedHashMap;
    }

    public final Map<String, Set<Entitlement>> extractEntitlementsByProductId(List<ProductItem> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<ProductItem> list = from;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (ProductItem productItem : list) {
            Pair pair = TuplesKt.to(productItem.getFullProductId(), productItem.getEntitlements());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public final Map<String, Set<Entitlement>> extractEntitlementsByProductIdFromCrossplatform(List<CrossplatformProduct> from) {
        Intrinsics.checkNotNullParameter(from, "from");
        List<CrossplatformProduct> list = from;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (CrossplatformProduct crossplatformProduct : list) {
            Pair pair = TuplesKt.to(crossplatformProduct.getFullProductId(), CollectionsKt.toSet(crossplatformProduct.getEntitlements()));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }
}
