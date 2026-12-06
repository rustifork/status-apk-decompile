package com.revenuecat.purchases.ui.revenuecatui.data;

import android.app.Activity;
import android.os.LocaleList;
import androidx.compose.material3.ColorScheme;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.os.LocaleListCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.revenuecat.purchases.CustomerInfo;
import com.revenuecat.purchases.Offering;
import com.revenuecat.purchases.Offerings;
import com.revenuecat.purchases.Package;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.PurchaseParams;
import com.revenuecat.purchases.PurchaseResult;
import com.revenuecat.purchases.PurchasesAreCompletedBy;
import com.revenuecat.purchases.PurchasesError;
import com.revenuecat.purchases.PurchasesErrorCode;
import com.revenuecat.purchases.PurchasesException;
import com.revenuecat.purchases.UiConfig;
import com.revenuecat.purchases.models.GoogleStoreProduct;
import com.revenuecat.purchases.models.StoreProduct;
import com.revenuecat.purchases.models.SubscriptionOption;
import com.revenuecat.purchases.paywalls.PaywallData;
import com.revenuecat.purchases.paywalls.components.common.ExitOffer;
import com.revenuecat.purchases.paywalls.components.common.ExitOffers;
import com.revenuecat.purchases.paywalls.components.common.PaywallComponentsData;
import com.revenuecat.purchases.paywalls.components.common.ProductChangeConfig;
import com.revenuecat.purchases.paywalls.events.ExitOfferType;
import com.revenuecat.purchases.paywalls.events.PaywallEvent;
import com.revenuecat.purchases.paywalls.events.PaywallEventType;
import com.revenuecat.purchases.ui.revenuecatui.CustomVariableValue;
import com.revenuecat.purchases.ui.revenuecatui.OfferingSelection;
import com.revenuecat.purchases.ui.revenuecatui.PaywallListener;
import com.revenuecat.purchases.ui.revenuecatui.PaywallMode;
import com.revenuecat.purchases.ui.revenuecatui.PaywallModeKt;
import com.revenuecat.purchases.ui.revenuecatui.PaywallOptions;
import com.revenuecat.purchases.ui.revenuecatui.PurchaseLogic;
import com.revenuecat.purchases.ui.revenuecatui.PurchaseLogicResult;
import com.revenuecat.purchases.ui.revenuecatui.components.PaywallAction;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallState;
import com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel;
import com.revenuecat.purchases.ui.revenuecatui.data.PurchasesType;
import com.revenuecat.purchases.ui.revenuecatui.data.processed.TemplateConfiguration;
import com.revenuecat.purchases.ui.revenuecatui.data.processed.VariableDataProvider;
import com.revenuecat.purchases.ui.revenuecatui.errors.PaywallValidationError;
import com.revenuecat.purchases.ui.revenuecatui.extensions.PackageExtensionsKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.LocaleHelpersKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.Logger;
import com.revenuecat.purchases.ui.revenuecatui.helpers.NonEmptyList;
import com.revenuecat.purchases.ui.revenuecatui.helpers.OfferingToStateMapperKt;
import com.revenuecat.purchases.ui.revenuecatui.helpers.PaywallValidationResult;
import com.revenuecat.purchases.ui.revenuecatui.helpers.ResolvedOffer;
import com.revenuecat.purchases.ui.revenuecatui.helpers.ResourceProvider;
import com.revenuecat.purchases.ui.revenuecatui.strings.PaywallValidationErrorStrings;
import com.revenuecat.purchases.ui.revenuecatui.utils.Resumable;
import com.revenuecat.purchases.ui.revenuecatui.utils.URIExtensionsKt;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: PaywallViewModel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BY\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000e\u0012\b\b\u0002\u0010\u0010\u001a\u00020\f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J*\u0010E\u001a\u00020 2\u0006\u0010F\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010+\u001a\u00020,H\u0002J\b\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020JH\u0016J\n\u0010L\u001a\u0004\u0018\u000100H\u0002J\u001c\u0010M\u001a\u000e\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020O0N2\u0006\u0010F\u001a\u00020\u001dH\u0002J\b\u0010P\u001a\u00020JH\u0002J\b\u0010Q\u001a\u00020\u001bH\u0002J\u0012\u0010R\u001a\u0004\u0018\u00010H2\u0006\u0010S\u001a\u00020TH\u0016J*\u0010U\u001a\u00020J2\u0006\u0010V\u001a\u00020W2\b\u0010X\u001a\u0004\u0018\u00010Y2\b\u0010Z\u001a\u0004\u0018\u00010[H\u0096@¢\u0006\u0002\u0010\\J\u000e\u0010]\u001a\u00020JH\u0096@¢\u0006\u0002\u0010^J\b\u0010_\u001a\u00020JH\u0016J4\u0010`\u001a\u00020J2\u0006\u0010V\u001a\u00020W2\u0006\u0010a\u001a\u00020Y2\n\b\u0002\u0010b\u001a\u0004\u0018\u00010c2\b\u0010d\u001a\u0004\u0018\u00010eH\u0082@¢\u0006\u0002\u0010fJ*\u0010g\u001a\u00020J2\u0006\u0010V\u001a\u00020W2\b\u0010h\u001a\u0004\u0018\u00010i2\b\u0010b\u001a\u0004\u0018\u00010cH\u0082@¢\u0006\u0002\u0010jJ\b\u0010k\u001a\u00020JH\u0016J\u0012\u0010l\u001a\u00020J2\b\u0010V\u001a\u0004\u0018\u00010WH\u0016J\u0018\u0010m\u001a\u00020J2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010n\u001a\u00020\fH\u0016J\b\u0010o\u001a\u00020JH\u0016J\b\u0010p\u001a\u00020JH\u0016J\u0010\u0010q\u001a\u00020J2\u0006\u0010r\u001a\u00020sH\u0016J\u0010\u0010t\u001a\u00020J2\u0006\u0010u\u001a\u00020vH\u0002J\u0018\u0010w\u001a\u00020J2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020HH\u0016J\b\u0010{\u001a\u00020JH\u0002J\b\u0010|\u001a\u00020JH\u0002J\b\u0010}\u001a\u00020JH\u0016J\u0019\u0010~\u001a\u00020J2\u0006\u0010\u007f\u001a\u00020Y2\u0007\u0010\u0080\u0001\u001a\u00020\u0016H\u0002J\u0011\u0010\u0081\u0001\u001a\u00020J2\u0006\u0010\u007f\u001a\u00020YH\u0002J\u000f\u0010\u0082\u0001\u001a\u00020J2\u0006\u0010\u0007\u001a\u00020\bJ\t\u0010\u0083\u0001\u001a\u00020JH\u0002J\t\u0010\u0084\u0001\u001a\u00020JH\u0002J\t\u0010\u0085\u0001\u001a\u00020\fH\u0002J\u000f\u0010L\u001a\u0004\u0018\u000100*\u00030\u0086\u0001H\u0002J\u000f\u0010L\u001a\u0004\u0018\u000100*\u00030\u0087\u0001H\u0002J\u000e\u0010\u0088\u0001\u001a\u00030\u0089\u0001*\u00020\u001bH\u0002R\u0016\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\f0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00160\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010'\u001a\u0004\u0018\u00010(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001d0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010$R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00103\u001a\b\u0012\u0004\u0012\u00020\f0\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010$R\u0016\u00105\u001a\u0004\u0018\u0001068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b9\u0010:R\u001c\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020 0<8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010A\u001a\u00020B*\u00020\u001d8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010D¨\u0006\u008a\u0001"}, d2 = {"Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModelImpl;", "Landroidx/lifecycle/ViewModel;", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallViewModel;", "resourceProvider", "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;", "purchases", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PurchasesType;", SDKConstants.PARAM_GAME_REQUESTS_OPTIONS, "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;", "colorScheme", "Landroidx/compose/material3/ColorScheme;", "isDarkMode", "", "shouldDisplayBlock", "Lkotlin/Function1;", "Lcom/revenuecat/purchases/CustomerInfo;", "preview", "productChangeCalculator", "Lcom/revenuecat/purchases/ui/revenuecatui/data/ProductChangeCalculator;", "(Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;Lcom/revenuecat/purchases/ui/revenuecatui/data/PurchasesType;Lcom/revenuecat/purchases/ui/revenuecatui/PaywallOptions;Landroidx/compose/material3/ColorScheme;ZLkotlin/jvm/functions/Function1;ZLcom/revenuecat/purchases/ui/revenuecatui/data/ProductChangeCalculator;)V", "_actionError", "Landroidx/compose/runtime/MutableState;", "Lcom/revenuecat/purchases/PurchasesError;", "_actionInProgress", "_colorScheme", "Lkotlinx/coroutines/flow/MutableStateFlow;", "_lastLocaleList", "Landroidx/core/os/LocaleListCompat;", "_preloadedExitOffering", "Lcom/revenuecat/purchases/Offering;", "_purchaseCompleted", "_state", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState;", "actionError", "Landroidx/compose/runtime/State;", "getActionError", "()Landroidx/compose/runtime/State;", "actionInProgress", "getActionInProgress", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;", "getListener", "()Lcom/revenuecat/purchases/ui/revenuecatui/PaywallListener;", "mode", "Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;", "getMode", "()Lcom/revenuecat/purchases/ui/revenuecatui/PaywallMode;", "paywallPresentationData", "Lcom/revenuecat/purchases/paywalls/events/PaywallEvent$Data;", "preloadedExitOffering", "getPreloadedExitOffering", "purchaseCompleted", "getPurchaseCompleted", "purchaseLogic", "Lcom/revenuecat/purchases/ui/revenuecatui/PurchaseLogic;", "getPurchaseLogic", "()Lcom/revenuecat/purchases/ui/revenuecatui/PurchaseLogic;", "getResourceProvider", "()Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResourceProvider;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "variableDataProvider", "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/VariableDataProvider;", "presentedOfferingContext", "Lcom/revenuecat/purchases/PresentedOfferingContext;", "getPresentedOfferingContext", "(Lcom/revenuecat/purchases/Offering;)Lcom/revenuecat/purchases/PresentedOfferingContext;", "calculateState", "offering", "storefrontCountryCode", "", "clearActionError", "", "closePaywall", "createEventData", "extractDefaultCustomVariables", "", "Lcom/revenuecat/purchases/ui/revenuecatui/CustomVariableValue;", "finishAction", "getCurrentLocaleList", "getWebCheckoutUrl", "launchWebCheckout", "Lcom/revenuecat/purchases/ui/revenuecatui/components/PaywallAction$External$LaunchWebCheckout;", "handlePackagePurchase", "activity", "Landroid/app/Activity;", "pkg", "Lcom/revenuecat/purchases/Package;", "resolvedOffer", "Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResolvedOffer;", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/ui/revenuecatui/helpers/ResolvedOffer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRestorePurchases", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidateCustomerInfoCache", "performPurchase", "packageToPurchase", "productChangeConfig", "Lcom/revenuecat/purchases/paywalls/components/common/ProductChangeConfig;", "subscriptionOption", "Lcom/revenuecat/purchases/models/SubscriptionOption;", "(Landroid/app/Activity;Lcom/revenuecat/purchases/Package;Lcom/revenuecat/purchases/paywalls/components/common/ProductChangeConfig;Lcom/revenuecat/purchases/models/SubscriptionOption;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performPurchaseIfNecessary", "packageInfo", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components$SelectedPackageInfo;", "(Landroid/app/Activity;Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components$SelectedPackageInfo;Lcom/revenuecat/purchases/paywalls/components/common/ProductChangeConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "preloadExitOffering", "purchaseSelectedPackage", "refreshStateIfColorsChanged", "isDark", "refreshStateIfLocaleChanged", "restorePurchases", "selectPackage", "packageToSelect", "Lcom/revenuecat/purchases/ui/revenuecatui/data/processed/TemplateConfiguration$PackageInfo;", "track", "eventType", "Lcom/revenuecat/purchases/paywalls/events/PaywallEventType;", "trackExitOffer", "exitOfferType", "Lcom/revenuecat/purchases/paywalls/events/ExitOfferType;", "exitOfferingIdentifier", "trackPaywallCancel", "trackPaywallClose", "trackPaywallImpressionIfNeeded", "trackPaywallPurchaseError", "rcPackage", "error", "trackPaywallPurchaseInitiated", "updateOptions", "updateState", "validateState", "verifyNoActionInProgressOrStartAction", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Components;", "Lcom/revenuecat/purchases/ui/revenuecatui/data/PaywallState$Loaded$Legacy;", "toFrameworkLocaleList", "Landroid/os/LocaleList;", "revenuecatui_defaultsBc8Release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class PaywallViewModelImpl extends ViewModel implements PaywallViewModel {
    public static final int $stable = 0;
    private final MutableState<PurchasesError> _actionError;
    private final MutableState<Boolean> _actionInProgress;
    private final MutableStateFlow<ColorScheme> _colorScheme;
    private final MutableStateFlow<LocaleListCompat> _lastLocaleList;
    private final MutableState<Offering> _preloadedExitOffering;
    private final MutableState<Boolean> _purchaseCompleted;
    private final MutableStateFlow<PaywallState> _state;
    private boolean isDarkMode;
    private PaywallOptions options;
    private PaywallEvent.Data paywallPresentationData;
    private final ProductChangeCalculator productChangeCalculator;
    private final PurchasesType purchases;
    private final ResourceProvider resourceProvider;
    private final Function1<CustomerInfo, Boolean> shouldDisplayBlock;
    private final VariableDataProvider variableDataProvider;

    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PurchasesAreCompletedBy.values().length];
            try {
                iArr[PurchasesAreCompletedBy.MY_APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PurchasesAreCompletedBy.REVENUECAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$handlePackagePurchase$1, reason: invalid class name */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl", f = "PaywallViewModel.kt", i = {0, 1}, l = {TTAdConstant.DOWNLOAD_APP_INFO_CODE, TypedValues.CycleType.TYPE_WAVE_PERIOD}, m = "handlePackagePurchase", n = {"this", "this"}, s = {"L$0", "L$0"})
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
            return PaywallViewModelImpl.this.handlePackagePurchase(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$handleRestorePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl", f = "PaywallViewModel.kt", i = {0, 0, 1, 1, 2}, l = {340, FacebookRequestErrorClassification.EC_TOO_MANY_USER_ACTION_CALLS, 374}, m = "handleRestorePurchases", n = {"this", "customRestoreHandler", "this", "customerInfo", "this"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0"})
    static final class C56161 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C56161(Continuation<? super C56161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaywallViewModelImpl.this.handleRestorePurchases(this);
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performPurchase$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl", f = "PaywallViewModel.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 3, 3}, l = {FacebookRequestErrorClassification.ESC_APP_NOT_INSTALLED, 475, 484, 530}, m = "performPurchase", n = {"this", "activity", "packageToPurchase", "productChangeConfig", "subscriptionOption", "this", "activity", "packageToPurchase", "subscriptionOption", "customPurchaseHandler", "this", "packageToPurchase", "this", "packageToPurchase"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$0", "L$1"})
    static final class C56171 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C56171(Continuation<? super C56171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PaywallViewModelImpl.this.performPurchase(null, null, null, null, this);
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public ResourceProvider getResourceProvider() {
        return this.resourceProvider;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PaywallViewModelImpl(ResourceProvider resourceProvider, PurchasesImpl purchasesImpl, PaywallOptions paywallOptions, ColorScheme colorScheme, boolean z, Function1 function1, boolean z2, ProductChangeCalculator productChangeCalculator, int i, DefaultConstructorMarker defaultConstructorMarker) {
        PurchasesType purchasesImpl2 = (i & 2) != 0 ? new PurchasesImpl(null, 1, 0 == true ? 1 : 0) : purchasesImpl;
        this(resourceProvider, purchasesImpl2, paywallOptions, colorScheme, z, function1, (i & 64) != 0 ? false : z2, (i & 128) != 0 ? new ProductChangeCalculator(purchasesImpl2) : productChangeCalculator);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PaywallViewModelImpl(ResourceProvider resourceProvider, PurchasesType purchases, PaywallOptions options, ColorScheme colorScheme, boolean z, Function1<? super CustomerInfo, Boolean> function1, boolean z2, ProductChangeCalculator productChangeCalculator) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        Intrinsics.checkNotNullParameter(productChangeCalculator, "productChangeCalculator");
        this.resourceProvider = resourceProvider;
        this.purchases = purchases;
        this.options = options;
        this.isDarkMode = z;
        this.shouldDisplayBlock = function1;
        this.productChangeCalculator = productChangeCalculator;
        this.variableDataProvider = new VariableDataProvider(getResourceProvider(), z2);
        this._state = StateFlowKt.MutableStateFlow(PaywallState.Loading.INSTANCE);
        this._actionInProgress = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._actionError = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this._purchaseCompleted = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
        this._preloadedExitOffering = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
        this._lastLocaleList = StateFlowKt.MutableStateFlow(getCurrentLocaleList());
        this._colorScheme = StateFlowKt.MutableStateFlow(colorScheme);
        updateState();
        validateState();
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public StateFlow<PaywallState> getState() {
        return FlowKt.asStateFlow(this._state);
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public State<Boolean> getActionInProgress() {
        return this._actionInProgress;
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public State<PurchasesError> getActionError() {
        return this._actionError;
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public State<Boolean> getPurchaseCompleted() {
        return this._purchaseCompleted;
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public State<Offering> getPreloadedExitOffering() {
        return this._preloadedExitOffering;
    }

    private final PaywallListener getListener() {
        return this.options.getListener();
    }

    private final PaywallMode getMode() {
        return this.options.getMode();
    }

    private final PurchaseLogic getPurchaseLogic() {
        return this.options.getPurchaseLogic();
    }

    public final void updateOptions(PaywallOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        boolean z = this.options.hashCode() != options.hashCode();
        this.options = options;
        if (z) {
            updateState();
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void refreshStateIfLocaleChanged() {
        LocaleListCompat currentLocaleList = getCurrentLocaleList();
        if (Intrinsics.areEqual(this._lastLocaleList.getValue(), currentLocaleList)) {
            return;
        }
        this._lastLocaleList.setValue(currentLocaleList);
        PaywallState value = this._state.getValue();
        if (value instanceof PaywallState.Loaded.Components) {
            PaywallState.Loaded.Components.update$default((PaywallState.Loaded.Components) value, toFrameworkLocaleList(currentLocaleList), null, null, 6, null);
        } else {
            updateState();
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void refreshStateIfColorsChanged(ColorScheme colorScheme, boolean isDark) {
        Intrinsics.checkNotNullParameter(colorScheme, "colorScheme");
        if (this.isDarkMode != isDark) {
            this.isDarkMode = isDark;
        }
        if (Intrinsics.areEqual(this._colorScheme.getValue(), colorScheme)) {
            return;
        }
        this._colorScheme.setValue(colorScheme);
        updateState();
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void selectPackage(TemplateConfiguration.PackageInfo packageToSelect) {
        Intrinsics.checkNotNullParameter(packageToSelect, "packageToSelect");
        PaywallState value = this._state.getValue();
        if (value instanceof PaywallState.Loaded.Legacy) {
            ((PaywallState.Loaded.Legacy) value).selectPackage(packageToSelect);
        } else {
            Logger.INSTANCE.e("Unexpected state trying to select package: " + value);
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void closePaywall() {
        Logger.INSTANCE.d("Paywalls: Close paywall initiated");
        trackPaywallClose();
        Offering value = !this._purchaseCompleted.getValue().booleanValue() ? this._preloadedExitOffering.getValue() : null;
        if (value != null) {
            trackExitOffer(ExitOfferType.DISMISS, value.getIdentifier());
        }
        this.paywallPresentationData = null;
        Function1<Offering, Unit> dismissRequestWithExitOffering$revenuecatui_defaultsBc8Release = this.options.getDismissRequestWithExitOffering$revenuecatui_defaultsBc8Release();
        if (dismissRequestWithExitOffering$revenuecatui_defaultsBc8Release != null) {
            dismissRequestWithExitOffering$revenuecatui_defaultsBc8Release.invoke(value);
        } else {
            this.options.getDismissRequest().invoke();
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$preloadExitOffering$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$preloadExitOffering$1", f = "PaywallViewModel.kt", i = {0}, l = {226}, m = "invokeSuspend", n = {"exitOfferingId"}, s = {"L$0"})
    static final class C56181 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        Object L$1;
        int label;

        C56181(Continuation<? super C56181> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewModelImpl.this.new C56181(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C56181) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Offering offering;
            Offering offering2;
            String offeringId;
            MutableState mutableState;
            MutableState mutableState2;
            Offering.PaywallComponents paywallComponents;
            PaywallComponentsData data;
            ExitOffers exitOffers;
            ExitOffer dismiss;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (PurchasesException e) {
                Logger.INSTANCE.e("Failed to preload exit offering", e);
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PaywallState paywallState = (PaywallState) PaywallViewModelImpl.this._state.getValue();
                offering = null;
                if (paywallState instanceof PaywallState.Loaded.Legacy) {
                    offering2 = ((PaywallState.Loaded.Legacy) paywallState).getOffering();
                } else {
                    offering2 = paywallState instanceof PaywallState.Loaded.Components ? ((PaywallState.Loaded.Components) paywallState).getOffering() : null;
                }
                offeringId = (offering2 == null || (paywallComponents = offering2.getPaywallComponents()) == null || (data = paywallComponents.getData()) == null || (exitOffers = data.getExitOffers()) == null || (dismiss = exitOffers.getDismiss()) == null) ? null : dismiss.getOfferingId();
                mutableState = PaywallViewModelImpl.this._preloadedExitOffering;
                if (offeringId != null) {
                    this.L$0 = offeringId;
                    this.L$1 = mutableState;
                    this.label = 1;
                    Object objAwaitOfferings = PaywallViewModelImpl.this.purchases.awaitOfferings(this);
                    if (objAwaitOfferings == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    mutableState2 = mutableState;
                    obj = objAwaitOfferings;
                }
                mutableState.setValue(offering);
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutableState2 = (MutableState) this.L$1;
            offeringId = (String) this.L$0;
            ResultKt.throwOnFailure(obj);
            offering = ((Offerings) obj).get(offeringId);
            if (offering == null) {
                Logger.INSTANCE.e("Exit offering with ID '" + offeringId + "' not found in available offerings. Exit offer will not be displayed.");
            }
            mutableState = mutableState2;
            mutableState.setValue(offering);
            return Unit.INSTANCE;
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void preloadExitOffering() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C56181(null), 3, null);
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public String getWebCheckoutUrl(PaywallAction.External.LaunchWebCheckout launchWebCheckout) {
        Pair pair;
        URL webCheckoutURL;
        String string;
        Intrinsics.checkNotNullParameter(launchWebCheckout, "launchWebCheckout");
        String customUrl = launchWebCheckout.getCustomUrl();
        PaywallState value = getState().getValue();
        PaywallState.Loaded.Components components = value instanceof PaywallState.Loaded.Components ? (PaywallState.Loaded.Components) value : null;
        if (components == null) {
            Logger.INSTANCE.e("Web checkout URL can only be constructed for loaded Components paywalls");
            return null;
        }
        PaywallAction.External.LaunchWebCheckout.PackageParamBehavior packageParamBehavior = launchWebCheckout.getPackageParamBehavior();
        if (packageParamBehavior instanceof PaywallAction.External.LaunchWebCheckout.PackageParamBehavior.Append) {
            PaywallAction.External.LaunchWebCheckout.PackageParamBehavior.Append append = (PaywallAction.External.LaunchWebCheckout.PackageParamBehavior.Append) packageParamBehavior;
            Package rcPackage = append.getRcPackage();
            if (rcPackage == null) {
                PaywallState.Loaded.Components.SelectedPackageInfo selectedPackageInfo = components.getSelectedPackageInfo();
                rcPackage = selectedPackageInfo != null ? selectedPackageInfo.getRcPackage() : null;
            }
            pair = TuplesKt.to(rcPackage, append.getPackageParam());
        } else if (packageParamBehavior instanceof PaywallAction.External.LaunchWebCheckout.PackageParamBehavior.DoNotAppend) {
            pair = TuplesKt.to(null, null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        Package r2 = (Package) pair.component1();
        String str = (String) pair.component2();
        if (customUrl == null) {
            return (r2 == null || (webCheckoutURL = r2.getWebCheckoutURL()) == null || (string = webCheckoutURL.toString()) == null) ? String.valueOf(components.getOffering().getWebCheckoutURL()) : string;
        }
        try {
            URI uri = new URI(customUrl);
            if (str != null && r2 != null) {
                uri = URIExtensionsKt.appendQueryParameter(uri, str, r2.getIdentifier());
            }
            return uri.toString();
        } catch (URISyntaxException e) {
            Logger.INSTANCE.e("Invalid custom URI: " + customUrl, e);
            return null;
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void invalidateCustomerInfoCache() {
        this.purchases.invalidateVirtualCurrenciesCache();
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void purchaseSelectedPackage(Activity activity) {
        if (activity != null) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C56191(activity, null), 3, null);
        } else {
            Logger.INSTANCE.e("Activity is null, not initiating package purchase");
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$purchaseSelectedPackage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$purchaseSelectedPackage$1", f = "PaywallViewModel.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
    static final class C56191 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C56191(Activity activity, Continuation<? super C56191> continuation) {
            super(2, continuation);
            this.$activity = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewModelImpl.this.new C56191(this.$activity, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C56191) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PaywallViewModel.DefaultImpls.handlePackagePurchase$default(PaywallViewModelImpl.this, this.$activity, null, null, this, 4, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$restorePurchases$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$restorePurchases$1", f = "PaywallViewModel.kt", i = {}, l = {292}, m = "invokeSuspend", n = {}, s = {})
    static final class C56201 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C56201(Continuation<? super C56201> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewModelImpl.this.new C56201(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C56201) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (PaywallViewModelImpl.this.handleRestorePurchases(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void restorePurchases() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C56201(null), 3, null);
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void clearActionError() {
        this._actionError.setValue(null);
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void trackPaywallImpressionIfNeeded() {
        if (this.paywallPresentationData == null) {
            this.paywallPresentationData = createEventData();
            track(PaywallEventType.IMPRESSION);
        }
    }

    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    public void trackExitOffer(ExitOfferType exitOfferType, String exitOfferingIdentifier) {
        Intrinsics.checkNotNullParameter(exitOfferType, "exitOfferType");
        Intrinsics.checkNotNullParameter(exitOfferingIdentifier, "exitOfferingIdentifier");
        PaywallEvent.Data data = this.paywallPresentationData;
        if (data == null) {
            Logger.INSTANCE.e("Paywall event data is null, not tracking exit offer event");
            return;
        }
        PaywallEvent.Data dataCopy$default = PaywallEvent.Data.copy$default(data, null, null, 0, null, null, null, false, exitOfferType, exitOfferingIdentifier, null, null, null, null, 7807, null);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        this.purchases.track(new PaywallEvent(new PaywallEvent.CreationData(uuidRandomUUID, new Date()), dataCopy$default, PaywallEventType.EXIT_OFFER));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ee A[Catch: PurchasesException -> 0x003b, TryCatch #2 {PurchasesException -> 0x003b, blocks: (B:14:0x0036, B:50:0x00d4, B:52:0x00ee, B:53:0x00f1, B:55:0x00f5, B:57:0x0101, B:68:0x0143, B:70:0x0149, B:72:0x0152, B:74:0x015e, B:75:0x0176, B:77:0x017a, B:79:0x017e, B:81:0x0186), top: B:93:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5 A[Catch: PurchasesException -> 0x003b, TryCatch #2 {PurchasesException -> 0x003b, blocks: (B:14:0x0036, B:50:0x00d4, B:52:0x00ee, B:53:0x00f1, B:55:0x00f5, B:57:0x0101, B:68:0x0143, B:70:0x0149, B:72:0x0152, B:74:0x015e, B:75:0x0176, B:77:0x017a, B:79:0x017e, B:81:0x0186), top: B:93:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0149 A[Catch: PurchasesException -> 0x003b, TryCatch #2 {PurchasesException -> 0x003b, blocks: (B:14:0x0036, B:50:0x00d4, B:52:0x00ee, B:53:0x00f1, B:55:0x00f5, B:57:0x0101, B:68:0x0143, B:70:0x0149, B:72:0x0152, B:74:0x015e, B:75:0x0176, B:77:0x017a, B:79:0x017e, B:81:0x0186), top: B:93:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0176 A[Catch: PurchasesException -> 0x003b, TryCatch #2 {PurchasesException -> 0x003b, blocks: (B:14:0x0036, B:50:0x00d4, B:52:0x00ee, B:53:0x00f1, B:55:0x00f5, B:57:0x0101, B:68:0x0143, B:70:0x0149, B:72:0x0152, B:74:0x015e, B:75:0x0176, B:77:0x017a, B:79:0x017e, B:81:0x0186), top: B:93:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handleRestorePurchases(Continuation<? super Unit> continuation) {
        C56161 c56161;
        PaywallViewModelImpl paywallViewModelImpl;
        Function2 function2;
        PaywallViewModelImpl paywallViewModelImpl2;
        PaywallViewModelImpl paywallViewModelImpl3;
        Object objInvoke;
        PaywallViewModelImpl paywallViewModelImpl4;
        CustomerInfo customerInfo;
        PurchaseLogicResult purchaseLogicResult;
        PaywallListener listener;
        Function1<CustomerInfo, Boolean> function1;
        PaywallViewModelImpl paywallViewModelImpl5 = "Unsupported purchase completion type: ";
        if (continuation instanceof C56161) {
            c56161 = (C56161) continuation;
            if ((c56161.label & Integer.MIN_VALUE) != 0) {
                c56161.label -= Integer.MIN_VALUE;
            } else {
                c56161 = new C56161(continuation);
            }
        }
        Object objAwaitRestore = c56161.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c56161.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(objAwaitRestore);
                    if (verifyNoActionInProgressOrStartAction()) {
                        return Unit.INSTANCE;
                    }
                    try {
                        PurchaseLogic purchaseLogic = getPurchaseLogic();
                        PaywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1 paywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1 = purchaseLogic != null ? new PaywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1(purchaseLogic) : null;
                        int i2 = WhenMappings.$EnumSwitchMapping$0[this.purchases.getPurchasesAreCompletedBy().ordinal()];
                        if (i2 != 1) {
                            if (i2 != 2) {
                                Logger.INSTANCE.e("Unsupported purchase completion type: " + this.purchases.getPurchasesAreCompletedBy());
                                paywallViewModelImpl = this;
                            } else {
                                PaywallListener listener2 = getListener();
                                if (listener2 != null) {
                                    listener2.onRestoreStarted();
                                }
                                if (paywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1 != null) {
                                    Logger.INSTANCE.w("myAppPurchaseLogic expected be null when purchases.purchasesAreCompletedBy is .REVENUECAT.\nmyAppPurchaseLogic.performRestore will not be executed.");
                                }
                                PurchasesType purchasesType = this.purchases;
                                c56161.L$0 = this;
                                c56161.label = 3;
                                objAwaitRestore = purchasesType.awaitRestore(c56161);
                                if (objAwaitRestore != coroutine_suspended) {
                                    paywallViewModelImpl3 = this;
                                    CustomerInfo customerInfo2 = (CustomerInfo) objAwaitRestore;
                                    Logger.INSTANCE.i("Restore purchases successful: " + customerInfo2);
                                    listener = paywallViewModelImpl3.getListener();
                                    if (listener != null) {
                                    }
                                    function1 = paywallViewModelImpl3.shouldDisplayBlock;
                                    paywallViewModelImpl = paywallViewModelImpl3;
                                    if (function1 != null) {
                                    }
                                }
                            }
                        } else {
                            if (paywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1 == null) {
                                throw new IllegalStateException("myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP".toString());
                            }
                            PurchasesType purchasesType2 = this.purchases;
                            c56161.L$0 = this;
                            c56161.L$1 = paywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1;
                            c56161.label = 1;
                            Object objAwaitCustomerInfo$default = PurchasesType.DefaultImpls.awaitCustomerInfo$default(purchasesType2, null, c56161, 1, null);
                            if (objAwaitCustomerInfo$default != coroutine_suspended) {
                                function2 = paywallViewModelImpl$handleRestorePurchases$customRestoreHandler$1$1;
                                objAwaitRestore = objAwaitCustomerInfo$default;
                                paywallViewModelImpl2 = this;
                                CustomerInfo customerInfo3 = (CustomerInfo) objAwaitRestore;
                                c56161.L$0 = paywallViewModelImpl2;
                                c56161.L$1 = customerInfo3;
                                c56161.label = 2;
                                objInvoke = function2.invoke(customerInfo3, c56161);
                                if (objInvoke != coroutine_suspended) {
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (PurchasesException e) {
                        e = e;
                        paywallViewModelImpl5 = this;
                        Logger.INSTANCE.e("Error restoring purchases: " + e);
                        PaywallListener listener3 = paywallViewModelImpl5.getListener();
                        if (listener3 != null) {
                            listener3.onRestoreError(e.getError());
                        }
                        paywallViewModelImpl5._actionError.setValue(e.getError());
                        paywallViewModelImpl = paywallViewModelImpl5;
                    }
                } else {
                    if (i == 1) {
                        function2 = (Function2) c56161.L$1;
                        paywallViewModelImpl2 = (PaywallViewModelImpl) c56161.L$0;
                        ResultKt.throwOnFailure(objAwaitRestore);
                        CustomerInfo customerInfo32 = (CustomerInfo) objAwaitRestore;
                        c56161.L$0 = paywallViewModelImpl2;
                        c56161.L$1 = customerInfo32;
                        c56161.label = 2;
                        objInvoke = function2.invoke(customerInfo32, c56161);
                        if (objInvoke != coroutine_suspended) {
                            paywallViewModelImpl4 = paywallViewModelImpl2;
                            customerInfo = customerInfo32;
                            objAwaitRestore = objInvoke;
                            PaywallViewModelImpl paywallViewModelImpl6 = paywallViewModelImpl4;
                            purchaseLogicResult = (PurchaseLogicResult) objAwaitRestore;
                            if (purchaseLogicResult instanceof PurchaseLogicResult.Success) {
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i == 2) {
                        CustomerInfo customerInfo4 = (CustomerInfo) c56161.L$1;
                        PaywallViewModelImpl paywallViewModelImpl7 = (PaywallViewModelImpl) c56161.L$0;
                        ResultKt.throwOnFailure(objAwaitRestore);
                        paywallViewModelImpl4 = paywallViewModelImpl7;
                        customerInfo = customerInfo4;
                        PaywallViewModelImpl paywallViewModelImpl62 = paywallViewModelImpl4;
                        purchaseLogicResult = (PurchaseLogicResult) objAwaitRestore;
                        if (purchaseLogicResult instanceof PurchaseLogicResult.Success) {
                            paywallViewModelImpl = paywallViewModelImpl62;
                            if (!(purchaseLogicResult instanceof PurchaseLogicResult.Cancellation)) {
                                paywallViewModelImpl = paywallViewModelImpl62;
                                if (purchaseLogicResult instanceof PurchaseLogicResult.Error) {
                                    PurchasesError errorDetails = ((PurchaseLogicResult.Error) purchaseLogicResult).getErrorDetails();
                                    paywallViewModelImpl = paywallViewModelImpl62;
                                    if (errorDetails != null) {
                                        paywallViewModelImpl62._actionError.setValue(errorDetails);
                                        paywallViewModelImpl = paywallViewModelImpl62;
                                    }
                                }
                            }
                        } else {
                            paywallViewModelImpl62.purchases.syncPurchases();
                            Function1<CustomerInfo, Boolean> function12 = paywallViewModelImpl62.shouldDisplayBlock;
                            paywallViewModelImpl = paywallViewModelImpl62;
                            if (function12 != null) {
                                paywallViewModelImpl = paywallViewModelImpl62;
                                if (!function12.invoke(customerInfo).booleanValue()) {
                                    paywallViewModelImpl62._purchaseCompleted.setValue(Boxing.boxBoolean(true));
                                    Logger.INSTANCE.d("Dismissing paywall after restore since display condition has not been met");
                                    paywallViewModelImpl62.options.getDismissRequest().invoke();
                                    paywallViewModelImpl = paywallViewModelImpl62;
                                }
                            }
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        PaywallViewModelImpl paywallViewModelImpl8 = (PaywallViewModelImpl) c56161.L$0;
                        ResultKt.throwOnFailure(objAwaitRestore);
                        paywallViewModelImpl3 = paywallViewModelImpl8;
                        CustomerInfo customerInfo22 = (CustomerInfo) objAwaitRestore;
                        Logger.INSTANCE.i("Restore purchases successful: " + customerInfo22);
                        listener = paywallViewModelImpl3.getListener();
                        if (listener != null) {
                            listener.onRestoreCompleted(customerInfo22);
                        }
                        function1 = paywallViewModelImpl3.shouldDisplayBlock;
                        paywallViewModelImpl = paywallViewModelImpl3;
                        if (function1 != null) {
                            paywallViewModelImpl = paywallViewModelImpl3;
                            if (!function1.invoke(customerInfo22).booleanValue()) {
                                paywallViewModelImpl3._purchaseCompleted.setValue(Boxing.boxBoolean(true));
                                Logger.INSTANCE.d("Dismissing paywall after restore since display condition has not been met");
                                paywallViewModelImpl3.options.getDismissRequest().invoke();
                                paywallViewModelImpl = paywallViewModelImpl3;
                            }
                        }
                    }
                }
            } catch (PurchasesException e2) {
                e = e2;
                paywallViewModelImpl5 = "Restore purchases successful: ";
            }
        } catch (PurchasesException e3) {
            e = e3;
        }
        paywallViewModelImpl.finishAction();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (performPurchase$default(r1, r10, r11, null, null, r6, 4, null) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b3, code lost:
    
        if (performPurchaseIfNecessary(r10, r3, r11, r6) == r0) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00b5, code lost:
    
        return r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object handlePackagePurchase(Activity activity, Package r11, ResolvedOffer resolvedOffer, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        PaywallViewModelImpl paywallViewModelImpl;
        PaywallState.Loaded.Components.SelectedPackageInfo selectedPackageInfo;
        PaywallComponentsData data;
        PaywallViewModelImpl paywallViewModelImpl2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object obj = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (verifyNoActionInProgressOrStartAction()) {
                return Unit.INSTANCE;
            }
            PaywallState value = this._state.getValue();
            if (value instanceof PaywallState.Loaded.Legacy) {
                Package rcPackage = ((PaywallState.Loaded.Legacy) value).getSelectedPackage().getValue().getRcPackage();
                anonymousClass12.L$0 = this;
                anonymousClass12.label = 1;
                paywallViewModelImpl = this;
            } else {
                paywallViewModelImpl = this;
                if (value instanceof PaywallState.Loaded.Components) {
                    if (r11 != null) {
                        selectedPackageInfo = new PaywallState.Loaded.Components.SelectedPackageInfo(r11, resolvedOffer, r11.getIdentifier(), PackageExtensionsKt.calculateOfferEligibility(resolvedOffer, r11));
                    } else {
                        selectedPackageInfo = ((PaywallState.Loaded.Components) value).getSelectedPackageInfo();
                    }
                    Offering.PaywallComponents paywallComponents = ((PaywallState.Loaded.Components) value).getOffering().getPaywallComponents();
                    ProductChangeConfig productChangeConfig = (paywallComponents == null || (data = paywallComponents.getData()) == null) ? null : data.getProductChangeConfig();
                    anonymousClass12.L$0 = paywallViewModelImpl;
                    anonymousClass12.label = 2;
                } else {
                    if (value instanceof PaywallState.Error ? true : value instanceof PaywallState.Loading) {
                        Logger.INSTANCE.e("Unexpected state trying to purchase package: " + value);
                    }
                }
                paywallViewModelImpl2 = paywallViewModelImpl;
            }
        } else {
            if (i != 1 && i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            paywallViewModelImpl2 = (PaywallViewModelImpl) anonymousClass12.L$0;
            ResultKt.throwOnFailure(obj);
        }
        paywallViewModelImpl2.finishAction();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object performPurchaseIfNecessary(Activity activity, PaywallState.Loaded.Components.SelectedPackageInfo selectedPackageInfo, ProductChangeConfig productChangeConfig, Continuation<? super Unit> continuation) {
        if (selectedPackageInfo == null) {
            Logger.INSTANCE.w("Ignoring purchase request as no package is selected");
            return Unit.INSTANCE;
        }
        Package rcPackage = selectedPackageInfo.getRcPackage();
        ResolvedOffer resolvedOffer = selectedPackageInfo.getResolvedOffer();
        Object objPerformPurchase = performPurchase(activity, rcPackage, productChangeConfig, resolvedOffer != null ? resolvedOffer.getSubscriptionOption() : null, continuation);
        return objPerformPurchase == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformPurchase : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01fe A[Catch: PurchasesException -> 0x0061, TryCatch #0 {PurchasesException -> 0x0061, blocks: (B:15:0x0045, B:76:0x01eb, B:78:0x01fe, B:79:0x0209, B:20:0x005c, B:86:0x0234, B:88:0x023a, B:89:0x0259, B:91:0x025d, B:92:0x0261, B:94:0x0265, B:96:0x026d), top: B:114:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x023a A[Catch: PurchasesException -> 0x0061, TryCatch #0 {PurchasesException -> 0x0061, blocks: (B:15:0x0045, B:76:0x01eb, B:78:0x01fe, B:79:0x0209, B:20:0x005c, B:86:0x0234, B:88:0x023a, B:89:0x0259, B:91:0x025d, B:92:0x0261, B:94:0x0265, B:96:0x026d), top: B:114:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0259 A[Catch: PurchasesException -> 0x0061, TryCatch #0 {PurchasesException -> 0x0061, blocks: (B:15:0x0045, B:76:0x01eb, B:78:0x01fe, B:79:0x0209, B:20:0x005c, B:86:0x0234, B:88:0x023a, B:89:0x0259, B:91:0x025d, B:92:0x0261, B:94:0x0265, B:96:0x026d), top: B:114:0x0031 }] */
    /* JADX WARN: Type inference failed for: r15v0, types: [com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl] */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.revenuecat.purchases.Package] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object performPurchase(Activity activity, Package r19, ProductChangeConfig productChangeConfig, SubscriptionOption subscriptionOption, Continuation<? super Unit> continuation) {
        C56171 c56171;
        ?? r15;
        ?? r4;
        ProductChangeConfig productChangeConfig2;
        int i;
        Unit unit;
        Package r10;
        SubscriptionOption subscriptionOption2;
        PaywallViewModelImpl paywallViewModelImpl;
        Activity activity2;
        PaywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1;
        ProductChangeInfo productChangeInfo;
        SubscriptionOption subscriptionOption3;
        KFunction kFunction;
        PaywallViewModelImpl paywallViewModelImpl2;
        int i2;
        Package r3;
        PaywallViewModelImpl paywallViewModelImpl3;
        PurchaseParams.Builder builder;
        PaywallViewModelImpl paywallViewModelImpl4;
        PaywallViewModelImpl paywallViewModelImpl5;
        PurchaseLogicResult purchaseLogicResult;
        PaywallListener listener;
        ?? r32 = "Performing product change from ";
        ?? r42 = "Unsupported purchase completion type: ";
        if (continuation instanceof C56171) {
            c56171 = (C56171) continuation;
            if ((c56171.label & Integer.MIN_VALUE) != 0) {
                c56171.label -= Integer.MIN_VALUE;
            } else {
                c56171 = new C56171(continuation);
            }
        }
        Object objCalculateProductChangeInfo = c56171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c56171.label;
        try {
        } catch (PurchasesException e) {
            e = e;
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(objCalculateProductChangeInfo);
            c56171.L$0 = this;
            c56171.L$1 = activity;
            c56171.L$2 = r19;
            productChangeConfig2 = productChangeConfig;
            c56171.L$3 = productChangeConfig2;
            c56171.L$4 = subscriptionOption;
            c56171.label = 1;
            C56171 c561712 = c56171;
            SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.intercepted(c561712));
            final SafeContinuation safeContinuation2 = safeContinuation;
            PaywallListener listener2 = getListener();
            i = 1;
            if (listener2 != null) {
                listener2.onPurchasePackageInitiated(r19, new Resumable() { // from class: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$performPurchase$shouldResume$1$1
                    @Override // com.revenuecat.purchases.ui.revenuecatui.utils.Resumable
                    public void invoke(boolean z) {
                        Resumable.DefaultImpls.invoke(this, z);
                    }

                    @Override // com.revenuecat.purchases.ui.revenuecatui.utils.Resumable
                    public final void resume(boolean z) {
                        Boolean boolValueOf = Boolean.valueOf(z);
                        Continuation<Boolean> continuation2 = safeContinuation2;
                        Result.Companion companion = Result.INSTANCE;
                        continuation2.resumeWith(Result.m15024constructorimpl(boolValueOf));
                    }
                });
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                Result.Companion companion = Result.INSTANCE;
                safeContinuation2.resumeWith(Result.m15024constructorimpl(Boxing.boxBoolean(true)));
            }
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c561712);
            }
            if (orThrow != coroutine_suspended) {
                r10 = r19;
                subscriptionOption2 = subscriptionOption;
                paywallViewModelImpl = this;
                activity2 = activity;
                objCalculateProductChangeInfo = orThrow;
            }
            return coroutine_suspended;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    PaywallViewModelImpl paywallViewModelImpl6 = (PaywallViewModelImpl) c56171.L$0;
                    ResultKt.throwOnFailure(objCalculateProductChangeInfo);
                    paywallViewModelImpl4 = paywallViewModelImpl6;
                    PurchaseResult purchaseResult = (PurchaseResult) objCalculateProductChangeInfo;
                    paywallViewModelImpl4._purchaseCompleted.setValue(Boxing.boxBoolean(true));
                    listener = paywallViewModelImpl4.getListener();
                    if (listener != null) {
                        listener.onPurchaseCompleted(purchaseResult.getCustomerInfo(), purchaseResult.getStoreTransaction());
                    }
                    Logger.INSTANCE.d("Dismissing paywall after purchase");
                    paywallViewModelImpl4.options.getDismissRequest().invoke();
                    r4 = paywallViewModelImpl4;
                    r15 = r4;
                    r15.finishAction();
                    return Unit.INSTANCE;
                }
                r3 = (Package) c56171.L$1;
                PaywallViewModelImpl paywallViewModelImpl7 = (PaywallViewModelImpl) c56171.L$0;
                ResultKt.throwOnFailure(objCalculateProductChangeInfo);
                paywallViewModelImpl3 = paywallViewModelImpl7;
                purchaseLogicResult = (PurchaseLogicResult) objCalculateProductChangeInfo;
                if (!(purchaseLogicResult instanceof PurchaseLogicResult.Success)) {
                    paywallViewModelImpl3.purchases.syncPurchases();
                    paywallViewModelImpl3._purchaseCompleted.setValue(Boxing.boxBoolean(true));
                    Logger.INSTANCE.d("Dismissing paywall after purchase");
                    paywallViewModelImpl3.options.getDismissRequest().invoke();
                    r4 = paywallViewModelImpl3;
                } else if (purchaseLogicResult instanceof PurchaseLogicResult.Cancellation) {
                    paywallViewModelImpl3.trackPaywallCancel();
                    r4 = paywallViewModelImpl3;
                } else {
                    r4 = paywallViewModelImpl3;
                    if (purchaseLogicResult instanceof PurchaseLogicResult.Error) {
                        PurchasesError errorDetails = ((PurchaseLogicResult.Error) purchaseLogicResult).getErrorDetails();
                        r4 = paywallViewModelImpl3;
                        if (errorDetails != null) {
                            paywallViewModelImpl3.trackPaywallPurchaseError(r3, errorDetails);
                            paywallViewModelImpl3._actionError.setValue(errorDetails);
                            r4 = paywallViewModelImpl3;
                        }
                    }
                }
                r15 = r4;
                r15.finishAction();
                return Unit.INSTANCE;
            }
            kFunction = (KFunction) c56171.L$4;
            subscriptionOption3 = (SubscriptionOption) c56171.L$3;
            Package r14 = (Package) c56171.L$2;
            Activity activity3 = (Activity) c56171.L$1;
            PaywallViewModelImpl paywallViewModelImpl8 = (PaywallViewModelImpl) c56171.L$0;
            try {
                ResultKt.throwOnFailure(objCalculateProductChangeInfo);
                paywallViewModelImpl5 = paywallViewModelImpl8;
                r10 = r14;
                activity2 = activity3;
                i = 1;
                productChangeInfo = (ProductChangeInfo) objCalculateProductChangeInfo;
                paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 = kFunction;
                subscriptionOption2 = subscriptionOption3;
                paywallViewModelImpl2 = paywallViewModelImpl5;
                i2 = WhenMappings.$EnumSwitchMapping$0[paywallViewModelImpl2.purchases.getPurchasesAreCompletedBy().ordinal()];
            } catch (PurchasesException e2) {
                e = e2;
                r42 = paywallViewModelImpl8;
                r32 = r14;
                if (e.getCode() != PurchasesErrorCode.PurchaseCancelledError) {
                    r42.trackPaywallCancel();
                    PaywallListener listener3 = r42.getListener();
                    r4 = r42;
                    if (listener3 != null) {
                        listener3.onPurchaseCancelled();
                        r4 = r42;
                    }
                } else {
                    r42.trackPaywallPurchaseError(r32, e.getError());
                    PaywallListener listener4 = r42.getListener();
                    if (listener4 != null) {
                        listener4.onPurchaseError(e.getError());
                    }
                    r42._actionError.setValue(e.getError());
                    r4 = r42;
                }
            }
            if (i2 != i) {
                if (i2 == 2) {
                    PaywallListener listener5 = paywallViewModelImpl2.getListener();
                    if (listener5 != null) {
                        listener5.onPurchaseStarted(r10);
                    }
                    if (paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 != null) {
                        Logger.INSTANCE.e("myAppPurchaseLogic expected to be null when purchases.purchasesAreCompletedBy is .REVENUECAT. \nmyAppPurchaseLogic.performPurchase will not be executed.");
                    }
                    if (subscriptionOption2 != null) {
                        builder = new PurchaseParams.Builder(activity2, subscriptionOption2).presentedOfferingContext(r10.getPresentedOfferingContext());
                    } else {
                        builder = new PurchaseParams.Builder(activity2, r10);
                    }
                    if (productChangeInfo != null) {
                        Logger.INSTANCE.d("Performing product change from " + productChangeInfo.getOldProductId() + " with mode " + productChangeInfo.getReplacementMode());
                        builder.oldProductId(productChangeInfo.getOldProductId()).googleReplacementMode(productChangeInfo.getReplacementMode());
                    }
                    PurchasesType purchasesType = paywallViewModelImpl2.purchases;
                    c56171.L$0 = paywallViewModelImpl2;
                    c56171.L$1 = r10;
                    c56171.L$2 = null;
                    c56171.L$3 = null;
                    c56171.L$4 = null;
                    c56171.label = 4;
                    objCalculateProductChangeInfo = purchasesType.awaitPurchase(builder, c56171);
                    if (objCalculateProductChangeInfo != coroutine_suspended) {
                        paywallViewModelImpl4 = paywallViewModelImpl2;
                        PurchaseResult purchaseResult2 = (PurchaseResult) objCalculateProductChangeInfo;
                        paywallViewModelImpl4._purchaseCompleted.setValue(Boxing.boxBoolean(true));
                        listener = paywallViewModelImpl4.getListener();
                        if (listener != null) {
                        }
                        Logger.INSTANCE.d("Dismissing paywall after purchase");
                        paywallViewModelImpl4.options.getDismissRequest().invoke();
                        r4 = paywallViewModelImpl4;
                        r15 = r4;
                        r15.finishAction();
                        return Unit.INSTANCE;
                    }
                } else {
                    Logger.INSTANCE.e("Unsupported purchase completion type: " + paywallViewModelImpl2.purchases.getPurchasesAreCompletedBy());
                    r15 = paywallViewModelImpl2;
                    r15.finishAction();
                    return Unit.INSTANCE;
                }
            } else {
                if (paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 == null) {
                    throw new IllegalStateException("myAppPurchaseLogic must not be null when purchases.purchasesAreCompletedBy is PurchasesAreCompletedBy.MY_APP".toString());
                }
                c56171.L$0 = paywallViewModelImpl2;
                c56171.L$1 = r10;
                c56171.L$2 = null;
                c56171.L$3 = null;
                c56171.L$4 = null;
                c56171.label = 3;
                objCalculateProductChangeInfo = ((Function3) paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1).invoke(activity2, r10, c56171);
                if (objCalculateProductChangeInfo != coroutine_suspended) {
                    r3 = r10;
                    paywallViewModelImpl3 = paywallViewModelImpl2;
                    purchaseLogicResult = (PurchaseLogicResult) objCalculateProductChangeInfo;
                    if (!(purchaseLogicResult instanceof PurchaseLogicResult.Success)) {
                    }
                    r15 = r4;
                    r15.finishAction();
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        }
        subscriptionOption2 = (SubscriptionOption) c56171.L$4;
        productChangeConfig2 = (ProductChangeConfig) c56171.L$3;
        r10 = (Package) c56171.L$2;
        activity2 = (Activity) c56171.L$1;
        PaywallViewModelImpl paywallViewModelImpl9 = (PaywallViewModelImpl) c56171.L$0;
        ResultKt.throwOnFailure(objCalculateProductChangeInfo);
        i = 1;
        paywallViewModelImpl = paywallViewModelImpl9;
        if (!((Boolean) objCalculateProductChangeInfo).booleanValue()) {
            Logger.INSTANCE.d("Purchase cancelled listener.onPurchasePackageInitiated returned false");
            return Unit.INSTANCE;
        }
        try {
            PurchaseLogic purchaseLogic = paywallViewModelImpl.getPurchaseLogic();
            paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 = purchaseLogic != null ? new PaywallViewModelImpl$performPurchase$customPurchaseHandler$1$1(purchaseLogic) : null;
            paywallViewModelImpl.trackPaywallPurchaseInitiated(r10);
            if (productChangeConfig2 == null) {
                productChangeInfo = null;
                paywallViewModelImpl2 = paywallViewModelImpl;
                i2 = WhenMappings.$EnumSwitchMapping$0[paywallViewModelImpl2.purchases.getPurchasesAreCompletedBy().ordinal()];
                if (i2 != i) {
                }
                return coroutine_suspended;
            }
            ProductChangeCalculator productChangeCalculator = paywallViewModelImpl.productChangeCalculator;
            c56171.L$0 = paywallViewModelImpl;
            c56171.L$1 = activity2;
            c56171.L$2 = r10;
            c56171.L$3 = subscriptionOption2;
            c56171.L$4 = paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1;
            c56171.label = 2;
            objCalculateProductChangeInfo = productChangeCalculator.calculateProductChangeInfo(r10, productChangeConfig2, c56171);
            if (objCalculateProductChangeInfo == coroutine_suspended) {
                return coroutine_suspended;
            }
            subscriptionOption3 = subscriptionOption2;
            kFunction = paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1;
            paywallViewModelImpl5 = paywallViewModelImpl;
            productChangeInfo = (ProductChangeInfo) objCalculateProductChangeInfo;
            paywallViewModelImpl$performPurchase$customPurchaseHandler$1$1 = kFunction;
            subscriptionOption2 = subscriptionOption3;
            paywallViewModelImpl2 = paywallViewModelImpl5;
            i2 = WhenMappings.$EnumSwitchMapping$0[paywallViewModelImpl2.purchases.getPurchasesAreCompletedBy().ordinal()];
            if (i2 != i) {
            }
            return coroutine_suspended;
        } catch (PurchasesException e3) {
            e = e3;
            r32 = r10;
            r42 = paywallViewModelImpl;
            if (e.getCode() != PurchasesErrorCode.PurchaseCancelledError) {
            }
        }
    }

    static /* synthetic */ Object performPurchase$default(PaywallViewModelImpl paywallViewModelImpl, Activity activity, Package r8, ProductChangeConfig productChangeConfig, SubscriptionOption subscriptionOption, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            productChangeConfig = null;
        }
        return paywallViewModelImpl.performPurchase(activity, r8, productChangeConfig, subscriptionOption, continuation);
    }

    private final void validateState() {
        if (this.purchases.getPurchasesAreCompletedBy() == PurchasesAreCompletedBy.MY_APP && this.options.getPurchaseLogic() == null) {
            this._state.setValue(new PaywallState.Error("myAppPurchaseLogic is null, but is required when purchases.purchasesAreCompletedBy is .MY_APP. App purchases will not be successful."));
        }
    }

    /* JADX INFO: renamed from: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$updateState$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PaywallViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl$updateState$1", f = "PaywallViewModel.kt", i = {0}, l = {568, 576}, m = "invokeSuspend", n = {"offeringSelection"}, s = {"L$0"})
    static final class C56211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        C56211(Continuation<? super C56211> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PaywallViewModelImpl.this.new C56211(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C56211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:39:0x0095, code lost:
        
            if (r6 == r0) goto L40;
         */
        /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[Catch: PurchasesException -> 0x0013, TryCatch #0 {PurchasesException -> 0x0013, blocks: (B:6:0x000e, B:41:0x0098, B:43:0x00a0, B:44:0x00b1, B:13:0x0022, B:25:0x0058, B:27:0x006d, B:31:0x0077, B:16:0x0029, B:18:0x0037, B:19:0x003e, B:21:0x0042, B:36:0x0082, B:38:0x0086, B:45:0x00df, B:46:0x00e4), top: B:50:0x0008 }] */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            OfferingSelection offeringSelection;
            Offering offeringType;
            PresentedOfferingContext presentedOfferingContext;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    OfferingSelection offeringSelection2 = PaywallViewModelImpl.this.options.getOfferingSelection();
                    if (!(offeringSelection2 instanceof OfferingSelection.OfferingType)) {
                        if (offeringSelection2 instanceof OfferingSelection.IdAndPresentedOfferingContext) {
                            this.L$0 = offeringSelection2;
                            this.label = 1;
                            Object objAwaitOfferings = PaywallViewModelImpl.this.purchases.awaitOfferings(this);
                            if (objAwaitOfferings != coroutine_suspended) {
                                offeringSelection = offeringSelection2;
                                obj = objAwaitOfferings;
                                Offerings offerings = (Offerings) obj;
                                presentedOfferingContext = ((OfferingSelection.IdAndPresentedOfferingContext) offeringSelection).getPresentedOfferingContext();
                                Offering offering = offerings.get(((OfferingSelection.IdAndPresentedOfferingContext) offeringSelection).getOfferingId());
                                if (offering != null) {
                                }
                                if (presentedOfferingContext != null) {
                                }
                            }
                        } else if (offeringSelection2 instanceof OfferingSelection.None) {
                            this.label = 2;
                            obj = PaywallViewModelImpl.this.purchases.awaitOfferings(this);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                        return coroutine_suspended;
                    }
                    offeringType = ((OfferingSelection.OfferingType) offeringSelection2).getOfferingType();
                } else if (i == 1) {
                    offeringSelection = (OfferingSelection) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Offerings offerings2 = (Offerings) obj;
                    presentedOfferingContext = ((OfferingSelection.IdAndPresentedOfferingContext) offeringSelection).getPresentedOfferingContext();
                    Offering offering2 = offerings2.get(((OfferingSelection.IdAndPresentedOfferingContext) offeringSelection).getOfferingId());
                    offeringType = offering2 != null ? offerings2.getCurrent() : offering2;
                    if (presentedOfferingContext != null) {
                        Offering offeringCopy = offeringType != null ? offeringType.copy(presentedOfferingContext) : null;
                        if (offeringCopy != null) {
                            offeringType = offeringCopy;
                        }
                    }
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    offeringType = ((Offerings) obj).getCurrent();
                }
                if (offeringType != null) {
                    MutableStateFlow mutableStateFlow = PaywallViewModelImpl.this._state;
                    PaywallViewModelImpl paywallViewModelImpl = PaywallViewModelImpl.this;
                    mutableStateFlow.setValue(paywallViewModelImpl.calculateState(offeringType, (ColorScheme) paywallViewModelImpl._colorScheme.getValue(), PaywallViewModelImpl.this.purchases.getStorefrontCountryCode(), PaywallViewModelImpl.this.options.getMode()));
                } else {
                    PaywallViewModelImpl.this._state.setValue(new PaywallState.Error("The RevenueCat dashboard does not have a current offering configured."));
                }
            } catch (PurchasesException e) {
                PaywallViewModelImpl.this._state.setValue(new PaywallState.Error("Error " + e.getCode().getCode() + ": " + e.getCode().getDescription()));
            }
            return Unit.INSTANCE;
        }
    }

    private final void updateState() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C56211(null), 3, null);
    }

    private final LocaleListCompat getCurrentLocaleList() {
        String preferredUILocaleOverride = this.purchases.getPreferredUILocaleOverride();
        if (preferredUILocaleOverride == null) {
            LocaleListCompat localeListCompat = LocaleListCompat.getDefault();
            Intrinsics.checkNotNullExpressionValue(localeListCompat, "getDefault()");
            return localeListCompat;
        }
        try {
            LocaleListCompat localeListCompatCreate = LocaleListCompat.create(LocaleHelpersKt.createLocaleFromString(preferredUILocaleOverride));
            Intrinsics.checkNotNullExpressionValue(localeListCompatCreate, "create(locale)");
            return localeListCompatCreate;
        } catch (IllegalArgumentException e) {
            Logger.INSTANCE.e("Invalid preferred locale format: " + preferredUILocaleOverride + ". Using system default.", e);
            LocaleListCompat localeListCompat2 = LocaleListCompat.getDefault();
            Intrinsics.checkNotNullExpressionValue(localeListCompat2, "{\n            Logger.e(\"…at.getDefault()\n        }");
            return localeListCompat2;
        }
    }

    private final LocaleList toFrameworkLocaleList(LocaleListCompat localeListCompat) {
        int size = localeListCompat.size();
        Locale[] localeArr = new Locale[size];
        for (int i = 0; i < size; i++) {
            Locale locale = localeListCompat.get(i);
            Intrinsics.checkNotNull(locale);
            localeArr[i] = locale;
        }
        return new LocaleList((Locale[]) Arrays.copyOf(localeArr, size));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PaywallState calculateState(Offering offering, ColorScheme colorScheme, String storefrontCountryCode, PaywallMode mode) {
        if (offering.getAvailablePackages().isEmpty()) {
            return new PaywallState.Error("No packages available");
        }
        PaywallValidationResult.Legacy legacyValidatedPaywall = OfferingToStateMapperKt.validatedPaywall(offering, colorScheme, getResourceProvider());
        if ((legacyValidatedPaywall instanceof PaywallValidationResult.Components) && !PaywallModeKt.isFullScreen(mode)) {
            legacyValidatedPaywall = OfferingToStateMapperKt.fallbackPaywall(offering, colorScheme, getResourceProvider(), PaywallValidationError.InvalidModeForComponentsPaywall.INSTANCE);
        }
        NonEmptyList<PaywallValidationError> errors = legacyValidatedPaywall.getErrors();
        if (errors != null) {
            Iterator<PaywallValidationError> it = errors.iterator();
            while (it.hasNext()) {
                Logger.INSTANCE.e(it.next().associatedErrorString(offering));
            }
            Logger.INSTANCE.e(PaywallValidationErrorStrings.DISPLAYING_DEFAULT);
        }
        if (legacyValidatedPaywall instanceof PaywallValidationResult.Legacy) {
            PaywallValidationResult.Legacy legacy = (PaywallValidationResult.Legacy) legacyValidatedPaywall;
            return OfferingToStateMapperKt.toLegacyPaywallState(offering, this.variableDataProvider, mode, legacy.getDisplayablePaywall(), legacy.getTemplate(), this.options.getShouldDisplayDismissButton(), storefrontCountryCode);
        }
        if (legacyValidatedPaywall instanceof PaywallValidationResult.Components) {
            return OfferingToStateMapperKt.toComponentsPaywallState(offering, (PaywallValidationResult.Components) legacyValidatedPaywall, storefrontCountryCode, new Function0<Date>() { // from class: com.revenuecat.purchases.ui.revenuecatui.data.PaywallViewModelImpl.calculateState.2
                @Override // kotlin.jvm.functions.Function0
                public final Date invoke() {
                    return new Date();
                }
            }, this.purchases, this.options.getCustomVariables(), extractDefaultCustomVariables(offering));
        }
        throw new NoWhenBranchMatchedException();
    }

    private final boolean verifyNoActionInProgressOrStartAction() {
        if (this._actionInProgress.getValue().booleanValue()) {
            Logger.INSTANCE.d("Ignoring purchase or restore because there already is an action in progress");
            return true;
        }
        this._actionInProgress.setValue(true);
        return false;
    }

    private final void finishAction() {
        this._actionInProgress.setValue(false);
    }

    private final void trackPaywallClose() {
        if (this.paywallPresentationData != null) {
            track(PaywallEventType.CLOSE);
        }
    }

    private final void trackPaywallPurchaseInitiated(Package rcPackage) {
        String id;
        PaywallEvent.Data data = this.paywallPresentationData;
        if (data == null) {
            Logger.INSTANCE.e("Paywall event data is null, not tracking purchase initiated event");
            return;
        }
        StoreProduct product = rcPackage.getProduct();
        if (product instanceof GoogleStoreProduct) {
            id = ((GoogleStoreProduct) product).getProductId();
        } else {
            id = product.getId();
        }
        PaywallEvent.Data dataCopy$default = PaywallEvent.Data.copy$default(data, null, null, 0, null, null, null, false, null, null, rcPackage.getIdentifier(), id, null, null, 6655, null);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        this.purchases.track(new PaywallEvent(new PaywallEvent.CreationData(uuidRandomUUID, new Date()), dataCopy$default, PaywallEventType.PURCHASE_INITIATED));
    }

    private final void trackPaywallPurchaseError(Package rcPackage, PurchasesError error) {
        String id;
        PaywallEvent.Data data = this.paywallPresentationData;
        if (data == null) {
            Logger.INSTANCE.e("Paywall event data is null, not tracking purchase error event");
            return;
        }
        StoreProduct product = rcPackage.getProduct();
        if (product instanceof GoogleStoreProduct) {
            id = ((GoogleStoreProduct) product).getProductId();
        } else {
            id = product.getId();
        }
        PaywallEvent.Data dataCopy$default = PaywallEvent.Data.copy$default(data, null, null, 0, null, null, null, false, null, null, rcPackage.getIdentifier(), id, Integer.valueOf(error.getCode().getCode()), error.getMessage(), 511, null);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        this.purchases.track(new PaywallEvent(new PaywallEvent.CreationData(uuidRandomUUID, new Date()), dataCopy$default, PaywallEventType.PURCHASE_ERROR));
    }

    private final void trackPaywallCancel() {
        track(PaywallEventType.CANCEL);
    }

    private final void track(PaywallEventType eventType) {
        PaywallEvent.Data data = this.paywallPresentationData;
        if (data == null) {
            Logger.INSTANCE.e("Paywall event data is null, not tracking event " + eventType);
            return;
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        this.purchases.track(new PaywallEvent(new PaywallEvent.CreationData(uuidRandomUUID, new Date()), data, eventType));
    }

    private final PaywallEvent.Data createEventData() {
        PaywallState value = getState().getValue();
        if (value instanceof PaywallState.Loaded.Legacy) {
            return createEventData((PaywallState.Loaded.Legacy) value);
        }
        if (value instanceof PaywallState.Loaded.Components) {
            return createEventData((PaywallState.Loaded.Components) value);
        }
        if (value instanceof PaywallState.Error ? true : value instanceof PaywallState.Loading) {
            Logger.INSTANCE.e("Unexpected state trying to create event data: " + value);
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    private final PaywallEvent.Data createEventData(PaywallState.Loaded.Legacy legacy) {
        PaywallComponentsData data;
        int revision;
        String str;
        PaywallComponentsData data2;
        String id;
        Offering offering = legacy.getOffering();
        PaywallData paywall = legacy.getOffering().getPaywall();
        String id2 = null;
        if (paywall != null) {
            revision = paywall.getRevision();
        } else {
            Offering.PaywallComponents paywallComponents = legacy.getOffering().getPaywallComponents();
            if (paywallComponents == null || (data = paywallComponents.getData()) == null) {
                Logger.INSTANCE.e("Null paywall revision trying to create event data");
                return null;
            }
            revision = data.getRevision();
        }
        int i = revision;
        PaywallData paywall2 = legacy.getOffering().getPaywall();
        if (paywall2 == null || (id = paywall2.getId()) == null) {
            Offering.PaywallComponents paywallComponents2 = legacy.getOffering().getPaywallComponents();
            if (paywallComponents2 != null && (data2 = paywallComponents2.getData()) != null) {
                id2 = data2.getId();
            }
            str = id2;
        } else {
            str = id;
        }
        Locale locale = this._lastLocaleList.getValue().get(0);
        if (locale == null) {
            locale = Locale.getDefault();
        }
        PresentedOfferingContext presentedOfferingContext = getPresentedOfferingContext(offering);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        String lowerCase = getMode().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        String string = locale.toString();
        Intrinsics.checkNotNullExpressionValue(string, "locale.toString()");
        return new PaywallEvent.Data(str, presentedOfferingContext, i, uuidRandomUUID, lowerCase, string, this.isDarkMode, null, null, null, null, null, null, 8064, null);
    }

    private final PaywallEvent.Data createEventData(PaywallState.Loaded.Components components) {
        Offering offering = components.getOffering();
        Offering.PaywallComponents paywallComponents = components.getOffering().getPaywallComponents();
        if (paywallComponents == null) {
            Logger.INSTANCE.e("Null paywall revision trying to create event data");
            return null;
        }
        String id = paywallComponents.getData().getId();
        PresentedOfferingContext presentedOfferingContext = getPresentedOfferingContext(offering);
        int revision = paywallComponents.getData().getRevision();
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        String lowerCase = getMode().name().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return new PaywallEvent.Data(id, presentedOfferingContext, revision, uuidRandomUUID, lowerCase, components.getLocale().toString(), this.isDarkMode, null, null, null, null, null, null, 8064, null);
    }

    private final Map<String, CustomVariableValue> extractDefaultCustomVariables(Offering offering) {
        UiConfig uiConfig;
        Map customVariables;
        Offering.PaywallComponents paywallComponents = offering.getPaywallComponents();
        if (paywallComponents == null || (uiConfig = paywallComponents.getUiConfig()) == null || (customVariables = uiConfig.getCustomVariables()) == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(customVariables.size()));
        for (Map.Entry entry : customVariables.entrySet()) {
            linkedHashMap.put(entry.getKey(), CustomVariableValue.INSTANCE.from(((UiConfig.CustomVariableDefinition) entry.getValue()).getDefaultValue()));
        }
        return linkedHashMap;
    }

    private final PresentedOfferingContext getPresentedOfferingContext(Offering offering) {
        PresentedOfferingContext presentedOfferingContext;
        Package r0 = (Package) CollectionsKt.firstOrNull((List) offering.getAvailablePackages());
        return (r0 == null || (presentedOfferingContext = r0.getPresentedOfferingContext()) == null) ? new PresentedOfferingContext(offering.getIdentifier()) : presentedOfferingContext;
    }
}
