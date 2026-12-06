package com.inmobi.media;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import okhttp3.Dispatcher;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes13.dex */
public final class Y4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Interceptor[] f6283a;
    public final OkHttpClient b;
    public final long c;

    public Y4(Interceptor[] interceptorArr, Interceptor[] interceptorArr2, Dispatcher dispatcher, Cm timeoutConfig) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(timeoutConfig, "timeoutConfig");
        this.f6283a = interceptorArr2;
        this.c = timeoutConfig.c;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        if (interceptorArr != null) {
            for (Interceptor interceptor : interceptorArr) {
                builder.addInterceptor(interceptor);
            }
        }
        Interceptor[] interceptorArr3 = this.f6283a;
        if (interceptorArr3 != null) {
            for (Interceptor interceptor2 : interceptorArr3) {
                builder.addNetworkInterceptor(interceptor2);
            }
        }
        builder.addInterceptor(new C4362bk());
        builder.addNetworkInterceptor(new Xc());
        builder.protocols(CollectionsKt.mutableListOf(Protocol.HTTP_2, Protocol.HTTP_1_1));
        builder.retryOnConnectionFailure(false);
        builder.dispatcher(dispatcher);
        long j = timeoutConfig.f5810a;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit);
        builder.readTimeout(timeoutConfig.b, timeUnit);
        OkHttpClient okHttpClientBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(okHttpClientBuild, "build(...)");
        this.b = okHttpClientBuild;
    }

    public static Pair a(Nf nf) {
        RequestBody v4;
        Set setKeySet;
        HttpUrl httpUrl = HttpUrl.parse(nf.c());
        if (httpUrl == null) {
            String str = "Invalid URL: " + nf.c();
            return new Pair(null, new C6(nf.c(), B6.s));
        }
        Request.Builder builderUrl = new Request.Builder().url(httpUrl);
        Map mapA = nf.a();
        if (mapA != null) {
            for (Map.Entry entry : mapA.entrySet()) {
                builderUrl.addHeader((String) entry.getKey(), (String) entry.getValue());
            }
        }
        Map mapA2 = nf.a();
        if (mapA2 == null || (setKeySet = mapA2.keySet()) == null || setKeySet.isEmpty()) {
            builderUrl.addHeader("User-Agent", AbstractC4674mk.b());
        } else {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual((String) it.next(), "User-Agent")) {
                    break;
                }
            }
            builderUrl.addHeader("User-Agent", AbstractC4674mk.b());
        }
        C4391ck c4391ckB = nf.b();
        if (c4391ckB != null) {
            builderUrl.tag(c4391ckB);
        }
        if (nf instanceof Kf) {
            builderUrl.get();
        } else if (nf instanceof Mf) {
            try {
                Wj wj = ((Mf) nf).d;
                if (wj == null) {
                    v4 = RequestBody.create((MediaType) null, new byte[0]);
                    Intrinsics.checkNotNull(v4);
                } else {
                    v4 = new V4(wj);
                }
                builderUrl.post(v4);
            } catch (FileNotFoundException e) {
                String str2 = "File not found. " + e.getStackTrace();
                return new Pair(builderUrl.build(), new C6(((Mf) nf).f6031a, B6.m));
            } catch (IOException e2) {
                String str3 = "IO Exception " + e2.getStackTrace();
                return new Pair(builderUrl.build(), new C6(((Mf) nf).f6031a, B6.e));
            } catch (Exception e3) {
                String str4 = "Exception " + e3.getStackTrace();
                return new Pair(builderUrl.build(), new C6(((Mf) nf).f6031a, B6.d));
            }
        } else {
            if (!(nf instanceof Lf)) {
                throw new NoWhenBranchMatchedException();
            }
            builderUrl.head();
        }
        return new Pair(builderUrl.build(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ab A[Catch: all -> 0x0135, Exception -> 0x0137, IOException -> 0x0139, NoSuchElementException -> 0x013b, SocketTimeoutException -> 0x013d, MalformedURLException -> 0x013f, CancellationException -> 0x0141, TimeoutCancellationException -> 0x0143, TryCatch #9 {MalformedURLException -> 0x013f, SocketTimeoutException -> 0x013d, IOException -> 0x0139, NoSuchElementException -> 0x013b, TimeoutCancellationException -> 0x0143, CancellationException -> 0x0141, Exception -> 0x0137, all -> 0x0135, blocks: (B:47:0x0095, B:49:0x009f, B:51:0x00a5, B:54:0x00ad, B:56:0x00bd, B:58:0x00c3, B:60:0x00c9, B:62:0x00cf, B:63:0x00d3, B:67:0x00ea, B:71:0x0104, B:72:0x0113, B:53:0x00ab), top: B:176:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd A[Catch: all -> 0x0135, Exception -> 0x0137, IOException -> 0x0139, NoSuchElementException -> 0x013b, SocketTimeoutException -> 0x013d, MalformedURLException -> 0x013f, CancellationException -> 0x0141, TimeoutCancellationException -> 0x0143, TryCatch #9 {MalformedURLException -> 0x013f, SocketTimeoutException -> 0x013d, IOException -> 0x0139, NoSuchElementException -> 0x013b, TimeoutCancellationException -> 0x0143, CancellationException -> 0x0141, Exception -> 0x0137, all -> 0x0135, blocks: (B:47:0x0095, B:49:0x009f, B:51:0x00a5, B:54:0x00ad, B:56:0x00bd, B:58:0x00c3, B:60:0x00c9, B:62:0x00cf, B:63:0x00d3, B:67:0x00ea, B:71:0x0104, B:72:0x0113, B:53:0x00ab), top: B:176:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0113 A[Catch: all -> 0x0135, Exception -> 0x0137, IOException -> 0x0139, NoSuchElementException -> 0x013b, SocketTimeoutException -> 0x013d, MalformedURLException -> 0x013f, CancellationException -> 0x0141, TimeoutCancellationException -> 0x0143, TRY_LEAVE, TryCatch #9 {MalformedURLException -> 0x013f, SocketTimeoutException -> 0x013d, IOException -> 0x0139, NoSuchElementException -> 0x013b, TimeoutCancellationException -> 0x0143, CancellationException -> 0x0141, Exception -> 0x0137, all -> 0x0135, blocks: (B:47:0x0095, B:49:0x009f, B:51:0x00a5, B:54:0x00ad, B:56:0x00bd, B:58:0x00c3, B:60:0x00c9, B:62:0x00cf, B:63:0x00d3, B:67:0x00ea, B:71:0x0104, B:72:0x0113, B:53:0x00ab), top: B:176:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(OkHttpClient okHttpClient, Request request, String str, ContinuationImpl continuationImpl) throws Throwable {
        W4 w4;
        String str2;
        String str3;
        long millis;
        X4 x4;
        Response response;
        int iCode;
        ResponseBody responseBodyBody;
        ByteString byteString;
        ResponseBody responseBodyBody2;
        long jReceivedResponseAtMillis;
        Jf jf;
        int iCode2;
        Object pf;
        MediaType mediaType;
        BufferedSource bufferedSource;
        if (continuationImpl instanceof W4) {
            w4 = (W4) continuationImpl;
            int i = w4.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                w4.d = i - Integer.MIN_VALUE;
            } else {
                w4 = new W4(this, continuationImpl);
            }
        }
        Object objWithTimeout = w4.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = w4.d;
        Response response2 = null;
        mediaType = null;
        String mediaType2 = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        response = null;
        Response response3 = null;
        Response response4 = null;
        Response response5 = null;
        Response response6 = null;
        Response response7 = null;
        Response response8 = null;
        try {
            try {
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String str4 = w4.f6240a;
                    try {
                        ResultKt.throwOnFailure(objWithTimeout);
                        str3 = str4;
                        str2 = "toString(...)";
                        response = (Response) objWithTimeout;
                    } catch (MalformedURLException e) {
                        e = e;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string, str2);
                        String str5 = "Malformed URL " + string;
                        C6 c6 = new C6(str3, B6.p);
                        if (response3 != null) {
                        }
                        return c6;
                    } catch (SocketTimeoutException e2) {
                        e = e2;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string2 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string2, str2);
                        String str6 = "Socket timeout during request execution " + string2;
                        C6 c62 = new C6(str3, B6.t);
                        if (response4 != null) {
                        }
                        return c62;
                    } catch (IOException e3) {
                        e = e3;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string3 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string3, str2);
                        String str7 = "Network IO error " + string3;
                        C6 c63 = new C6(str3, B6.e);
                        if (response5 != null) {
                        }
                        return c63;
                    } catch (NoSuchElementException e4) {
                        e = e4;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string4 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string4, str2);
                        String str8 = "No routes available during request execution " + string4;
                        C6 c64 = new C6(str3, B6.q);
                        if (response6 != null) {
                        }
                        return c64;
                    } catch (TimeoutCancellationException e5) {
                        e = e5;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string5 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string5, str2);
                        String str9 = "Coroutine timeout during request execution " + string5;
                        C6 c65 = new C6(str3, B6.r);
                        if (response7 != null) {
                        }
                        return c65;
                    } catch (Exception e6) {
                        e = e6;
                        str3 = str4;
                        str2 = "toString(...)";
                        String string6 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string6, str2);
                        String str10 = "Unknown error during request execution " + string6;
                        C6 c66 = new C6(str3, B6.d);
                        if (response8 != null) {
                        }
                        return c66;
                    }
                    try {
                        iCode = response.code();
                        responseBodyBody = response.body();
                        if (responseBodyBody != null || (bufferedSource = responseBodyBody.getSource()) == null || (byteString = bufferedSource.readByteString()) == null) {
                            byteString = ByteString.EMPTY;
                        }
                        Map<String, List<String>> multimap = response.headers().toMultimap();
                        ResponseBody responseBodyBody3 = response.body();
                        long j = responseBodyBody3 == null ? responseBodyBody3.getContentLength() : 0L;
                        responseBodyBody2 = response.body();
                        if (responseBodyBody2 != null && (mediaType = responseBodyBody2.get$contentType()) != null) {
                            mediaType2 = mediaType.getMediaType();
                        }
                        String str11 = mediaType2;
                        jReceivedResponseAtMillis = response.receivedResponseAtMillis() - response.sentRequestAtMillis();
                        long j2 = 0;
                        if (jReceivedResponseAtMillis < 0) {
                            j2 = jReceivedResponseAtMillis;
                        }
                        Intrinsics.checkNotNull(multimap);
                        jf = new Jf(j2, multimap, (int) j, str11);
                        Intrinsics.checkNotNullParameter(response, "<this>");
                        iCode2 = response.code();
                        if (400 <= iCode2 || iCode2 >= 600) {
                            pf = new Pf(str3, iCode, byteString, jf);
                        } else {
                            B6.b.getClass();
                            pf = new C6(str3, C5022z6.a(iCode));
                        }
                        response.close();
                        return pf;
                    } catch (MalformedURLException e7) {
                        e = e7;
                        response3 = response;
                        String string7 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string7, str2);
                        String str52 = "Malformed URL " + string7;
                        C6 c67 = new C6(str3, B6.p);
                        if (response3 != null) {
                        }
                        return c67;
                    } catch (SocketTimeoutException e8) {
                        e = e8;
                        response4 = response;
                        String string22 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string22, str2);
                        String str62 = "Socket timeout during request execution " + string22;
                        C6 c622 = new C6(str3, B6.t);
                        if (response4 != null) {
                        }
                        return c622;
                    } catch (IOException e9) {
                        e = e9;
                        response5 = response;
                        String string32 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string32, str2);
                        String str72 = "Network IO error " + string32;
                        C6 c632 = new C6(str3, B6.e);
                        if (response5 != null) {
                        }
                        return c632;
                    } catch (NoSuchElementException e10) {
                        e = e10;
                        response6 = response;
                        String string42 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string42, str2);
                        String str82 = "No routes available during request execution " + string42;
                        C6 c642 = new C6(str3, B6.q);
                        if (response6 != null) {
                        }
                        return c642;
                    } catch (TimeoutCancellationException e11) {
                        e = e11;
                        response7 = response;
                        String string52 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string52, str2);
                        String str92 = "Coroutine timeout during request execution " + string52;
                        C6 c652 = new C6(str3, B6.r);
                        if (response7 != null) {
                        }
                        return c652;
                    } catch (CancellationException e12) {
                        e = e12;
                        String string8 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string8, str2);
                        String str12 = "CancellationException " + string8;
                        throw e;
                    } catch (Exception e13) {
                        e = e13;
                        response8 = response;
                        String string62 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string62, str2);
                        String str102 = "Unknown error during request execution " + string62;
                        C6 c662 = new C6(str3, B6.d);
                        if (response8 != null) {
                        }
                        return c662;
                    } catch (Throwable th) {
                        th = th;
                        response2 = response;
                        if (response2 != null) {
                            response2.close();
                        }
                        throw th;
                    }
                }
                ResultKt.throwOnFailure(objWithTimeout);
                try {
                    str2 = "toString(...)";
                } catch (MalformedURLException e14) {
                    e = e14;
                    str3 = str;
                    str2 = "toString(...)";
                    String string72 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string72, str2);
                    String str522 = "Malformed URL " + string72;
                    C6 c672 = new C6(str3, B6.p);
                    if (response3 != null) {
                        response3.close();
                    }
                    return c672;
                } catch (SocketTimeoutException e15) {
                    e = e15;
                    str3 = str;
                    str2 = "toString(...)";
                    String string222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string222, str2);
                    String str622 = "Socket timeout during request execution " + string222;
                    C6 c6222 = new C6(str3, B6.t);
                    if (response4 != null) {
                        response4.close();
                    }
                    return c6222;
                } catch (IOException e16) {
                    e = e16;
                    str3 = str;
                    str2 = "toString(...)";
                    String string322 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string322, str2);
                    String str722 = "Network IO error " + string322;
                    C6 c6322 = new C6(str3, B6.e);
                    if (response5 != null) {
                        response5.close();
                    }
                    return c6322;
                } catch (NoSuchElementException e17) {
                    e = e17;
                    str3 = str;
                    str2 = "toString(...)";
                    String string422 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string422, str2);
                    String str822 = "No routes available during request execution " + string422;
                    C6 c6422 = new C6(str3, B6.q);
                    if (response6 != null) {
                        response6.close();
                    }
                    return c6422;
                } catch (TimeoutCancellationException e18) {
                    e = e18;
                    str3 = str;
                    str2 = "toString(...)";
                    String string522 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string522, str2);
                    String str922 = "Coroutine timeout during request execution " + string522;
                    C6 c6522 = new C6(str3, B6.r);
                    if (response7 != null) {
                        response7.close();
                    }
                    return c6522;
                } catch (Exception e19) {
                    e = e19;
                    str3 = str;
                    str2 = "toString(...)";
                    String string622 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string622, str2);
                    String str1022 = "Unknown error during request execution " + string622;
                    C6 c6622 = new C6(str3, B6.d);
                    if (response8 != null) {
                        response8.close();
                    }
                    return c6622;
                }
                try {
                    try {
                        millis = TimeUnit.SECONDS.toMillis(this.c);
                        x4 = new X4(okHttpClient, request, null);
                        str3 = str;
                    } catch (CancellationException e20) {
                        e = e20;
                        String string82 = Arrays.toString(e.getStackTrace());
                        Intrinsics.checkNotNullExpressionValue(string82, str2);
                        String str122 = "CancellationException " + string82;
                        throw e;
                    }
                } catch (MalformedURLException e21) {
                    e = e21;
                    str3 = str;
                    String string722 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string722, str2);
                    String str5222 = "Malformed URL " + string722;
                    C6 c6722 = new C6(str3, B6.p);
                    if (response3 != null) {
                    }
                    return c6722;
                } catch (SocketTimeoutException e22) {
                    e = e22;
                    str3 = str;
                    String string2222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string2222, str2);
                    String str6222 = "Socket timeout during request execution " + string2222;
                    C6 c62222 = new C6(str3, B6.t);
                    if (response4 != null) {
                    }
                    return c62222;
                } catch (IOException e23) {
                    e = e23;
                    str3 = str;
                    String string3222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string3222, str2);
                    String str7222 = "Network IO error " + string3222;
                    C6 c63222 = new C6(str3, B6.e);
                    if (response5 != null) {
                    }
                    return c63222;
                } catch (NoSuchElementException e24) {
                    e = e24;
                    str3 = str;
                    String string4222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string4222, str2);
                    String str8222 = "No routes available during request execution " + string4222;
                    C6 c64222 = new C6(str3, B6.q);
                    if (response6 != null) {
                    }
                    return c64222;
                } catch (TimeoutCancellationException e25) {
                    e = e25;
                    str3 = str;
                    String string5222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string5222, str2);
                    String str9222 = "Coroutine timeout during request execution " + string5222;
                    C6 c65222 = new C6(str3, B6.r);
                    if (response7 != null) {
                    }
                    return c65222;
                } catch (Exception e26) {
                    e = e26;
                    str3 = str;
                    String string6222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string6222, str2);
                    String str10222 = "Unknown error during request execution " + string6222;
                    C6 c66222 = new C6(str3, B6.d);
                    if (response8 != null) {
                    }
                    return c66222;
                }
                try {
                    w4.f6240a = str3;
                    w4.d = 1;
                    objWithTimeout = TimeoutKt.withTimeout(millis, x4, w4);
                    if (objWithTimeout == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (Response) objWithTimeout;
                    iCode = response.code();
                    responseBodyBody = response.body();
                    if (responseBodyBody != null) {
                        byteString = ByteString.EMPTY;
                    }
                    Map<String, List<String>> multimap2 = response.headers().toMultimap();
                    ResponseBody responseBodyBody32 = response.body();
                    if (responseBodyBody32 == null) {
                    }
                    responseBodyBody2 = response.body();
                    if (responseBodyBody2 != null) {
                        mediaType2 = mediaType.getMediaType();
                    }
                    String str112 = mediaType2;
                    jReceivedResponseAtMillis = response.receivedResponseAtMillis() - response.sentRequestAtMillis();
                    long j22 = 0;
                    if (jReceivedResponseAtMillis < 0) {
                    }
                    Intrinsics.checkNotNull(multimap2);
                    jf = new Jf(j22, multimap2, (int) j, str112);
                    Intrinsics.checkNotNullParameter(response, "<this>");
                    iCode2 = response.code();
                    if (400 <= iCode2) {
                        pf = new Pf(str3, iCode, byteString, jf);
                    }
                    response.close();
                    return pf;
                } catch (MalformedURLException e27) {
                    e = e27;
                    String string7222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string7222, str2);
                    String str52222 = "Malformed URL " + string7222;
                    C6 c67222 = new C6(str3, B6.p);
                    if (response3 != null) {
                    }
                    return c67222;
                } catch (SocketTimeoutException e28) {
                    e = e28;
                    String string22222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string22222, str2);
                    String str62222 = "Socket timeout during request execution " + string22222;
                    C6 c622222 = new C6(str3, B6.t);
                    if (response4 != null) {
                    }
                    return c622222;
                } catch (IOException e29) {
                    e = e29;
                    String string32222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string32222, str2);
                    String str72222 = "Network IO error " + string32222;
                    C6 c632222 = new C6(str3, B6.e);
                    if (response5 != null) {
                    }
                    return c632222;
                } catch (NoSuchElementException e30) {
                    e = e30;
                    String string42222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string42222, str2);
                    String str82222 = "No routes available during request execution " + string42222;
                    C6 c642222 = new C6(str3, B6.q);
                    if (response6 != null) {
                    }
                    return c642222;
                } catch (TimeoutCancellationException e31) {
                    e = e31;
                    String string52222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string52222, str2);
                    String str92222 = "Coroutine timeout during request execution " + string52222;
                    C6 c652222 = new C6(str3, B6.r);
                    if (response7 != null) {
                    }
                    return c652222;
                } catch (Exception e32) {
                    e = e32;
                    String string62222 = Arrays.toString(e.getStackTrace());
                    Intrinsics.checkNotNullExpressionValue(string62222, str2);
                    String str102222 = "Unknown error during request execution " + string62222;
                    C6 c662222 = new C6(str3, B6.d);
                    if (response8 != null) {
                    }
                    return c662222;
                }
            } catch (CancellationException e33) {
                e = e33;
                str2 = "toString(...)";
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object a(Nf nf, ContinuationImpl continuationImpl) {
        OkHttpClient okHttpClient = this.b;
        Pair pairA = a(nf);
        Request request = (Request) pairA.component1();
        C6 c6 = (C6) pairA.component2();
        if (c6 != null || request == null) {
            return c6 != null ? c6 : new C6(nf.c(), B6.d);
        }
        return a(okHttpClient, request, nf.c(), continuationImpl);
    }
}
