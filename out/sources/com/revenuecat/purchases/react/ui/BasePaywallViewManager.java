package com.revenuecat.purchases.react.ui;

import android.content.res.AssetManager;
import android.view.View;
import androidx.compose.ui.text.font.FontFamily;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.common.MapBuilder;
import com.facebook.react.uimanager.SimpleViewManager;
import com.facebook.react.uimanager.ThemedReactContext;
import com.facebook.react.uimanager.UIManagerHelper;
import com.facebook.react.uimanager.annotations.ReactProp;
import com.facebook.react.uimanager.events.Event;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.revenuecat.purchases.PresentedOfferingContext;
import com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper;
import com.revenuecat.purchases.react.ui.events.OnDismissEvent;
import com.revenuecat.purchases.react.ui.events.OnPurchaseCancelledEvent;
import com.revenuecat.purchases.react.ui.events.OnPurchaseCompletedEvent;
import com.revenuecat.purchases.react.ui.events.OnPurchaseErrorEvent;
import com.revenuecat.purchases.react.ui.events.OnPurchasePackageInitiatedEvent;
import com.revenuecat.purchases.react.ui.events.OnPurchaseStartedEvent;
import com.revenuecat.purchases.react.ui.events.OnRestoreCompletedEvent;
import com.revenuecat.purchases.react.ui.events.OnRestoreErrorEvent;
import com.revenuecat.purchases.react.ui.events.OnRestoreStartedEvent;
import com.revenuecat.purchases.ui.revenuecatui.CustomVariableValue;
import com.revenuecat.purchases.ui.revenuecatui.fonts.CustomFontProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BasePaywallViewManager.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u0000 @*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001@B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J+\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH&¢\u0006\u0002\u0010\rJ\u001d\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00020\u0010H&¢\u0006\u0002\u0010\u0011J)\u0010\u0012\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00150\u0014H&¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0014H\u0016J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u001a\u001a\u00020\u001bH&¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007¢\u0006\u0002\u0010 J\u001f\u0010!\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010 J\u001a\u0010\"\u001a\u00020\f2\u0006\u0010#\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010\u001fH\u0002J\u001f\u0010%\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010 J\u001d\u0010&\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\u0006\u0010\u001e\u001a\u00020\u001fH\u0002¢\u0006\u0002\u0010 J\u001f\u0010'\u001a\u00020\u00072\u0006\u0010\b\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0002\u0010 J\u001d\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0002\b,J#\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00070.2\u0006\u0010*\u001a\u00020+2\u0006\u0010\b\u001a\u00020\u0002H\u0000¢\u0006\u0002\b/J,\u00100\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001801*\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0018012\u0006\u00102\u001a\u000203H\u0002J*\u00104\u001a\u00020\u0007*\u0002052\u0006\u00106\u001a\u0002072\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\u00180\u0014H\u0002J$\u00109\u001a\u00020\u00072\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\n\u0010>\u001a\u0006\u0012\u0002\b\u00030?H\u0004¨\u0006A"}, d2 = {"Lcom/revenuecat/purchases/react/ui/BasePaywallViewManager;", "T", "Landroid/view/View;", "Lcom/facebook/react/uimanager/SimpleViewManager;", "<init>", "()V", "setOfferingId", "", "view", "offeringId", "", BasePaywallViewManager.OPTION_OFFERING_AVAILABLE_PACKAGES_PRESENTED_OFFERING_CONTEXT, "Lcom/revenuecat/purchases/PresentedOfferingContext;", "(Landroid/view/View;Ljava/lang/String;Lcom/revenuecat/purchases/PresentedOfferingContext;)V", "setDisplayDismissButton", "display", "", "(Landroid/view/View;Z)V", "setCustomVariables", BasePaywallViewManager.OPTION_CUSTOM_VARIABLES, "", "Lcom/revenuecat/purchases/ui/revenuecatui/CustomVariableValue;", "(Landroid/view/View;Ljava/util/Map;)V", "getExportedCustomDirectEventTypeConstants", "", "setFontFamily", "customFontProvider", "Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomFontProvider;", "(Landroid/view/View;Lcom/revenuecat/purchases/ui/revenuecatui/fonts/CustomFontProvider;)V", "setOptions", "options", "Lcom/facebook/react/bridge/ReadableMap;", "(Landroid/view/View;Lcom/facebook/react/bridge/ReadableMap;)V", "setOfferingIdProp", "getPresentedOfferingContext", "offeringIdentifier", "offeringMap", "setFontFamilyProp", "setDisplayCloseButton", "setCustomVariablesProp", "createPaywallListenerWrapper", "Lcom/revenuecat/purchases/hybridcommon/ui/PaywallListenerWrapper;", "themedReactContext", "Lcom/facebook/react/uimanager/ThemedReactContext;", "createPaywallListenerWrapper$react_native_purchases_ui_release", "getDismissHandler", "Lkotlin/Function0;", "getDismissHandler$react_native_purchases_ui_release", "putEvent", "Lcom/facebook/react/common/MapBuilder$Builder;", "paywallEvent", "Lcom/revenuecat/purchases/react/ui/PaywallEventName;", "putMap", "Lcom/facebook/react/bridge/WritableNativeMap;", "keyMap", "Lcom/revenuecat/purchases/react/ui/PaywallEventKey;", "dictionary", "emitEvent", "context", "Lcom/facebook/react/bridge/ReactContext;", "viewId", "", "event", "Lcom/facebook/react/uimanager/events/Event;", "PropNames", "react-native-purchases-ui_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BasePaywallViewManager<T extends View> extends SimpleViewManager<T> {
    private static final String OFFERING_IDENTIFIER = "identifier";
    private static final String OPTION_CUSTOM_VARIABLES = "customVariables";
    private static final String OPTION_DISPLAY_CLOSE_BUTTON = "displayCloseButton";
    private static final String OPTION_FONT_FAMILY = "fontFamily";
    private static final String OPTION_OFFERING = "offering";
    private static final String OPTION_OFFERING_AVAILABLE_PACKAGES = "availablePackages";
    private static final String OPTION_OFFERING_AVAILABLE_PACKAGES_PRESENTED_OFFERING_CONTEXT = "presentedOfferingContext";
    private static final String PROP_OPTIONS = "options";

    public abstract void setCustomVariables(T view, Map<String, ? extends CustomVariableValue> customVariables);

    public abstract void setDisplayDismissButton(T view, boolean display);

    public abstract void setFontFamily(T view, CustomFontProvider customFontProvider);

    public abstract void setOfferingId(T view, String offeringId, PresentedOfferingContext presentedOfferingContext);

    public static /* synthetic */ void setOfferingId$default(BasePaywallViewManager basePaywallViewManager, View view, String str, PresentedOfferingContext presentedOfferingContext, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setOfferingId");
        }
        if ((i & 4) != 0) {
            presentedOfferingContext = null;
        }
        basePaywallViewManager.setOfferingId(view, str, presentedOfferingContext);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        return putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(putEvent(MapBuilder.builder(), PaywallEventName.ON_PURCHASE_STARTED), PaywallEventName.ON_PURCHASE_COMPLETED), PaywallEventName.ON_PURCHASE_ERROR), PaywallEventName.ON_PURCHASE_CANCELLED), PaywallEventName.ON_RESTORE_STARTED), PaywallEventName.ON_RESTORE_COMPLETED), PaywallEventName.ON_RESTORE_ERROR), PaywallEventName.ON_DISMISS), PaywallEventName.ON_MEASURE), PaywallEventName.ON_PURCHASE_PACKAGE_INITIATED).build();
    }

    @ReactProp(name = "options")
    public final void setOptions(T view, ReadableMap options) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (options != null) {
            setOfferingIdProp(view, options);
            setFontFamilyProp(view, options);
            setDisplayCloseButton(view, options);
            setCustomVariablesProp(view, options);
        }
    }

    private final void setOfferingIdProp(T view, ReadableMap options) {
        HashMap<String, Object> hashMap = options != null ? options.toHashMap() : null;
        if (hashMap == null || !hashMap.containsKey(OPTION_OFFERING) || hashMap.get(OPTION_OFFERING) == null) {
            return;
        }
        ReadableMap readableMapAsMap = options.getDynamic(OPTION_OFFERING).asMap();
        String string = readableMapAsMap != null ? readableMapAsMap.getString(OFFERING_IDENTIFIER) : null;
        if (string == null) {
            return;
        }
        setOfferingId(view, string, getPresentedOfferingContext(string, readableMapAsMap));
    }

    private final PresentedOfferingContext getPresentedOfferingContext(String offeringIdentifier, ReadableMap offeringMap) {
        ReadableArray array;
        ArrayList<Object> arrayList = (offeringMap == null || (array = offeringMap.getArray(OPTION_OFFERING_AVAILABLE_PACKAGES)) == null) ? null : array.toArrayList();
        Object objFirstOrNull = arrayList != null ? CollectionsKt.firstOrNull((List) arrayList) : null;
        Map map = objFirstOrNull instanceof Map ? (Map) objFirstOrNull : null;
        Object obj = map != null ? map.get(OPTION_OFFERING_AVAILABLE_PACKAGES_PRESENTED_OFFERING_CONTEXT) : null;
        return RNPurchasesConverters.INSTANCE.presentedOfferingContext(offeringIdentifier, obj instanceof Map ? (Map) obj : null);
    }

    private final void setFontFamilyProp(T view, ReadableMap options) {
        String string;
        if (options == null || (string = options.getString("fontFamily")) == null) {
            return;
        }
        FontAssetManager fontAssetManager = FontAssetManager.INSTANCE;
        AssetManager assets = view.getResources().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        FontFamily fontFamily = fontAssetManager.getFontFamily(string, assets);
        if (fontFamily != null) {
            setFontFamily(view, new CustomFontProvider(fontFamily));
        }
    }

    private final void setDisplayCloseButton(T view, ReadableMap options) {
        if (!options.hasKey(OPTION_DISPLAY_CLOSE_BUTTON)) {
            options = null;
        }
        if (options != null) {
            setDisplayDismissButton(view, options.getBoolean(OPTION_DISPLAY_CLOSE_BUTTON));
        }
    }

    private final void setCustomVariablesProp(T view, ReadableMap options) {
        ReadableMap map;
        if (options == null || (map = options.getMap(OPTION_CUSTOM_VARIABLES)) == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            String string = map.getString(strNextKey);
            if (string != null) {
                linkedHashMap.put(strNextKey, new CustomVariableValue.String(string));
            }
        }
        if (linkedHashMap.isEmpty()) {
            return;
        }
        setCustomVariables(view, linkedHashMap);
    }

    public final PaywallListenerWrapper createPaywallListenerWrapper$react_native_purchases_ui_release(final ThemedReactContext themedReactContext, final View view) {
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        return new PaywallListenerWrapper() { // from class: com.revenuecat.purchases.react.ui.BasePaywallViewManager$createPaywallListenerWrapper$1
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onPurchaseStarted(Map<String, ? extends Object> rcPackage) {
                Intrinsics.checkNotNullParameter(rcPackage, "rcPackage");
                this.emitEvent(themedReactContext, view.getId(), new OnPurchaseStartedEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), rcPackage));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onPurchaseCompleted(Map<String, ? extends Object> customerInfo, Map<String, ? extends Object> storeTransaction) {
                Intrinsics.checkNotNullParameter(customerInfo, "customerInfo");
                Intrinsics.checkNotNullParameter(storeTransaction, "storeTransaction");
                this.emitEvent(themedReactContext, view.getId(), new OnPurchaseCompletedEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), customerInfo, storeTransaction));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onPurchaseError(Map<String, ? extends Object> error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.emitEvent(themedReactContext, view.getId(), new OnPurchaseErrorEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), error));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper, com.revenuecat.purchases.ui.revenuecatui.PaywallListener
            public void onPurchaseCancelled() {
                this.emitEvent(themedReactContext, view.getId(), new OnPurchaseCancelledEvent(ViewExtensionsKt.getSurfaceId(view), view.getId()));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper, com.revenuecat.purchases.ui.revenuecatui.PaywallListener
            public void onRestoreStarted() {
                this.emitEvent(themedReactContext, view.getId(), new OnRestoreStartedEvent(ViewExtensionsKt.getSurfaceId(view), view.getId()));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onRestoreCompleted(Map<String, ? extends Object> customerInfo) {
                Intrinsics.checkNotNullParameter(customerInfo, "customerInfo");
                this.emitEvent(themedReactContext, view.getId(), new OnRestoreCompletedEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), customerInfo));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onRestoreError(Map<String, ? extends Object> error) {
                Intrinsics.checkNotNullParameter(error, "error");
                this.emitEvent(themedReactContext, view.getId(), new OnRestoreErrorEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), error));
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // com.revenuecat.purchases.hybridcommon.ui.PaywallListenerWrapper
            public void onPurchasePackageInitiated(Map<String, ? extends Object> rcPackage, String requestId) {
                Intrinsics.checkNotNullParameter(rcPackage, "rcPackage");
                Intrinsics.checkNotNullParameter(requestId, "requestId");
                this.emitEvent(themedReactContext, view.getId(), new OnPurchasePackageInitiatedEvent(ViewExtensionsKt.getSurfaceId(view), view.getId(), rcPackage, requestId));
            }
        };
    }

    public final Function0<Unit> getDismissHandler$react_native_purchases_ui_release(final ThemedReactContext themedReactContext, final View view) {
        Intrinsics.checkNotNullParameter(themedReactContext, "themedReactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        return new Function0() { // from class: com.revenuecat.purchases.react.ui.BasePaywallViewManager$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BasePaywallViewManager.getDismissHandler$lambda$5(view, this, themedReactContext);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getDismissHandler$lambda$5(View view, BasePaywallViewManager basePaywallViewManager, ThemedReactContext themedReactContext) {
        basePaywallViewManager.emitEvent(themedReactContext, view.getId(), new OnDismissEvent(ViewExtensionsKt.getSurfaceId(view), view.getId()));
        return Unit.INSTANCE;
    }

    private final MapBuilder.Builder<String, Object> putEvent(MapBuilder.Builder<String, Object> builder, PaywallEventName paywallEventName) {
        return builder.put(paywallEventName.getEventName(), MapBuilder.of("registrationName", paywallEventName.getEventName()));
    }

    private final void putMap(WritableNativeMap writableNativeMap, PaywallEventKey paywallEventKey, Map<String, ? extends Object> map) {
        writableNativeMap.putMap(paywallEventKey.getKey(), RNPurchasesConverters.convertMapToWriteableMap(map));
    }

    protected final void emitEvent(ReactContext context, int viewId, Event<?> event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        EventDispatcher eventDispatcherForReactTag = UIManagerHelper.getEventDispatcherForReactTag(context, viewId);
        if (eventDispatcherForReactTag != null) {
            eventDispatcherForReactTag.dispatchEvent(event);
        }
    }
}
