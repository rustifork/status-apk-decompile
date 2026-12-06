package com.posthog.internal;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationDeserializers.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J \u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¨\u0006\f"}, d2 = {"Lcom/posthog/internal/PropertyGroupDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/posthog/internal/PropertyGroup;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PropertyGroupDeserializer implements JsonDeserializer<PropertyGroup> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public PropertyGroup deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        LogicalOperator logicalOperator;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonObject asJsonObject = json.getAsJsonObject();
        JsonElement jsonElement = asJsonObject.get("type");
        String asString = jsonElement != null ? jsonElement.getAsString() : null;
        if (Intrinsics.areEqual(asString, "AND")) {
            logicalOperator = LogicalOperator.AND;
        } else {
            logicalOperator = Intrinsics.areEqual(asString, "OR") ? LogicalOperator.OR : null;
        }
        JsonElement jsonElement2 = asJsonObject.get("values");
        return new PropertyGroup(logicalOperator, jsonElement2 != null ? (PropertyValue) context.deserialize(jsonElement2, PropertyValue.class) : null);
    }
}
