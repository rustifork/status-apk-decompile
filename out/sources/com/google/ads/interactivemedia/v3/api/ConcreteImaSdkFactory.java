package com.google.ads.interactivemedia.v3.api;

/* JADX INFO: compiled from: ImaSdkFactory.java */
/* JADX INFO: loaded from: classes9.dex */
class ConcreteImaSdkFactory extends ImaSdkFactory {
    ConcreteImaSdkFactory() {
    }

    @Override // com.google.ads.interactivemedia.v3.api.ImaSdkFactory
    public ImaSdkSettings createImaSdkSettings() {
        return new ConcreteImaSdkSettings();
    }
}
