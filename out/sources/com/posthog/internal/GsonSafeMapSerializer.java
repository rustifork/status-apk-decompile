package com.posthog.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogConfig;
import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GsonSafeMapSerializer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\b\u0000\u0018\u00002\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ0\u0010\u000b\u001a\u00020\f2\u0016\u0010\r\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J$\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u001c\u0010\u0014\u001a\u00020\f2\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/posthog/internal/GsonSafeMapSerializer;", "Lcom/google/gson/JsonSerializer;", "", "", "", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "mapType", "Ljava/lang/reflect/Type;", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "context", "Lcom/google/gson/JsonSerializationContext;", "safeSerializeValue", "targetValue", "key", "safeSerializeList", "list", "", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonSafeMapSerializer implements JsonSerializer<Map<String, ? extends Object>> {
    private final PostHogConfig config;
    private final Type mapType;

    public GsonSafeMapSerializer(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        Type type = new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.GsonSafeMapSerializer$mapType$1
        }.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        this.mapType = type;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(Map<String, ? extends Object> src, Type typeOfSrc, JsonSerializationContext context) {
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject jsonObject = new JsonObject();
        if (src != null) {
            for (Map.Entry<String, ? extends Object> entry : src.entrySet()) {
                String key = entry.getKey();
                JsonElement jsonElementSafeSerializeValue = safeSerializeValue(entry.getValue(), key, context);
                if (jsonElementSafeSerializeValue != null) {
                    jsonObject.add(key, jsonElementSafeSerializeValue);
                }
            }
        }
        return jsonObject;
    }

    private final JsonElement safeSerializeValue(Object targetValue, String key, JsonSerializationContext context) {
        if (targetValue == null) {
            return null;
        }
        if (targetValue instanceof List) {
            return safeSerializeList((List) targetValue, context);
        }
        if (targetValue instanceof Object[]) {
            return safeSerializeList(ArraysKt.toList((Object[]) targetValue), context);
        }
        if (targetValue instanceof Map) {
            Intrinsics.checkNotNull(targetValue, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any?>");
            return serialize((Map<String, ? extends Object>) targetValue, this.mapType, context);
        }
        try {
            return this.config.getSerializer().getGson().toJsonTree(targetValue);
        } catch (Throwable th) {
            this.config.getLogger().log("Property '" + key + "' with value '" + targetValue + "' cannot be serialized to JSON: " + th + ". This property will be ignored.");
            return null;
        }
    }

    private final JsonElement safeSerializeList(List<?> list, JsonSerializationContext context) {
        JsonElement jsonElementSafeSerializeValue;
        JsonArray jsonArray = new JsonArray();
        for (Object obj : list) {
            if (obj != null && (jsonElementSafeSerializeValue = safeSerializeValue(obj, "list-element", context)) != null) {
                jsonArray.add(jsonElementSafeSerializeValue);
            }
        }
        return jsonArray;
    }
}
