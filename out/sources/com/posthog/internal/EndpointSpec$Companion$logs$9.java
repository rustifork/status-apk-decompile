package com.posthog.internal;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: EndpointSpec.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
/* synthetic */ class EndpointSpec$Companion$logs$9 extends FunctionReferenceImpl implements Function1<Integer, Boolean> {
    public static final EndpointSpec$Companion$logs$9 INSTANCE = new EndpointSpec$Companion$logs$9();

    EndpointSpec$Companion$logs$9() {
        super(1, EndpointSpecKt.class, "isLogsRetriableStatusCode", "isLogsRetriableStatusCode(I)Z", 1);
    }

    public final Boolean invoke(int i) {
        return Boolean.valueOf(EndpointSpecKt.isLogsRetriableStatusCode(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
        return invoke(num.intValue());
    }
}
