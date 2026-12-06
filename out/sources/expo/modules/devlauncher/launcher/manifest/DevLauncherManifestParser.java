package expo.modules.devlauncher.launcher.manifest;

import android.net.Uri;
import expo.modules.devlauncher.helpers.DevLauncherOkHttpExtensionsKt;
import expo.modules.devlauncher.helpers.DevLauncherOkHttpExtensionsKt$await$2$1;
import expo.modules.manifests.core.Manifest;
import java.io.Closeable;
import java.io.Reader;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: compiled from: DevLauncherManifestParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\n\u001a\u00020\u000bH\u0086@¢\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\u000eH\u0082@¢\u0006\u0002\u0010\fJ\u000e\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\fJ\b\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lexpo/modules/devlauncher/launcher/manifest/DevLauncherManifestParser;", "", "httpClient", "Lokhttp3/OkHttpClient;", "url", "Landroid/net/Uri;", "installationID", "", "<init>", "(Lokhttp3/OkHttpClient;Landroid/net/Uri;Ljava/lang/String;)V", "isManifestUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadManifest", "Ljava/io/Reader;", "parseManifest", "Lexpo/modules/manifests/core/Manifest;", "getHeaders", "Lokhttp3/Headers;", "expo-dev-launcher_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DevLauncherManifestParser {
    public static final int $stable = 8;
    private final OkHttpClient httpClient;
    private final String installationID;
    private final Uri url;

    /* JADX INFO: renamed from: expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser$downloadManifest$1, reason: invalid class name */
    /* JADX INFO: compiled from: DevLauncherManifestParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser", f = "DevLauncherManifestParser.kt", i = {0, 0}, l = {55}, m = "downloadManifest", n = {"$this$await$iv", "okHttpClient$iv"}, s = {"L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DevLauncherManifestParser.this.downloadManifest(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser$isManifestUrl$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DevLauncherManifestParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser", f = "DevLauncherManifestParser.kt", i = {0, 0}, l = {55}, m = "isManifestUrl", n = {"$this$await$iv", "okHttpClient$iv"}, s = {"L$0", "L$1"})
    static final class C60181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C60181(Continuation<? super C60181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DevLauncherManifestParser.this.isManifestUrl(this);
        }
    }

    /* JADX INFO: renamed from: expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser$parseManifest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DevLauncherManifestParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "expo.modules.devlauncher.launcher.manifest.DevLauncherManifestParser", f = "DevLauncherManifestParser.kt", i = {}, l = {37}, m = "parseManifest", n = {}, s = {})
    static final class C60191 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C60191(Continuation<? super C60191> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DevLauncherManifestParser.this.parseManifest(this);
        }
    }

    public DevLauncherManifestParser(OkHttpClient httpClient, Uri url, String str) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(url, "url");
        this.httpClient = httpClient;
        this.url = url;
        this.installationID = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isManifestUrl(Continuation<? super Boolean> continuation) {
        C60181 c60181;
        if (continuation instanceof C60181) {
            c60181 = (C60181) continuation;
            if ((c60181.label & Integer.MIN_VALUE) != 0) {
                c60181.label -= Integer.MIN_VALUE;
            } else {
                c60181 = new C60181(continuation);
            }
        }
        Object result = c60181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60181.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(result);
            Request requestFetch = DevLauncherOkHttpExtensionsKt.fetch(this.url, "HEAD", getHeaders());
            OkHttpClient okHttpClient = this.httpClient;
            c60181.L$0 = requestFetch;
            c60181.L$1 = okHttpClient;
            c60181.label = 1;
            C60181 c601812 = c60181;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(c601812), 1);
            cancellableContinuationImpl.initCancellability();
            okHttpClient.newCall(requestFetch).enqueue(new DevLauncherOkHttpExtensionsKt$await$2$1(cancellableContinuationImpl));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(c601812);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        Response response = (Response) result;
        String strHeader$default = Response.header$default(response, "Content-Type", null, 2, null);
        if (response.isSuccessful() && response.header("Exponent-Server", null) == null && (strHeader$default == null || StringsKt.startsWith$default(strHeader$default, "text/html", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strHeader$default, (CharSequence) "/javascript", false, 2, (Object) null))) {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadManifest(Continuation<? super Reader> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object result = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(result);
            Request requestFetch = DevLauncherOkHttpExtensionsKt.fetch(this.url, "GET", getHeaders());
            OkHttpClient okHttpClient = this.httpClient;
            anonymousClass1.L$0 = requestFetch;
            anonymousClass1.L$1 = okHttpClient;
            anonymousClass1.label = 1;
            AnonymousClass1 anonymousClass12 = anonymousClass1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(anonymousClass12), 1);
            cancellableContinuationImpl.initCancellability();
            okHttpClient.newCall(requestFetch).enqueue(new DevLauncherOkHttpExtensionsKt$await$2$1(cancellableContinuationImpl));
            result = cancellableContinuationImpl.getResult();
            if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(anonymousClass12);
            }
            if (result == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(result);
        }
        Response response = (Response) result;
        if (!response.isSuccessful()) {
            throw new Exception("Failed to open app.\n\nIf you are trying to load the app from a development server, check your network connectivity and make sure you can access the server from your device.\n\nIf you are trying to open a published project, install a compatible version of expo-updates and follow all setup and integration steps.");
        }
        ResponseBody body = response.getBody();
        Intrinsics.checkNotNull(body);
        return body.charStream();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseManifest(Continuation<? super Manifest> continuation) throws Exception {
        C60191 c60191;
        if (continuation instanceof C60191) {
            c60191 = (C60191) continuation;
            if ((c60191.label & Integer.MIN_VALUE) != 0) {
                c60191.label -= Integer.MIN_VALUE;
            } else {
                c60191 = new C60191(continuation);
            }
        }
        Object objDownloadManifest = c60191.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c60191.label;
        if (i == 0) {
            ResultKt.throwOnFailure(objDownloadManifest);
            c60191.label = 1;
            objDownloadManifest = downloadManifest(c60191);
            if (objDownloadManifest == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDownloadManifest);
        }
        Closeable closeable = (Closeable) objDownloadManifest;
        try {
            Manifest manifestFromManifestJson = Manifest.INSTANCE.fromManifestJson(new JSONObject(TextStreamsKt.readText((Reader) closeable)));
            CloseableKt.closeFinally(closeable, null);
            return manifestFromManifestJson;
        } finally {
        }
    }

    private final Headers getHeaders() {
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.to("expo-platform", "android"), TuplesKt.to("accept", "application/expo+json,application/json"));
        String str = this.installationID;
        if (str != null) {
            mapMutableMapOf.put("expo-dev-client-id", str);
        }
        return Headers.INSTANCE.of(mapMutableMapOf);
    }
}
