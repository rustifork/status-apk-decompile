package com.unity3d.ads.core.domain;

import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.core.data.model.CacheResult;
import com.unity3d.ads.core.data.model.CachedFile;
import com.unity3d.ads.core.data.model.WebViewConfiguration;
import com.unity3d.ads.core.data.repository.CacheRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AndroidCacheWebViewAssets.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0096B¢\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidCacheWebViewAssets;", "Lcom/unity3d/ads/core/domain/CacheWebViewAssets;", "cacheRepository", "Lcom/unity3d/ads/core/data/repository/CacheRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "<init>", "(Lcom/unity3d/ads/core/data/repository/CacheRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "_cached", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/io/File;", "cached", "", "getCached", "()Ljava/util/Map;", "invoke", "", "webviewConfiguration", "Lcom/unity3d/ads/core/data/model/WebViewConfiguration;", "forceDownload", "", "(Lcom/unity3d/ads/core/data/model/WebViewConfiguration;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "warmFromDisk", "config", "(Lcom/unity3d/ads/core/data/model/WebViewConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFilename", "url", "type", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidCacheWebViewAssets implements CacheWebViewAssets {
    private final ConcurrentHashMap<String, File> _cached;
    private final CacheRepository cacheRepository;
    private final SessionRepository sessionRepository;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: AndroidCacheWebViewAssets.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidCacheWebViewAssets", f = "AndroidCacheWebViewAssets.kt", i = {0, 0, 1, 1, 1}, l = {33, 42}, m = "invoke", n = {"webviewConfiguration", "forceDownload", "webviewConfiguration", "additionalFile", "forceDownload"}, s = {"L$0", "Z$0", "L$0", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheWebViewAssets.this.invoke(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidCacheWebViewAssets$warmFromDisk$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AndroidCacheWebViewAssets.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidCacheWebViewAssets", f = "AndroidCacheWebViewAssets.kt", i = {0, 0}, l = {57}, m = "warmFromDisk", n = {"config", MBridgeConstans.DYNAMIC_VIEW_WX_PATH}, s = {"L$0", "L$2"})
    static final class C59411 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C59411(Continuation<? super C59411> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AndroidCacheWebViewAssets.this.warmFromDisk(null, this);
        }
    }

    public AndroidCacheWebViewAssets(CacheRepository cacheRepository, SessionRepository sessionRepository) {
        Intrinsics.checkNotNullParameter(cacheRepository, "cacheRepository");
        Intrinsics.checkNotNullParameter(sessionRepository, "sessionRepository");
        this.cacheRepository = cacheRepository;
        this.sessionRepository = sessionRepository;
        this._cached = new ConcurrentHashMap<>();
    }

    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    public Map<String, File> getCached() {
        return this._cached;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0084, code lost:
    
        if (r9 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ea, code lost:
    
        if (r9 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ec, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00ea -> B:38:0x00ed). Please report as a decompilation issue!!! */
    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object invoke(WebViewConfiguration webViewConfiguration, boolean z, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        WebViewConfiguration webViewConfiguration2;
        boolean z2;
        Iterator it;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object webviewFile = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(webviewFile);
            if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldHandleWebviewCaching()) {
                return Unit.INSTANCE;
            }
            if (webViewConfiguration.getEntryPoint().length() > 0) {
                CacheRepository cacheRepository = this.cacheRepository;
                String entryPoint = webViewConfiguration.getEntryPoint();
                String type = webViewConfiguration.getType();
                anonymousClass1.L$0 = webViewConfiguration;
                anonymousClass1.Z$0 = z;
                anonymousClass1.label = 1;
                webviewFile = cacheRepository.getWebviewFile(entryPoint, type, z, anonymousClass1);
            }
            Iterator it2 = webViewConfiguration.getAdditionalFiles().iterator();
            webViewConfiguration2 = webViewConfiguration;
            z2 = z;
            it = it2;
            while (it.hasNext()) {
            }
            return Unit.INSTANCE;
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = anonymousClass1.Z$0;
            String str = (String) anonymousClass1.L$2;
            it = (Iterator) anonymousClass1.L$1;
            webViewConfiguration2 = (WebViewConfiguration) anonymousClass1.L$0;
            ResultKt.throwOnFailure(webviewFile);
            CacheResult cacheResult = (CacheResult) webviewFile;
            if (cacheResult instanceof CacheResult.Success) {
                CacheResult.Success success = (CacheResult.Success) cacheResult;
                if (success.getCachedFile().getFile() != null) {
                    this._cached.put(getFilename(str, webViewConfiguration2.getType()), success.getCachedFile().getFile());
                }
            }
            while (it.hasNext()) {
                str = (String) it.next();
                if (str.length() > 0) {
                    CacheRepository cacheRepository2 = this.cacheRepository;
                    String type2 = webViewConfiguration2.getType();
                    anonymousClass1.L$0 = webViewConfiguration2;
                    anonymousClass1.L$1 = it;
                    anonymousClass1.L$2 = str;
                    anonymousClass1.Z$0 = z2;
                    anonymousClass1.label = 2;
                    webviewFile = cacheRepository2.getWebviewFile(str, type2, z2, anonymousClass1);
                }
            }
            return Unit.INSTANCE;
        }
        z = anonymousClass1.Z$0;
        webViewConfiguration = (WebViewConfiguration) anonymousClass1.L$0;
        ResultKt.throwOnFailure(webviewFile);
        CacheResult cacheResult2 = (CacheResult) webviewFile;
        if (cacheResult2 instanceof CacheResult.Success) {
            CacheResult.Success success2 = (CacheResult.Success) cacheResult2;
            if (success2.getCachedFile().getFile() != null) {
                this._cached.put(getFilename(webViewConfiguration.getEntryPoint(), webViewConfiguration.getType()), success2.getCachedFile().getFile());
            }
        }
        Iterator it22 = webViewConfiguration.getAdditionalFiles().iterator();
        webViewConfiguration2 = webViewConfiguration;
        z2 = z;
        it = it22;
        while (it.hasNext()) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Path cross not found for [B:42:0x00e3, B:45:0x00ee], limit reached: 58 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00d4 -> B:37:0x00d8). Please report as a decompilation issue!!! */
    @Override // com.unity3d.ads.core.domain.CacheWebViewAssets
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object warmFromDisk(WebViewConfiguration webViewConfiguration, Continuation<? super Boolean> continuation) {
        C59411 c59411;
        Iterator it;
        CachedFile cachedFile;
        if (continuation instanceof C59411) {
            c59411 = (C59411) continuation;
            if ((c59411.label & Integer.MIN_VALUE) != 0) {
                c59411.label -= Integer.MIN_VALUE;
            } else {
                c59411 = new C59411(continuation);
            }
        }
        Object obj = c59411.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c59411.label;
        boolean z = false;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.sessionRepository.getNativeConfiguration().getFeatureFlags().getShouldHandleWebviewCaching() || webViewConfiguration.getEntryPoint().length() == 0) {
                return Boxing.boxBoolean(false);
            }
            List listListOf = CollectionsKt.listOf(webViewConfiguration.getEntryPoint());
            List<String> additionalFiles = webViewConfiguration.getAdditionalFiles();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : additionalFiles) {
                if (((String) obj2).length() > 0) {
                    arrayList.add(obj2);
                }
            }
            List listPlus = CollectionsKt.plus((Collection) listListOf, (Iterable) arrayList);
            if (!(listPlus instanceof Collection) || !listPlus.isEmpty()) {
                it = listPlus.iterator();
                if (it.hasNext()) {
                }
            }
            z = true;
            return Boxing.boxBoolean(z);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String str = (String) c59411.L$2;
        it = (Iterator) c59411.L$1;
        WebViewConfiguration webViewConfiguration2 = (WebViewConfiguration) c59411.L$0;
        ResultKt.throwOnFailure(obj);
        File file = null;
        CacheResult.Success success = !(obj instanceof CacheResult.Success) ? (CacheResult.Success) obj : null;
        File file2 = (success != null || (cachedFile = success.getCachedFile()) == null) ? null : cachedFile.getFile();
        if (file2 != null) {
            this._cached.put(getFilename(str, webViewConfiguration2.getType()), file2);
            file = file2;
        }
        if (file != null) {
            webViewConfiguration = webViewConfiguration2;
            if (it.hasNext()) {
                String str2 = (String) it.next();
                CacheRepository cacheRepository = this.cacheRepository;
                String type = webViewConfiguration.getType();
                c59411.L$0 = webViewConfiguration;
                c59411.L$1 = it;
                c59411.L$2 = str2;
                c59411.label = 1;
                Object webviewFileFromDisk = cacheRepository.getWebviewFileFromDisk(str2, type, c59411);
                if (webviewFileFromDisk == coroutine_suspended) {
                    return coroutine_suspended;
                }
                webViewConfiguration2 = webViewConfiguration;
                str = str2;
                obj = webviewFileFromDisk;
                File file3 = null;
                if (!(obj instanceof CacheResult.Success)) {
                }
                if (success != null) {
                }
                if (file2 != null) {
                }
                if (file3 != null) {
                }
            }
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    private final String getFilename(String url, String type) {
        return type + '/' + StringsKt.substringAfterLast$default(StringsKt.substringBefore$default(url, '?', (String) null, 2, (Object) null), '/', (String) null, 2, (Object) null);
    }
}
