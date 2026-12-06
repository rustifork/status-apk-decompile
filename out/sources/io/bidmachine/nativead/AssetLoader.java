package io.bidmachine.nativead;

import android.content.Context;
import android.net.Uri;
import com.sun.jna.Callback;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ImageData;
import io.bidmachine.MediaAssetType;
import io.bidmachine.core.Logger;
import io.bidmachine.core.Utils;
import io.bidmachine.iab.vast.VastRequest;
import io.bidmachine.internal.C6212g;
import io.bidmachine.nativead.tasks.DownloadImageTask;
import io.bidmachine.nativead.tasks.DownloadVastVideoTask;
import io.bidmachine.nativead.tasks.DownloadVideoTask;
import io.bidmachine.nativead.utils.NativeNetworkExecutor;
import io.bidmachine.rendering.Rendering;
import io.bidmachine.rendering.Repository;
import io.bidmachine.util.file.FileUtilsKt;
import io.bidmachine.utils.BMError;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0000\u0018\u0000 42\u00020\u0001:\u00014B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u0017\u001a\u00020\u0018H\u0002J\u0012\u0010\u0019\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J\u0012\u0010\u001c\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J5\u0010\u001c\u001a\u00020\u00182\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2!\u0010\u001d\u001a\u001d\u0012\u0013\u0012\u00110\u001f¢\u0006\f\b \u0012\b\b!\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u00180\u001eH\u0002J\u001a\u0010#\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010$\u001a\u0004\u0018\u00010%H\u0002J\u001a\u0010&\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010'\u001a\u0004\u0018\u00010%H\u0002J\u000e\u0010(\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0002J\b\u0010,\u001a\u00020*H\u0002J\b\u0010-\u001a\u00020*H\u0002J\b\u0010.\u001a\u00020\u0018H\u0002J\u0010\u0010/\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u0010H\u0002J\u001a\u00101\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u00032\b\u00102\u001a\u0004\u0018\u00010\u001fH\u0002J\u0010\u00103\u001a\u00020\u00182\u0006\u0010\u0002\u001a\u00020\u0003H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014¨\u00065"}, d2 = {"Lio/bidmachine/nativead/AssetLoader;", "", "context", "Landroid/content/Context;", "assetsHolder", "adRequestParameters", "Lio/bidmachine/nativead/NativeAdRequestParameters;", Callback.METHOD_NAME, "Lio/bidmachine/AdProcessCallback;", "nativeData", "Lio/bidmachine/nativead/NativeData;", "nativeMediaData", "Lio/bidmachine/nativead/NativeMediaPrivateData;", "(Landroid/content/Context;Ljava/lang/Object;Lio/bidmachine/nativead/NativeAdRequestParameters;Lio/bidmachine/AdProcessCallback;Lio/bidmachine/nativead/NativeData;Lio/bidmachine/nativead/NativeMediaPrivateData;)V", "pendingTasks", "", "Ljava/lang/Runnable;", "repository", "Lio/bidmachine/rendering/Repository;", "getRepository", "()Lio/bidmachine/rendering/Repository;", "repository$delegate", "Lkotlin/Lazy;", "checkTasksCount", "", "createIconTask", "imageData", "Lio/bidmachine/ImageData;", "createImageTask", "onSuccess", "Lkotlin/Function1;", "Landroid/net/Uri;", "Lkotlin/ParameterName;", "name", "imagePath", "createVastVideoTask", "vastVideoAdm", "", "createVideoTask", "url", "downloadNativeAdsImages", "isAssetsValid", "", "isIconValid", "isImageValid", "isVideoValid", "notifyNativeCallback", "removePendingTask", "task", "retrieveAndSaveImageFrame", "videoFileUri", "startDownloadTask", "Companion", "bidmachine-android-sdk_ba_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AssetLoader {
    private static final String DIR_NAME = "native_video_thumb";
    private final NativeAdRequestParameters adRequestParameters;
    private final Object assetsHolder;
    private final AdProcessCallback callback;
    private final NativeData nativeData;
    private final NativeMediaPrivateData nativeMediaData;
    private final List<Runnable> pendingTasks;

    /* JADX INFO: renamed from: repository$delegate, reason: from kotlin metadata */
    private final Lazy repository;

    static final class a extends Lambda implements Function1 {
        a() {
            super(1);
        }

        public final void a(Uri imagePath) {
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            AssetLoader.this.nativeMediaData.setIconUri(imagePath);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Uri) obj);
            return Unit.INSTANCE;
        }
    }

    static final class b extends Lambda implements Function1 {
        b() {
            super(1);
        }

        public final void a(Uri imagePath) {
            Intrinsics.checkNotNullParameter(imagePath, "imagePath");
            AssetLoader.this.nativeMediaData.setImageUri(imagePath);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((Uri) obj);
            return Unit.INSTANCE;
        }
    }

    static final class c extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f10870a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(Context context) {
            super(0);
            this.f10870a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Repository invoke() {
            return Rendering.INSTANCE.createRepository(C6212g.a(this.f10870a));
        }
    }

    public AssetLoader(Context context, Object assetsHolder, NativeAdRequestParameters adRequestParameters, AdProcessCallback callback, NativeData nativeData, NativeMediaPrivateData nativeMediaData) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(assetsHolder, "assetsHolder");
        Intrinsics.checkNotNullParameter(adRequestParameters, "adRequestParameters");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(nativeData, "nativeData");
        Intrinsics.checkNotNullParameter(nativeMediaData, "nativeMediaData");
        this.assetsHolder = assetsHolder;
        this.adRequestParameters = adRequestParameters;
        this.callback = callback;
        this.nativeData = nativeData;
        this.nativeMediaData = nativeMediaData;
        this.repository = LazyKt.lazy(new c(context));
        this.pendingTasks = new CopyOnWriteArrayList();
    }

    private final void checkTasksCount() {
        if (this.pendingTasks.isEmpty()) {
            notifyNativeCallback();
        }
    }

    private final void createIconTask(ImageData imageData) {
        createImageTask(imageData, new a());
    }

    private final void createImageTask(ImageData imageData) {
        createImageTask(imageData, new b());
    }

    private final void createVastVideoTask(final Context context, String vastVideoAdm) {
        if (vastVideoAdm == null || vastVideoAdm.length() == 0) {
            return;
        }
        this.pendingTasks.add(new DownloadVastVideoTask(context, this.assetsHolder, getRepository(), new DownloadVastVideoTask.OnLoadedListener() { // from class: io.bidmachine.nativead.AssetLoader$createVastVideoTask$listener$1
            @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.OnLoadedListener
            public void onVideoLoaded(DownloadVastVideoTask task, Uri videoFileUri, VastRequest vastRequest) throws Throwable {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
                Intrinsics.checkNotNullParameter(vastRequest, "vastRequest");
                this.this$0.nativeMediaData.setVastRequest(vastRequest);
                this.this$0.nativeMediaData.setVideoUri(videoFileUri);
                this.this$0.retrieveAndSaveImageFrame(context, videoFileUri);
                this.this$0.removePendingTask(task);
            }

            @Override // io.bidmachine.nativead.tasks.DownloadVastVideoTask.OnLoadedListener
            public void onVideoLoadingError(DownloadVastVideoTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.this$0.removePendingTask(task);
            }
        }, vastVideoAdm, null, 32, null));
    }

    private final void createVideoTask(final Context context, String url) {
        if (url == null || url.length() == 0) {
            return;
        }
        this.pendingTasks.add(new DownloadVideoTask(this.assetsHolder, getRepository(), new DownloadVideoTask.OnLoadedListener() { // from class: io.bidmachine.nativead.AssetLoader$createVideoTask$listener$1
            @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.OnLoadedListener
            public void onVideoLoaded(DownloadVideoTask task, Uri videoFileUri) throws Throwable {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(videoFileUri, "videoFileUri");
                this.this$0.nativeMediaData.setVideoUri(videoFileUri);
                this.this$0.retrieveAndSaveImageFrame(context, videoFileUri);
                this.this$0.removePendingTask(task);
            }

            @Override // io.bidmachine.nativead.tasks.DownloadVideoTask.OnLoadedListener
            public void onVideoLoadingError(DownloadVideoTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.this$0.removePendingTask(task);
            }
        }, url, null, 16, null));
    }

    private final Repository getRepository() {
        return (Repository) this.repository.getValue();
    }

    private final boolean isAssetsValid() {
        try {
            if (isIconValid() && isImageValid()) {
                return isVideoValid();
            }
            return false;
        } catch (Exception e) {
            Logger.w(e);
            return false;
        }
    }

    private final boolean isIconValid() {
        return (this.adRequestParameters.containsAssetType(MediaAssetType.Icon) && this.nativeMediaData.getIconUri() == null && this.nativeMediaData.getIconDrawable() == null) ? false : true;
    }

    private final boolean isImageValid() {
        return (this.adRequestParameters.containsAssetType(MediaAssetType.Image) && this.nativeMediaData.getImageUri() == null && this.nativeMediaData.getImageDrawable() == null) ? false : true;
    }

    private final boolean isVideoValid() {
        if (this.adRequestParameters.containsAssetType(MediaAssetType.Video)) {
            return this.nativeData.getHasVideo();
        }
        return true;
    }

    private final synchronized void notifyNativeCallback() {
        if (!this.adRequestParameters.getIsValidateAssets() || isAssetsValid()) {
            this.callback.processLoadSuccess();
        } else {
            AdProcessCallback adProcessCallback = this.callback;
            BMError bMErrorInternal = BMError.internal("Native assets are invalid");
            Intrinsics.checkNotNullExpressionValue(bMErrorInternal, "internal(\"Native assets are invalid\")");
            adProcessCallback.processLoadFail(bMErrorInternal);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void removePendingTask(Runnable task) {
        this.pendingTasks.remove(task);
        checkTasksCount();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void retrieveAndSaveImageFrame(Context context, Uri videoFileUri) throws Throwable {
        String path;
        ImageData mainImageData = this.nativeData.getMainImageData();
        String remoteUrl = mainImageData != null ? mainImageData.getRemoteUrl() : null;
        if (videoFileUri == null || (path = videoFileUri.getPath()) == null) {
            return;
        }
        if ((remoteUrl == null || remoteUrl.length() == 0) && new File(path).exists()) {
            File fileRetrieveAndSaveFrame = Utils.retrieveAndSaveFrame(context, videoFileUri, DIR_NAME);
            this.nativeMediaData.setImageUri(fileRetrieveAndSaveFrame != null ? FileUtilsKt.toUri(fileRetrieveAndSaveFrame) : null);
        }
    }

    private final void startDownloadTask(Context context) {
        String videoUrl = this.nativeData.getVideoUrl();
        String videoAdm = this.nativeData.getVideoAdm();
        if (this.adRequestParameters.containsAssetType(MediaAssetType.Icon)) {
            createIconTask(this.nativeData.getIconImageData());
        }
        if (this.adRequestParameters.containsAssetType(MediaAssetType.Image)) {
            createImageTask(this.nativeData.getMainImageData());
        }
        if (this.adRequestParameters.containsAssetType(MediaAssetType.Video)) {
            if (videoUrl != null && videoUrl.length() != 0) {
                createVideoTask(context, videoUrl);
            } else if (videoAdm != null && videoAdm.length() != 0) {
                createVastVideoTask(context, videoAdm);
            }
        }
        if (this.pendingTasks.isEmpty()) {
            checkTasksCount();
            return;
        }
        Iterator<T> it = this.pendingTasks.iterator();
        while (it.hasNext()) {
            NativeNetworkExecutor.getInstance().execute((Runnable) it.next());
        }
    }

    public final void downloadNativeAdsImages(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        startDownloadTask(context);
        checkTasksCount();
    }

    private final void createImageTask(ImageData imageData, final Function1<? super Uri, Unit> onSuccess) {
        String remoteUrl;
        if (imageData == null || imageData.getImage() != null || (remoteUrl = imageData.getRemoteUrl()) == null || remoteUrl.length() == 0) {
            return;
        }
        this.pendingTasks.add(new DownloadImageTask(this.assetsHolder, getRepository(), new DownloadImageTask.OnCacheImageListener() { // from class: io.bidmachine.nativead.AssetLoader$createImageTask$listener$1
            @Override // io.bidmachine.nativead.tasks.DownloadImageTask.OnCacheImageListener
            public void onFail(DownloadImageTask task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.removePendingTask(task);
            }

            @Override // io.bidmachine.nativead.tasks.DownloadImageTask.OnCacheImageListener
            public void onPathSuccess(DownloadImageTask task, Uri imagePath) {
                Intrinsics.checkNotNullParameter(task, "task");
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                onSuccess.invoke(imagePath);
                this.removePendingTask(task);
            }
        }, remoteUrl, null, 16, null));
    }
}
