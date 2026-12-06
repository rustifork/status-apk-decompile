package com.posthog.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EndpointSpec.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class EndpointSpec$Companion$snapshot$9 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public static final EndpointSpec$Companion$snapshot$9 INSTANCE = new EndpointSpec$Companion$snapshot$9();

    EndpointSpec$Companion$snapshot$9() {
        super(1, EndpointSpecKt.class, "isEventsRetriableStatusCode", "isEventsRetriableStatusCode(I)Z", 1);
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(EndpointSpecKt.isEventsRetriableStatusCode(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
