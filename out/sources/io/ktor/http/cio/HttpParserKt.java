package io.ktor.http.cio;

import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.facebook.share.internal.ShareConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.revenuecat.purchases.common.diagnostics.DiagnosticsTracker;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharArrayBuilder;
import io.ktor.http.cio.internals.CharsKt;
import io.ktor.http.cio.internals.MutableRange;
import io.ktor.http.cio.internals.TokenizerKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import io.ktor.utils.io.LineEndingMode;
import java.util.Set;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: HttpParser.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0011\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u0000H\u0086@¢\u0006\u0004\b\b\u0010\u0004\u001a,\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0080@¢\u0006\u0004\b\b\u0010\r\u001a\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0019\u001a\u001f\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001bH\u0002¢\u0006\u0004\b \u0010!\u001a\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\"\u0010#\u001a/\u0010)\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*\u001a\u001f\u0010+\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010-\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010/\u001a\u00020(2\u0006\u0010\u0013\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b/\u00100\u001a\u0017\u00101\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b1\u00102\u001a\u0017\u00104\u001a\u00020(2\u0006\u00103\u001a\u00020\u000eH\u0002¢\u0006\u0004\b4\u00105\"\u0014\u00106\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b6\u00107\"\u0014\u00108\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00107\"\u0014\u00109\u001a\u00020\u001b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00107\"\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020&0:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<\" \u0010>\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b>\u00107\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@\"\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lio/ktor/utils/io/ByteReadChannel;", "input", "Lio/ktor/http/cio/Request;", "parseRequest", "(Lio/ktor/utils/io/ByteReadChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/http/cio/Response;", "parseResponse", "Lio/ktor/http/cio/HttpHeadersMap;", "parseHeaders", "Lio/ktor/http/cio/internals/CharArrayBuilder;", "builder", "Lio/ktor/http/cio/internals/MutableRange;", "range", "(Lio/ktor/utils/io/ByteReadChannel;Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DiagnosticsTracker.HOST_KEY, "", "validateHostHeader", "(Ljava/lang/CharSequence;)V", "text", "Lio/ktor/http/HttpMethod;", "parseHttpMethod", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Lio/ktor/http/HttpMethod;", "parseHttpMethodFull", "parseUri", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/CharSequence;", "parseVersion", "", "parseStatusCode", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)I", "code", "", "statusOutOfRange", "(I)Z", "parseHeaderName", "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)I", FirebaseAnalytics.Param.INDEX, "start", "", "ch", "", "parseHeaderNameFailed", "(Lio/ktor/http/cio/internals/CharArrayBuilder;IIC)Ljava/lang/Void;", "parseHeaderValue", "(Lio/ktor/http/cio/internals/CharArrayBuilder;Lio/ktor/http/cio/internals/MutableRange;)V", "noColonFound", "(Ljava/lang/CharSequence;Lio/ktor/http/cio/internals/MutableRange;)Ljava/lang/Void;", "characterIsNotAllowed", "(Ljava/lang/CharSequence;C)Ljava/lang/Void;", "isDelimiter", "(C)Z", "result", "unsupportedHttpVersion", "(Ljava/lang/CharSequence;)Ljava/lang/Void;", "HTTP_LINE_LIMIT", "I", "HTTP_STATUS_CODE_MIN_RANGE", "HTTP_STATUS_CODE_MAX_RANGE", "", "hostForbiddenSymbols", "Ljava/util/Set;", "Lio/ktor/utils/io/LineEndingMode;", "httpLineEndings", "getHttpLineEndings", "()I", "getHttpLineEndings$annotations", "()V", "Lio/ktor/http/cio/internals/AsciiCharTree;", "", "versions", "Lio/ktor/http/cio/internals/AsciiCharTree;", "ktor-http-cio"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpParserKt {
    private static final int HTTP_LINE_LIMIT = 8192;
    private static final int HTTP_STATUS_CODE_MAX_RANGE = 999;
    private static final int HTTP_STATUS_CODE_MIN_RANGE = 100;
    private static final Set<Character> hostForbiddenSymbols = SetsKt.setOf((Object[]) new Character[]{'/', '?', '#', '@'});
    private static final int httpLineEndings = LineEndingMode.m15002plus1TerO4(LineEndingMode.INSTANCE.m15007getCRLFf0jXZW8(), LineEndingMode.INSTANCE.m15008getLFf0jXZW8());
    private static final AsciiCharTree<String> versions = AsciiCharTree.INSTANCE.build(CollectionsKt.listOf((Object[]) new String[]{"HTTP/1.0", "HTTP/1.1"}));

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$1, reason: invalid class name */
    /* JADX INFO: compiled from: HttpParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0}, l = {106}, m = "parseHeaders", n = {"builder"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseHeaders(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseHeaders$2, reason: invalid class name */
    /* JADX INFO: compiled from: HttpParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0, 0, 0, 0}, l = {122}, m = "parseHeaders", n = {"input", "builder", "range", "headers"}, s = {"L$0", "L$1", "L$2", "L$3"})
    static final class AnonymousClass2 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseHeaders(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseRequest$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {45, 60}, m = "parseRequest", n = {"input", "builder", "range", "builder", FirebaseAnalytics.Param.METHOD, ShareConstants.MEDIA_URI, "version"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C63101 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C63101(Continuation<? super C63101> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseRequest(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.http.cio.HttpParserKt$parseResponse$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HttpParser.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "io.ktor.http.cio.HttpParserKt", f = "HttpParser.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {81, 90}, m = "parseResponse", n = {"input", "builder", "range", "builder", "version", "statusText", "statusCode"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0"})
    static final class C63111 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C63111(Continuation<? super C63111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HttpParserKt.parseResponse(null, this);
        }
    }

    public static /* synthetic */ void getHttpLineEndings$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseHttpMethod$lambda$1(char c, int i) {
        return c == ' ';
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean parseVersion$lambda$3(char c, int i) {
        return c == ' ';
    }

    private static final boolean statusOutOfRange(int i) {
        return i < 100 || i > 999;
    }

    public static final int getHttpLineEndings() {
        return httpLineEndings;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009a A[Catch: all -> 0x0043, TryCatch #1 {all -> 0x0043, blocks: (B:13:0x003a, B:30:0x0091, B:33:0x009a, B:35:0x00ab, B:37:0x00d0, B:39:0x00d6, B:41:0x00dc, B:52:0x0102, B:53:0x0109, B:54:0x010a, B:55:0x0111, B:56:0x0112, B:57:0x013d, B:26:0x0078), top: B:63:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f9 A[Catch: all -> 0x00ff, TRY_LEAVE, TryCatch #2 {all -> 0x00ff, blocks: (B:45:0x00f3, B:48:0x00f9), top: B:64:0x00f3 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2, types: [io.ktor.http.cio.HttpParserKt$parseRequest$1] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008e -> B:30:0x0091). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parseRequest(ByteReadChannel byteReadChannel, Continuation<? super Request> continuation) throws Throwable {
        CharArrayBuilder c63101;
        MutableRange mutableRange;
        C63101 c631012;
        CharArrayBuilder charArrayBuilder;
        ByteReadChannel byteReadChannel2;
        Object objM14991readUTF8LineToRRvyBJ8;
        HttpMethod httpMethod;
        CharSequence charSequence;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        if (continuation instanceof C63101) {
            C63101 c631013 = (C63101) continuation;
            if ((c631013.label & Integer.MIN_VALUE) != 0) {
                c631013.label -= Integer.MIN_VALUE;
                c63101 = c631013;
            } else {
                c63101 = new C63101(continuation);
            }
        }
        Object obj = c63101.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = c63101.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
                mutableRange = new MutableRange(0, 0);
                c631012 = c63101;
                charArrayBuilder = charArrayBuilder2;
                byteReadChannel2 = byteReadChannel;
                int i2 = httpLineEndings;
                c631012.L$0 = byteReadChannel2;
                c631012.L$1 = charArrayBuilder;
                c631012.L$2 = mutableRange;
                c631012.label = 1;
                objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel2, charArrayBuilder, 8192, i2, c631012);
                if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    CharSequence charSequence3 = (CharSequence) c63101.L$3;
                    CharSequence charSequence4 = (CharSequence) c63101.L$2;
                    HttpMethod httpMethod2 = (HttpMethod) c63101.L$1;
                    charArrayBuilder = (CharArrayBuilder) c63101.L$0;
                    ResultKt.throwOnFailure(obj);
                    charSequence = charSequence3;
                    charSequence2 = charSequence4;
                    httpMethod = httpMethod2;
                    CharArrayBuilder charArrayBuilder3 = charArrayBuilder;
                    try {
                        httpHeadersMap = (HttpHeadersMap) obj;
                        if (httpHeadersMap != null) {
                            return null;
                        }
                        return new Request(httpMethod, charSequence2, charSequence, httpHeadersMap, charArrayBuilder3);
                    } catch (Throwable th) {
                        th = th;
                        c63101 = charArrayBuilder3;
                        c63101.release();
                        throw th;
                    }
                }
                MutableRange mutableRange2 = (MutableRange) c63101.L$2;
                CharArrayBuilder charArrayBuilder4 = (CharArrayBuilder) c63101.L$1;
                ByteReadChannel byteReadChannel3 = (ByteReadChannel) c63101.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    C63101 c631014 = c63101;
                    charArrayBuilder = charArrayBuilder4;
                    mutableRange = mutableRange2;
                    if (((Boolean) obj).booleanValue()) {
                        return null;
                    }
                    mutableRange.setEnd(charArrayBuilder.length());
                    if (mutableRange.getStart() == mutableRange.getEnd()) {
                        byteReadChannel2 = byteReadChannel3;
                        c631012 = c631014;
                        int i22 = httpLineEndings;
                        c631012.L$0 = byteReadChannel2;
                        c631012.L$1 = charArrayBuilder;
                        c631012.L$2 = mutableRange;
                        c631012.label = 1;
                        objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel2, charArrayBuilder, 8192, i22, c631012);
                        if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        byteReadChannel3 = byteReadChannel2;
                        obj = objM14991readUTF8LineToRRvyBJ8;
                        c631014 = c631012;
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        HttpMethod httpMethod3 = parseHttpMethod(charArrayBuilder, mutableRange);
                        CharSequence uri = parseUri(charArrayBuilder, mutableRange);
                        CharSequence version = parseVersion(charArrayBuilder, mutableRange);
                        TokenizerKt.skipSpaces(charArrayBuilder, mutableRange);
                        if (mutableRange.getStart() != mutableRange.getEnd()) {
                            throw new ParserException("Extra characters in request line: " + charArrayBuilder.subSequence(mutableRange.getStart(), mutableRange.getEnd()).toString());
                        }
                        if (uri.length() == 0) {
                            throw new ParserException("URI is not specified");
                        }
                        if (version.length() == 0) {
                            throw new ParserException("HTTP version is not specified");
                        }
                        c631014.L$0 = charArrayBuilder;
                        c631014.L$1 = httpMethod3;
                        c631014.L$2 = uri;
                        c631014.L$3 = version;
                        c631014.label = 2;
                        Object headers = parseHeaders(byteReadChannel3, charArrayBuilder, mutableRange, c631014);
                        if (headers != coroutine_suspended) {
                            httpMethod = httpMethod3;
                            obj = headers;
                            charSequence = version;
                            charSequence2 = uri;
                            CharArrayBuilder charArrayBuilder32 = charArrayBuilder;
                            httpHeadersMap = (HttpHeadersMap) obj;
                            if (httpHeadersMap != null) {
                            }
                        }
                        return coroutine_suspended;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    c63101 = charArrayBuilder4;
                    c63101.release();
                    throw th;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0095 A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:20:0x005a, B:29:0x008c, B:32:0x0095), top: B:53:0x005a }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd A[Catch: all -> 0x00e9, TryCatch #1 {all -> 0x00e9, blocks: (B:36:0x00d9, B:38:0x00dd, B:39:0x00e2), top: B:49:0x00d9 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parseResponse(ByteReadChannel byteReadChannel, Continuation<? super Response> continuation) throws Throwable {
        C63111 c63111;
        Throwable th;
        CharArrayBuilder charArrayBuilder;
        ByteReadChannel byteReadChannel2;
        MutableRange mutableRange;
        CharArrayBuilder charArrayBuilder2;
        CharSequence charSequence;
        CharArrayBuilder charArrayBuilder3;
        int i;
        CharSequence charSequence2;
        HttpHeadersMap httpHeadersMap;
        if (continuation instanceof C63111) {
            c63111 = (C63111) continuation;
            if ((c63111.label & Integer.MIN_VALUE) != 0) {
                c63111.label -= Integer.MIN_VALUE;
            } else {
                c63111 = new C63111(continuation);
            }
        }
        Object obj = c63111.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c63111.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CharArrayBuilder charArrayBuilder4 = new CharArrayBuilder(null, 1, null);
            MutableRange mutableRange2 = new MutableRange(0, 0);
            try {
                int i3 = httpLineEndings;
                c63111.L$0 = byteReadChannel;
                c63111.L$1 = charArrayBuilder4;
                c63111.L$2 = mutableRange2;
                c63111.label = 1;
                Object objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel, charArrayBuilder4, 8192, i3, c63111);
                if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                    byteReadChannel2 = byteReadChannel;
                    mutableRange = mutableRange2;
                    charArrayBuilder2 = charArrayBuilder4;
                    obj = objM14991readUTF8LineToRRvyBJ8;
                    if (((Boolean) obj).booleanValue()) {
                    }
                }
                return coroutine_suspended;
            } catch (Throwable th2) {
                th = th2;
                charArrayBuilder = charArrayBuilder4;
            }
        } else if (i2 == 1) {
            mutableRange = (MutableRange) c63111.L$2;
            charArrayBuilder2 = (CharArrayBuilder) c63111.L$1;
            byteReadChannel2 = (ByteReadChannel) c63111.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                if (((Boolean) obj).booleanValue()) {
                    return null;
                }
                mutableRange.setEnd(charArrayBuilder2.length());
                CharSequence version = parseVersion(charArrayBuilder2, mutableRange);
                int statusCode = parseStatusCode(charArrayBuilder2, mutableRange);
                TokenizerKt.skipSpaces(charArrayBuilder2, mutableRange);
                CharSequence charSequenceSubSequence = charArrayBuilder2.subSequence(mutableRange.getStart(), mutableRange.getEnd());
                mutableRange.setStart(mutableRange.getEnd());
                c63111.L$0 = charArrayBuilder2;
                c63111.L$1 = version;
                c63111.L$2 = charSequenceSubSequence;
                c63111.I$0 = statusCode;
                c63111.label = 2;
                Object headers = parseHeaders(byteReadChannel2, charArrayBuilder2, mutableRange, c63111);
                if (headers != coroutine_suspended) {
                    charSequence = version;
                    charArrayBuilder3 = charArrayBuilder2;
                    i = statusCode;
                    charSequence2 = charSequenceSubSequence;
                    obj = headers;
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                }
                return coroutine_suspended;
            } catch (Throwable th3) {
                th = th3;
                charArrayBuilder = charArrayBuilder2;
            }
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = c63111.I$0;
            CharSequence charSequence3 = (CharSequence) c63111.L$2;
            CharSequence charSequence4 = (CharSequence) c63111.L$1;
            charArrayBuilder = (CharArrayBuilder) c63111.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                i = i4;
                charSequence2 = charSequence3;
                charSequence = charSequence4;
                charArrayBuilder3 = charArrayBuilder;
                try {
                    httpHeadersMap = (HttpHeadersMap) obj;
                    if (httpHeadersMap == null) {
                        httpHeadersMap = new HttpHeadersMap(charArrayBuilder3);
                    }
                    return new Response(charSequence, i, charSequence2, httpHeadersMap, charArrayBuilder3);
                } catch (Throwable th4) {
                    th = th4;
                    charArrayBuilder = charArrayBuilder3;
                }
            } catch (Throwable th5) {
                th = th5;
            }
        }
        charArrayBuilder.release();
        throw th;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parseHeaders(ByteReadChannel byteReadChannel, Continuation<? super HttpHeadersMap> continuation) {
        AnonymousClass1 anonymousClass1;
        CharArrayBuilder charArrayBuilder;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        }
        AnonymousClass1 anonymousClass12 = anonymousClass1;
        Object headers$default = anonymousClass12.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass12.label;
        if (i == 0) {
            ResultKt.throwOnFailure(headers$default);
            CharArrayBuilder charArrayBuilder2 = new CharArrayBuilder(null, 1, null);
            anonymousClass12.L$0 = charArrayBuilder2;
            anonymousClass12.label = 1;
            headers$default = parseHeaders$default(byteReadChannel, charArrayBuilder2, null, anonymousClass12, 4, null);
            if (headers$default == coroutine_suspended) {
                return coroutine_suspended;
            }
            charArrayBuilder = charArrayBuilder2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            charArrayBuilder = (CharArrayBuilder) anonymousClass12.L$0;
            ResultKt.throwOnFailure(headers$default);
        }
        HttpHeadersMap httpHeadersMap = (HttpHeadersMap) headers$default;
        return httpHeadersMap == null ? new HttpHeadersMap(charArrayBuilder) : httpHeadersMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x006b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0078 A[Catch: all -> 0x00cd, TryCatch #2 {all -> 0x00cd, blocks: (B:23:0x0070, B:25:0x0078, B:27:0x007d, B:30:0x0091, B:31:0x00b1, B:32:0x00bc, B:33:0x00bd, B:35:0x00c9), top: B:47:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x00cd, TryCatch #2 {all -> 0x00cd, blocks: (B:23:0x0070, B:25:0x0078, B:27:0x007d, B:30:0x0091, B:31:0x00b1, B:32:0x00bc, B:33:0x00bd, B:35:0x00c9), top: B:47:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x006c -> B:47:0x0070). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object parseHeaders(ByteReadChannel byteReadChannel, CharArrayBuilder charArrayBuilder, MutableRange mutableRange, Continuation<? super HttpHeadersMap> continuation) throws Throwable {
        AnonymousClass2 anonymousClass2;
        HttpHeadersMap httpHeadersMap;
        Throwable th;
        Object objM14991readUTF8LineToRRvyBJ8;
        HttpHeadersMap httpHeadersMap2;
        AnonymousClass2 anonymousClass22;
        if (continuation instanceof AnonymousClass2) {
            anonymousClass2 = (AnonymousClass2) continuation;
            if ((anonymousClass2.label & Integer.MIN_VALUE) != 0) {
                anonymousClass2.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass2 = new AnonymousClass2(continuation);
            }
        }
        Object obj = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass2.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            httpHeadersMap = new HttpHeadersMap(charArrayBuilder);
            int i2 = httpLineEndings;
            anonymousClass2.L$0 = byteReadChannel;
            anonymousClass2.L$1 = charArrayBuilder;
            anonymousClass2.L$2 = mutableRange;
            anonymousClass2.L$3 = httpHeadersMap;
            anonymousClass2.label = 1;
            objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel, charArrayBuilder, 8192, i2, anonymousClass2);
            if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            HttpHeadersMap httpHeadersMap3 = (HttpHeadersMap) anonymousClass2.L$3;
            MutableRange mutableRange2 = (MutableRange) anonymousClass2.L$2;
            CharArrayBuilder charArrayBuilder2 = (CharArrayBuilder) anonymousClass2.L$1;
            ByteReadChannel byteReadChannel2 = (ByteReadChannel) anonymousClass2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                AnonymousClass2 anonymousClass23 = anonymousClass2;
                httpHeadersMap2 = httpHeadersMap3;
                byteReadChannel = byteReadChannel2;
                anonymousClass22 = anonymousClass23;
                mutableRange = mutableRange2;
                charArrayBuilder = charArrayBuilder2;
            } catch (Throwable th2) {
                th = th2;
                httpHeadersMap3.release();
                throw th;
            }
            try {
                if (((Boolean) obj).booleanValue()) {
                    httpHeadersMap2.release();
                    return null;
                }
                mutableRange.setEnd(charArrayBuilder.length());
                int end = mutableRange.getEnd() - mutableRange.getStart();
                if (end == 0) {
                    CharSequence charSequence = httpHeadersMap2.get(HttpHeaders.INSTANCE.getHost());
                    if (charSequence != null) {
                        validateHostHeader(charSequence);
                    }
                    return httpHeadersMap2;
                }
                if (end >= 8192) {
                    throw new IllegalStateException("Header line length limit exceeded".toString());
                }
                int start = mutableRange.getStart();
                int headerName = parseHeaderName(charArrayBuilder, mutableRange);
                int end2 = mutableRange.getEnd();
                parseHeaderValue(charArrayBuilder, mutableRange);
                int start2 = mutableRange.getStart();
                int end3 = mutableRange.getEnd();
                mutableRange.setStart(end2);
                httpHeadersMap2.put(start, headerName, start2, end3);
                httpHeadersMap = httpHeadersMap2;
                anonymousClass2 = anonymousClass22;
                try {
                    int i22 = httpLineEndings;
                    anonymousClass2.L$0 = byteReadChannel;
                    anonymousClass2.L$1 = charArrayBuilder;
                    anonymousClass2.L$2 = mutableRange;
                    anonymousClass2.L$3 = httpHeadersMap;
                    anonymousClass2.label = 1;
                    objM14991readUTF8LineToRRvyBJ8 = ByteReadChannelOperationsKt.m14991readUTF8LineToRRvyBJ8(byteReadChannel, charArrayBuilder, 8192, i22, anonymousClass2);
                    if (objM14991readUTF8LineToRRvyBJ8 != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AnonymousClass2 anonymousClass24 = anonymousClass2;
                    httpHeadersMap2 = httpHeadersMap;
                    obj = objM14991readUTF8LineToRRvyBJ8;
                    anonymousClass22 = anonymousClass24;
                    if (((Boolean) obj).booleanValue()) {
                    }
                } catch (Throwable th3) {
                    th = th3;
                    httpHeadersMap3 = httpHeadersMap;
                    httpHeadersMap3.release();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                httpHeadersMap3 = httpHeadersMap2;
                httpHeadersMap3.release();
                throw th;
            }
        }
    }

    public static /* synthetic */ Object parseHeaders$default(ByteReadChannel byteReadChannel, CharArrayBuilder charArrayBuilder, MutableRange mutableRange, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            mutableRange = new MutableRange(0, 0);
        }
        return parseHeaders(byteReadChannel, charArrayBuilder, mutableRange, continuation);
    }

    private static final void validateHostHeader(CharSequence charSequence) {
        if (StringsKt.endsWith$default(charSequence, (CharSequence) ":", false, 2, (Object) null)) {
            throw new ParserException("Host header with ':' should contains port: " + ((Object) charSequence));
        }
        for (int i = 0; i < charSequence.length(); i++) {
            char cCharAt = charSequence.charAt(i);
            Set<Character> set = hostForbiddenSymbols;
            if (set.contains(Character.valueOf(cCharAt))) {
                throw new ParserException("Host cannot contain any of the following symbols: " + set);
            }
        }
    }

    private static final HttpMethod parseHttpMethod(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        HttpMethod httpMethod = (HttpMethod) CollectionsKt.singleOrNull(AsciiCharTree.search$default(CharsKt.getDefaultHttpMethods(), charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new Function2() { // from class: io.ktor.http.cio.HttpParserKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(HttpParserKt.parseHttpMethod$lambda$1(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            }
        }, 8, null));
        if (httpMethod != null) {
            mutableRange.setStart(mutableRange.getStart() + httpMethod.getValue().length());
            return httpMethod;
        }
        return parseHttpMethodFull(charSequence, mutableRange);
    }

    private static final HttpMethod parseHttpMethodFull(CharSequence charSequence, MutableRange mutableRange) {
        return new HttpMethod(TokenizerKt.nextToken(charSequence, mutableRange).toString());
    }

    private static final CharSequence parseUri(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int start = mutableRange.getStart();
        int iFindSpaceOrEnd = TokenizerKt.findSpaceOrEnd(charSequence, mutableRange);
        int i = iFindSpaceOrEnd - start;
        if (i <= 0) {
            return "";
        }
        if (i == 1 && charSequence.charAt(start) == '/') {
            mutableRange.setStart(iFindSpaceOrEnd);
            return DomExceptionUtils.SEPARATOR;
        }
        CharSequence charSequenceSubSequence = charSequence.subSequence(start, iFindSpaceOrEnd);
        mutableRange.setStart(iFindSpaceOrEnd);
        return charSequenceSubSequence;
    }

    private static final CharSequence parseVersion(CharSequence charSequence, MutableRange mutableRange) {
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        if (mutableRange.getStart() >= mutableRange.getEnd()) {
            throw new IllegalStateException(("Failed to parse version: " + ((Object) charSequence)).toString());
        }
        String str = (String) CollectionsKt.singleOrNull(AsciiCharTree.search$default(versions, charSequence, mutableRange.getStart(), mutableRange.getEnd(), false, new Function2() { // from class: io.ktor.http.cio.HttpParserKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return Boolean.valueOf(HttpParserKt.parseVersion$lambda$3(((Character) obj).charValue(), ((Integer) obj2).intValue()));
            }
        }, 8, null));
        if (str != null) {
            mutableRange.setStart(mutableRange.getStart() + str.length());
            return str;
        }
        unsupportedHttpVersion(TokenizerKt.nextToken(charSequence, mutableRange));
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        r7.setStart(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x007f, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final int parseStatusCode(CharSequence charSequence, MutableRange mutableRange) {
        char cCharAt;
        TokenizerKt.skipSpaces(charSequence, mutableRange);
        int end = mutableRange.getEnd();
        int start = mutableRange.getStart();
        int end2 = mutableRange.getEnd();
        int i = 0;
        while (true) {
            if (start >= end2) {
                break;
            }
            cCharAt = charSequence.charAt(start);
            if (cCharAt == ' ') {
                if (statusOutOfRange(i)) {
                    throw new ParserException("Status-code must be 3-digit. Status received: " + i + '.');
                }
                end = start;
            } else {
                if ('0' > cCharAt || cCharAt >= ':') {
                    break;
                }
                i = (i * 10) + (cCharAt - '0');
                start++;
            }
        }
        throw new NumberFormatException("Illegal digit " + cCharAt + " in status code " + charSequence.subSequence(mutableRange.getStart(), TokenizerKt.findSpaceOrEnd(charSequence, mutableRange)).toString());
    }

    public static final int parseHeaderName(CharArrayBuilder text, MutableRange range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int end = range.getEnd();
        for (int start = range.getStart(); start < end; start++) {
            char cCharAt = text.charAt(start);
            if (cCharAt == ':' && start != range.getStart()) {
                range.setStart(start + 1);
                return start;
            }
            if (isDelimiter(cCharAt)) {
                parseHeaderNameFailed(text, start, range.getStart(), cCharAt);
                throw new KotlinNothingValueException();
            }
        }
        noColonFound(text, range);
        throw new KotlinNothingValueException();
    }

    private static final Void parseHeaderNameFailed(CharArrayBuilder charArrayBuilder, int i, int i2, char c) {
        if (c == ':') {
            throw new ParserException("Empty header names are not allowed as per RFC7230.");
        }
        if (i == i2) {
            throw new ParserException("Multiline headers via line folding is not supported since it is deprecated as per RFC7230.");
        }
        characterIsNotAllowed(charArrayBuilder, c);
        throw new KotlinNothingValueException();
    }

    public static final void parseHeaderValue(CharArrayBuilder text, MutableRange range) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(range, "range");
        int start = range.getStart();
        int end = range.getEnd();
        int iSkipSpacesAndHorizontalTabs = TokenizerKt.skipSpacesAndHorizontalTabs(text, start, end);
        if (iSkipSpacesAndHorizontalTabs >= end) {
            range.setStart(end);
            return;
        }
        int i = iSkipSpacesAndHorizontalTabs;
        int i2 = i;
        while (i < end) {
            char cCharAt = text.charAt(i);
            if (cCharAt != '\t') {
                if (cCharAt == '\n' || cCharAt == '\r') {
                    characterIsNotAllowed(text, cCharAt);
                    throw new KotlinNothingValueException();
                }
                if (cCharAt != ' ') {
                    i2 = i;
                }
            }
            i++;
        }
        range.setStart(iSkipSpacesAndHorizontalTabs);
        range.setEnd(i2 + 1);
    }

    private static final Void noColonFound(CharSequence charSequence, MutableRange mutableRange) {
        throw new ParserException("No colon in HTTP header in " + charSequence.subSequence(mutableRange.getStart(), mutableRange.getEnd()).toString() + " in builder: \n" + ((Object) charSequence));
    }

    private static final Void characterIsNotAllowed(CharSequence charSequence, char c) {
        throw new ParserException("Character with code " + (c & 255) + " is not allowed in header names, \n" + ((Object) charSequence));
    }

    private static final boolean isDelimiter(char c) {
        return Intrinsics.compare((int) c, 32) <= 0 || StringsKt.contains$default((CharSequence) "\"(),/:;<=>?@[\\]{}", c, false, 2, (Object) null);
    }

    private static final Void unsupportedHttpVersion(CharSequence charSequence) {
        throw new ParserException("Unsupported HTTP version: " + ((Object) charSequence));
    }
}
