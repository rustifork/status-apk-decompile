package com.posthog.internal.surveys;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.posthog.PostHogConfig;
import com.posthog.surveys.SurveyQuestionBranching;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: GsonSurveyQuestionBranchingAdapter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/posthog/internal/surveys/GsonSurveyQuestionBranchingAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/posthog/surveys/SurveyQuestionBranching;", "Lcom/google/gson/JsonDeserializer;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "deserialize", "json", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonSurveyQuestionBranchingAdapter implements JsonSerializer<SurveyQuestionBranching>, JsonDeserializer<SurveyQuestionBranching> {
    private final PostHogConfig config;

    public GsonSurveyQuestionBranchingAdapter(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(SurveyQuestionBranching src, Type typeOfSrc, JsonSerializationContext context) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(typeOfSrc, "typeOfSrc");
        Intrinsics.checkNotNullParameter(context, "context");
        JsonElement jsonElementSerialize = context.serialize(src, typeOfSrc);
        Intrinsics.checkNotNullExpressionValue(jsonElementSerialize, "serialize(...)");
        return jsonElementSerialize;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.gson.JsonDeserializer
    public SurveyQuestionBranching deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        LinkedHashMap linkedHashMapEmptyMap;
        Set<Map.Entry<String, JsonElement>> setEntrySet;
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            JsonObject asJsonObject = json.getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("type");
            String asString = jsonElement != null ? jsonElement.getAsString() : null;
            if (asString != null) {
                switch (asString.hashCode()) {
                    case -1044020302:
                        if (asString.equals("next_question")) {
                            return SurveyQuestionBranching.Next.INSTANCE;
                        }
                        break;
                    case -417940397:
                        if (asString.equals("specific_question")) {
                            JsonElement jsonElement2 = asJsonObject.get(FirebaseAnalytics.Param.INDEX);
                            return new SurveyQuestionBranching.SpecificQuestion(jsonElement2 != null ? jsonElement2.getAsInt() : 0);
                        }
                        break;
                    case 100571:
                        if (asString.equals("end")) {
                            return SurveyQuestionBranching.End.INSTANCE;
                        }
                        break;
                    case 423384629:
                        if (asString.equals("response_based")) {
                            JsonElement jsonElement3 = asJsonObject.get("responseValues");
                            JsonObject asJsonObject2 = jsonElement3 != null ? jsonElement3.getAsJsonObject() : null;
                            if (asJsonObject2 == null || (setEntrySet = asJsonObject2.entrySet()) == null) {
                                linkedHashMapEmptyMap = MapsKt.emptyMap();
                            } else {
                                Set<Map.Entry<String, JsonElement>> set = setEntrySet;
                                linkedHashMapEmptyMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(set, 10)), 16));
                                Iterator<T> it = set.iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Pair pair = TuplesKt.to(entry.getKey(), (((JsonElement) entry.getValue()).isJsonPrimitive() && ((JsonElement) entry.getValue()).getAsJsonPrimitive().isNumber()) ? Integer.valueOf(((JsonElement) entry.getValue()).getAsInt()) : (((JsonElement) entry.getValue()).isJsonPrimitive() && ((JsonElement) entry.getValue()).getAsJsonPrimitive().isString()) ? ((JsonElement) entry.getValue()).getAsString() : ((JsonElement) entry.getValue()).toString());
                                    linkedHashMapEmptyMap.put(pair.getFirst(), pair.getSecond());
                                }
                            }
                            return new SurveyQuestionBranching.ResponseBased(linkedHashMapEmptyMap);
                        }
                        break;
                }
            }
            this.config.getLogger().log("Unknown branching type: " + asString);
            return null;
        } catch (Throwable th) {
            this.config.getLogger().log(json + " isn't a valid SurveyQuestionBranching: " + th + '.');
            return null;
        }
    }
}
