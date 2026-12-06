package com.posthog.internal;

import com.google.gson.internal.bind.util.ISO8601Utils;
import java.text.ParsePosition;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogDateUtils.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0012\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001a\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0001H\u0007¨\u0006\u0006"}, d2 = {"parseISO8601Date", "Ljava/util/Date;", "dateString", "", "formatISO8601Date", "date", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class PostHogDateUtilsKt {
    public static final Date parseISO8601Date(String dateString) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        return ISO8601Utils.parse(dateString, new ParsePosition(0));
    }

    public static final String formatISO8601Date(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = ISO8601Utils.format(date, true);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
