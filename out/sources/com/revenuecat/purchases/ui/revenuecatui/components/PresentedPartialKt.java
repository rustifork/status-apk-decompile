package com.revenuecat.purchases.ui.revenuecatui.components;

import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.paywalls.components.common.ComponentOverride;
import com.revenuecat.purchases.ui.revenuecatui.composables.OfferEligibility;
import com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyList;
import com.revenuecat.purchases.ui.revenuecatui.helpers.Result;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PresentedPartial.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001aG\u0010\u0006\u001a\u0004\u0018\u0001H\u0007\"\u000e\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\n0\t2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\u0010\u0010\u001a5\u0010\u0011\u001a\u0004\u0018\u0001H\u0007\"\u000e\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\b*\n\u0012\u0004\u0012\u0002H\u0007\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u0001H\u0007H\u0002¢\u0006\u0002\u0010\u0013\u001a:\u0010\u0014\u001a\u00020\u0015\"\u000e\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\b*\b\u0012\u0004\u0012\u0002H\u00070\n2\u0006\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002\u001ap\u0010\u0016\u001a\u001a\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\n0\t\u0012\u0004\u0012\u00020\u00190\u0017\"\b\b\u0000\u0010\u0007*\u00020\u001a\"\u000e\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00180\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00070\u001b0\t2$\u0010\u001c\u001a \u0012\u0004\u0012\u0002H\u0007\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u0002H\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u001e0\u00170\u001dH\u0000\"\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u001f"}, d2 = {"applicableConditions", "", "Lcom/revenuecat/purchases/paywalls/components/common/ComponentOverride$Condition;", "Lcom/revenuecat/purchases/ui/revenuecatui/components/ScreenCondition;", "getApplicableConditions", "(Lcom/revenuecat/purchases/ui/revenuecatui/components/ScreenCondition;)Ljava/util/Set;", "buildPresentedPartial", "T", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;", "", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedOverride;", "windowSize", "offerEligibility", "Lcom/revenuecat/purchases/ui/revenuecatui/composables/OfferEligibility;", "state", "Lcom/revenuecat/purchases/ui/revenuecatui/components/ComponentViewState;", "(Ljava/util/List;Lcom/revenuecat/purchases/ui/revenuecatui/components/ScreenCondition;Lcom/revenuecat/purchases/ui/revenuecatui/composables/OfferEligibility;Lcom/revenuecat/purchases/ui/revenuecatui/components/ComponentViewState;)Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;", "combineOrReplace", "with", "(Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;)Lcom/revenuecat/purchases/ui/revenuecatui/components/PresentedPartial;", "shouldApply", "", "toPresentedOverrides", "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/Result;", "P", "Lcom/revenuecat/purchases/ui/revenuecatui/errors/PaywallValidationError;", "Lcom/revenuecat/purchases/paywalls/components/PartialComponent;", "Lcom/revenuecat/purchases/paywalls/components/common/ComponentOverride;", ViewProps.TRANSFORM, "Lkotlin/Function1;", "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/NonEmptyList;", "revenuecatui_defaultsBc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PresentedPartialKt {

    /* JADX INFO: compiled from: PresentedPartial.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ScreenCondition.values().length];
            try {
                iArr[ScreenCondition.COMPACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ScreenCondition.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ScreenCondition.EXPANDED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final <T extends PresentedPartial<T>> T combineOrReplace(PresentedPartial<T> presentedPartial, T t) {
        T t2;
        return (presentedPartial == null || (t2 = (T) presentedPartial.combine(t)) == null) ? t : t2;
    }

    public static final /* synthetic */ Result toPresentedOverrides(List list, Function1 transform) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        List<ComponentOverride> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (ComponentOverride componentOverride : list2) {
            Result result = (Result) transform.invoke(componentOverride.getProperties());
            if (result instanceof Result.Success) {
                arrayList.add(new PresentedOverride(componentOverride.getConditions(), (PresentedPartial) ((Result.Success) result).getValue()));
            } else {
                if (result instanceof Result.Error) {
                    return new Result.Error(((NonEmptyList) ((Result.Error) result).getValue()).getHead());
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return new Result.Success(arrayList);
    }

    public static final /* synthetic */ PresentedPartial buildPresentedPartial(List list, ScreenCondition windowSize, OfferEligibility offerEligibility, ComponentViewState state) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        Intrinsics.checkNotNullParameter(offerEligibility, "offerEligibility");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator it = list.iterator();
        PresentedPartial presentedPartialCombineOrReplace = null;
        while (it.hasNext()) {
            PresentedOverride presentedOverride = (PresentedOverride) it.next();
            if (shouldApply(presentedOverride, windowSize, offerEligibility, state)) {
                presentedPartialCombineOrReplace = combineOrReplace(presentedPartialCombineOrReplace, presentedOverride.getProperties());
            }
        }
        return presentedPartialCombineOrReplace;
    }

    private static final <T extends PresentedPartial<T>> boolean shouldApply(PresentedOverride<T> presentedOverride, ScreenCondition screenCondition, OfferEligibility offerEligibility, ComponentViewState componentViewState) {
        Iterator it = presentedOverride.getConditions().iterator();
        while (true) {
            if (!it.hasNext()) {
                return true;
            }
            ComponentOverride.Condition condition = (ComponentOverride.Condition) it.next();
            if (Intrinsics.areEqual(condition, ComponentOverride.Condition.Compact.INSTANCE) ? true : Intrinsics.areEqual(condition, ComponentOverride.Condition.Medium.INSTANCE) ? true : Intrinsics.areEqual(condition, ComponentOverride.Condition.Expanded.INSTANCE)) {
                if (!getApplicableConditions(screenCondition).contains(condition)) {
                    return false;
                }
            } else if (Intrinsics.areEqual(condition, ComponentOverride.Condition.MultiplePhaseOffers.INSTANCE)) {
                if (!offerEligibility.getHasMultipleDiscountedPhases()) {
                    return false;
                }
            } else if (Intrinsics.areEqual(condition, ComponentOverride.Condition.IntroOffer.INSTANCE)) {
                if (!offerEligibility.isIntroOffer()) {
                    return false;
                }
            } else if (Intrinsics.areEqual(condition, ComponentOverride.Condition.Selected.INSTANCE)) {
                if (componentViewState != ComponentViewState.SELECTED) {
                    return false;
                }
            } else if (Intrinsics.areEqual(condition, ComponentOverride.Condition.PromoOffer.INSTANCE)) {
                if (!offerEligibility.isPromoOffer()) {
                    return false;
                }
            } else if (Intrinsics.areEqual(condition, ComponentOverride.Condition.Unsupported.INSTANCE)) {
                return false;
            }
        }
    }

    private static final Set<ComponentOverride.Condition> getApplicableConditions(ScreenCondition screenCondition) {
        int i = WhenMappings.$EnumSwitchMapping$0[screenCondition.ordinal()];
        if (i == 1) {
            return SetsKt.setOf(ComponentOverride.Condition.Compact.INSTANCE);
        }
        if (i == 2) {
            return SetsKt.setOf((Object[]) new ComponentOverride.Condition[]{ComponentOverride.Condition.Compact.INSTANCE, ComponentOverride.Condition.Medium.INSTANCE});
        }
        if (i == 3) {
            return SetsKt.setOf((Object[]) new ComponentOverride.Condition[]{ComponentOverride.Condition.Compact.INSTANCE, ComponentOverride.Condition.Medium.INSTANCE, ComponentOverride.Condition.Expanded.INSTANCE});
        }
        throw new NoWhenBranchMatchedException();
    }
}
