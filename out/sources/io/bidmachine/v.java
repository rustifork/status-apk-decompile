package io.bidmachine;

import io.bidmachine.models.DataRestrictions;
import io.bidmachine.models.TargetingInfo;

/* JADX INFO: loaded from: classes4.dex */
class v implements InitializationParams {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final TargetingInfo f11292a;
    private final DataRestrictions b;

    v(TargetingParams targetingParams, DataRestrictions dataRestrictions) {
        this.f11292a = new TargetingInfoImpl(targetingParams);
        this.b = dataRestrictions;
    }

    @Override // io.bidmachine.GeneralParams
    public DataRestrictions getDataRestrictions() {
        return this.b;
    }

    @Override // io.bidmachine.GeneralParams
    public TargetingInfo getTargetingInfo() {
        return this.f11292a;
    }

    @Override // io.bidmachine.GeneralParams
    public boolean isTestMode() {
        return k.b().u();
    }
}
