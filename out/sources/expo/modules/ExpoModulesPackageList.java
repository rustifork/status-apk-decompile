package expo.modules;

import expo.modules.adapters.react.ReactAdapterPackage;
import expo.modules.application.ApplicationModule;
import expo.modules.asset.AssetModule;
import expo.modules.blur.BlurModule;
import expo.modules.camera.CameraViewModule;
import expo.modules.constants.ConstantsModule;
import expo.modules.constants.ConstantsPackage;
import expo.modules.core.BasePackage;
import expo.modules.core.interfaces.Package;
import expo.modules.device.DeviceModule;
import expo.modules.devlauncher.DevLauncherPackage;
import expo.modules.devmenu.DevMenuPackage;
import expo.modules.devmenu.modules.DevMenuModule;
import expo.modules.easclient.EASClientModule;
import expo.modules.fetch.ExpoFetchModule;
import expo.modules.filesystem.FileSystemModule;
import expo.modules.filesystem.legacy.FileSystemLegacyModule;
import expo.modules.filesystem.legacy.FileSystemPackage;
import expo.modules.font.FontLoaderModule;
import expo.modules.font.FontUtilsModule;
import expo.modules.image.ExpoImageModule;
import expo.modules.imageloader.ImageLoaderPackage;
import expo.modules.imagemanipulator.ImageManipulatorModule;
import expo.modules.imagepicker.ImagePickerModule;
import expo.modules.integrity.IntegrityModule;
import expo.modules.keepawake.KeepAwakeModule;
import expo.modules.keepawake.KeepAwakePackage;
import expo.modules.kotlin.ModulesProvider;
import expo.modules.kotlin.edgeToEdge.EdgeToEdgePackage;
import expo.modules.kotlin.modules.Module;
import expo.modules.lineargradient.LinearGradientModule;
import expo.modules.localization.LocalizationModule;
import expo.modules.localization.LocalizationPackage;
import expo.modules.screencapture.ScreenCaptureModule;
import expo.modules.securestore.SecureStoreModule;
import expo.modules.splashscreen.SplashScreenModule;
import expo.modules.sqlite.SQLiteModule;
import expo.modules.superwallexpo.SuperwallExpoModule;
import expo.modules.tiktokshare.TikTokShareModule;
import expo.modules.trackingtransparency.TrackingTransparencyModule;
import expo.modules.updates.UpdatesModule;
import expo.modules.updates.UpdatesPackage;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class ExpoModulesPackageList implements ModulesProvider {

    private static class LazyHolder {
        static final List<Package> packagesList = Arrays.asList(new ReactAdapterPackage(), new ConstantsPackage(), new BasePackage(), new DevLauncherPackage(), new DevMenuPackage(), new FileSystemPackage(), new ImageLoaderPackage(), new KeepAwakePackage(), new EdgeToEdgePackage(), new LocalizationPackage(), new UpdatesPackage());
        static final List<Class<? extends Module>> modulesList = Arrays.asList(IntegrityModule.class, ExpoFetchModule.class, ApplicationModule.class, AssetModule.class, BlurModule.class, CameraViewModule.class, ConstantsModule.class, DevMenuModule.class, DeviceModule.class, EASClientModule.class, FileSystemModule.class, FileSystemLegacyModule.class, FontLoaderModule.class, FontUtilsModule.class, ExpoImageModule.class, ImageManipulatorModule.class, ImagePickerModule.class, KeepAwakeModule.class, LinearGradientModule.class, LocalizationModule.class, ScreenCaptureModule.class, SecureStoreModule.class, SplashScreenModule.class, SQLiteModule.class, SuperwallExpoModule.class, TrackingTransparencyModule.class, UpdatesModule.class, TikTokShareModule.class);

        private LazyHolder() {
        }
    }

    public static List<Package> getPackageList() {
        return LazyHolder.packagesList;
    }

    @Override // expo.modules.kotlin.ModulesProvider
    public List<Class<? extends Module>> getModulesList() {
        return LazyHolder.modulesList;
    }
}
