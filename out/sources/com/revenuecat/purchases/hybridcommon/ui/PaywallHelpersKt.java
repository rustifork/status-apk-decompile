package com.revenuecat.purchases.hybridcommon.ui;

import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.hybridcommon.ui.PaywallFragment;
import com.revenuecat.purchases.hybridcommon.ui.PaywallSource;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PaywallHelpers.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001aA\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007¢\u0006\u0002\u0010\f\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u000f"}, d2 = {"presentPaywallFromFragment", "", "activity", "Landroidx/fragment/app/FragmentActivity;", "paywallResultListener", "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;", "requiredEntitlementIdentifier", "", "shouldDisplayDismissButton", "", "offering", "Lcom/revenuecat/purchases/Offering;", "(Landroidx/fragment/app/FragmentActivity;Lcom/revenuecat/purchases/hybridcommon/ui/PaywallResultListener;Ljava/lang/String;Ljava/lang/Boolean;Lcom/revenuecat/purchases/Offering;)V", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/revenuecat/purchases/hybridcommon/ui/PresentPaywallOptions;", "hybridcommon-ui_bc8Release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class PaywallHelpersKt {
    @Deprecated(message = "Use presentPaywallFromFragment with Options instead", replaceWith = @ReplaceWith(expression = "presentPaywallFromFragment(fragment, options)", imports = {"com.revenuecat.purchases.hybridcommon.ui.presentPaywallFromFragment"}))
    public static final void presentPaywallFromFragment(FragmentActivity activity, PaywallResultListener paywallResultListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paywallResultListener, "paywallResultListener");
        presentPaywallFromFragment$default(activity, paywallResultListener, null, null, null, 28, null);
    }

    @Deprecated(message = "Use presentPaywallFromFragment with Options instead", replaceWith = @ReplaceWith(expression = "presentPaywallFromFragment(fragment, options)", imports = {"com.revenuecat.purchases.hybridcommon.ui.presentPaywallFromFragment"}))
    public static final void presentPaywallFromFragment(FragmentActivity activity, PaywallResultListener paywallResultListener, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paywallResultListener, "paywallResultListener");
        presentPaywallFromFragment$default(activity, paywallResultListener, str, null, null, 24, null);
    }

    @Deprecated(message = "Use presentPaywallFromFragment with Options instead", replaceWith = @ReplaceWith(expression = "presentPaywallFromFragment(fragment, options)", imports = {"com.revenuecat.purchases.hybridcommon.ui.presentPaywallFromFragment"}))
    public static final void presentPaywallFromFragment(FragmentActivity activity, PaywallResultListener paywallResultListener, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paywallResultListener, "paywallResultListener");
        presentPaywallFromFragment$default(activity, paywallResultListener, str, bool, null, 16, null);
    }

    public static /* synthetic */ void presentPaywallFromFragment$default(FragmentActivity fragmentActivity, PaywallResultListener paywallResultListener, String str, Boolean bool, Offering offering, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            bool = null;
        }
        if ((i & 16) != 0) {
            offering = null;
        }
        presentPaywallFromFragment(fragmentActivity, paywallResultListener, str, bool, offering);
    }

    @Deprecated(message = "Use presentPaywallFromFragment with Options instead", replaceWith = @ReplaceWith(expression = "presentPaywallFromFragment(fragment, options)", imports = {"com.revenuecat.purchases.hybridcommon.ui.presentPaywallFromFragment"}))
    public static final void presentPaywallFromFragment(FragmentActivity activity, PaywallResultListener paywallResultListener, String str, Boolean bool, Offering offering) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(paywallResultListener, "paywallResultListener");
        presentPaywallFromFragment(activity, new PresentPaywallOptions(paywallResultListener, offering != null ? new PaywallSource.Offering(offering) : PaywallSource.DefaultOffering.INSTANCE, str, bool, null, null, null, null, 240, null));
    }

    public static final void presentPaywallFromFragment(final FragmentActivity activity, final PresentPaywallOptions options) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(options, "options");
        final String strValueOf = String.valueOf(System.identityHashCode(options.getPaywallResultListener()));
        if (options.getPaywallListener() != null || options.getPurchaseLogic() != null) {
            PaywallFragmentNonSerializableArgsStore.INSTANCE.put(strValueOf, new PaywallFragmentNonSerializableArgs(options.getPaywallListener(), options.getPurchaseLogic()));
        }
        activity.runOnUiThread(new Runnable() { // from class: com.revenuecat.purchases.hybridcommon.ui.PaywallHelpersKt$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PaywallHelpersKt.presentPaywallFromFragment$lambda$3$lambda$2(activity, strValueOf, options, options);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void presentPaywallFromFragment$lambda$3$lambda$2(final FragmentActivity fragmentActivity, final String str, final PresentPaywallOptions presentPaywallOptions, PresentPaywallOptions presentPaywallOptions2) {
        fragmentActivity.getSupportFragmentManager().setFragmentResultListener(str, fragmentActivity, new FragmentResultListener() { // from class: com.revenuecat.purchases.hybridcommon.ui.PaywallHelpersKt$$ExternalSyntheticLambda0
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str2, Bundle bundle) {
                PaywallHelpersKt.presentPaywallFromFragment$lambda$3$lambda$2$lambda$1(presentPaywallOptions, fragmentActivity, str, str2, bundle);
            }
        });
        if (fragmentActivity.getLifecycle().getState().isAtLeast(Lifecycle.State.STARTED)) {
            fragmentActivity.getSupportFragmentManager().beginTransaction().add(PaywallFragment.INSTANCE.newInstance(str, presentPaywallOptions.getRequiredEntitlementIdentifier(), presentPaywallOptions.getShouldDisplayDismissButton(), presentPaywallOptions.getPaywallSource(), presentPaywallOptions.getFontFamily(), presentPaywallOptions.getCustomVariables()), PaywallFragment.tag).commit();
        } else {
            Log.w("Purchases", "Tried to present a paywall while the activity was paused or finished. Not presenting.");
            presentPaywallOptions2.getPaywallResultListener().onPaywallResult(HybridPurchaseLogicBridge.RESULT_ERROR);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void presentPaywallFromFragment$lambda$3$lambda$2$lambda$1(PresentPaywallOptions presentPaywallOptions, FragmentActivity fragmentActivity, String str, String str2, Bundle result) {
        Intrinsics.checkNotNullParameter(str2, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(result, "result");
        String string = result.getString(PaywallFragment.ResultKey.PAYWALL_RESULT.getKey());
        if (string == null) {
            throw new IllegalStateException("PaywallResult not found in result bundle.".toString());
        }
        presentPaywallOptions.getPaywallResultListener().onPaywallResult(string);
        fragmentActivity.getSupportFragmentManager().clearFragmentResultListener(str);
    }
}
