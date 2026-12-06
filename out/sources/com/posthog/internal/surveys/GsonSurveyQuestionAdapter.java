package com.posthog.internal.surveys;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.posthog.PostHogConfig;
import com.posthog.surveys.LinkSurveyQuestion;
import com.posthog.surveys.MultipleSurveyQuestion;
import com.posthog.surveys.OpenSurveyQuestion;
import com.posthog.surveys.RatingSurveyQuestion;
import com.posthog.surveys.SingleSurveyQuestion;
import com.posthog.surveys.SurveyQuestion;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GsonSurveyQuestionAdapter.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\"\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0012H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/posthog/internal/surveys/GsonSurveyQuestionAdapter;", "Lcom/google/gson/JsonSerializer;", "Lcom/posthog/surveys/SurveyQuestion;", "Lcom/google/gson/JsonDeserializer;", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "serialize", "Lcom/google/gson/JsonElement;", "src", "typeOfSrc", "Ljava/lang/reflect/Type;", "context", "Lcom/google/gson/JsonSerializationContext;", "deserialize", "json", "typeOfT", "Lcom/google/gson/JsonDeserializationContext;", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class GsonSurveyQuestionAdapter implements JsonSerializer<SurveyQuestion>, JsonDeserializer<SurveyQuestion> {
    private final PostHogConfig config;

    public GsonSurveyQuestionAdapter(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @Override // com.google.gson.JsonSerializer
    public JsonElement serialize(SurveyQuestion src, Type typeOfSrc, JsonSerializationContext context) {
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
    public SurveyQuestion deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            String asString = json.getAsJsonObject().get("type").getAsString();
            if (asString != null) {
                switch (asString.hashCode()) {
                    case -938102371:
                        if (asString.equals("rating")) {
                            return (SurveyQuestion) context.deserialize(json, RatingSurveyQuestion.class);
                        }
                        break;
                    case 3321850:
                        if (asString.equals("link")) {
                            return (SurveyQuestion) context.deserialize(json, LinkSurveyQuestion.class);
                        }
                        break;
                    case 3417674:
                        if (asString.equals("open")) {
                            return (SurveyQuestion) context.deserialize(json, OpenSurveyQuestion.class);
                        }
                        break;
                    case 1669382832:
                        if (asString.equals("multiple_choice")) {
                            return (SurveyQuestion) context.deserialize(json, MultipleSurveyQuestion.class);
                        }
                        break;
                    case 1770845560:
                        if (asString.equals("single_choice")) {
                            return (SurveyQuestion) context.deserialize(json, SingleSurveyQuestion.class);
                        }
                        break;
                }
            }
            return null;
        } catch (Throwable th) {
            this.config.getLogger().log(json.getAsString() + " isn't a known type: " + th + '.');
            return null;
        }
    }
}
