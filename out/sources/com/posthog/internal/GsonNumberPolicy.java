package com.posthog.internal;

import com.google.gson.JsonParseException;
import com.google.gson.ToNumberStrategy;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GsonNumberPolicy.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"Lcom/posthog/internal/GsonNumberPolicy;", "Lcom/google/gson/ToNumberStrategy;", "<init>", "()V", "readNumber", "", "reader", "Lcom/google/gson/stream/JsonReader;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonNumberPolicy implements ToNumberStrategy {
    @Override // com.google.gson.ToNumberStrategy
    public Number readNumber(JsonReader reader) throws JsonParseException, IllegalStateException, IOException {
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(reader, "reader");
        String strNextString = reader.nextString();
        try {
            try {
                try {
                    Intrinsics.checkNotNull(strNextString);
                    return Integer.valueOf(Integer.parseInt(strNextString));
                } catch (NumberFormatException e) {
                    throw new JsonParseException("Cannot parse " + strNextString + "; at path " + reader.getPreviousPath(), e);
                }
            } catch (NumberFormatException unused) {
                Intrinsics.checkNotNull(strNextString);
                double d = Double.parseDouble(strNextString);
                if ((Double.isInfinite(d) || Double.isNaN(d)) && !reader.isLenient()) {
                    throw new MalformedJsonException("JSON forbids NaN and infinities: " + d + "; at path " + reader.getPreviousPath());
                }
                numberValueOf = Double.valueOf(d);
                return numberValueOf;
            }
        } catch (NumberFormatException unused2) {
            Intrinsics.checkNotNull(strNextString);
            numberValueOf = Long.valueOf(Long.parseLong(strNextString));
            return numberValueOf;
        }
    }
}
