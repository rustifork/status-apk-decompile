package com.posthog.internal;

import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogConfig;
import com.posthog.PostHogEvent;
import com.posthog.internal.EndpointSpec;
import com.posthog.logs.PostHogLogRecord;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: EndpointSpec.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 -*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001-B\u008b\u0002\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007\u0012\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0007\u0012\u0018\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u0004\u0012\u00020\u00100\u0007\u0012\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0014\b\u0002\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u0007\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001eR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R \u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010!R&\u0010\r\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010!R \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010!R&\u0010\u0014\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0015\u0012\u0004\u0012\u00020\u00100\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010!R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00170\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010!R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00170\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b+\u0010!R\"\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010!¨\u0006."}, d2 = {"Lcom/posthog/internal/EndpointSpec;", "Record", "", "recordsLabel", "", "storagePrefix", "initialCap", "Lkotlin/Function1;", "Lcom/posthog/PostHogConfig;", "", "initialFlushAt", "maxQueueSize", "flushIntervalSeconds", "encode", "Lkotlin/Function2;", "Ljava/io/OutputStream;", "", "decode", "Ljava/io/InputStream;", "describe", "send", "", "isRetriableStatusCode", "", "isFatalRecord", "recordUuid", "Ljava/util/UUID;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "getRecordsLabel$posthog", "()Ljava/lang/String;", "getStoragePrefix$posthog", "getInitialCap$posthog", "()Lkotlin/jvm/functions/Function1;", "getInitialFlushAt$posthog", "getMaxQueueSize$posthog", "getFlushIntervalSeconds$posthog", "getEncode$posthog", "()Lkotlin/jvm/functions/Function2;", "getDecode$posthog", "getDescribe$posthog", "getSend$posthog", "isRetriableStatusCode$posthog", "isFatalRecord$posthog", "getRecordUuid$posthog", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class EndpointSpec<Record> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Function1<InputStream, Record> decode;
    private final Function1<Record, String> describe;
    private final Function2<Record, OutputStream, Unit> encode;
    private final Function1<PostHogConfig, Integer> flushIntervalSeconds;
    private final Function1<PostHogConfig, Integer> initialCap;
    private final Function1<PostHogConfig, Integer> initialFlushAt;
    private final Function1<Record, Boolean> isFatalRecord;
    private final Function1<Integer, Boolean> isRetriableStatusCode;
    private final Function1<PostHogConfig, Integer> maxQueueSize;
    private final Function1<Record, UUID> recordUuid;
    private final String recordsLabel;
    private final Function1<List<? extends Record>, Unit> send;
    private final String storagePrefix;

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0(Object obj) {
        return false;
    }

    @JvmStatic
    public static final EndpointSpec<PostHogEvent> batch(PostHogConfig postHogConfig, PostHogApi postHogApi, String str) {
        return INSTANCE.batch(postHogConfig, postHogApi, str);
    }

    @JvmStatic
    public static final EndpointSpec<PostHogLogRecord> logs(PostHogConfig postHogConfig, PostHogApi postHogApi, String str) {
        return INSTANCE.logs(postHogConfig, postHogApi, str);
    }

    @JvmStatic
    public static final EndpointSpec<PostHogEvent> snapshot(PostHogConfig postHogConfig, PostHogApi postHogApi, String str) {
        return INSTANCE.snapshot(postHogConfig, postHogApi, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EndpointSpec(String recordsLabel, String str, Function1<? super PostHogConfig, Integer> initialCap, Function1<? super PostHogConfig, Integer> initialFlushAt, Function1<? super PostHogConfig, Integer> maxQueueSize, Function1<? super PostHogConfig, Integer> flushIntervalSeconds, Function2<? super Record, ? super OutputStream, Unit> encode, Function1<? super InputStream, ? extends Record> decode, Function1<? super Record, String> describe, Function1<? super List<? extends Record>, Unit> send, Function1<? super Integer, Boolean> isRetriableStatusCode, Function1<? super Record, Boolean> isFatalRecord, Function1<? super Record, UUID> recordUuid) {
        Intrinsics.checkNotNullParameter(recordsLabel, "recordsLabel");
        Intrinsics.checkNotNullParameter(initialCap, "initialCap");
        Intrinsics.checkNotNullParameter(initialFlushAt, "initialFlushAt");
        Intrinsics.checkNotNullParameter(maxQueueSize, "maxQueueSize");
        Intrinsics.checkNotNullParameter(flushIntervalSeconds, "flushIntervalSeconds");
        Intrinsics.checkNotNullParameter(encode, "encode");
        Intrinsics.checkNotNullParameter(decode, "decode");
        Intrinsics.checkNotNullParameter(describe, "describe");
        Intrinsics.checkNotNullParameter(send, "send");
        Intrinsics.checkNotNullParameter(isRetriableStatusCode, "isRetriableStatusCode");
        Intrinsics.checkNotNullParameter(isFatalRecord, "isFatalRecord");
        Intrinsics.checkNotNullParameter(recordUuid, "recordUuid");
        this.recordsLabel = recordsLabel;
        this.storagePrefix = str;
        this.initialCap = initialCap;
        this.initialFlushAt = initialFlushAt;
        this.maxQueueSize = maxQueueSize;
        this.flushIntervalSeconds = flushIntervalSeconds;
        this.encode = encode;
        this.decode = decode;
        this.describe = describe;
        this.send = send;
        this.isRetriableStatusCode = isRetriableStatusCode;
        this.isFatalRecord = isFatalRecord;
        this.recordUuid = recordUuid;
    }

    /* JADX INFO: renamed from: getRecordsLabel$posthog, reason: from getter */
    public final String getRecordsLabel() {
        return this.recordsLabel;
    }

    /* JADX INFO: renamed from: getStoragePrefix$posthog, reason: from getter */
    public final String getStoragePrefix() {
        return this.storagePrefix;
    }

    public final Function1<PostHogConfig, Integer> getInitialCap$posthog() {
        return this.initialCap;
    }

    public final Function1<PostHogConfig, Integer> getInitialFlushAt$posthog() {
        return this.initialFlushAt;
    }

    public final Function1<PostHogConfig, Integer> getMaxQueueSize$posthog() {
        return this.maxQueueSize;
    }

    public final Function1<PostHogConfig, Integer> getFlushIntervalSeconds$posthog() {
        return this.flushIntervalSeconds;
    }

    public final Function2<Record, OutputStream, Unit> getEncode$posthog() {
        return this.encode;
    }

    public final Function1<InputStream, Record> getDecode$posthog() {
        return this.decode;
    }

    public final Function1<Record, String> getDescribe$posthog() {
        return this.describe;
    }

    public final Function1<List<? extends Record>, Unit> getSend$posthog() {
        return this.send;
    }

    public final Function1<Integer, Boolean> isRetriableStatusCode$posthog() {
        return this.isRetriableStatusCode;
    }

    public /* synthetic */ EndpointSpec(String str, String str2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function2 function2, Function1 function15, Function1 function16, Function1 function17, Function1 function18, Function1 function19, Function1 function110, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, function1, function12, function13, function14, function2, function15, function16, function17, function18, (i & 2048) != 0 ? new Function1() { // from class: com.posthog.internal.EndpointSpec$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(EndpointSpec._init_$lambda$0(obj));
            }
        } : function19, (i & 4096) != 0 ? new Function1() { // from class: com.posthog.internal.EndpointSpec.2
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(Record record) {
                return null;
            }
        } : function110);
    }

    public final Function1<Record, Boolean> isFatalRecord$posthog() {
        return this.isFatalRecord;
    }

    public final Function1<Record, UUID> getRecordUuid$posthog() {
        return this.recordUuid;
    }

    /* JADX INFO: compiled from: EndpointSpec.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007J(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00052\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007¨\u0006\u0010²\u0006\u0016\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00010\u0012X\u008a\u0084\u0002"}, d2 = {"Lcom/posthog/internal/EndpointSpec$Companion;", "", "<init>", "()V", "batch", "Lcom/posthog/internal/EndpointSpec;", "Lcom/posthog/PostHogEvent;", "config", "Lcom/posthog/PostHogConfig;", "api", "Lcom/posthog/internal/PostHogApi;", "storagePrefix", "", "snapshot", "logs", "Lcom/posthog/logs/PostHogLogRecord;", "posthog", "resourceAttrs", ""}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final EndpointSpec<PostHogEvent> batch(final PostHogConfig config, final PostHogApi api, String storagePrefix) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(api, "api");
            return new EndpointSpec<>("events", storagePrefix, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.batch$lambda$0((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.batch$lambda$1((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.batch$lambda$2((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.batch$lambda$3((PostHogConfig) obj));
                }
            }, new Function2() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EndpointSpec.Companion.batch$lambda$4(config, (PostHogEvent) obj, (OutputStream) obj2);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.batch$lambda$5(config, (InputStream) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.batch$lambda$6((PostHogEvent) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.batch$lambda$7(api, (List) obj);
                }
            }, EndpointSpec$Companion$batch$9.INSTANCE, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(EndpointSpec.Companion.batch$lambda$8((PostHogEvent) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.batch$lambda$9((PostHogEvent) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int batch$lambda$0(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getMaxBatchSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int batch$lambda$1(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getFlushAt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int batch$lambda$2(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getMaxQueueSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int batch$lambda$3(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getFlushIntervalSeconds();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit batch$lambda$4(PostHogConfig postHogConfig, PostHogEvent event, OutputStream stream) throws IOException {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            Writer outputStreamWriter = new OutputStreamWriter(stream, Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            serializer.getGson().toJson(event, new TypeToken<PostHogEvent>() { // from class: com.posthog.internal.EndpointSpec$Companion$batch$lambda$4$$inlined$serialize$1
            }.getType(), bufferedWriter);
            bufferedWriter.flush();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PostHogEvent batch$lambda$5(PostHogConfig postHogConfig, InputStream stream) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            InputStreamReader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
            return (PostHogEvent) serializer.getGson().fromJson(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new TypeToken<PostHogEvent>() { // from class: com.posthog.internal.EndpointSpec$Companion$batch$lambda$5$$inlined$deserialize$1
            }.getType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String batch$lambda$6(PostHogEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            return "Event " + event.getEvent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit batch$lambda$7(PostHogApi postHogApi, List events) throws IOException {
            Intrinsics.checkNotNullParameter(events, "events");
            postHogApi.batch(events);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean batch$lambda$8(PostHogEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFatalExceptionEvent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UUID batch$lambda$9(PostHogEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getUuid();
        }

        @JvmStatic
        public final EndpointSpec<PostHogEvent> snapshot(final PostHogConfig config, final PostHogApi api, String storagePrefix) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(api, "api");
            return new EndpointSpec<>("snapshots", storagePrefix, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.snapshot$lambda$10((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.snapshot$lambda$11((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.snapshot$lambda$12((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.snapshot$lambda$13((PostHogConfig) obj));
                }
            }, new Function2() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EndpointSpec.Companion.snapshot$lambda$14(config, (PostHogEvent) obj, (OutputStream) obj2);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.snapshot$lambda$15(config, (InputStream) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.snapshot$lambda$16((PostHogEvent) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.snapshot$lambda$17(api, (List) obj);
                }
            }, EndpointSpec$Companion$snapshot$9.INSTANCE, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(EndpointSpec.Companion.snapshot$lambda$18((PostHogEvent) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.snapshot$lambda$19((PostHogEvent) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int snapshot$lambda$10(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getMaxBatchSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int snapshot$lambda$11(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getFlushAt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int snapshot$lambda$12(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getMaxQueueSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int snapshot$lambda$13(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getFlushIntervalSeconds();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit snapshot$lambda$14(PostHogConfig postHogConfig, PostHogEvent event, OutputStream stream) throws IOException {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            Writer outputStreamWriter = new OutputStreamWriter(stream, Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            serializer.getGson().toJson(event, new TypeToken<PostHogEvent>() { // from class: com.posthog.internal.EndpointSpec$Companion$snapshot$lambda$14$$inlined$serialize$1
            }.getType(), bufferedWriter);
            bufferedWriter.flush();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PostHogEvent snapshot$lambda$15(PostHogConfig postHogConfig, InputStream stream) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            InputStreamReader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
            return (PostHogEvent) serializer.getGson().fromJson(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new TypeToken<PostHogEvent>() { // from class: com.posthog.internal.EndpointSpec$Companion$snapshot$lambda$15$$inlined$deserialize$1
            }.getType());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String snapshot$lambda$16(PostHogEvent postHogEvent) {
            Intrinsics.checkNotNullParameter(postHogEvent, "<unused var>");
            return "snapshot";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit snapshot$lambda$17(PostHogApi postHogApi, List events) throws IOException {
            Intrinsics.checkNotNullParameter(events, "events");
            postHogApi.snapshot(events);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean snapshot$lambda$18(PostHogEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFatalExceptionEvent();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final UUID snapshot$lambda$19(PostHogEvent it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getUuid();
        }

        private static final Map<String, Object> logs$lambda$21(Lazy<? extends Map<String, ? extends Object>> lazy) {
            return lazy.getValue();
        }

        @JvmStatic
        public final EndpointSpec<PostHogLogRecord> logs(final PostHogConfig config, final PostHogApi api, String storagePrefix) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(api, "api");
            final Lazy lazy = LazyKt.lazy(new Function0() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EndpointSpecKt.access$buildLogsResourceAttributes(config);
                }
            });
            return new EndpointSpec<>("logs", storagePrefix, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.logs$lambda$22((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.logs$lambda$23((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.logs$lambda$24((PostHogConfig) obj));
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Integer.valueOf(EndpointSpec.Companion.logs$lambda$25((PostHogConfig) obj));
                }
            }, new Function2() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EndpointSpec.Companion.logs$lambda$26(config, (PostHogLogRecord) obj, (OutputStream) obj2);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.logs$lambda$28(config, (InputStream) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.logs$lambda$29((PostHogLogRecord) obj);
                }
            }, new Function1() { // from class: com.posthog.internal.EndpointSpec$Companion$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return EndpointSpec.Companion.logs$lambda$30(api, lazy, (List) obj);
                }
            }, EndpointSpec$Companion$logs$9.INSTANCE, null, null, 6144, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int logs$lambda$22(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getLogs().getMaxBatchSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int logs$lambda$23(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getLogs().getFlushAt();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int logs$lambda$24(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getLogs().getMaxBufferSize();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final int logs$lambda$25(PostHogConfig it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.getLogs().getFlushIntervalSeconds();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit logs$lambda$26(PostHogConfig postHogConfig, PostHogLogRecord record, OutputStream stream) throws IOException {
            Intrinsics.checkNotNullParameter(record, "record");
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            Map<String, Object> storageMap$posthog = record.toStorageMap$posthog();
            Writer outputStreamWriter = new OutputStreamWriter(stream, Charsets.UTF_8);
            BufferedWriter bufferedWriter = outputStreamWriter instanceof BufferedWriter ? (BufferedWriter) outputStreamWriter : new BufferedWriter(outputStreamWriter, 8192);
            serializer.getGson().toJson(storageMap$posthog, new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.EndpointSpec$Companion$logs$lambda$26$$inlined$serialize$1
            }.getType(), bufferedWriter);
            bufferedWriter.flush();
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final PostHogLogRecord logs$lambda$28(PostHogConfig postHogConfig, InputStream stream) {
            Intrinsics.checkNotNullParameter(stream, "stream");
            PostHogSerializer serializer = postHogConfig.getSerializer();
            InputStreamReader inputStreamReader = new InputStreamReader(stream, Charsets.UTF_8);
            Map<String, ? extends Object> map = (Map) serializer.getGson().fromJson(inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192), new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.EndpointSpec$Companion$logs$lambda$28$$inlined$deserialize$1
            }.getType());
            if (map != null) {
                return PostHogLogRecord.INSTANCE.fromStorageMap$posthog(map);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String logs$lambda$29(PostHogLogRecord postHogLogRecord) {
            Intrinsics.checkNotNullParameter(postHogLogRecord, "<unused var>");
            return "log";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit logs$lambda$30(PostHogApi postHogApi, Lazy lazy, List records) throws IOException {
            Intrinsics.checkNotNullParameter(records, "records");
            postHogApi.sendLogs$posthog(records, logs$lambda$21(lazy));
            return Unit.INSTANCE;
        }
    }
}
