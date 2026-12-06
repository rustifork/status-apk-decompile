package com.posthog.internal;

import com.facebook.appevents.iap.InAppPurchaseConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;

/* JADX INFO: compiled from: PostHogApiError.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B-\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\u0015\u001a\u00020\u0006H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, d2 = {"Lcom/posthog/internal/PostHogApiError;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "statusCode", "", "message", "", "body", "Lokhttp3/ResponseBody;", "retryAfterSeconds", "<init>", "(ILjava/lang/String;Lokhttp3/ResponseBody;Ljava/lang/Integer;)V", "getStatusCode", "()I", "getMessage", "()Ljava/lang/String;", "getBody", "()Lokhttp3/ResponseBody;", "getRetryAfterSeconds", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", InAppPurchaseConstants.METHOD_TO_STRING, "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogApiError extends RuntimeException {
    private final ResponseBody body;
    private final String message;
    private final Integer retryAfterSeconds;
    private final int statusCode;

    public /* synthetic */ PostHogApiError(int i, String str, ResponseBody responseBody, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, responseBody, (i2 & 8) != 0 ? null : num);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public final ResponseBody getBody() {
        return this.body;
    }

    public final Integer getRetryAfterSeconds() {
        return this.retryAfterSeconds;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostHogApiError(int i, String message, ResponseBody responseBody, Integer num) {
        super(message);
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i;
        this.message = message;
        this.body = responseBody;
        this.retryAfterSeconds = num;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return "PostHogApiError(statusCode=" + this.statusCode + ", message='" + getMessage() + "')";
    }
}
