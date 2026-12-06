package io.ktor.client.plugins.cache.storage;

import com.appsflyer.AppsFlyerProperties;
import com.explorestack.protobuf.openrtb.LossReason;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.imageutils.JfifUtil;
import com.facebook.react.uimanager.ViewProps;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import io.ktor.client.plugins.cache.HttpCacheKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpProtocolVersion;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.util.CryptoKt;
import io.ktor.util.StringValuesKt;
import io.ktor.util.collections.ConcurrentMap;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.logging.LoggerJvmKt;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import io.ktor.utils.io.jvm.javaio.ReadingKt;
import io.ktor.utils.io.jvm.javaio.WritingKt;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.slf4j.Logger;

/* JADX INFO: compiled from: FileCacheStorage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J,\u0010\u0017\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0012H\u0096@¢\u0006\u0004\b\u0017\u0010\u0016J\u0018\u0010\u0018\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b\u001c\u0010\u001dJ8\u0010!\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00132\u001e\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u001f0\u001eH\u0082H¢\u0006\u0004\b!\u0010\"J\u0018\u0010#\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b#\u0010\u001dJ&\u0010&\u001a\u00020%2\u0006\u0010\u001b\u001a\u00020\u00132\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u001fH\u0082@¢\u0006\u0004\b&\u0010'J\u001e\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0082@¢\u0006\u0004\b(\u0010\u001dJ \u0010,\u001a\u00020\f2\u0006\u0010*\u001a\u00020)2\u0006\u0010+\u001a\u00020\nH\u0082@¢\u0006\u0004\b,\u0010-J\u0018\u0010\u001c\u001a\u00020\n2\u0006\u0010*\u001a\u00020.H\u0082@¢\u0006\u0004\b\u001c\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101R \u00104\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u000203028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105¨\u00066"}, d2 = {"Lio/ktor/client/plugins/cache/storage/FileCacheStorage;", "Lio/ktor/client/plugins/cache/storage/CacheStorage;", "Ljava/io/File;", "directory", "Lkotlinx/coroutines/CoroutineDispatcher;", "dispatcher", "<init>", "(Ljava/io/File;Lkotlinx/coroutines/CoroutineDispatcher;)V", "Lio/ktor/http/Url;", "url", "Lio/ktor/client/plugins/cache/storage/CachedResponseData;", "data", "", ProductResponseJsonKeys.STORE, "(Lio/ktor/http/Url;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "findAll", "(Lio/ktor/http/Url;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "", "varyKeys", "find", "(Lio/ktor/http/Url;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "remove", "removeAll", "key", "(Lio/ktor/http/Url;)Ljava/lang/String;", "urlHex", "readCache", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", ViewProps.TRANSFORM, "updateCache", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteCache", "caches", "", "writeCacheUnsafe", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readCacheUnsafe", "Lio/ktor/utils/io/ByteChannel;", AppsFlyerProperties.CHANNEL, "cache", "writeCache", "(Lio/ktor/utils/io/ByteChannel;Lio/ktor/client/plugins/cache/storage/CachedResponseData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/utils/io/ByteReadChannel;", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/io/File;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Lio/ktor/util/collections/ConcurrentMap;", "Lkotlinx/coroutines/sync/Mutex;", "mutexes", "Lio/ktor/util/collections/ConcurrentMap;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class FileCacheStorage implements CacheStorage {
    private final File directory;
    private final CoroutineDispatcher dispatcher;
    private final ConcurrentMap<String, Mutex> mutexes;

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$deleteCache$1, reason: invalid class name */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0}, l = {252}, m = "deleteCache", n = {"urlHex", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1"})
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
            return FileCacheStorage.this.deleteCache(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$find$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0}, l = {96}, m = "find", n = {"varyKeys"}, s = {"L$0"})
    static final class C62521 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C62521(Continuation<? super C62521> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.find(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$findAll$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {}, l = {92}, m = "findAll", n = {}, s = {})
    static final class C62531 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C62531(Continuation<? super C62531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.findAll(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0, 1}, l = {252, 118}, m = "readCache", n = {"urlHex", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0"})
    static final class C62541 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C62541(Continuation<? super C62541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.readCache((String) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$3, reason: invalid class name */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 1, 1, 2, 2, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 13, 13, 13, 13, 13, 13, 13, 13, 13, 14, 14, 14, 14, 14, 14, 14, 14, 14}, l = {LossReason.LOSS_REASON_CREATIVE_FILTERED_CREATIVE_ATTRIBUTE_EXCLUSIONS_VALUE, LossReason.LOSS_REASON_CREATIVE_FILTERED_AD_TYPE_EXCLUSIONS_VALUE, LossReason.LOSS_REASON_CREATIVE_FILTERED_AD_TYPE_EXCLUSIONS_VALUE, 211, LossReason.LOSS_REASON_CREATIVE_FILTERED_NOT_ALLOWED_IN_DEAL_VALUE, JfifUtil.MARKER_RST7, JfifUtil.MARKER_SOI, 219, 220, 221, 222, JfifUtil.MARKER_APP1, 226, 230, 232}, m = "readCache", n = {AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL, "url", AppsFlyerProperties.CHANNEL, "url", AppsFlyerProperties.CHANNEL, "url", "status", AppsFlyerProperties.CHANNEL, "url", "status", "version", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "headersCount", "j", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "key", "headersCount", "j", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", "responseTime", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", "responseTime", SDKConstants.PARAM_EXPIRATION_TIME, AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", "responseTime", SDKConstants.PARAM_EXPIRATION_TIME, "$this$readCache_u24lambda_u2412", "varyKeysCount", "j", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", "responseTime", SDKConstants.PARAM_EXPIRATION_TIME, "$this$readCache_u24lambda_u2412", "key", "varyKeysCount", "j", AppsFlyerProperties.CHANNEL, "url", "status", "version", "headers", "requestTime", "responseTime", SDKConstants.PARAM_EXPIRATION_TIME, "varyKeys", "url", "status", "version", "headers", "requestTime", "responseTime", SDKConstants.PARAM_EXPIRATION_TIME, "varyKeys", "body"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$9", "L$10", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
    static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.readCache((ByteReadChannel) null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$readCacheUnsafe$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 1, 1, 1, 1, 2}, l = {171, 174, 176}, m = "readCacheUnsafe", n = {AppsFlyerProperties.CHANNEL, AppsFlyerProperties.CHANNEL, "caches", "requestsCount", "i", "caches"}, s = {"L$1", "L$1", "L$2", "I$0", "I$1", "L$1"})
    static final class C62551 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C62551(Continuation<? super C62551> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.readCacheUnsafe(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$remove$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2}, l = {254, 257, 258}, m = "remove", n = {"varyKeys", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "varyKeys", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0"})
    static final class C62561 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C62561(Continuation<? super C62561> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.remove(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCache$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage", f = "FileCacheStorage.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 4, 5, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9, 10, 10, 11, 11, 11, 12, 12, 13, 13}, l = {186, 187, 188, 189, 191, 193, 194, 196, 197, 198, 199, 201, 202, 204, 205}, m = "writeCache", n = {AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", "headers", AppsFlyerProperties.CHANNEL, "cache", "value", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache", "value", AppsFlyerProperties.CHANNEL, "cache", AppsFlyerProperties.CHANNEL, "cache"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$3", "L$0", "L$1", "L$0", "L$1"})
    static final class C62571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C62571(Continuation<? super C62571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FileCacheStorage.this.writeCache(null, null, this);
        }
    }

    public FileCacheStorage(File directory, CoroutineDispatcher dispatcher) {
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.directory = directory;
        this.dispatcher = dispatcher;
        this.mutexes = new ConcurrentMap<>(0, 1, null);
        directory.mkdirs();
    }

    public /* synthetic */ FileCacheStorage(File file, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(file, (i & 2) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2, reason: invalid class name */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$store$2", f = "FileCacheStorage.kt", i = {0, 0, 0, 1, 1, 1, 2}, l = {254, 257, 258}, m = "invokeSuspend", n = {"urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "urlHex", "this_$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$0", "L$1", "L$3", "L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CachedResponseData $data;
        final /* synthetic */ Url $url;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Url url, CachedResponseData cachedResponseData, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$url = url;
            this.$data = cachedResponseData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FileCacheStorage.this.new AnonymousClass2(this.$url, this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00b3 A[Catch: all -> 0x003b, TryCatch #0 {all -> 0x003b, blocks: (B:15:0x0036, B:28:0x009e, B:29:0x00ad, B:31:0x00b3, B:33:0x00c8, B:34:0x00cc, B:24:0x0088), top: B:42:0x000a }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00e5  */
        /* JADX WARN: Type inference failed for: r0v1 */
        /* JADX WARN: Type inference failed for: r0v2, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r0v3 */
        /* JADX WARN: Type inference failed for: r0v4, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r0v7, types: [kotlinx.coroutines.sync.Mutex] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            ?? r0;
            String strKey;
            CachedResponseData cachedResponseData;
            FileCacheStorage fileCacheStorage;
            Mutex mutex;
            String str;
            CachedResponseData cachedResponseData2;
            FileCacheStorage fileCacheStorage2;
            List listPlus;
            ?? r02;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r1 = this.label;
            try {
                if (r1 == 0) {
                    ResultKt.throwOnFailure(obj);
                    strKey = FileCacheStorage.this.key(this.$url);
                    FileCacheStorage fileCacheStorage3 = FileCacheStorage.this;
                    CachedResponseData cachedResponseData3 = this.$data;
                    Mutex mutex2 = (Mutex) fileCacheStorage3.mutexes.computeIfAbsent(strKey, FileCacheStorage$updateCache$mutex$1.INSTANCE);
                    this.L$0 = strKey;
                    this.L$1 = fileCacheStorage3;
                    this.L$2 = cachedResponseData3;
                    this.L$3 = mutex2;
                    this.label = 1;
                    if (mutex2.lock(null, this) != coroutine_suspended) {
                        cachedResponseData = cachedResponseData3;
                        fileCacheStorage = fileCacheStorage3;
                        mutex = mutex2;
                    }
                    return coroutine_suspended;
                }
                if (r1 != 1) {
                    if (r1 != 2) {
                        if (r1 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r0 = (Mutex) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            r02 = r0;
                            r02.unlock(null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            r0.unlock(null);
                            throw th;
                        }
                    }
                    Mutex mutex3 = (Mutex) this.L$3;
                    cachedResponseData2 = (CachedResponseData) this.L$2;
                    fileCacheStorage2 = (FileCacheStorage) this.L$1;
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    r1 = mutex3;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : (Set) obj) {
                        if (!Intrinsics.areEqual(((CachedResponseData) obj2).getVaryKeys(), cachedResponseData2.getVaryKeys())) {
                            arrayList.add(obj2);
                        }
                    }
                    listPlus = CollectionsKt.plus((Collection<? extends CachedResponseData>) arrayList, cachedResponseData2);
                    this.L$0 = r1;
                    this.L$1 = null;
                    this.L$2 = null;
                    this.L$3 = null;
                    this.label = 3;
                    if (fileCacheStorage2.writeCacheUnsafe(str, listPlus, this) != coroutine_suspended) {
                        r02 = r1;
                        r02.unlock(null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                }
                Mutex mutex4 = (Mutex) this.L$3;
                cachedResponseData = (CachedResponseData) this.L$2;
                fileCacheStorage = (FileCacheStorage) this.L$1;
                String str2 = (String) this.L$0;
                ResultKt.throwOnFailure(obj);
                strKey = str2;
                mutex = mutex4;
                this.L$0 = strKey;
                this.L$1 = fileCacheStorage;
                this.L$2 = cachedResponseData;
                this.L$3 = mutex;
                this.label = 2;
                Object cacheUnsafe = fileCacheStorage.readCacheUnsafe(strKey, this);
                if (cacheUnsafe == coroutine_suspended) {
                    return coroutine_suspended;
                }
                FileCacheStorage fileCacheStorage4 = fileCacheStorage;
                str = strKey;
                obj = cacheUnsafe;
                cachedResponseData2 = cachedResponseData;
                fileCacheStorage2 = fileCacheStorage4;
                r1 = mutex;
                ArrayList arrayList2 = new ArrayList();
                while (r13.hasNext()) {
                }
                listPlus = CollectionsKt.plus((Collection<? extends CachedResponseData>) arrayList2, cachedResponseData2);
                this.L$0 = r1;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 3;
                if (fileCacheStorage2.writeCacheUnsafe(str, listPlus, this) != coroutine_suspended) {
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                r0 = r1;
            }
        }
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object store(Url url, CachedResponseData cachedResponseData, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(this.dispatcher, new AnonymousClass2(url, cachedResponseData, null), continuation);
        return objWithContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object findAll(Url url, Continuation<? super Set<CachedResponseData>> continuation) throws Throwable {
        C62531 c62531;
        if (continuation instanceof C62531) {
            c62531 = (C62531) continuation;
            if ((c62531.label & Integer.MIN_VALUE) != 0) {
                c62531.label -= Integer.MIN_VALUE;
            } else {
                c62531 = new C62531(continuation);
            }
        }
        Object cache = c62531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c62531.label;
        if (i == 0) {
            ResultKt.throwOnFailure(cache);
            String strKey = key(url);
            c62531.label = 1;
            cache = readCache(strKey, c62531);
            if (cache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(cache);
        }
        return CollectionsKt.toSet((Iterable) cache);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object find(Url url, Map<String, String> map, Continuation<? super CachedResponseData> continuation) throws Throwable {
        C62521 c62521;
        if (continuation instanceof C62521) {
            c62521 = (C62521) continuation;
            if ((c62521.label & Integer.MIN_VALUE) != 0) {
                c62521.label -= Integer.MIN_VALUE;
            } else {
                c62521 = new C62521(continuation);
            }
        }
        Object cache = c62521.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c62521.label;
        if (i == 0) {
            ResultKt.throwOnFailure(cache);
            String strKey = key(url);
            c62521.L$0 = map;
            c62521.label = 1;
            cache = readCache(strKey, c62521);
            if (cache == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            map = (Map) c62521.L$0;
            ResultKt.throwOnFailure(cache);
        }
        for (Object obj : (Set) cache) {
            CachedResponseData cachedResponseData = (CachedResponseData) obj;
            if (map.isEmpty()) {
                return obj;
            }
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (!Intrinsics.areEqual(cachedResponseData.getVaryKeys().get(entry.getKey()), entry.getValue())) {
                    break;
                }
            }
            return obj;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00df, code lost:
    
        if (r11.writeCacheUnsafe(r2, r5, r0) != r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:14:0x0031, B:19:0x004e, B:32:0x00a5, B:33:0x00b4, B:35:0x00ba, B:37:0x00cb, B:38:0x00cf, B:28:0x0093), top: B:45:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object remove(Url url, Map<String, String> map, Continuation<? super Unit> continuation) {
        C62561 c62561;
        String str;
        Map<String, String> map2;
        Mutex mutex;
        FileCacheStorage fileCacheStorage;
        Map<String, String> map3;
        if (continuation instanceof C62561) {
            c62561 = (C62561) continuation;
            if ((c62561.label & Integer.MIN_VALUE) != 0) {
                c62561.label -= Integer.MIN_VALUE;
            } else {
                c62561 = new C62561(continuation);
            }
        }
        Object cacheUnsafe = c62561.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c62561.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(cacheUnsafe);
                String strKey = key(url);
                Mutex mutex2 = (Mutex) this.mutexes.computeIfAbsent(strKey, FileCacheStorage$updateCache$mutex$1.INSTANCE);
                c62561.L$0 = map;
                c62561.L$1 = strKey;
                c62561.L$2 = this;
                c62561.L$3 = mutex2;
                c62561.label = 1;
                if (mutex2.lock(null, c62561) != coroutine_suspended) {
                    str = strKey;
                    map2 = map;
                    mutex = mutex2;
                    fileCacheStorage = this;
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                mutex = (Mutex) c62561.L$3;
                fileCacheStorage = (FileCacheStorage) c62561.L$2;
                str = (String) c62561.L$1;
                map2 = (Map) c62561.L$0;
                ResultKt.throwOnFailure(cacheUnsafe);
            } else {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex = (Mutex) c62561.L$0;
                    ResultKt.throwOnFailure(cacheUnsafe);
                    mutex.unlock(null);
                    return Unit.INSTANCE;
                }
                mutex = (Mutex) c62561.L$3;
                fileCacheStorage = (FileCacheStorage) c62561.L$2;
                str = (String) c62561.L$1;
                map3 = (Map) c62561.L$0;
                ResultKt.throwOnFailure(cacheUnsafe);
                ArrayList arrayList = new ArrayList();
                for (Object obj : (Set) cacheUnsafe) {
                    if (!Intrinsics.areEqual(((CachedResponseData) obj).getVaryKeys(), map3)) {
                        arrayList.add(obj);
                    }
                }
                c62561.L$0 = mutex;
                c62561.L$1 = null;
                c62561.L$2 = null;
                c62561.L$3 = null;
                c62561.label = 3;
            }
            c62561.L$0 = map2;
            c62561.L$1 = str;
            c62561.L$2 = fileCacheStorage;
            c62561.L$3 = mutex;
            c62561.label = 2;
            cacheUnsafe = fileCacheStorage.readCacheUnsafe(str, c62561);
            if (cacheUnsafe == coroutine_suspended) {
                return coroutine_suspended;
            }
            map3 = map2;
            ArrayList arrayList2 = new ArrayList();
            while (r12.hasNext()) {
            }
            c62561.L$0 = mutex;
            c62561.L$1 = null;
            c62561.L$2 = null;
            c62561.L$3 = null;
            c62561.label = 3;
        } catch (Throwable th) {
            url.unlock(null);
            throw th;
        }
    }

    @Override // io.ktor.client.plugins.cache.storage.CacheStorage
    public Object removeAll(Url url, Continuation<? super Unit> continuation) {
        Object objDeleteCache = deleteCache(key(url), continuation);
        return objDeleteCache == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDeleteCache : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String key(Url url) {
        byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(StringsKt.encodeToByteArray(url.getUrlString()));
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
        return CryptoKt.hex(bArrDigest);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readCache(String str, Continuation<? super Set<CachedResponseData>> continuation) throws Throwable {
        C62541 c62541;
        Mutex mutexComputeIfAbsent;
        Throwable th;
        Mutex mutex;
        if (continuation instanceof C62541) {
            c62541 = (C62541) continuation;
            if ((c62541.label & Integer.MIN_VALUE) != 0) {
                c62541.label -= Integer.MIN_VALUE;
            } else {
                c62541 = new C62541(continuation);
            }
        }
        Object obj = c62541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c62541.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutexComputeIfAbsent = this.mutexes.computeIfAbsent(str, new Function0() { // from class: io.ktor.client.plugins.cache.storage.FileCacheStorage$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FileCacheStorage.readCache$lambda$4();
                    }
                });
                c62541.L$0 = str;
                c62541.L$1 = mutexComputeIfAbsent;
                c62541.label = 1;
                if (mutexComputeIfAbsent.lock(null, c62541) != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mutex = (Mutex) c62541.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    Set set = (Set) obj;
                    mutex.unlock(null);
                    return set;
                } catch (Throwable th2) {
                    th = th2;
                    mutex.unlock(null);
                    throw th;
                }
            }
            Mutex mutex2 = (Mutex) c62541.L$1;
            String str2 = (String) c62541.L$0;
            ResultKt.throwOnFailure(obj);
            mutexComputeIfAbsent = mutex2;
            str = str2;
            c62541.L$0 = mutexComputeIfAbsent;
            c62541.L$1 = null;
            c62541.label = 2;
            Object cacheUnsafe = readCacheUnsafe(str, c62541);
            if (cacheUnsafe != coroutine_suspended) {
                Mutex mutex3 = mutexComputeIfAbsent;
                obj = cacheUnsafe;
                mutex = mutex3;
                Set set2 = (Set) obj;
                mutex.unlock(null);
                return set2;
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            Mutex mutex4 = mutexComputeIfAbsent;
            th = th3;
            mutex = mutex4;
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mutex readCache$lambda$4() {
        return MutexKt.Mutex$default(false, 1, null);
    }

    private final Object updateCache(String str, Function1<? super Set<CachedResponseData>, ? extends List<CachedResponseData>> function1, Continuation<? super Unit> continuation) {
        Mutex mutex = (Mutex) this.mutexes.computeIfAbsent(str, FileCacheStorage$updateCache$mutex$1.INSTANCE);
        mutex.lock(null, continuation);
        try {
            writeCacheUnsafe(str, function1.invoke((Set) readCacheUnsafe(str, null)), null);
            mutex.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutex.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object deleteCache(String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Mutex mutexComputeIfAbsent;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutexComputeIfAbsent = this.mutexes.computeIfAbsent(str, new Function0() { // from class: io.ktor.client.plugins.cache.storage.FileCacheStorage$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FileCacheStorage.deleteCache$lambda$7();
                }
            });
            anonymousClass1.L$0 = str;
            anonymousClass1.L$1 = mutexComputeIfAbsent;
            anonymousClass1.label = 1;
            if (mutexComputeIfAbsent.lock(null, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Mutex mutex = (Mutex) anonymousClass1.L$1;
            String str2 = (String) anonymousClass1.L$0;
            ResultKt.throwOnFailure(obj);
            mutexComputeIfAbsent = mutex;
            str = str2;
        }
        try {
            File file = new File(this.directory, str);
            if (file.exists()) {
                try {
                    file.delete();
                } catch (Exception e) {
                    Logger logger = HttpCacheKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        logger.trace("Exception during cache deletion in a file: " + ExceptionsKt.stackTraceToString(e));
                    }
                }
            }
            Unit unit = Unit.INSTANCE;
            mutexComputeIfAbsent.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            mutexComputeIfAbsent.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Mutex deleteCache$lambda$7() {
        return MutexKt.Mutex$default(false, 1, null);
    }

    /* JADX INFO: renamed from: io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: FileCacheStorage.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.client.plugins.cache.storage.FileCacheStorage$writeCacheUnsafe$2", f = "FileCacheStorage.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
    static final class C62582 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {
        final /* synthetic */ List<CachedResponseData> $caches;
        final /* synthetic */ String $urlHex;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C62582(String str, List<CachedResponseData> list, Continuation<? super C62582> continuation) {
            super(2, continuation);
            this.$urlHex = str;
            this.$caches = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C62582 c62582 = FileCacheStorage.this.new C62582(this.$urlHex, this.$caches, continuation);
            c62582.L$0 = obj;
            return c62582;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Object> continuation) {
            return invoke2(coroutineScope, (Continuation<Object>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<Object> continuation) {
            return ((C62582) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            BufferedOutputStream bufferedOutputStream;
            Object objCopyTo$default;
            Closeable closeable;
            Throwable th;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                ByteChannel byteChannel = new ByteChannel(false, 1, null);
                try {
                    OutputStream fileOutputStream = new FileOutputStream(new File(FileCacheStorage.this.directory, this.$urlHex));
                    bufferedOutputStream = fileOutputStream instanceof BufferedOutputStream ? (BufferedOutputStream) fileOutputStream : new BufferedOutputStream(fileOutputStream, 8192);
                    try {
                        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new FileCacheStorage$writeCacheUnsafe$2$1$1(byteChannel, this.$caches, FileCacheStorage.this, null), 3, null);
                        this.L$0 = bufferedOutputStream;
                        this.label = 1;
                        objCopyTo$default = WritingKt.copyTo$default(byteChannel, bufferedOutputStream, 0L, this, 2, null);
                        if (objCopyTo$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        closeable = bufferedOutputStream;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        throw th;
                    }
                } catch (Exception e) {
                    Logger logger = HttpCacheKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        logger.trace("Exception during saving a cache to a file: " + ExceptionsKt.stackTraceToString(e));
                    }
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    objCopyTo$default = obj;
                } catch (Throwable th3) {
                    th = th3;
                    bufferedOutputStream = closeable;
                    th = th;
                    try {
                        throw th;
                    } catch (Throwable th4) {
                        CloseableKt.closeFinally(bufferedOutputStream, th);
                        throw th4;
                    }
                }
            }
            Long lBoxLong = Boxing.boxLong(((Number) objCopyTo$default).longValue());
            CloseableKt.closeFinally(closeable, null);
            return lBoxLong;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object writeCacheUnsafe(String str, List<CachedResponseData> list, Continuation<Object> continuation) {
        return CoroutineScopeKt.coroutineScope(new C62582(str, list, null), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00e1 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x003e, blocks: (B:14:0x0039, B:47:0x00e1, B:53:0x0102), top: B:78:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0102 A[Catch: all -> 0x003e, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x003e, blocks: (B:14:0x0039, B:47:0x00e1, B:53:0x0102), top: B:78:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0018  */
    /* JADX WARN: Type inference failed for: r19v0, types: [io.ktor.client.plugins.cache.storage.FileCacheStorage] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.io.Closeable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00f6 -> B:51:0x00fa). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readCacheUnsafe(String str, Continuation<? super Set<CachedResponseData>> continuation) {
        C62551 c62551;
        BufferedInputStream bufferedInputStream;
        Throwable th;
        ?? r4;
        ByteReadChannel byteReadChannel;
        LinkedHashSet linkedHashSet;
        C62551 c625512;
        Object obj;
        ByteReadChannel byteReadChannel2;
        int i;
        int i2;
        Throwable th2;
        Set set;
        ?? r2;
        if (continuation instanceof C62551) {
            c62551 = (C62551) continuation;
            if ((c62551.label & Integer.MIN_VALUE) != 0) {
                c62551.label -= Integer.MIN_VALUE;
            } else {
                c62551 = new C62551(continuation);
            }
        }
        Object obj2 = c62551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c62551.label;
        Throwable th3 = null;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(obj2);
                File file = new File(this.directory, str);
                if (!file.exists()) {
                    return SetsKt.emptySet();
                }
                try {
                    InputStream fileInputStream = new FileInputStream(file);
                    bufferedInputStream = fileInputStream instanceof BufferedInputStream ? (BufferedInputStream) fileInputStream : new BufferedInputStream(fileInputStream, 8192);
                    try {
                        ByteReadChannel byteReadChannelWithArrayPool$default = ReadingKt.toByteReadChannelWithArrayPool$default(bufferedInputStream, null, null, 3, null);
                        c62551.L$0 = bufferedInputStream;
                        c62551.L$1 = byteReadChannelWithArrayPool$default;
                        c62551.label = 1;
                        Object obj3 = ByteReadChannelOperationsKt.readInt(byteReadChannelWithArrayPool$default, c62551);
                        if (obj3 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        byteReadChannel = byteReadChannelWithArrayPool$default;
                        obj2 = obj3;
                        bufferedInputStream = bufferedInputStream;
                    } catch (Throwable th4) {
                        th = th4;
                        th = th;
                        r4 = bufferedInputStream;
                        throw th;
                    }
                } catch (Exception e) {
                    Logger logger = HttpCacheKt.getLOGGER();
                    if (LoggerJvmKt.isTraceEnabled(logger)) {
                        logger.trace("Exception during cache lookup in a file: " + ExceptionsKt.stackTraceToString(e));
                    }
                    return SetsKt.emptySet();
                }
            } else {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        set = (Set) c62551.L$1;
                        Closeable closeable = (Closeable) c62551.L$0;
                        ResultKt.throwOnFailure(obj2);
                        r2 = closeable;
                        CloseableKt.closeFinally(r2, th3);
                        return set;
                    }
                    i = c62551.I$1;
                    i2 = c62551.I$0;
                    linkedHashSet = (Set) c62551.L$3;
                    Set set2 = (Set) c62551.L$2;
                    byteReadChannel2 = (ByteReadChannel) c62551.L$1;
                    Object obj4 = (Closeable) c62551.L$0;
                    try {
                        ResultKt.throwOnFailure(obj2);
                        c625512 = c62551;
                        Throwable th5 = null;
                        obj4 = obj4;
                        linkedHashSet.add(obj2);
                        i++;
                        th2 = th5;
                        linkedHashSet = set2;
                        obj = obj4;
                        if (i < i2) {
                            c625512.L$0 = obj;
                            c625512.L$1 = byteReadChannel2;
                            c625512.L$2 = linkedHashSet;
                            c625512.L$3 = linkedHashSet;
                            c625512.I$0 = i2;
                            c625512.I$1 = i;
                            c625512.label = 2;
                            Object cache = readCache(byteReadChannel2, c625512);
                            if (cache != coroutine_suspended) {
                                obj4 = obj;
                                th5 = th2;
                                obj2 = cache;
                                set2 = linkedHashSet;
                                linkedHashSet.add(obj2);
                                i++;
                                th2 = th5;
                                linkedHashSet = set2;
                                obj = obj4;
                                if (i < i2) {
                                    c625512.L$0 = obj;
                                    c625512.L$1 = linkedHashSet;
                                    c625512.L$2 = null;
                                    c625512.L$3 = null;
                                    c625512.label = 3;
                                    if (ByteReadChannelOperationsKt.discard$default(byteReadChannel2, 0L, c625512, 1, null) != coroutine_suspended) {
                                        th3 = th2;
                                        set = linkedHashSet;
                                        r2 = obj;
                                        CloseableKt.closeFinally(r2, th3);
                                        return set;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    } catch (Throwable th6) {
                        th = th6;
                        r4 = obj4;
                        try {
                            throw th;
                        } catch (Throwable th7) {
                            CloseableKt.closeFinally(r4, th);
                            throw th7;
                        }
                    }
                }
                ByteReadChannel byteReadChannel3 = (ByteReadChannel) c62551.L$1;
                Closeable closeable2 = (Closeable) c62551.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    byteReadChannel = byteReadChannel3;
                    bufferedInputStream = closeable2;
                } catch (Throwable th8) {
                    th = th8;
                    r4 = closeable2;
                    throw th;
                }
            }
            int iIntValue = ((Number) obj2).intValue();
            linkedHashSet = new LinkedHashSet();
            c625512 = c62551;
            obj = bufferedInputStream;
            byteReadChannel2 = byteReadChannel;
            i = 0;
            i2 = iIntValue;
            th2 = null;
            if (i < i2) {
            }
            return coroutine_suspended;
        } catch (Throwable th9) {
            th = th9;
            bufferedInputStream = c62551;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x01c2, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeInt(r2, r5, r0) != r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02a2, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeInt(r14, r2, r0) != r1) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0351, code lost:
    
        if (io.ktor.utils.io.ByteWriteChannelOperationsKt.writeFully$default(r14, r5, 0, 0, r8, 6, null) != r1) goto L86;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e1 A[PHI: r13 r14
      0x00e1: PHI (r13v12 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v9 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v17 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:40:0x01a0, B:24:0x00d6] A[DONT_GENERATE, DONT_INLINE]
      0x00e1: PHI (r14v11 io.ktor.utils.io.ByteChannel) = (r14v8 io.ktor.utils.io.ByteChannel), (r14v14 io.ktor.utils.io.ByteChannel) binds: [B:40:0x01a0, B:24:0x00d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x017d A[PHI: r13 r14
      0x017d: PHI (r13v9 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v6 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v11 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:37:0x0179, B:26:0x00e5] A[DONT_GENERATE, DONT_INLINE]
      0x017d: PHI (r14v8 io.ktor.utils.io.ByteChannel) = (r14v5 io.ktor.utils.io.ByteChannel), (r14v10 io.ktor.utils.io.ByteChannel) binds: [B:37:0x0179, B:26:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0272 A[PHI: r13 r14
      0x0272: PHI (r13v41 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v38 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v43 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:61:0x026e, B:19:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0272: PHI (r14v30 io.ktor.utils.io.ByteChannel) = (r14v27 io.ktor.utils.io.ByteChannel), (r14v32 io.ktor.utils.io.ByteChannel) binds: [B:61:0x026e, B:19:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x028b A[PHI: r13 r14
      0x028b: PHI (r13v44 io.ktor.client.plugins.cache.storage.CachedResponseData) = 
      (r13v41 io.ktor.client.plugins.cache.storage.CachedResponseData)
      (r13v46 io.ktor.client.plugins.cache.storage.CachedResponseData)
     binds: [B:64:0x0287, B:18:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x028b: PHI (r14v33 io.ktor.utils.io.ByteChannel) = (r14v30 io.ktor.utils.io.ByteChannel), (r14v35 io.ktor.utils.io.ByteChannel) binds: [B:64:0x0287, B:18:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0321  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0234 -> B:46:0x01ca). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x031d -> B:70:0x02b2). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object writeCache(ByteChannel byteChannel, CachedResponseData cachedResponseData, Continuation<? super Unit> continuation) {
        C62571 c62571;
        int value;
        ByteChannel byteChannel2;
        CachedResponseData cachedResponseData2;
        String str;
        String string;
        ByteChannel byteChannel3;
        CachedResponseData cachedResponseData3;
        List<Pair<String, String>> listFlattenEntries;
        Iterator<Pair<String, String>> it;
        String str2;
        Iterator<Pair<String, String>> it2;
        CachedResponseData cachedResponseData4;
        ByteChannel byteChannel4;
        String str3;
        CachedResponseData cachedResponseData5;
        ByteChannel byteChannel5;
        long timestamp;
        long timestamp2;
        Iterator<Map.Entry<String, String>> it3;
        String str4;
        Iterator<Map.Entry<String, String>> it4;
        CachedResponseData cachedResponseData6;
        ByteChannel byteChannel6;
        String str5;
        if (continuation instanceof C62571) {
            c62571 = (C62571) continuation;
            if ((c62571.label & Integer.MIN_VALUE) != 0) {
                c62571.label -= Integer.MIN_VALUE;
            } else {
                c62571 = new C62571(continuation);
            }
        }
        Object obj = c62571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c62571.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                String string2 = new StringBuilder().append(cachedResponseData.getUrl()).append('\n').toString();
                c62571.L$0 = byteChannel;
                c62571.L$1 = cachedResponseData;
                c62571.label = 1;
                if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel, string2, c62571) != coroutine_suspended) {
                    value = cachedResponseData.getStatusCode().getValue();
                    c62571.L$0 = byteChannel;
                    c62571.L$1 = cachedResponseData;
                    c62571.label = 2;
                    if (ByteWriteChannelOperationsKt.writeInt(byteChannel, value, c62571) != coroutine_suspended) {
                        CachedResponseData cachedResponseData7 = cachedResponseData;
                        byteChannel2 = byteChannel;
                        cachedResponseData2 = cachedResponseData7;
                        str = cachedResponseData2.getStatusCode().getDescription() + '\n';
                        c62571.L$0 = byteChannel2;
                        c62571.L$1 = cachedResponseData2;
                        c62571.label = 3;
                        if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel2, str, c62571) != coroutine_suspended) {
                            string = new StringBuilder().append(cachedResponseData2.getVersion()).append('\n').toString();
                            c62571.L$0 = byteChannel2;
                            c62571.L$1 = cachedResponseData2;
                            c62571.label = 4;
                            if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel2, string, c62571) != coroutine_suspended) {
                                byteChannel3 = byteChannel2;
                                cachedResponseData3 = cachedResponseData2;
                                listFlattenEntries = StringValuesKt.flattenEntries(cachedResponseData3.getHeaders());
                                int size = listFlattenEntries.size();
                                c62571.L$0 = byteChannel3;
                                c62571.L$1 = cachedResponseData3;
                                c62571.L$2 = listFlattenEntries;
                                c62571.label = 5;
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                cachedResponseData = (CachedResponseData) c62571.L$1;
                byteChannel = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                value = cachedResponseData.getStatusCode().getValue();
                c62571.L$0 = byteChannel;
                c62571.L$1 = cachedResponseData;
                c62571.label = 2;
                if (ByteWriteChannelOperationsKt.writeInt(byteChannel, value, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                cachedResponseData2 = (CachedResponseData) c62571.L$1;
                byteChannel2 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                str = cachedResponseData2.getStatusCode().getDescription() + '\n';
                c62571.L$0 = byteChannel2;
                c62571.L$1 = cachedResponseData2;
                c62571.label = 3;
                if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel2, str, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                cachedResponseData2 = (CachedResponseData) c62571.L$1;
                byteChannel2 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                string = new StringBuilder().append(cachedResponseData2.getVersion()).append('\n').toString();
                c62571.L$0 = byteChannel2;
                c62571.L$1 = cachedResponseData2;
                c62571.label = 4;
                if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel2, string, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                cachedResponseData2 = (CachedResponseData) c62571.L$1;
                byteChannel2 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                byteChannel3 = byteChannel2;
                cachedResponseData3 = cachedResponseData2;
                listFlattenEntries = StringValuesKt.flattenEntries(cachedResponseData3.getHeaders());
                int size2 = listFlattenEntries.size();
                c62571.L$0 = byteChannel3;
                c62571.L$1 = cachedResponseData3;
                c62571.L$2 = listFlattenEntries;
                c62571.label = 5;
                break;
            case 5:
                listFlattenEntries = (List) c62571.L$2;
                cachedResponseData3 = (CachedResponseData) c62571.L$1;
                byteChannel3 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                it = listFlattenEntries.iterator();
                if (it.hasNext()) {
                    Pair<String, String> next = it.next();
                    String strComponent1 = next.component1();
                    String strComponent2 = next.component2();
                    String str6 = strComponent1 + '\n';
                    c62571.L$0 = byteChannel3;
                    c62571.L$1 = cachedResponseData3;
                    c62571.L$2 = it;
                    c62571.L$3 = strComponent2;
                    c62571.label = 6;
                    if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel3, str6, c62571) != coroutine_suspended) {
                        byteChannel4 = byteChannel3;
                        cachedResponseData4 = cachedResponseData3;
                        it2 = it;
                        str2 = strComponent2;
                        str3 = str2 + '\n';
                        c62571.L$0 = byteChannel4;
                        c62571.L$1 = cachedResponseData4;
                        c62571.L$2 = it2;
                        c62571.L$3 = null;
                        c62571.label = 7;
                        if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel4, str3, c62571) != coroutine_suspended) {
                            it = it2;
                            cachedResponseData3 = cachedResponseData4;
                            byteChannel3 = byteChannel4;
                            if (it.hasNext()) {
                                long timestamp3 = cachedResponseData3.getRequestTime().getTimestamp();
                                c62571.L$0 = byteChannel3;
                                c62571.L$1 = cachedResponseData3;
                                c62571.L$2 = null;
                                c62571.label = 8;
                                if (ByteWriteChannelOperationsKt.writeLong(byteChannel3, timestamp3, c62571) != coroutine_suspended) {
                                    cachedResponseData5 = cachedResponseData3;
                                    byteChannel5 = byteChannel3;
                                    timestamp = cachedResponseData5.getResponseTime().getTimestamp();
                                    c62571.L$0 = byteChannel5;
                                    c62571.L$1 = cachedResponseData5;
                                    c62571.label = 9;
                                    if (ByteWriteChannelOperationsKt.writeLong(byteChannel5, timestamp, c62571) != coroutine_suspended) {
                                        timestamp2 = cachedResponseData5.getExpires().getTimestamp();
                                        c62571.L$0 = byteChannel5;
                                        c62571.L$1 = cachedResponseData5;
                                        c62571.label = 10;
                                        if (ByteWriteChannelOperationsKt.writeLong(byteChannel5, timestamp2, c62571) != coroutine_suspended) {
                                            int size3 = cachedResponseData5.getVaryKeys().size();
                                            c62571.L$0 = byteChannel5;
                                            c62571.L$1 = cachedResponseData5;
                                            c62571.label = 11;
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 6:
                str2 = (String) c62571.L$3;
                it2 = (Iterator) c62571.L$2;
                cachedResponseData4 = (CachedResponseData) c62571.L$1;
                byteChannel4 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                str3 = str2 + '\n';
                c62571.L$0 = byteChannel4;
                c62571.L$1 = cachedResponseData4;
                c62571.L$2 = it2;
                c62571.L$3 = null;
                c62571.label = 7;
                if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel4, str3, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                it = (Iterator) c62571.L$2;
                cachedResponseData3 = (CachedResponseData) c62571.L$1;
                byteChannel3 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                if (it.hasNext()) {
                }
                return coroutine_suspended;
            case 8:
                cachedResponseData5 = (CachedResponseData) c62571.L$1;
                byteChannel5 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                timestamp = cachedResponseData5.getResponseTime().getTimestamp();
                c62571.L$0 = byteChannel5;
                c62571.L$1 = cachedResponseData5;
                c62571.label = 9;
                if (ByteWriteChannelOperationsKt.writeLong(byteChannel5, timestamp, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 9:
                cachedResponseData5 = (CachedResponseData) c62571.L$1;
                byteChannel5 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                timestamp2 = cachedResponseData5.getExpires().getTimestamp();
                c62571.L$0 = byteChannel5;
                c62571.L$1 = cachedResponseData5;
                c62571.label = 10;
                if (ByteWriteChannelOperationsKt.writeLong(byteChannel5, timestamp2, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 10:
                cachedResponseData5 = (CachedResponseData) c62571.L$1;
                byteChannel5 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                int size32 = cachedResponseData5.getVaryKeys().size();
                c62571.L$0 = byteChannel5;
                c62571.L$1 = cachedResponseData5;
                c62571.label = 11;
                break;
            case 11:
                cachedResponseData5 = (CachedResponseData) c62571.L$1;
                byteChannel5 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                it3 = cachedResponseData5.getVaryKeys().entrySet().iterator();
                if (it3.hasNext()) {
                    Map.Entry<String, String> next2 = it3.next();
                    String key = next2.getKey();
                    String value2 = next2.getValue();
                    String str7 = key + '\n';
                    c62571.L$0 = byteChannel5;
                    c62571.L$1 = cachedResponseData5;
                    c62571.L$2 = it3;
                    c62571.L$3 = value2;
                    c62571.label = 12;
                    if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel5, str7, c62571) != coroutine_suspended) {
                        cachedResponseData6 = cachedResponseData5;
                        str4 = value2;
                        byteChannel6 = byteChannel5;
                        it4 = it3;
                        str5 = str4 + '\n';
                        c62571.L$0 = byteChannel6;
                        c62571.L$1 = cachedResponseData6;
                        c62571.L$2 = it4;
                        c62571.L$3 = null;
                        c62571.label = 13;
                        if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel6, str5, c62571) != coroutine_suspended) {
                            it3 = it4;
                            cachedResponseData5 = cachedResponseData6;
                            byteChannel5 = byteChannel6;
                            if (it3.hasNext()) {
                                int length = cachedResponseData5.getBody().length;
                                c62571.L$0 = byteChannel5;
                                c62571.L$1 = cachedResponseData5;
                                c62571.L$2 = null;
                                c62571.label = 14;
                                if (ByteWriteChannelOperationsKt.writeInt(byteChannel5, length, c62571) != coroutine_suspended) {
                                    C62571 c625712 = c62571;
                                    byte[] body = cachedResponseData5.getBody();
                                    c625712.L$0 = null;
                                    c625712.L$1 = null;
                                    c625712.label = 15;
                                }
                                break;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 12:
                str4 = (String) c62571.L$3;
                it4 = (Iterator) c62571.L$2;
                cachedResponseData6 = (CachedResponseData) c62571.L$1;
                byteChannel6 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                str5 = str4 + '\n';
                c62571.L$0 = byteChannel6;
                c62571.L$1 = cachedResponseData6;
                c62571.L$2 = it4;
                c62571.L$3 = null;
                c62571.label = 13;
                if (ByteWriteChannelOperationsKt.writeStringUtf8(byteChannel6, str5, c62571) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 13:
                Iterator<Map.Entry<String, String>> it5 = (Iterator) c62571.L$2;
                CachedResponseData cachedResponseData8 = (CachedResponseData) c62571.L$1;
                ByteChannel byteChannel7 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                it3 = it5;
                cachedResponseData5 = cachedResponseData8;
                byteChannel5 = byteChannel7;
                if (it3.hasNext()) {
                }
                return coroutine_suspended;
            case 14:
                cachedResponseData5 = (CachedResponseData) c62571.L$1;
                byteChannel5 = (ByteChannel) c62571.L$0;
                ResultKt.throwOnFailure(obj);
                C62571 c6257122 = c62571;
                byte[] body2 = cachedResponseData5.getBody();
                c6257122.L$0 = null;
                c6257122.L$1 = null;
                c6257122.label = 15;
                break;
            case 15:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x02c9, code lost:
    
        if (r1 != r4) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x03c9, code lost:
    
        if (r1 != r4) goto L72;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0383 A[PHI: r0 r1 r2 r5 r6 r7 r8 r9
      0x0383: PHI (r0v29 io.ktor.util.date.GMTDate) = (r0v26 io.ktor.util.date.GMTDate), (r0v31 io.ktor.util.date.GMTDate) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r1v42 java.lang.Object) = (r1v41 java.lang.Object), (r1v1 java.lang.Object) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r2v12 io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$3) = 
      (r2v11 io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$3)
      (r2v2 io.ktor.client.plugins.cache.storage.FileCacheStorage$readCache$3)
     binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r5v33 io.ktor.http.HeadersBuilder) = (r5v29 io.ktor.http.HeadersBuilder), (r5v36 io.ktor.http.HeadersBuilder) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r6v30 io.ktor.http.HttpProtocolVersion) = (r6v26 io.ktor.http.HttpProtocolVersion), (r6v33 io.ktor.http.HttpProtocolVersion) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r7v27 io.ktor.http.HttpStatusCode) = (r7v23 io.ktor.http.HttpStatusCode), (r7v30 io.ktor.http.HttpStatusCode) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r8v19 java.lang.String) = (r8v15 java.lang.String), (r8v22 java.lang.String) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x0383: PHI (r9v17 io.ktor.utils.io.ByteReadChannel) = (r9v15 io.ktor.utils.io.ByteReadChannel), (r9v20 io.ktor.utils.io.ByteReadChannel) binds: [B:63:0x037f, B:19:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0478  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x04da  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x032f -> B:57:0x0336). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0452 -> B:82:0x0461). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object readCache(ByteReadChannel byteReadChannel, Continuation<? super CachedResponseData> continuation) {
        AnonymousClass3 anonymousClass3;
        Object obj;
        String str;
        ByteReadChannel byteReadChannel2;
        int iIntValue;
        Object uTF8Line$default;
        HttpProtocolVersion.Companion companion;
        Object uTF8Line$default2;
        String str2;
        HttpStatusCode httpStatusCode;
        ByteReadChannel byteReadChannel3;
        HttpProtocolVersion httpProtocolVersion;
        Object obj2;
        HeadersBuilder headersBuilder;
        ByteReadChannel byteReadChannel4;
        String str3;
        HttpStatusCode httpStatusCode2;
        AnonymousClass3 anonymousClass32;
        int i;
        HttpProtocolVersion httpProtocolVersion2;
        int i2;
        int i3;
        ByteReadChannel byteReadChannel5;
        String str4;
        HttpStatusCode httpStatusCode3;
        HttpProtocolVersion httpProtocolVersion3;
        HeadersBuilder headersBuilder2;
        String str5;
        int i4;
        Object uTF8Line$default3;
        HeadersBuilder headersBuilder3;
        HeadersBuilder headersBuilder4;
        ByteReadChannel byteReadChannel6;
        String str6;
        HttpStatusCode httpStatusCode4;
        HttpProtocolVersion httpProtocolVersion4;
        GMTDate GMTDate;
        Object obj3;
        ByteReadChannel byteReadChannel7;
        HttpStatusCode httpStatusCode5;
        HeadersBuilder headersBuilder5;
        GMTDate gMTDate;
        String str7;
        HttpProtocolVersion httpProtocolVersion5;
        GMTDate gMTDate2;
        GMTDate GMTDate2;
        int iIntValue2;
        Map mapCreateMapBuilder;
        ByteReadChannel byteReadChannel8;
        Map map;
        String str8;
        HttpStatusCode httpStatusCode6;
        HttpProtocolVersion httpProtocolVersion6;
        HeadersBuilder headersBuilder6;
        GMTDate gMTDate3;
        GMTDate gMTDate4;
        int i5;
        int i6;
        Object uTF8Line$default4;
        int i7;
        ByteReadChannel byteReadChannel9;
        HeadersBuilder headersBuilder7;
        Map map2;
        String str9;
        GMTDate gMTDate5;
        Map map3;
        HttpProtocolVersion httpProtocolVersion7;
        GMTDate gMTDate6;
        HttpStatusCode httpStatusCode7;
        GMTDate gMTDate7;
        String str10;
        int i8;
        Object uTF8Line$default5;
        ByteReadChannel byteReadChannel10;
        int i9;
        Map map4;
        Map map5;
        HttpProtocolVersion httpProtocolVersion8;
        GMTDate gMTDate8;
        Map map6;
        GMTDate gMTDate9;
        ByteReadChannel byteReadChannel11;
        HeadersBuilder headersBuilder8;
        HttpProtocolVersion httpProtocolVersion9;
        HttpStatusCode httpStatusCode8;
        AnonymousClass3 anonymousClass33;
        GMTDate gMTDate10;
        String str11;
        byte[] bArr;
        Map map7;
        HttpStatusCode httpStatusCode9;
        GMTDate gMTDate11;
        byte[] bArr2;
        GMTDate gMTDate12;
        GMTDate gMTDate13;
        HeadersBuilder headersBuilder9;
        HttpProtocolVersion httpProtocolVersion10;
        ByteReadChannel byteReadChannel12 = byteReadChannel;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            if ((anonymousClass3.label & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        }
        Object obj4 = anonymousClass3.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (anonymousClass3.label) {
            case 0:
                ResultKt.throwOnFailure(obj4);
                anonymousClass3.L$0 = byteReadChannel12;
                anonymousClass3.label = 1;
                Object uTF8Line$default6 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel12, 0, anonymousClass3, 1, null);
                if (uTF8Line$default6 != coroutine_suspended) {
                    obj4 = uTF8Line$default6;
                    Intrinsics.checkNotNull(obj4);
                    String str12 = (String) obj4;
                    anonymousClass3.L$0 = byteReadChannel12;
                    anonymousClass3.L$1 = str12;
                    anonymousClass3.label = 2;
                    obj = ByteReadChannelOperationsKt.readInt(byteReadChannel12, anonymousClass3);
                    if (obj != coroutine_suspended) {
                        str = str12;
                        obj4 = obj;
                        byteReadChannel2 = byteReadChannel12;
                        iIntValue = ((Number) obj4).intValue();
                        anonymousClass3.L$0 = byteReadChannel2;
                        anonymousClass3.L$1 = str;
                        anonymousClass3.I$0 = iIntValue;
                        anonymousClass3.label = 3;
                        uTF8Line$default = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel2, 0, anonymousClass3, 1, null);
                        if (uTF8Line$default != coroutine_suspended) {
                            obj4 = uTF8Line$default;
                            Intrinsics.checkNotNull(obj4);
                            HttpStatusCode httpStatusCode10 = new HttpStatusCode(iIntValue, (String) obj4);
                            companion = HttpProtocolVersion.INSTANCE;
                            anonymousClass3.L$0 = byteReadChannel2;
                            anonymousClass3.L$1 = str;
                            anonymousClass3.L$2 = httpStatusCode10;
                            anonymousClass3.L$3 = companion;
                            anonymousClass3.label = 4;
                            uTF8Line$default2 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel2, 0, anonymousClass3, 1, null);
                            if (uTF8Line$default2 != coroutine_suspended) {
                                ByteReadChannel byteReadChannel13 = byteReadChannel2;
                                str2 = str;
                                httpStatusCode = httpStatusCode10;
                                byteReadChannel3 = byteReadChannel13;
                                obj4 = uTF8Line$default2;
                                Intrinsics.checkNotNull(obj4);
                                httpProtocolVersion = companion.parse((CharSequence) obj4);
                                anonymousClass3.L$0 = byteReadChannel3;
                                anonymousClass3.L$1 = str2;
                                anonymousClass3.L$2 = httpStatusCode;
                                anonymousClass3.L$3 = httpProtocolVersion;
                                anonymousClass3.label = 5;
                                obj4 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass3);
                            }
                        }
                    }
                    break;
                }
                return coroutine_suspended;
            case 1:
                byteReadChannel12 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                Intrinsics.checkNotNull(obj4);
                String str122 = (String) obj4;
                anonymousClass3.L$0 = byteReadChannel12;
                anonymousClass3.L$1 = str122;
                anonymousClass3.label = 2;
                obj = ByteReadChannelOperationsKt.readInt(byteReadChannel12, anonymousClass3);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 2:
                String str13 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel14 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                byteReadChannel2 = byteReadChannel14;
                str = str13;
                iIntValue = ((Number) obj4).intValue();
                anonymousClass3.L$0 = byteReadChannel2;
                anonymousClass3.L$1 = str;
                anonymousClass3.I$0 = iIntValue;
                anonymousClass3.label = 3;
                uTF8Line$default = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel2, 0, anonymousClass3, 1, null);
                if (uTF8Line$default != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 3:
                iIntValue = anonymousClass3.I$0;
                str = (String) anonymousClass3.L$1;
                byteReadChannel2 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                Intrinsics.checkNotNull(obj4);
                HttpStatusCode httpStatusCode102 = new HttpStatusCode(iIntValue, (String) obj4);
                companion = HttpProtocolVersion.INSTANCE;
                anonymousClass3.L$0 = byteReadChannel2;
                anonymousClass3.L$1 = str;
                anonymousClass3.L$2 = httpStatusCode102;
                anonymousClass3.L$3 = companion;
                anonymousClass3.label = 4;
                uTF8Line$default2 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel2, 0, anonymousClass3, 1, null);
                if (uTF8Line$default2 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 4:
                companion = (HttpProtocolVersion.Companion) anonymousClass3.L$3;
                httpStatusCode = (HttpStatusCode) anonymousClass3.L$2;
                str2 = (String) anonymousClass3.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                Intrinsics.checkNotNull(obj4);
                httpProtocolVersion = companion.parse((CharSequence) obj4);
                anonymousClass3.L$0 = byteReadChannel3;
                anonymousClass3.L$1 = str2;
                anonymousClass3.L$2 = httpStatusCode;
                anonymousClass3.L$3 = httpProtocolVersion;
                anonymousClass3.label = 5;
                obj4 = ByteReadChannelOperationsKt.readInt(byteReadChannel3, anonymousClass3);
                break;
            case 5:
                httpProtocolVersion = (HttpProtocolVersion) anonymousClass3.L$3;
                httpStatusCode = (HttpStatusCode) anonymousClass3.L$2;
                str2 = (String) anonymousClass3.L$1;
                byteReadChannel3 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                int iIntValue3 = ((Number) obj4).intValue();
                obj2 = null;
                headersBuilder = new HeadersBuilder(0, 1, null);
                byteReadChannel4 = byteReadChannel3;
                str3 = str2;
                httpStatusCode2 = httpStatusCode;
                anonymousClass32 = anonymousClass3;
                i = iIntValue3;
                httpProtocolVersion2 = httpProtocolVersion;
                i2 = 0;
                if (i2 < i) {
                    anonymousClass32.L$0 = byteReadChannel4;
                    anonymousClass32.L$1 = str3;
                    anonymousClass32.L$2 = httpStatusCode2;
                    anonymousClass32.L$3 = httpProtocolVersion2;
                    anonymousClass32.L$4 = headersBuilder;
                    anonymousClass32.L$5 = obj2;
                    anonymousClass32.I$0 = i;
                    anonymousClass32.I$1 = i2;
                    anonymousClass32.label = 6;
                    Object uTF8Line$default7 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel4, 0, anonymousClass32, 1, obj2);
                    if (uTF8Line$default7 != coroutine_suspended) {
                        AnonymousClass3 anonymousClass34 = anonymousClass32;
                        i3 = i;
                        anonymousClass3 = anonymousClass34;
                        str4 = str3;
                        byteReadChannel5 = byteReadChannel4;
                        headersBuilder2 = headersBuilder;
                        httpProtocolVersion3 = httpProtocolVersion2;
                        httpStatusCode3 = httpStatusCode2;
                        obj4 = uTF8Line$default7;
                        Intrinsics.checkNotNull(obj4);
                        str5 = (String) obj4;
                        anonymousClass3.L$0 = byteReadChannel5;
                        anonymousClass3.L$1 = str4;
                        anonymousClass3.L$2 = httpStatusCode3;
                        anonymousClass3.L$3 = httpProtocolVersion3;
                        anonymousClass3.L$4 = headersBuilder2;
                        anonymousClass3.L$5 = str5;
                        anonymousClass3.I$0 = i3;
                        anonymousClass3.I$1 = i2;
                        anonymousClass3.label = 7;
                        i4 = 1;
                        uTF8Line$default3 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel5, 0, anonymousClass3, 1, null);
                        if (uTF8Line$default3 != coroutine_suspended) {
                            int i10 = i3;
                            anonymousClass32 = anonymousClass3;
                            i = i10;
                            String str14 = str4;
                            headersBuilder3 = headersBuilder2;
                            str3 = str14;
                            obj4 = uTF8Line$default3;
                            Intrinsics.checkNotNull(obj4);
                            headersBuilder3.append(str5, (String) obj4);
                            i2 += i4;
                            httpProtocolVersion2 = httpProtocolVersion3;
                            httpStatusCode2 = httpStatusCode3;
                            headersBuilder = headersBuilder3;
                            byteReadChannel4 = byteReadChannel5;
                            obj2 = null;
                            if (i2 < i) {
                                anonymousClass32.L$0 = byteReadChannel4;
                                anonymousClass32.L$1 = str3;
                                anonymousClass32.L$2 = httpStatusCode2;
                                anonymousClass32.L$3 = httpProtocolVersion2;
                                anonymousClass32.L$4 = headersBuilder;
                                anonymousClass32.L$5 = null;
                                anonymousClass32.label = 8;
                                Object obj5 = ByteReadChannelOperationsKt.readLong(byteReadChannel4, anonymousClass32);
                                if (obj5 != coroutine_suspended) {
                                    anonymousClass3 = anonymousClass32;
                                    headersBuilder4 = headersBuilder;
                                    byteReadChannel6 = byteReadChannel4;
                                    str6 = str3;
                                    httpStatusCode4 = httpStatusCode2;
                                    httpProtocolVersion4 = httpProtocolVersion2;
                                    obj4 = obj5;
                                    GMTDate = DateJvmKt.GMTDate((Long) obj4);
                                    anonymousClass3.L$0 = byteReadChannel6;
                                    anonymousClass3.L$1 = str6;
                                    anonymousClass3.L$2 = httpStatusCode4;
                                    anonymousClass3.L$3 = httpProtocolVersion4;
                                    anonymousClass3.L$4 = headersBuilder4;
                                    anonymousClass3.L$5 = GMTDate;
                                    anonymousClass3.label = 9;
                                    obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel6, anonymousClass3);
                                    if (obj4 != coroutine_suspended) {
                                        GMTDate GMTDate3 = DateJvmKt.GMTDate((Long) obj4);
                                        anonymousClass3.L$0 = byteReadChannel6;
                                        anonymousClass3.L$1 = str6;
                                        anonymousClass3.L$2 = httpStatusCode4;
                                        anonymousClass3.L$3 = httpProtocolVersion4;
                                        anonymousClass3.L$4 = headersBuilder4;
                                        anonymousClass3.L$5 = GMTDate;
                                        anonymousClass3.L$6 = GMTDate3;
                                        anonymousClass3.label = 10;
                                        obj3 = ByteReadChannelOperationsKt.readLong(byteReadChannel6, anonymousClass3);
                                        if (obj3 != coroutine_suspended) {
                                            byteReadChannel7 = byteReadChannel6;
                                            httpStatusCode5 = httpStatusCode4;
                                            headersBuilder5 = headersBuilder4;
                                            gMTDate = GMTDate3;
                                            obj4 = obj3;
                                            str7 = str6;
                                            httpProtocolVersion5 = httpProtocolVersion4;
                                            gMTDate2 = GMTDate;
                                            GMTDate2 = DateJvmKt.GMTDate((Long) obj4);
                                            anonymousClass3.L$0 = byteReadChannel7;
                                            anonymousClass3.L$1 = str7;
                                            anonymousClass3.L$2 = httpStatusCode5;
                                            anonymousClass3.L$3 = httpProtocolVersion5;
                                            anonymousClass3.L$4 = headersBuilder5;
                                            anonymousClass3.L$5 = gMTDate2;
                                            anonymousClass3.L$6 = gMTDate;
                                            anonymousClass3.L$7 = GMTDate2;
                                            anonymousClass3.label = 11;
                                            obj4 = ByteReadChannelOperationsKt.readInt(byteReadChannel7, anonymousClass3);
                                        }
                                    }
                                }
                                break;
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 6:
                i2 = anonymousClass3.I$1;
                i3 = anonymousClass3.I$0;
                HeadersBuilder headersBuilder10 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion11 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode11 = (HttpStatusCode) anonymousClass3.L$2;
                String str15 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel15 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                byteReadChannel5 = byteReadChannel15;
                str4 = str15;
                httpStatusCode3 = httpStatusCode11;
                httpProtocolVersion3 = httpProtocolVersion11;
                headersBuilder2 = headersBuilder10;
                Intrinsics.checkNotNull(obj4);
                str5 = (String) obj4;
                anonymousClass3.L$0 = byteReadChannel5;
                anonymousClass3.L$1 = str4;
                anonymousClass3.L$2 = httpStatusCode3;
                anonymousClass3.L$3 = httpProtocolVersion3;
                anonymousClass3.L$4 = headersBuilder2;
                anonymousClass3.L$5 = str5;
                anonymousClass3.I$0 = i3;
                anonymousClass3.I$1 = i2;
                anonymousClass3.label = 7;
                i4 = 1;
                uTF8Line$default3 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel5, 0, anonymousClass3, 1, null);
                if (uTF8Line$default3 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 7:
                i2 = anonymousClass3.I$1;
                int i11 = anonymousClass3.I$0;
                str5 = (String) anonymousClass3.L$5;
                HeadersBuilder headersBuilder11 = (HeadersBuilder) anonymousClass3.L$4;
                httpProtocolVersion3 = (HttpProtocolVersion) anonymousClass3.L$3;
                httpStatusCode3 = (HttpStatusCode) anonymousClass3.L$2;
                String str16 = (String) anonymousClass3.L$1;
                byteReadChannel5 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                anonymousClass32 = anonymousClass3;
                i = i11;
                headersBuilder3 = headersBuilder11;
                str3 = str16;
                i4 = 1;
                Intrinsics.checkNotNull(obj4);
                headersBuilder3.append(str5, (String) obj4);
                i2 += i4;
                httpProtocolVersion2 = httpProtocolVersion3;
                httpStatusCode2 = httpStatusCode3;
                headersBuilder = headersBuilder3;
                byteReadChannel4 = byteReadChannel5;
                obj2 = null;
                if (i2 < i) {
                }
                return coroutine_suspended;
            case 8:
                HeadersBuilder headersBuilder12 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion12 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode12 = (HttpStatusCode) anonymousClass3.L$2;
                String str17 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel16 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                byteReadChannel6 = byteReadChannel16;
                str6 = str17;
                httpStatusCode4 = httpStatusCode12;
                httpProtocolVersion4 = httpProtocolVersion12;
                headersBuilder4 = headersBuilder12;
                GMTDate = DateJvmKt.GMTDate((Long) obj4);
                anonymousClass3.L$0 = byteReadChannel6;
                anonymousClass3.L$1 = str6;
                anonymousClass3.L$2 = httpStatusCode4;
                anonymousClass3.L$3 = httpProtocolVersion4;
                anonymousClass3.L$4 = headersBuilder4;
                anonymousClass3.L$5 = GMTDate;
                anonymousClass3.label = 9;
                obj4 = ByteReadChannelOperationsKt.readLong(byteReadChannel6, anonymousClass3);
                if (obj4 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 9:
                GMTDate = (GMTDate) anonymousClass3.L$5;
                headersBuilder4 = (HeadersBuilder) anonymousClass3.L$4;
                httpProtocolVersion4 = (HttpProtocolVersion) anonymousClass3.L$3;
                httpStatusCode4 = (HttpStatusCode) anonymousClass3.L$2;
                str6 = (String) anonymousClass3.L$1;
                byteReadChannel6 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                GMTDate GMTDate32 = DateJvmKt.GMTDate((Long) obj4);
                anonymousClass3.L$0 = byteReadChannel6;
                anonymousClass3.L$1 = str6;
                anonymousClass3.L$2 = httpStatusCode4;
                anonymousClass3.L$3 = httpProtocolVersion4;
                anonymousClass3.L$4 = headersBuilder4;
                anonymousClass3.L$5 = GMTDate;
                anonymousClass3.L$6 = GMTDate32;
                anonymousClass3.label = 10;
                obj3 = ByteReadChannelOperationsKt.readLong(byteReadChannel6, anonymousClass3);
                if (obj3 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 10:
                GMTDate gMTDate14 = (GMTDate) anonymousClass3.L$6;
                GMTDate gMTDate15 = (GMTDate) anonymousClass3.L$5;
                HeadersBuilder headersBuilder13 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion13 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode13 = (HttpStatusCode) anonymousClass3.L$2;
                String str18 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel17 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                byteReadChannel7 = byteReadChannel17;
                str7 = str18;
                httpStatusCode5 = httpStatusCode13;
                httpProtocolVersion5 = httpProtocolVersion13;
                headersBuilder5 = headersBuilder13;
                gMTDate2 = gMTDate15;
                gMTDate = gMTDate14;
                GMTDate2 = DateJvmKt.GMTDate((Long) obj4);
                anonymousClass3.L$0 = byteReadChannel7;
                anonymousClass3.L$1 = str7;
                anonymousClass3.L$2 = httpStatusCode5;
                anonymousClass3.L$3 = httpProtocolVersion5;
                anonymousClass3.L$4 = headersBuilder5;
                anonymousClass3.L$5 = gMTDate2;
                anonymousClass3.L$6 = gMTDate;
                anonymousClass3.L$7 = GMTDate2;
                anonymousClass3.label = 11;
                obj4 = ByteReadChannelOperationsKt.readInt(byteReadChannel7, anonymousClass3);
                break;
            case 11:
                GMTDate2 = (GMTDate) anonymousClass3.L$7;
                gMTDate = (GMTDate) anonymousClass3.L$6;
                gMTDate2 = (GMTDate) anonymousClass3.L$5;
                headersBuilder5 = (HeadersBuilder) anonymousClass3.L$4;
                httpProtocolVersion5 = (HttpProtocolVersion) anonymousClass3.L$3;
                httpStatusCode5 = (HttpStatusCode) anonymousClass3.L$2;
                str7 = (String) anonymousClass3.L$1;
                byteReadChannel7 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                iIntValue2 = ((Number) obj4).intValue();
                mapCreateMapBuilder = MapsKt.createMapBuilder();
                byteReadChannel8 = byteReadChannel7;
                map = mapCreateMapBuilder;
                str8 = str7;
                httpStatusCode6 = httpStatusCode5;
                httpProtocolVersion6 = httpProtocolVersion5;
                headersBuilder6 = headersBuilder5;
                gMTDate3 = gMTDate2;
                gMTDate4 = gMTDate;
                i5 = 0;
                if (i5 < iIntValue2) {
                    anonymousClass3.L$0 = byteReadChannel8;
                    anonymousClass3.L$1 = str8;
                    anonymousClass3.L$2 = httpStatusCode6;
                    anonymousClass3.L$3 = httpProtocolVersion6;
                    anonymousClass3.L$4 = headersBuilder6;
                    anonymousClass3.L$5 = gMTDate3;
                    anonymousClass3.L$6 = gMTDate4;
                    anonymousClass3.L$7 = GMTDate2;
                    anonymousClass3.L$8 = mapCreateMapBuilder;
                    anonymousClass3.L$9 = map;
                    anonymousClass3.L$10 = null;
                    anonymousClass3.I$0 = iIntValue2;
                    anonymousClass3.I$1 = i5;
                    int i12 = iIntValue2;
                    anonymousClass3.label = 12;
                    int i13 = i5;
                    uTF8Line$default4 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel8, 0, anonymousClass3, 1, null);
                    if (uTF8Line$default4 != coroutine_suspended) {
                        i6 = i12;
                        headersBuilder7 = headersBuilder6;
                        httpStatusCode7 = httpStatusCode6;
                        map3 = map;
                        i7 = i13;
                        gMTDate5 = gMTDate3;
                        str9 = str8;
                        map2 = mapCreateMapBuilder;
                        gMTDate6 = GMTDate2;
                        byteReadChannel9 = byteReadChannel8;
                        gMTDate7 = gMTDate4;
                        httpProtocolVersion7 = httpProtocolVersion6;
                        Intrinsics.checkNotNull(uTF8Line$default4);
                        str10 = (String) uTF8Line$default4;
                        anonymousClass3.L$0 = byteReadChannel9;
                        anonymousClass3.L$1 = str9;
                        anonymousClass3.L$2 = httpStatusCode7;
                        anonymousClass3.L$3 = httpProtocolVersion7;
                        anonymousClass3.L$4 = headersBuilder7;
                        anonymousClass3.L$5 = gMTDate5;
                        anonymousClass3.L$6 = gMTDate7;
                        anonymousClass3.L$7 = gMTDate6;
                        anonymousClass3.L$8 = map2;
                        anonymousClass3.L$9 = map3;
                        anonymousClass3.L$10 = str10;
                        anonymousClass3.I$0 = i6;
                        anonymousClass3.I$1 = i7;
                        anonymousClass3.label = 13;
                        int i14 = i7;
                        i8 = i6;
                        HttpProtocolVersion httpProtocolVersion14 = httpProtocolVersion7;
                        uTF8Line$default5 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel9, 0, anonymousClass3, 1, null);
                        if (uTF8Line$default5 != coroutine_suspended) {
                            HeadersBuilder headersBuilder14 = headersBuilder7;
                            byteReadChannel10 = byteReadChannel9;
                            i9 = i14;
                            map4 = map3;
                            httpStatusCode6 = httpStatusCode7;
                            headersBuilder6 = headersBuilder14;
                            Map map8 = map2;
                            str8 = str9;
                            gMTDate3 = gMTDate5;
                            map5 = map8;
                            httpProtocolVersion8 = httpProtocolVersion14;
                            Intrinsics.checkNotNull(uTF8Line$default5);
                            map4.put(str10, (String) uTF8Line$default5);
                            i5 = i9 + 1;
                            httpProtocolVersion6 = httpProtocolVersion8;
                            GMTDate2 = gMTDate6;
                            gMTDate4 = gMTDate7;
                            mapCreateMapBuilder = map5;
                            byteReadChannel8 = byteReadChannel10;
                            map = map4;
                            iIntValue2 = i8;
                            if (i5 < iIntValue2) {
                                Map mapBuild = MapsKt.build(mapCreateMapBuilder);
                                anonymousClass3.L$0 = byteReadChannel8;
                                anonymousClass3.L$1 = str8;
                                anonymousClass3.L$2 = httpStatusCode6;
                                anonymousClass3.L$3 = httpProtocolVersion6;
                                anonymousClass3.L$4 = headersBuilder6;
                                anonymousClass3.L$5 = gMTDate3;
                                anonymousClass3.L$6 = gMTDate4;
                                anonymousClass3.L$7 = GMTDate2;
                                anonymousClass3.L$8 = mapBuild;
                                anonymousClass3.L$9 = null;
                                anonymousClass3.L$10 = null;
                                anonymousClass3.label = 14;
                                Object obj6 = ByteReadChannelOperationsKt.readInt(byteReadChannel8, anonymousClass3);
                                if (obj6 != coroutine_suspended) {
                                    gMTDate8 = GMTDate2;
                                    map6 = mapBuild;
                                    obj4 = obj6;
                                    gMTDate9 = gMTDate4;
                                    byteReadChannel11 = byteReadChannel8;
                                    headersBuilder8 = headersBuilder6;
                                    httpProtocolVersion9 = httpProtocolVersion6;
                                    httpStatusCode8 = httpStatusCode6;
                                    anonymousClass33 = anonymousClass3;
                                    gMTDate10 = gMTDate3;
                                    str11 = str8;
                                    bArr = new byte[((Number) obj4).intValue()];
                                    anonymousClass33.L$0 = str11;
                                    anonymousClass33.L$1 = httpStatusCode8;
                                    anonymousClass33.L$2 = httpProtocolVersion9;
                                    anonymousClass33.L$3 = headersBuilder8;
                                    anonymousClass33.L$4 = gMTDate10;
                                    anonymousClass33.L$5 = gMTDate9;
                                    anonymousClass33.L$6 = gMTDate8;
                                    anonymousClass33.L$7 = map6;
                                    anonymousClass33.L$8 = bArr;
                                    anonymousClass33.label = 15;
                                    HttpStatusCode httpStatusCode14 = httpStatusCode8;
                                    if (ByteReadChannelOperationsKt.readFully$default(byteReadChannel11, bArr, 0, 0, anonymousClass33, 6, null) != coroutine_suspended) {
                                        map7 = map6;
                                        httpStatusCode9 = httpStatusCode14;
                                        gMTDate11 = gMTDate8;
                                        bArr2 = bArr;
                                        gMTDate12 = gMTDate9;
                                        gMTDate13 = gMTDate10;
                                        headersBuilder9 = headersBuilder8;
                                        httpProtocolVersion10 = httpProtocolVersion9;
                                        return new CachedResponseData(URLUtilsKt.Url(str11), httpStatusCode9, gMTDate13, gMTDate12, httpProtocolVersion10, gMTDate11, headersBuilder9.build(), map7, bArr2);
                                    }
                                }
                            }
                        }
                    }
                }
                return coroutine_suspended;
            case 12:
                int i15 = anonymousClass3.I$1;
                int i16 = anonymousClass3.I$0;
                Map map9 = (Map) anonymousClass3.L$9;
                Map map10 = (Map) anonymousClass3.L$8;
                GMTDate gMTDate16 = (GMTDate) anonymousClass3.L$7;
                GMTDate gMTDate17 = (GMTDate) anonymousClass3.L$6;
                GMTDate gMTDate18 = (GMTDate) anonymousClass3.L$5;
                HeadersBuilder headersBuilder15 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion15 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode15 = (HttpStatusCode) anonymousClass3.L$2;
                String str19 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel18 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                i6 = i16;
                uTF8Line$default4 = obj4;
                i7 = i15;
                byteReadChannel9 = byteReadChannel18;
                headersBuilder7 = headersBuilder15;
                map2 = map10;
                str9 = str19;
                gMTDate5 = gMTDate18;
                map3 = map9;
                httpProtocolVersion7 = httpProtocolVersion15;
                gMTDate6 = gMTDate16;
                httpStatusCode7 = httpStatusCode15;
                gMTDate7 = gMTDate17;
                Intrinsics.checkNotNull(uTF8Line$default4);
                str10 = (String) uTF8Line$default4;
                anonymousClass3.L$0 = byteReadChannel9;
                anonymousClass3.L$1 = str9;
                anonymousClass3.L$2 = httpStatusCode7;
                anonymousClass3.L$3 = httpProtocolVersion7;
                anonymousClass3.L$4 = headersBuilder7;
                anonymousClass3.L$5 = gMTDate5;
                anonymousClass3.L$6 = gMTDate7;
                anonymousClass3.L$7 = gMTDate6;
                anonymousClass3.L$8 = map2;
                anonymousClass3.L$9 = map3;
                anonymousClass3.L$10 = str10;
                anonymousClass3.I$0 = i6;
                anonymousClass3.I$1 = i7;
                anonymousClass3.label = 13;
                int i142 = i7;
                i8 = i6;
                HttpProtocolVersion httpProtocolVersion142 = httpProtocolVersion7;
                uTF8Line$default5 = ByteReadChannelOperationsKt.readUTF8Line$default(byteReadChannel9, 0, anonymousClass3, 1, null);
                if (uTF8Line$default5 != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 13:
                int i17 = anonymousClass3.I$1;
                int i18 = anonymousClass3.I$0;
                str10 = (String) anonymousClass3.L$10;
                Map map11 = (Map) anonymousClass3.L$9;
                Map map12 = (Map) anonymousClass3.L$8;
                gMTDate6 = (GMTDate) anonymousClass3.L$7;
                gMTDate7 = (GMTDate) anonymousClass3.L$6;
                GMTDate gMTDate19 = (GMTDate) anonymousClass3.L$5;
                HeadersBuilder headersBuilder16 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion16 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode16 = (HttpStatusCode) anonymousClass3.L$2;
                String str20 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel19 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                str8 = str20;
                gMTDate3 = gMTDate19;
                map5 = map12;
                i8 = i18;
                httpProtocolVersion8 = httpProtocolVersion16;
                uTF8Line$default5 = obj4;
                map4 = map11;
                httpStatusCode6 = httpStatusCode16;
                headersBuilder6 = headersBuilder16;
                byteReadChannel10 = byteReadChannel19;
                i9 = i17;
                Intrinsics.checkNotNull(uTF8Line$default5);
                map4.put(str10, (String) uTF8Line$default5);
                i5 = i9 + 1;
                httpProtocolVersion6 = httpProtocolVersion8;
                GMTDate2 = gMTDate6;
                gMTDate4 = gMTDate7;
                mapCreateMapBuilder = map5;
                byteReadChannel8 = byteReadChannel10;
                map = map4;
                iIntValue2 = i8;
                if (i5 < iIntValue2) {
                }
                return coroutine_suspended;
            case 14:
                map6 = (Map) anonymousClass3.L$8;
                GMTDate gMTDate20 = (GMTDate) anonymousClass3.L$7;
                GMTDate gMTDate21 = (GMTDate) anonymousClass3.L$6;
                GMTDate gMTDate22 = (GMTDate) anonymousClass3.L$5;
                HeadersBuilder headersBuilder17 = (HeadersBuilder) anonymousClass3.L$4;
                HttpProtocolVersion httpProtocolVersion17 = (HttpProtocolVersion) anonymousClass3.L$3;
                HttpStatusCode httpStatusCode17 = (HttpStatusCode) anonymousClass3.L$2;
                str8 = (String) anonymousClass3.L$1;
                ByteReadChannel byteReadChannel20 = (ByteReadChannel) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                gMTDate9 = gMTDate21;
                byteReadChannel11 = byteReadChannel20;
                gMTDate8 = gMTDate20;
                gMTDate10 = gMTDate22;
                headersBuilder8 = headersBuilder17;
                httpProtocolVersion9 = httpProtocolVersion17;
                httpStatusCode8 = httpStatusCode17;
                anonymousClass33 = anonymousClass3;
                str11 = str8;
                bArr = new byte[((Number) obj4).intValue()];
                anonymousClass33.L$0 = str11;
                anonymousClass33.L$1 = httpStatusCode8;
                anonymousClass33.L$2 = httpProtocolVersion9;
                anonymousClass33.L$3 = headersBuilder8;
                anonymousClass33.L$4 = gMTDate10;
                anonymousClass33.L$5 = gMTDate9;
                anonymousClass33.L$6 = gMTDate8;
                anonymousClass33.L$7 = map6;
                anonymousClass33.L$8 = bArr;
                anonymousClass33.label = 15;
                HttpStatusCode httpStatusCode142 = httpStatusCode8;
                if (ByteReadChannelOperationsKt.readFully$default(byteReadChannel11, bArr, 0, 0, anonymousClass33, 6, null) != coroutine_suspended) {
                }
                return coroutine_suspended;
            case 15:
                byte[] bArr3 = (byte[]) anonymousClass3.L$8;
                Map map13 = (Map) anonymousClass3.L$7;
                GMTDate gMTDate23 = (GMTDate) anonymousClass3.L$6;
                GMTDate gMTDate24 = (GMTDate) anonymousClass3.L$5;
                GMTDate gMTDate25 = (GMTDate) anonymousClass3.L$4;
                headersBuilder9 = (HeadersBuilder) anonymousClass3.L$3;
                HttpProtocolVersion httpProtocolVersion18 = (HttpProtocolVersion) anonymousClass3.L$2;
                HttpStatusCode httpStatusCode18 = (HttpStatusCode) anonymousClass3.L$1;
                str11 = (String) anonymousClass3.L$0;
                ResultKt.throwOnFailure(obj4);
                bArr2 = bArr3;
                map7 = map13;
                gMTDate11 = gMTDate23;
                gMTDate12 = gMTDate24;
                gMTDate13 = gMTDate25;
                httpProtocolVersion10 = httpProtocolVersion18;
                httpStatusCode9 = httpStatusCode18;
                return new CachedResponseData(URLUtilsKt.Url(str11), httpStatusCode9, gMTDate13, gMTDate12, httpProtocolVersion10, gMTDate11, headersBuilder9.build(), map7, bArr2);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
