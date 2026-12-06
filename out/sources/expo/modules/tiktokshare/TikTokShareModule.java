package expo.modules.tiktokshare;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.MimeTypeMap;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.tracing.Trace;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.tiktok.open.sdk.core.appcheck.TikTokAppCheckUtil;
import com.tiktok.open.sdk.share.Format;
import com.tiktok.open.sdk.share.MediaType;
import com.tiktok.open.sdk.share.ShareApi;
import com.tiktok.open.sdk.share.ShareRequest;
import com.tiktok.open.sdk.share.ShareResponse;
import com.tiktok.open.sdk.share.model.LaunchResult;
import com.tiktok.open.sdk.share.model.MediaContent;
import expo.modules.kotlin.Promise;
import expo.modules.kotlin.events.EventListenerWithPayload;
import expo.modules.kotlin.events.EventListenerWithSenderAndPayload;
import expo.modules.kotlin.events.EventName;
import expo.modules.kotlin.events.OnActivityResultPayload;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.kotlin.functions.AsyncFunctionWithPromiseComponent;
import expo.modules.kotlin.functions.BoolAsyncFunctionComponent;
import expo.modules.kotlin.functions.DoubleAsyncFunctionComponent;
import expo.modules.kotlin.functions.FloatAsyncFunctionComponent;
import expo.modules.kotlin.functions.IntAsyncFunctionComponent;
import expo.modules.kotlin.functions.Queues;
import expo.modules.kotlin.functions.StringAsyncFunctionComponent;
import expo.modules.kotlin.functions.SyncFunctionComponent;
import expo.modules.kotlin.functions.UntypedAsyncFunctionComponent;
import expo.modules.kotlin.modules.Module;
import expo.modules.kotlin.modules.ModuleDefinitionBuilder;
import expo.modules.kotlin.modules.ModuleDefinitionData;
import expo.modules.kotlin.types.AnyType;
import expo.modules.kotlin.types.AnyTypeProvider;
import expo.modules.kotlin.types.LazyKType;
import expo.modules.kotlin.types.ReturnType;
import expo.modules.kotlin.types.ReturnTypeProvider;
import expo.modules.kotlin.types.TypeConverterProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: TikTokShareModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0012\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lexpo/modules/tiktokshare/TikTokShareModule;", "Lexpo/modules/kotlin/modules/Module;", "<init>", "()V", "pendingPromise", "Lexpo/modules/kotlin/Promise;", "definition", "Lexpo/modules/kotlin/modules/ModuleDefinitionData;", "handleShareResponse", "", SDKConstants.PARAM_INTENT, "Landroid/content/Intent;", "saveToGallery", "context", "Landroid/content/Context;", "source", "Ljava/io/File;", "clientKey", "", "activity", "Landroid/app/Activity;", "tiktok-share_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TikTokShareModule extends Module {
    private Promise pendingPromise;

    @Override // expo.modules.kotlin.modules.Module
    public ModuleDefinitionData definition() {
        UntypedAsyncFunctionComponent untypedAsyncFunctionComponent;
        AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent;
        TikTokShareModule tikTokShareModule = this;
        Trace.beginSection("[ExpoModulesCore] " + (tikTokShareModule.getClass() + ".ModuleDefinition"));
        try {
            ModuleDefinitionBuilder moduleDefinitionBuilder = new ModuleDefinitionBuilder(tikTokShareModule);
            moduleDefinitionBuilder.Name("TikTokShare");
            ModuleDefinitionBuilder moduleDefinitionBuilder2 = moduleDefinitionBuilder;
            AnyType[] anyTypeArr = new AnyType[0];
            ReturnTypeProvider returnTypeProvider = ReturnTypeProvider.INSTANCE;
            ReturnType returnType = returnTypeProvider.getTypes().get(Reflection.getOrCreateKotlinClass(Object.class));
            if (returnType == null) {
                returnType = new ReturnType(Reflection.getOrCreateKotlinClass(Object.class));
                returnTypeProvider.getTypes().put(Reflection.getOrCreateKotlinClass(Object.class), returnType);
            }
            moduleDefinitionBuilder2.getSyncFunctions().put("isAvailable", new SyncFunctionComponent("isAvailable", anyTypeArr, returnType, new Function1<Object[], Object>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$FunctionWithoutArgs$1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object[] it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Activity currentActivity = this.this$0.getAppContext().getCurrentActivity();
                    boolean z = false;
                    if (currentActivity == null) {
                        return false;
                    }
                    if (this.this$0.clientKey(currentActivity) != null && TikTokAppCheckUtil.INSTANCE.getInstalledTikTokApp(currentActivity) != null) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            }));
            ModuleDefinitionBuilder moduleDefinitionBuilder3 = moduleDefinitionBuilder;
            TypeConverterProvider converters = moduleDefinitionBuilder3.getConverters();
            AnyType[] anyTypeArr2 = new AnyType[1];
            AnyType anyType = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(List.class), false));
            if (anyType == null) {
                anyType = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(List.class), false, new Function0<KType>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$AsyncFunctionWithPromise$1
                    @Override // kotlin.jvm.functions.Function0
                    public final KType invoke() {
                        return Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                    }
                }), converters);
            }
            anyTypeArr2[0] = anyType;
            AsyncFunctionWithPromiseComponent asyncFunctionWithPromiseComponent2 = new AsyncFunctionWithPromiseComponent("shareImages", anyTypeArr2, new Function2<Object[], Promise, Unit>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$AsyncFunctionWithPromise$2
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Object[] objArr, Promise promise) throws PackageManager.NameNotFoundException, CodedException {
                    Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                    Intrinsics.checkNotNullParameter(promise, "promise");
                    List list = (List) objArr[0];
                    Activity currentActivity = this.this$0.getAppContext().getCurrentActivity();
                    if (currentActivity != null) {
                        String strClientKey = this.this$0.clientKey(currentActivity);
                        if (strClientKey == null) {
                            throw new CodedException("ERR_TIKTOK_NOT_CONFIGURED", "This build has no TikTok client key", null);
                        }
                        if (list.isEmpty()) {
                            throw new CodedException("ERR_TIKTOK_BAD_FILE", "Nothing to share", null);
                        }
                        String str = currentActivity.getPackageName() + ".tiktokshare.fileprovider";
                        List<String> list2 = list;
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                        for (String str2 : list2) {
                            String path = Uri.parse(str2).getPath();
                            if (path == null) {
                                throw new CodedException("ERR_TIKTOK_BAD_FILE", "Expected a local file URI: " + str2, null);
                            }
                            Uri uriForFile = FileProvider.getUriForFile(currentActivity, str, new File(path));
                            Iterator it = TikTokShareModuleKt.TIKTOK_PACKAGES.iterator();
                            while (it.hasNext()) {
                                try {
                                    currentActivity.grantUriPermission((String) it.next(), uriForFile, 1);
                                } catch (Exception unused) {
                                }
                            }
                            arrayList.add(uriForFile.toString());
                        }
                        ArrayList arrayList2 = arrayList;
                        Promise promise2 = this.this$0.pendingPromise;
                        if (promise2 != null) {
                            promise2.resolve(MapsKt.mapOf(TuplesKt.to("errorCode", -2), TuplesKt.to("errorMessage", "Superseded")));
                        }
                        this.this$0.pendingPromise = promise;
                        MediaContent mediaContent = new MediaContent(MediaType.IMAGE, new ArrayList(arrayList2));
                        Format format = Format.DEFAULT;
                        String packageName = currentActivity.getPackageName();
                        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
                        String name = currentActivity.getClass().getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        LaunchResult launchResultShare = new ShareApi(currentActivity).share(new ShareRequest(strClientKey, mediaContent, format, packageName, name));
                        if (launchResultShare.getResult() != 0) {
                            this.this$0.pendingPromise = null;
                            promise.resolve(MapsKt.mapOf(TuplesKt.to("errorCode", Integer.valueOf(launchResultShare.getResult())), TuplesKt.to("errorMessage", "TikTok share was not sent")));
                            return;
                        }
                        return;
                    }
                    throw new CodedException("ERR_TIKTOK_NO_ACTIVITY", "No activity to share from", null);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws PackageManager.NameNotFoundException, CodedException {
                    invoke2(objArr, promise);
                    return Unit.INSTANCE;
                }
            });
            moduleDefinitionBuilder3.getAsyncFunctions().put("shareImages", asyncFunctionWithPromiseComponent2);
            asyncFunctionWithPromiseComponent2.runOnQueue(Queues.MAIN);
            ModuleDefinitionBuilder moduleDefinitionBuilder4 = moduleDefinitionBuilder;
            if (Intrinsics.areEqual(List.class, Promise.class)) {
                asyncFunctionWithPromiseComponent = new AsyncFunctionWithPromiseComponent("saveImages", new AnyType[0], new Function2<Object[], Promise, Unit>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$AsyncFunction$1
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Object[] objArr, Promise promise) throws CodedException {
                        Intrinsics.checkNotNullParameter(objArr, "<unused var>");
                        Intrinsics.checkNotNullParameter(promise, "promise");
                        List<String> list = (List) promise;
                        Context reactContext = this.this$0.getAppContext().getReactContext();
                        if (reactContext == null) {
                            throw new CodedException("ERR_PHOTOS_SAVE", "No context to save from", null);
                        }
                        if (list.isEmpty()) {
                            throw new CodedException("ERR_PHOTOS_BAD_FILE", "Nothing to save", null);
                        }
                        if (Build.VERSION.SDK_INT < 29 && ContextCompat.checkSelfPermission(reactContext, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            throw new CodedException("ERR_PHOTOS_PERMISSION", "No permission to save to the gallery", null);
                        }
                        for (String str : list) {
                            String path = Uri.parse(str).getPath();
                            if (path != null) {
                                try {
                                    this.this$0.saveToGallery(reactContext, new File(path));
                                } catch (Exception e) {
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "Could not save to the gallery";
                                    }
                                    throw new CodedException("ERR_PHOTOS_SAVE", message, e);
                                }
                            } else {
                                throw new CodedException("ERR_PHOTOS_BAD_FILE", "Expected a local file URI: " + str, null);
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Object[] objArr, Promise promise) throws CodedException {
                        invoke2(objArr, promise);
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TypeConverterProvider converters2 = moduleDefinitionBuilder4.getConverters();
                AnyType[] anyTypeArr3 = new AnyType[1];
                AnyType anyType2 = AnyTypeProvider.INSTANCE.getTypesMap().get(new Pair(Reflection.getOrCreateKotlinClass(List.class), false));
                if (anyType2 == null) {
                    anyType2 = new AnyType(new LazyKType(Reflection.getOrCreateKotlinClass(List.class), false, new Function0<KType>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$AsyncFunction$2
                        @Override // kotlin.jvm.functions.Function0
                        public final KType invoke() {
                            return Reflection.typeOf(List.class, KTypeProjection.INSTANCE.invariant(Reflection.typeOf(String.class)));
                        }
                    }), converters2);
                }
                anyTypeArr3[0] = anyType2;
                Function1<Object[], Unit> function1 = new Function1<Object[], Unit>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$AsyncFunction$3
                    @Override // kotlin.jvm.functions.Function1
                    public final Unit invoke(Object[] objArr) throws CodedException {
                        Intrinsics.checkNotNullParameter(objArr, "<destruct>");
                        List<String> list = (List) objArr[0];
                        Context reactContext = this.this$0.getAppContext().getReactContext();
                        if (reactContext == null) {
                            throw new CodedException("ERR_PHOTOS_SAVE", "No context to save from", null);
                        }
                        if (list.isEmpty()) {
                            throw new CodedException("ERR_PHOTOS_BAD_FILE", "Nothing to save", null);
                        }
                        if (Build.VERSION.SDK_INT < 29 && ContextCompat.checkSelfPermission(reactContext, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            throw new CodedException("ERR_PHOTOS_PERMISSION", "No permission to save to the gallery", null);
                        }
                        for (String str : list) {
                            String path = Uri.parse(str).getPath();
                            if (path != null) {
                                try {
                                    this.this$0.saveToGallery(reactContext, new File(path));
                                } catch (Exception e) {
                                    String message = e.getMessage();
                                    if (message == null) {
                                        message = "Could not save to the gallery";
                                    }
                                    throw new CodedException("ERR_PHOTOS_SAVE", message, e);
                                }
                            } else {
                                throw new CodedException("ERR_PHOTOS_BAD_FILE", "Expected a local file URI: " + str, null);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (!Intrinsics.areEqual(Unit.class, Integer.TYPE)) {
                    if (!Intrinsics.areEqual(Unit.class, Boolean.TYPE)) {
                        if (!Intrinsics.areEqual(Unit.class, Double.TYPE)) {
                            if (!Intrinsics.areEqual(Unit.class, Float.TYPE)) {
                                if (Intrinsics.areEqual(Unit.class, String.class)) {
                                    untypedAsyncFunctionComponent = new StringAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                                } else {
                                    untypedAsyncFunctionComponent = new UntypedAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                                }
                            } else {
                                untypedAsyncFunctionComponent = new FloatAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                            }
                        } else {
                            untypedAsyncFunctionComponent = new DoubleAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                        }
                    } else {
                        untypedAsyncFunctionComponent = new BoolAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                    }
                } else {
                    untypedAsyncFunctionComponent = new IntAsyncFunctionComponent("saveImages", anyTypeArr3, function1);
                }
                asyncFunctionWithPromiseComponent = untypedAsyncFunctionComponent;
            }
            moduleDefinitionBuilder4.getAsyncFunctions().put("saveImages", asyncFunctionWithPromiseComponent);
            moduleDefinitionBuilder.getEventListeners().put(EventName.ON_NEW_INTENT, new EventListenerWithPayload(EventName.ON_NEW_INTENT, new Function1<Intent, Unit>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$OnNewIntent$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Intent intent) {
                    invoke2(intent);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Intent it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.this$0.handleShareResponse(it);
                }
            }));
            moduleDefinitionBuilder.getEventListeners().put(EventName.ON_ACTIVITY_RESULT, new EventListenerWithSenderAndPayload(EventName.ON_ACTIVITY_RESULT, new Function2<Activity, OnActivityResultPayload, Unit>() { // from class: expo.modules.tiktokshare.TikTokShareModule$definition$lambda$8$$inlined$OnActivityResult$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Activity activity, OnActivityResultPayload onActivityResultPayload) {
                    invoke2(activity, onActivityResultPayload);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(Activity sender, OnActivityResultPayload payload) {
                    Intrinsics.checkNotNullParameter(sender, "sender");
                    Intrinsics.checkNotNullParameter(payload, "payload");
                    this.this$0.handleShareResponse(payload.getData());
                }
            }));
            return moduleDefinitionBuilder.buildModule();
        } finally {
            Trace.endSection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleShareResponse(Intent intent) {
        Promise promise;
        ShareResponse shareResponseFromIntent;
        Activity currentActivity = getAppContext().getCurrentActivity();
        if (currentActivity == null || (promise = this.pendingPromise) == null || (shareResponseFromIntent = new ShareApi(currentActivity).getShareResponseFromIntent(intent)) == null) {
            return;
        }
        this.pendingPromise = null;
        promise.resolve(MapsKt.mapOf(TuplesKt.to("errorCode", Integer.valueOf(shareResponseFromIntent.getErrorCode())), TuplesKt.to("subErrorCode", shareResponseFromIntent.getSubErrorCode()), TuplesKt.to("errorMessage", shareResponseFromIntent.getErrorMsg())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveToGallery(Context context, File source) throws Exception {
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt.getExtension(source));
        if (mimeTypeFromExtension == null) {
            mimeTypeFromExtension = "image/png";
        }
        if (Build.VERSION.SDK_INT < 29) {
            File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Status");
            file.mkdirs();
            MediaScannerConnection.scanFile(context, new String[]{FilesKt.copyTo$default(source, new File(file, source.getName()), true, 0, 4, null).getAbsolutePath()}, new String[]{mimeTypeFromExtension}, null);
            return;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", source.getName());
        contentValues.put("mime_type", mimeTypeFromExtension);
        contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/Status");
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.getContentUri("external_primary"), contentValues);
        if (uriInsert == null) {
            throw new IllegalStateException("The gallery refused the image");
        }
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                throw new IllegalStateException("Could not open the gallery image");
            }
            FileInputStream fileInputStream = outputStreamOpenOutputStream;
            try {
                OutputStream outputStream = fileInputStream;
                fileInputStream = new FileInputStream(source);
                try {
                    ByteStreamsKt.copyTo$default(fileInputStream, outputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    CloseableKt.closeFinally(fileInputStream, null);
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("is_pending", (Integer) 0);
                    Unit unit = Unit.INSTANCE;
                    contentResolver.update(uriInsert, contentValues2, null, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            contentResolver.delete(uriInsert, null, null);
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String clientKey(Activity activity) throws PackageManager.NameNotFoundException {
        String string;
        ApplicationInfo applicationInfo = activity.getPackageManager().getApplicationInfo(activity.getPackageName(), 128);
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null || (string = bundle.getString("gg.playstatus.tiktokshare.CLIENT_KEY")) == null || StringsKt.isBlank(string)) {
            return null;
        }
        return string;
    }
}
