package com.posthog.internal;

import com.mbridge.msdk.foundation.download.database.DownloadModel;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LocalEvaluationApiResponse.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B%\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/posthog/internal/LocalEvaluationApiResponse;", "", "result", "Lcom/posthog/internal/LocalEvaluationResponse;", DownloadModel.ETAG, "", "wasModified", "", "<init>", "(Lcom/posthog/internal/LocalEvaluationResponse;Ljava/lang/String;Z)V", "getResult", "()Lcom/posthog/internal/LocalEvaluationResponse;", "getEtag", "()Ljava/lang/String;", "getWasModified", "()Z", "Companion", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LocalEvaluationApiResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String etag;
    private final LocalEvaluationResponse result;
    private final boolean wasModified;

    public /* synthetic */ LocalEvaluationApiResponse(LocalEvaluationResponse localEvaluationResponse, String str, boolean z, DefaultConstructorMarker defaultConstructorMarker) {
        this(localEvaluationResponse, str, z);
    }

    private LocalEvaluationApiResponse(LocalEvaluationResponse localEvaluationResponse, String str, boolean z) {
        this.result = localEvaluationResponse;
        this.etag = str;
        this.wasModified = z;
    }

    public final LocalEvaluationResponse getResult() {
        return this.result;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final boolean getWasModified() {
        return this.wasModified;
    }

    /* JADX INFO: compiled from: LocalEvaluationApiResponse.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u001a\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\u000b"}, d2 = {"Lcom/posthog/internal/LocalEvaluationApiResponse$Companion;", "", "<init>", "()V", "notModified", "Lcom/posthog/internal/LocalEvaluationApiResponse;", DownloadModel.ETAG, "", "success", "result", "Lcom/posthog/internal/LocalEvaluationResponse;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final LocalEvaluationApiResponse notModified(String etag) {
            return new LocalEvaluationApiResponse(null, etag, false, 0 == true ? 1 : 0);
        }

        public final LocalEvaluationApiResponse success(LocalEvaluationResponse result, String etag) {
            return new LocalEvaluationApiResponse(result, etag, true, null);
        }
    }
}
