package com.posthog.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.stream.MalformedJsonException;
import com.posthog.internal.PropertyValue;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogLocalEvaluationDeserializers.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¨\u0006\u0014"}, d2 = {"Lcom/posthog/internal/PropertyValueDeserializer;", "Lcom/google/gson/JsonDeserializer;", "Lcom/posthog/internal/PropertyValue;", "<init>", "()V", "deserialize", "json", "Lcom/google/gson/JsonElement;", "typeOfT", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonDeserializationContext;", "deserializeFlagProperties", "", "Lcom/posthog/internal/FlagProperty;", "array", "Lcom/google/gson/JsonArray;", "deserializeFlagProperty", "jsonObject", "Lcom/google/gson/JsonObject;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PropertyValueDeserializer implements JsonDeserializer<PropertyValue> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.gson.JsonDeserializer
    public PropertyValue deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!json.isJsonArray()) {
            return null;
        }
        JsonArray asJsonArray = json.getAsJsonArray();
        if (asJsonArray.size() == 0) {
            return null;
        }
        JsonElement jsonElement = asJsonArray.get(0);
        if (!jsonElement.isJsonObject()) {
            return null;
        }
        JsonObject asJsonObject = jsonElement.getAsJsonObject();
        if (asJsonObject.has("key")) {
            Intrinsics.checkNotNull(asJsonArray);
            return new PropertyValue.FlagProperties(deserializeFlagProperties(asJsonArray));
        }
        if (asJsonObject.has("type") && asJsonObject.has("values")) {
            Intrinsics.checkNotNull(asJsonArray);
            JsonArray jsonArray = asJsonArray;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                arrayList.add((PropertyGroup) context.deserialize(it.next(), PropertyGroup.class));
            }
            return new PropertyValue.PropertyGroups(arrayList);
        }
        Intrinsics.checkNotNull(asJsonArray);
        return new PropertyValue.FlagProperties(deserializeFlagProperties(asJsonArray));
    }

    private final List<FlagProperty> deserializeFlagProperties(JsonArray array) throws MalformedJsonException {
        FlagProperty flagPropertyDeserializeFlagProperty;
        ArrayList arrayList = new ArrayList();
        for (JsonElement jsonElement : array) {
            if (jsonElement.isJsonObject()) {
                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
                flagPropertyDeserializeFlagProperty = deserializeFlagProperty(asJsonObject);
            } else {
                flagPropertyDeserializeFlagProperty = null;
            }
            if (flagPropertyDeserializeFlagProperty != null) {
                arrayList.add(flagPropertyDeserializeFlagProperty);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final FlagProperty deserializeFlagProperty(JsonObject jsonObject) throws MalformedJsonException {
        String asString;
        Object obj;
        JsonArray asJsonArray;
        String asString2;
        String asString3;
        ArrayList asString4;
        JsonElement jsonElement = jsonObject.get("key");
        ArrayList arrayList = null;
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            return null;
        }
        JsonElement jsonElement2 = jsonObject.get("value");
        if (jsonElement2 == null) {
            obj = null;
        } else if (jsonElement2.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement2.getAsJsonPrimitive();
            if (asJsonPrimitive.isBoolean()) {
                asString4 = Boolean.valueOf(asJsonPrimitive.getAsBoolean());
            } else if (asJsonPrimitive.isNumber()) {
                String asString5 = asJsonPrimitive.getAsString();
                try {
                    try {
                        Intrinsics.checkNotNull(asString5);
                        asString4 = Integer.valueOf(Integer.parseInt(asString5));
                    } catch (NumberFormatException unused) {
                        Intrinsics.checkNotNull(asString5);
                        double d = Double.parseDouble(asString5);
                        if (Double.isInfinite(d) || Double.isNaN(d)) {
                            throw new MalformedJsonException("failed to parse number: " + d);
                        }
                        asString4 = Double.valueOf(d);
                    }
                } catch (NumberFormatException unused2) {
                    Intrinsics.checkNotNull(asString5);
                    asString4 = Long.valueOf(Long.parseLong(asString5));
                }
            } else {
                asString4 = asJsonPrimitive.isString() ? asJsonPrimitive.getAsString() : null;
            }
            obj = asString4;
        } else {
            if (jsonElement2.isJsonArray()) {
                JsonArray asJsonArray2 = jsonElement2.getAsJsonArray();
                Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                JsonArray jsonArray = asJsonArray2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(jsonArray, 10));
                Iterator<JsonElement> it = jsonArray.iterator();
                while (it.hasNext()) {
                    arrayList2.add(it.next().getAsString());
                }
                asString4 = arrayList2;
            }
            obj = asString4;
        }
        JsonElement jsonElement3 = jsonObject.get("operator");
        PropertyOperator propertyOperatorFromStringOrNull = (jsonElement3 == null || (asString3 = jsonElement3.getAsString()) == null) ? null : PropertyOperator.INSTANCE.fromStringOrNull(asString3);
        JsonElement jsonElement4 = jsonObject.get("type");
        PropertyType propertyTypeFromStringOrNull = (jsonElement4 == null || (asString2 = jsonElement4.getAsString()) == null) ? null : PropertyType.INSTANCE.fromStringOrNull(asString2);
        JsonElement jsonElement5 = jsonObject.get("negation");
        Boolean boolValueOf = jsonElement5 != null ? Boolean.valueOf(jsonElement5.getAsBoolean()) : null;
        JsonElement jsonElement6 = jsonObject.get("dependency_chain");
        if (jsonElement6 != null && (asJsonArray = jsonElement6.getAsJsonArray()) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (JsonElement jsonElement7 : asJsonArray) {
                String asString6 = (jsonElement7.isJsonPrimitive() && jsonElement7.getAsJsonPrimitive().isString()) ? jsonElement7.getAsString() : null;
                if (asString6 != null) {
                    arrayList3.add(asString6);
                }
            }
            arrayList = arrayList3;
        }
        return new FlagProperty(asString, obj, propertyOperatorFromStringOrNull, propertyTypeFromStringOrNull, boolValueOf, arrayList);
    }
}
