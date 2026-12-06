package com.posthog.surveys;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SurveyEnums.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\b\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0001\u0012\u0004\u0012\u00020\u00040\bH\u0002¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"enumFromValue", "T", "", "value", "", "values", "", "enumValue", "Lkotlin/Function1;", "(Ljava/lang/String;[Ljava/lang/Enum;Lkotlin/jvm/functions/Function1;)Ljava/lang/Enum;", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SurveyEnumsKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends Enum<T>> T enumFromValue(String str, T[] tArr, Function1<? super T, String> function1) {
        for (T t : tArr) {
            if (Intrinsics.areEqual(function1.invoke(t), str)) {
                return t;
            }
        }
        return null;
    }
}
