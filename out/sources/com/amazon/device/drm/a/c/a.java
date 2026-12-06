package com.amazon.device.drm.a.c;

import com.amazon.device.drm.model.LicenseResponse;
import com.amazon.device.drm.model.RequestId;

/* JADX INFO: compiled from: LicenseResponseBuilder.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RequestId f4438a;
    private LicenseResponse.RequestStatus b;

    public LicenseResponse a() {
        return new LicenseResponse(this);
    }

    public a a(RequestId requestId) {
        this.f4438a = requestId;
        return this;
    }

    public a a(LicenseResponse.RequestStatus requestStatus) {
        this.b = requestStatus;
        return this;
    }

    public RequestId b() {
        return this.f4438a;
    }

    public LicenseResponse.RequestStatus c() {
        return this.b;
    }
}
