package com.tiktok.open.sdk.core.constants;

import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0003\u0004B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/tiktok/open/sdk/core/constants/Constants;", "", "()V", "BaseError", "TIKTOK", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class Constants {
    public static final Constants INSTANCE = new Constants();

    /* JADX INFO: compiled from: Constants.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/tiktok/open/sdk/core/constants/Constants$BaseError;", "", "()V", "CANCELLED", "", "ERROR_DENIED", "ERROR_UNKNOWN", "FAILED", "OK", "UNSUPPORTED", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class BaseError {
        public static final int CANCELLED = -3;
        public static final int ERROR_DENIED = -2;
        public static final int ERROR_UNKNOWN = -1;
        public static final int FAILED = -4;
        public static final BaseError INSTANCE = new BaseError();
        public static final int OK = 0;
        public static final int UNSUPPORTED = -5;

        private BaseError() {
        }
    }

    private Constants() {
    }

    /* JADX INFO: compiled from: Constants.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tiktok/open/sdk/core/constants/Constants$TIKTOK;", "", "()V", "AUTH_ACTIVITY_NAME", "", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class TIKTOK {
        public static final String AUTH_ACTIVITY_NAME = "openauthorize.AwemeAuthorizedActivity";
        public static final TIKTOK INSTANCE = new TIKTOK();

        private TIKTOK() {
        }
    }
}
