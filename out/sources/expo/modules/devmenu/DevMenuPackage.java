package expo.modules.devmenu;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.facebook.react.ReactApplication;
import com.facebook.react.ReactHost;
import com.facebook.react.ReactPackage;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ReactShadowNode;
import com.facebook.react.uimanager.ViewManager;
import expo.interfaces.devmenu.ReactHostWrapper;
import expo.modules.core.interfaces.ApplicationLifecycleListener;
import expo.modules.core.interfaces.Package;
import expo.modules.core.interfaces.ReactActivityHandler;
import expo.modules.core.interfaces.ReactActivityLifecycleListener;
import expo.modules.devmenu.DevMenuPackage;
import expo.modules.devmenu.compose.BindingView;
import expo.modules.devmenu.compose.DevMenuViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DevMenuPackage.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000b0\u00062\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u001c\u0010\u0014\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0018\u00010\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0011H\u0016¨\u0006\u0017"}, d2 = {"Lexpo/modules/devmenu/DevMenuPackage;", "Lexpo/modules/core/interfaces/Package;", "Lcom/facebook/react/ReactPackage;", "<init>", "()V", "createNativeModules", "", "Lcom/facebook/react/bridge/NativeModule;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "createViewManagers", "Lcom/facebook/react/uimanager/ViewManager;", "Landroid/view/View;", "Lcom/facebook/react/uimanager/ReactShadowNode;", "createReactActivityLifecycleListeners", "Lexpo/modules/core/interfaces/ReactActivityLifecycleListener;", "activityContext", "Landroid/content/Context;", "createReactActivityHandlers", "Lexpo/modules/core/interfaces/ReactActivityHandler;", "createApplicationLifecycleListeners", "Lexpo/modules/core/interfaces/ApplicationLifecycleListener;", "context", "expo-dev-menu_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevMenuPackage implements Package, ReactPackage {
    public static final int $stable = 0;

    @Override // com.facebook.react.ReactPackage
    public List<NativeModule> createNativeModules(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.emptyList();
    }

    @Override // com.facebook.react.ReactPackage
    public List<ViewManager<View, ReactShadowNode<?>>> createViewManagers(ReactApplicationContext reactContext) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        return CollectionsKt.emptyList();
    }

    @Override // expo.modules.core.interfaces.Package
    public List<ReactActivityLifecycleListener> createReactActivityLifecycleListeners(Context activityContext) {
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: expo.modules.devmenu.DevMenuPackage$createReactActivityLifecycleListeners$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DevMenuPackage.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016¨\u0006\b"}, d2 = {"expo/modules/devmenu/DevMenuPackage$createReactActivityLifecycleListeners$1", "Lexpo/modules/core/interfaces/ReactActivityLifecycleListener;", "onCreate", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "expo-dev-menu_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C60211 implements ReactActivityLifecycleListener {
        C60211() {
        }

        @Override // expo.modules.core.interfaces.ReactActivityLifecycleListener
        public void onCreate(final Activity activity, Bundle savedInstanceState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if (!DevMenuManager.INSTANCE.isInitialized()) {
                DevMenuManager devMenuManager = DevMenuManager.INSTANCE;
                ComponentCallbacks2 application = activity.getApplication();
                Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
                devMenuManager.initializeWithReactHost(new ReactHostWrapper(((ReactApplication) application).getReactNativeHost(), new Function0() { // from class: expo.modules.devmenu.DevMenuPackage$createReactActivityLifecycleListeners$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DevMenuPackage.C60211.onCreate$lambda$0(activity);
                    }
                }));
                return;
            }
            DevMenuManager.INSTANCE.synchronizeDelegate();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ReactHost onCreate$lambda$0(Activity activity) {
            ComponentCallbacks2 application = activity.getApplication();
            Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.facebook.react.ReactApplication");
            return ((ReactApplication) application).getReactHost();
        }
    }

    @Override // expo.modules.core.interfaces.Package
    public List<ReactActivityHandler> createReactActivityHandlers(Context activityContext) {
        return CollectionsKt.emptyList();
    }

    /* JADX INFO: renamed from: expo.modules.devmenu.DevMenuPackage$createReactActivityHandlers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DevMenuPackage.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"expo/modules/devmenu/DevMenuPackage$createReactActivityHandlers$1", "Lexpo/modules/core/interfaces/ReactActivityHandler;", "createReactRootViewContainer", "Landroid/view/ViewGroup;", "activity", "Landroid/app/Activity;", "onKeyUp", "", "keyCode", "", "event", "Landroid/view/KeyEvent;", "expo-dev-menu_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C60201 implements ReactActivityHandler {
        C60201() {
        }

        @Override // expo.modules.core.interfaces.ReactActivityHandler
        public ViewGroup createReactRootViewContainer(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Activity activity2 = activity;
            FrameLayout frameLayout = new FrameLayout(activity2);
            final AppCompatActivity appCompatActivity = (AppCompatActivity) activity;
            final Function0 function0 = null;
            frameLayout.addView(new BindingView(activity2, new ViewModelLazy(Reflection.getOrCreateKotlinClass(DevMenuViewModel.class), new Function0<ViewModelStore>() { // from class: expo.modules.devmenu.DevMenuPackage$createReactActivityHandlers$1$createReactRootViewContainer$lambda$0$$inlined$viewModels$default$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ViewModelStore invoke() {
                    return appCompatActivity.getViewModelStore();
                }
            }, new Function0<ViewModelProvider.Factory>() { // from class: expo.modules.devmenu.DevMenuPackage$createReactActivityHandlers$1$createReactRootViewContainer$lambda$0$$inlined$viewModels$default$1
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ViewModelProvider.Factory invoke() {
                    return appCompatActivity.getDefaultViewModelProviderFactory();
                }
            }, new Function0<CreationExtras>() { // from class: expo.modules.devmenu.DevMenuPackage$createReactActivityHandlers$1$createReactRootViewContainer$lambda$0$$inlined$viewModels$default$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final CreationExtras invoke() {
                    CreationExtras creationExtras;
                    Function0 function02 = function0;
                    return (function02 == null || (creationExtras = (CreationExtras) function02.invoke()) == null) ? appCompatActivity.getDefaultViewModelCreationExtras() : creationExtras;
                }
            })));
            return frameLayout;
        }

        @Override // expo.modules.core.interfaces.ReactActivityHandler
        public boolean onKeyUp(int keyCode, KeyEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return DevMenuManager.INSTANCE.onKeyEvent(keyCode, event);
        }
    }

    @Override // expo.modules.core.interfaces.Package
    public List<ApplicationLifecycleListener> createApplicationLifecycleListeners(Context context) {
        return CollectionsKt.listOf(new ApplicationLifecycleListener() { // from class: expo.modules.devmenu.DevMenuPackage.createApplicationLifecycleListeners.1
            @Override // expo.modules.core.interfaces.ApplicationLifecycleListener
            public void onCreate(Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                DevMenuPreferencesHandle.INSTANCE.init(application);
                AppInfo.INSTANCE.init(application);
            }
        });
    }
}
