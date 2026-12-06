package com.inmobi.media;

import android.content.Context;
import android.webkit.MimeTypeMap;
import com.inmobi.media.core.config.models.AdConfig;
import io.ktor.http.ContentDisposition;
import io.ktor.sse.ServerSentEventKt;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;

/* JADX INFO: loaded from: classes13.dex */
public final class xq {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final xq f6826a = new xq();
    public static final C4751pc b = new C4751pc();
    public static final C4793qq c;

    static {
        Context context = AbstractC4674mk.f6581a;
        c = context != null ? new C4793qq(context, a()) : null;
    }

    public static AdConfig.WebAssetCacheConfig a() {
        J4 j4 = AbstractC5020z4.f6856a;
        Intrinsics.checkNotNullParameter(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC5020z4.f6856a.a(AdConfig.class)).getWebAssetCache();
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0214, code lost:
    
        if (r6 != r10) goto L167;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e8 A[Catch: Exception -> 0x0245, TimeoutCancellationException -> 0x0250, PHI: r0 r1 r2 r3 r4 r12 r18 r19 r20 r21 r22
      0x01e8: PHI (r0v24 java.lang.Object) = (r0v23 java.lang.Object), (r0v68 java.lang.Object) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r1v4 java.lang.String) = (r1v29 java.lang.String), (r1v23 java.lang.String) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r2v2 com.inmobi.media.Y9) = (r2v21 com.inmobi.media.Y9), (r2v16 com.inmobi.media.Y9) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r3v15 java.lang.String) = (r3v14 java.lang.String), (r3v37 java.lang.String) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r4v12 java.util.Map) = (r4v11 java.util.Map), (r4v27 java.util.Map) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r12v3 long) = (r12v2 long), (r12v13 long) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r18v2 java.lang.Object) = (r18v1 java.lang.Object), (r18v7 java.lang.Object) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r19v2 java.lang.String) = (r19v1 java.lang.String), (r19v7 java.lang.String) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r20v2 java.lang.Object) = (r20v1 java.lang.Object), (r20v7 java.lang.Object) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r21v2 java.lang.String) = (r21v1 java.lang.String), (r21v5 java.lang.String) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE]
      0x01e8: PHI (r22v5 java.lang.Object) = (r22v4 java.lang.Object), (r22v10 java.lang.Object) binds: [B:71:0x01e5, B:26:0x0094] A[DONT_GENERATE, DONT_INLINE], TryCatch #11 {TimeoutCancellationException -> 0x0250, blocks: (B:85:0x0231, B:86:0x023e, B:73:0x01e8, B:75:0x01ec, B:76:0x01ff, B:70:0x01b1), top: B:159:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01ec A[Catch: Exception -> 0x0245, TimeoutCancellationException -> 0x0250, TryCatch #11 {TimeoutCancellationException -> 0x0250, blocks: (B:85:0x0231, B:86:0x023e, B:73:0x01e8, B:75:0x01ec, B:76:0x01ff, B:70:0x01b1), top: B:159:0x01b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v26, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v28 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v34 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v36 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v38 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r8v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, Y9 y9, ContinuationImpl continuationImpl) throws Throwable {
        uq uqVar;
        Object obj;
        String str2;
        Object obj2;
        long jCurrentTimeMillis;
        String str3;
        ?? r7;
        Object obj3;
        Object obj4;
        Map map;
        Object obj5;
        String mimeTypeFromExtension;
        Object objA;
        String str4;
        Object objWithTimeout;
        Y9 y92;
        String str5;
        Of of;
        ?? r8;
        ?? r72;
        long j;
        Map map2;
        Y9 y93;
        long j2;
        Map map3;
        String str6 = str;
        Y9 y94 = y9;
        Object objA2 = "onFailedResponse: ";
        if (continuationImpl instanceof uq) {
            uq uqVar2 = (uq) continuationImpl;
            int i = uqVar2.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                uqVar2.i = i - Integer.MIN_VALUE;
                uqVar = uqVar2;
            } else {
                uqVar = new uq(this, continuationImpl);
            }
        }
        Object obj6 = uqVar.g;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = uqVar.i;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj6);
            C4793qq c4793qq = c;
            if (c4793qq == null || c4793qq.f6669a == null) {
                if (y94 == null) {
                    return null;
                }
                ((Z9) y94).b("WebResourceHandler", "WebAsset Cache Helper was not Initialized. " + c4793qq + " for URL: " + str6);
                return null;
            }
            obj = "errorCode";
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("url", str6);
            str2 = "ResourceCacheMiss";
            obj2 = "latency";
            jCurrentTimeMillis = System.currentTimeMillis();
            str3 = "onFailedResponse: ";
            try {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str6);
                if (AbstractC4487g4.a(fileExtensionFromUrl)) {
                    obj5 = "networkType";
                    try {
                        mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl);
                    } catch (TimeoutCancellationException e) {
                        e = e;
                        obj3 = obj;
                        obj4 = str2;
                        objA2 = obj2;
                        r7 = obj5;
                        map = linkedHashMap;
                        map.put(obj3, Boxing.boxShort((short) 2193));
                        r72 = r7;
                        r8 = obj4;
                        if (y94 != null) {
                        }
                        map.put(r72, Y5.o());
                        map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                        C4589jm c4589jm = C4589jm.f6516a;
                        C4589jm.b(r8, map, EnumC4704nm.f6602a);
                        return null;
                    } catch (Exception e2) {
                        e = e2;
                        obj3 = obj;
                        obj4 = str2;
                        objA2 = obj2;
                        r7 = obj5;
                        map = linkedHashMap;
                        map.put(obj3, Boxing.boxShort((short) 2195));
                        r72 = r7;
                        r8 = obj4;
                        if (y94 != null) {
                        }
                        map.put(r72, Y5.o());
                        map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                        C4589jm c4589jm2 = C4589jm.f6516a;
                        C4589jm.b(r8, map, EnumC4704nm.f6602a);
                        return null;
                    }
                } else {
                    obj5 = "networkType";
                    mimeTypeFromExtension = null;
                }
                if (mimeTypeFromExtension == null || mimeTypeFromExtension.length() == 0) {
                    mimeTypeFromExtension = "text/html";
                }
                if (y94 != null) {
                    ((Z9) y94).a("WebResourceHandler", "mimeType is " + mimeTypeFromExtension + " for " + str6);
                }
                InputStream inputStreamA = c4793qq.a(str6, y94);
                if (inputStreamA != null) {
                    if (y94 != null) {
                        ((Z9) y94).a("WebResourceHandler", "Found in cache: " + str6);
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.put("url", str6);
                    C4589jm c4589jm3 = C4589jm.f6516a;
                    C4589jm.b("ResourceCacheHit", linkedHashMap2, EnumC4704nm.f6602a);
                    return AbstractC4487g4.a(inputStreamA, mimeTypeFromExtension);
                }
                C4751pc c4751pc = b;
                vq vqVar = new vq(str6, y94, null);
                uqVar.f6759a = str6;
                uqVar.b = y94;
                uqVar.c = linkedHashMap;
                uqVar.d = mimeTypeFromExtension;
                uqVar.f = jCurrentTimeMillis;
                uqVar.i = 1;
                objA = c4751pc.a(str6, vqVar, uqVar);
                if (objA != coroutine_suspended) {
                    str4 = mimeTypeFromExtension;
                    map = linkedHashMap;
                    str6 = str6;
                    y94 = y94;
                    long jMax = ((long) Math.max(1, a().getMaxRetries())) * ((long) a().getTimeout());
                    wq wqVar = new wq(y94, str6, (Deferred) objA, null);
                    uqVar.f6759a = str6;
                    uqVar.b = y94;
                    uqVar.c = map;
                    uqVar.d = str4;
                    uqVar.f = jCurrentTimeMillis;
                    uqVar.i = 2;
                    objWithTimeout = TimeoutKt.withTimeout(jMax, wqVar, uqVar);
                    str5 = str6;
                    y92 = y94;
                    if (objWithTimeout == coroutine_suspended) {
                    }
                }
                return coroutine_suspended;
            } catch (TimeoutCancellationException e3) {
                e = e3;
                r7 = "networkType";
                obj3 = obj;
                obj4 = str2;
                objA2 = obj2;
            } catch (Exception e4) {
                e = e4;
                r7 = "networkType";
                obj3 = obj;
                obj4 = str2;
                objA2 = obj2;
            }
        } else {
            if (i2 == 1) {
                long j3 = uqVar.f;
                str4 = uqVar.d;
                map = uqVar.c;
                Y9 y95 = uqVar.b;
                String str7 = uqVar.f6759a;
                try {
                    ResultKt.throwOnFailure(obj6);
                    str3 = "onFailedResponse: ";
                    y94 = y95;
                    str2 = "ResourceCacheMiss";
                    obj2 = "latency";
                    obj5 = "networkType";
                    obj = "errorCode";
                    objA = obj6;
                    jCurrentTimeMillis = j3;
                    str6 = str7;
                    try {
                        try {
                            long jMax2 = ((long) Math.max(1, a().getMaxRetries())) * ((long) a().getTimeout());
                            wq wqVar2 = new wq(y94, str6, (Deferred) objA, null);
                            uqVar.f6759a = str6;
                            uqVar.b = y94;
                            uqVar.c = map;
                            uqVar.d = str4;
                            uqVar.f = jCurrentTimeMillis;
                            uqVar.i = 2;
                            objWithTimeout = TimeoutKt.withTimeout(jMax2, wqVar2, uqVar);
                            str5 = str6;
                            y92 = y94;
                            if (objWithTimeout == coroutine_suspended) {
                                of = (Of) objWithTimeout;
                                if (y92 != null) {
                                }
                                C4751pc c4751pc2 = b;
                                uqVar.f6759a = str5;
                                uqVar.b = y92;
                                uqVar.c = map;
                                uqVar.d = str4;
                                uqVar.e = of;
                                uqVar.f = jCurrentTimeMillis;
                                r7 = 3;
                                uqVar.i = 3;
                                objA2 = c4751pc2.a(str5, uqVar);
                                str6 = str5;
                                y94 = y92;
                                obj4 = uqVar;
                            }
                            return coroutine_suspended;
                        } catch (TimeoutCancellationException e5) {
                            e = e5;
                            obj3 = obj;
                            obj4 = str2;
                            objA2 = obj2;
                            r7 = obj5;
                            map.put(obj3, Boxing.boxShort((short) 2193));
                            r72 = r7;
                            r8 = obj4;
                            if (y94 != null) {
                            }
                            map.put(r72, Y5.o());
                            map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                            C4589jm c4589jm22 = C4589jm.f6516a;
                            C4589jm.b(r8, map, EnumC4704nm.f6602a);
                            return null;
                        }
                    } catch (Exception e6) {
                        e = e6;
                        obj3 = obj;
                        obj4 = str2;
                        objA2 = obj2;
                        r7 = obj5;
                        map.put(obj3, Boxing.boxShort((short) 2195));
                        r72 = r7;
                        r8 = obj4;
                        if (y94 != null) {
                        }
                        map.put(r72, Y5.o());
                        map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                        C4589jm c4589jm222 = C4589jm.f6516a;
                        C4589jm.b(r8, map, EnumC4704nm.f6602a);
                        return null;
                    }
                } catch (TimeoutCancellationException e7) {
                    e = e7;
                    j2 = j3;
                    map3 = map;
                    y93 = y95;
                    str6 = str7;
                    obj4 = "ResourceCacheMiss";
                    objA2 = "latency";
                    r7 = "networkType";
                    jCurrentTimeMillis = j2;
                    y94 = y93;
                    map = map3;
                    obj3 = "errorCode";
                    map.put(obj3, Boxing.boxShort((short) 2193));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm2222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                } catch (Exception e8) {
                    e = e8;
                    j = j3;
                    map2 = map;
                    y93 = y95;
                    obj4 = "ResourceCacheMiss";
                    objA2 = "latency";
                    r7 = "networkType";
                    jCurrentTimeMillis = j;
                    y94 = y93;
                    map = map2;
                    obj3 = "errorCode";
                    map.put(obj3, Boxing.boxShort((short) 2195));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm22222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                }
            }
            if (i2 == 2) {
                j = uqVar.f;
                String str8 = uqVar.d;
                map2 = uqVar.c;
                y93 = uqVar.b;
                String str9 = uqVar.f6759a;
                try {
                    ResultKt.throwOnFailure(obj6);
                    str3 = "onFailedResponse: ";
                    str2 = "ResourceCacheMiss";
                    obj2 = "latency";
                    obj5 = "networkType";
                    obj = "errorCode";
                    jCurrentTimeMillis = j;
                    y92 = y93;
                    str5 = str9;
                    map = map2;
                    str4 = str8;
                    objWithTimeout = obj6;
                    of = (Of) objWithTimeout;
                    if (y92 != null) {
                        ((Z9) y92).c("WebResourceHandler", "Response received for url: " + str5);
                    }
                    C4751pc c4751pc22 = b;
                    uqVar.f6759a = str5;
                    uqVar.b = y92;
                    uqVar.c = map;
                    uqVar.d = str4;
                    uqVar.e = of;
                    uqVar.f = jCurrentTimeMillis;
                    r7 = 3;
                    uqVar.i = 3;
                    objA2 = c4751pc22.a(str5, uqVar);
                    str6 = str5;
                    y94 = y92;
                    obj4 = uqVar;
                } catch (TimeoutCancellationException e9) {
                    e = e9;
                    map3 = map2;
                    j2 = j;
                    str6 = str9;
                    obj4 = "ResourceCacheMiss";
                    objA2 = "latency";
                    r7 = "networkType";
                    jCurrentTimeMillis = j2;
                    y94 = y93;
                    map = map3;
                    obj3 = "errorCode";
                    map.put(obj3, Boxing.boxShort((short) 2193));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm222222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                } catch (Exception e10) {
                    e = e10;
                    obj4 = "ResourceCacheMiss";
                    objA2 = "latency";
                    r7 = "networkType";
                    jCurrentTimeMillis = j;
                    y94 = y93;
                    map = map2;
                    obj3 = "errorCode";
                    map.put(obj3, Boxing.boxShort((short) 2195));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm2222222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j4 = uqVar.f;
                of = uqVar.e;
                str4 = uqVar.d;
                map = uqVar.c;
                Y9 y96 = uqVar.b;
                String str10 = uqVar.f6759a;
                try {
                    ResultKt.throwOnFailure(obj6);
                    str3 = "onFailedResponse: ";
                    str2 = "ResourceCacheMiss";
                    obj2 = "latency";
                    obj5 = "networkType";
                    obj = "errorCode";
                    jCurrentTimeMillis = j4;
                    y94 = y96;
                    str6 = str10;
                    r7 = y96;
                    obj4 = str10;
                    try {
                        if (of != null) {
                            try {
                                try {
                                    if (AbstractC4846sn.a(of) && of.d().string(Charsets.UTF_8).length() > 0) {
                                        if (y94 != null) {
                                            ((Z9) y94).c("WebResourceHandler", "onSuccessfulResponse: " + str6);
                                        }
                                        try {
                                            objA2 = obj2;
                                            try {
                                                try {
                                                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                                                    try {
                                                        map.put(ContentDisposition.Parameters.Size, Boxing.boxLong(((long) of.b().c) / 1024));
                                                        r7 = obj5;
                                                    } catch (Exception e11) {
                                                        e = e11;
                                                        obj4 = str2;
                                                        r7 = obj5;
                                                        obj3 = obj;
                                                        map.put(obj3, Boxing.boxShort((short) 2195));
                                                        r72 = r7;
                                                        r8 = obj4;
                                                        if (y94 != null) {
                                                            ((Z9) y94).a("WebResourceHandler", "Unhandled exception occurred: " + e.getMessage(), e);
                                                            r72 = r7;
                                                            r8 = obj4;
                                                        }
                                                        map.put(r72, Y5.o());
                                                        map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                                                        C4589jm c4589jm22222222 = C4589jm.f6516a;
                                                        C4589jm.b(r8, map, EnumC4704nm.f6602a);
                                                        return null;
                                                    }
                                                } catch (TimeoutCancellationException e12) {
                                                    e = e12;
                                                    obj4 = str2;
                                                    r7 = obj5;
                                                    obj3 = obj;
                                                    map.put(obj3, Boxing.boxShort((short) 2193));
                                                    r72 = r7;
                                                    r8 = obj4;
                                                    if (y94 != null) {
                                                        ((Z9) y94).a("WebResourceHandler", "Timeout occurred for url: " + str6, e);
                                                        r72 = r7;
                                                        r8 = obj4;
                                                    }
                                                    map.put(r72, Y5.o());
                                                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                                                    C4589jm c4589jm222222222 = C4589jm.f6516a;
                                                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                                                    return null;
                                                }
                                            } catch (Exception e13) {
                                                e = e13;
                                                obj4 = str2;
                                            }
                                        } catch (Exception e14) {
                                            e = e14;
                                            obj4 = str2;
                                            objA2 = obj2;
                                        }
                                        try {
                                            map.put(r7, Y5.o());
                                            C4589jm c4589jm4 = C4589jm.f6516a;
                                            C4589jm.b(str2, map, EnumC4704nm.f6602a);
                                            IntRange intRange = Tf.f6187a;
                                            Intrinsics.checkNotNullParameter(of, "<this>");
                                            return AbstractC4487g4.a(new ByteArrayInputStream(of.d().toByteArray()), str4);
                                        } catch (TimeoutCancellationException e15) {
                                            e = e15;
                                            obj4 = str2;
                                            obj3 = obj;
                                            map.put(obj3, Boxing.boxShort((short) 2193));
                                            r72 = r7;
                                            r8 = obj4;
                                            if (y94 != null) {
                                            }
                                            map.put(r72, Y5.o());
                                            map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                                            C4589jm c4589jm2222222222 = C4589jm.f6516a;
                                            C4589jm.b(r8, map, EnumC4704nm.f6602a);
                                            return null;
                                        } catch (Exception e16) {
                                            e = e16;
                                            obj4 = str2;
                                            obj3 = obj;
                                            map.put(obj3, Boxing.boxShort((short) 2195));
                                            r72 = r7;
                                            r8 = obj4;
                                            if (y94 != null) {
                                            }
                                            map.put(r72, Y5.o());
                                            map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                                            C4589jm c4589jm22222222222 = C4589jm.f6516a;
                                            C4589jm.b(r8, map, EnumC4704nm.f6602a);
                                            return null;
                                        }
                                    }
                                } catch (Exception e17) {
                                    e = e17;
                                    obj4 = str2;
                                    objA2 = obj2;
                                }
                            } catch (TimeoutCancellationException e18) {
                                e = e18;
                                obj4 = str2;
                                objA2 = obj2;
                            }
                        }
                        obj4 = str2;
                        objA2 = obj2;
                        r7 = obj5;
                        if (y94 != null) {
                            ((Z9) y94).b("WebResourceHandler", str3 + str6 + ServerSentEventKt.SPACE + of);
                        }
                        obj3 = obj;
                    } catch (TimeoutCancellationException e19) {
                        e = e19;
                    } catch (Exception e20) {
                        e = e20;
                    }
                    try {
                        map.put(obj3, Boxing.boxShort((short) 2194));
                        r72 = r7;
                        r8 = obj4;
                    } catch (TimeoutCancellationException e21) {
                        e = e21;
                        map.put(obj3, Boxing.boxShort((short) 2193));
                        r72 = r7;
                        r8 = obj4;
                        if (y94 != null) {
                        }
                    } catch (Exception e22) {
                        e = e22;
                        map.put(obj3, Boxing.boxShort((short) 2195));
                        r72 = r7;
                        r8 = obj4;
                        if (y94 != null) {
                        }
                    }
                } catch (TimeoutCancellationException e23) {
                    e = e23;
                    objA2 = "latency";
                    obj3 = "errorCode";
                    y94 = y96;
                    str6 = str10;
                    obj4 = "ResourceCacheMiss";
                    r7 = "networkType";
                    jCurrentTimeMillis = j4;
                    map.put(obj3, Boxing.boxShort((short) 2193));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm222222222222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                } catch (Exception e24) {
                    e = e24;
                    obj4 = "ResourceCacheMiss";
                    objA2 = "latency";
                    obj3 = "errorCode";
                    jCurrentTimeMillis = j4;
                    y94 = y96;
                    r7 = "networkType";
                    map.put(obj3, Boxing.boxShort((short) 2195));
                    r72 = r7;
                    r8 = obj4;
                    if (y94 != null) {
                    }
                    map.put(r72, Y5.o());
                    map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
                    C4589jm c4589jm2222222222222 = C4589jm.f6516a;
                    C4589jm.b(r8, map, EnumC4704nm.f6602a);
                    return null;
                }
            }
        }
        map.put(r72, Y5.o());
        map.put(objA2, Boxing.boxLong(System.currentTimeMillis() - jCurrentTimeMillis));
        C4589jm c4589jm22222222222222 = C4589jm.f6516a;
        C4589jm.b(r8, map, EnumC4704nm.f6602a);
        return null;
    }

    public static Deferred a(String str, Y9 y9) {
        if (y9 != null) {
            ((Z9) y9).c("WebResourceHandler", "downloadResourceFile(): " + str);
        }
        return ((C4493ga) If.d.getValue()).a(new Kf(str, null, new Cm(a().getTimeout(), a().getTimeout(), a().getTimeout()), null, new C4391ck(500L, a().getMaxRetries()), false, 42));
    }
}
