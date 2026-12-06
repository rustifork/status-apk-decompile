package expo.modules.devlauncher.koin;

import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.koin.core.KoinApplication;

/* JADX INFO: compiled from: DevLauncherKoinApp.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lexpo/modules/devlauncher/koin/DevLauncherKoinContext;", "", "<init>", "()V", "internalApp", "Lorg/koin/core/KoinApplication;", "reinitialize", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "getApp", "()Lorg/koin/core/KoinApplication;", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherKoinContext {
    public static final DevLauncherKoinContext INSTANCE = new DevLauncherKoinContext();
    private static KoinApplication internalApp = (KoinApplication) DevLauncherKoinAppKt.koinAppFactory.invoke();
    public static final int $stable = 8;

    private DevLauncherKoinContext() {
    }

    public final void reinitialize() {
        internalApp.close();
        internalApp = (KoinApplication) DevLauncherKoinAppKt.koinAppFactory.invoke();
    }

    public final KoinApplication getApp() {
        return internalApp;
    }
}
