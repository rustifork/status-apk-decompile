package com.posthog.internal;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.posthog.PostHogConfig;
import com.posthog.internal.replay.GsonRREventTypeSerializer;
import com.posthog.internal.replay.GsonRRIncrementalSourceSerializer;
import com.posthog.internal.replay.GsonRRMouseInteractionsSerializer;
import com.posthog.internal.replay.RREventType;
import com.posthog.internal.replay.RRIncrementalSource;
import com.posthog.internal.replay.RRMouseInteraction;
import com.posthog.internal.surveys.GsonSurveyAppearancePositionAdapter;
import com.posthog.internal.surveys.GsonSurveyAppearanceWidgetTypeAdapter;
import com.posthog.internal.surveys.GsonSurveyMatchTypeAdapter;
import com.posthog.internal.surveys.GsonSurveyQuestionAdapter;
import com.posthog.internal.surveys.GsonSurveyQuestionBranchingAdapter;
import com.posthog.internal.surveys.GsonSurveyQuestionTypeAdapter;
import com.posthog.internal.surveys.GsonSurveyRatingDisplayTypeAdapter;
import com.posthog.internal.surveys.GsonSurveyScheduleAdapter;
import com.posthog.internal.surveys.GsonSurveyTextContentTypeAdapter;
import com.posthog.internal.surveys.GsonSurveyTypeAdapter;
import com.posthog.surveys.SurveyAppearancePosition;
import com.posthog.surveys.SurveyAppearanceWidgetType;
import com.posthog.surveys.SurveyMatchType;
import com.posthog.surveys.SurveyQuestion;
import com.posthog.surveys.SurveyQuestionBranching;
import com.posthog.surveys.SurveyQuestionType;
import com.posthog.surveys.SurveyRatingDisplayType;
import com.posthog.surveys.SurveySchedule;
import com.posthog.surveys.SurveyTextContentType;
import com.posthog.surveys.SurveyType;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PostHogSerializer.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J&\u0010\n\u001a\u00020\u000b\"\u0006\b\u0000\u0010\f\u0018\u00012\u0006\u0010\r\u001a\u0002H\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086\b¢\u0006\u0002\u0010\u0010J\u001e\u0010\u0011\u001a\u0002H\f\"\u0006\b\u0000\u0010\f\u0018\u00012\u0006\u0010\u0012\u001a\u00020\u0013H\u0086\b¢\u0006\u0002\u0010\u0014J%\u0010\u0015\u001a\n\u0012\u0004\u0012\u0002H\f\u0018\u00010\u0016\"\u0006\b\u0000\u0010\f\u0018\u00012\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0086\bJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\r\u001a\u00020\u0001R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001c"}, d2 = {"Lcom/posthog/internal/PostHogSerializer;", "", "config", "Lcom/posthog/PostHogConfig;", "<init>", "(Lcom/posthog/PostHogConfig;)V", "gson", "Lcom/google/gson/Gson;", "getGson", "()Lcom/google/gson/Gson;", "serialize", "", "T", "value", "writer", "Ljava/io/Writer;", "(Ljava/lang/Object;Ljava/io/Writer;)V", "deserialize", "reader", "Ljava/io/Reader;", "(Ljava/io/Reader;)Ljava/lang/Object;", "deserializeList", "", "list", "deserializeString", "json", "", "serializeObject", "posthog"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PostHogSerializer {
    private final PostHogConfig config;
    private final Gson gson;

    public PostHogSerializer(PostHogConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.setObjectToNumberStrategy(new GsonNumberPolicy());
        gsonBuilder.registerTypeAdapter(Date.class, new GsonDateTypeAdapter(config));
        GsonSafeMapSerializer gsonSafeMapSerializer = new GsonSafeMapSerializer(config);
        gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, ? extends Object>>() { // from class: com.posthog.internal.PostHogSerializer$gson$1$1
        }.getType(), gsonSafeMapSerializer);
        gsonBuilder.registerTypeAdapter(new TypeToken<Map<String, Object>>() { // from class: com.posthog.internal.PostHogSerializer$gson$1$2
        }.getType(), gsonSafeMapSerializer).setLenient();
        gsonBuilder.registerTypeAdapter(RREventType.class, new GsonRREventTypeSerializer(config));
        gsonBuilder.registerTypeAdapter(RRIncrementalSource.class, new GsonRRIncrementalSourceSerializer(config));
        gsonBuilder.registerTypeAdapter(RRMouseInteraction.class, new GsonRRMouseInteractionsSerializer(config));
        gsonBuilder.registerTypeAdapter(SurveyAppearancePosition.class, new GsonSurveyAppearancePositionAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyAppearanceWidgetType.class, new GsonSurveyAppearanceWidgetTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyMatchType.class, new GsonSurveyMatchTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyQuestionType.class, new GsonSurveyQuestionTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyRatingDisplayType.class, new GsonSurveyRatingDisplayTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveySchedule.class, new GsonSurveyScheduleAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyTextContentType.class, new GsonSurveyTextContentTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyType.class, new GsonSurveyTypeAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyQuestion.class, new GsonSurveyQuestionAdapter(config));
        gsonBuilder.registerTypeAdapter(SurveyQuestionBranching.class, new GsonSurveyQuestionBranchingAdapter(config));
        gsonBuilder.registerTypeAdapter(PropertyGroup.class, new PropertyGroupDeserializer());
        gsonBuilder.registerTypeAdapter(PropertyValue.class, new GsonPropertyValueAdapter());
        gsonBuilder.registerTypeAdapter(PropertyOperator.class, new GsonPropertyOperatorAdapter());
        gsonBuilder.registerTypeAdapter(PropertyType.class, new GsonPropertyTypeAdapter());
        Gson gsonCreate = gsonBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        this.gson = gsonCreate;
    }

    public final Gson getGson() {
        return this.gson;
    }

    public final /* synthetic */ <T> void serialize(T value, Writer writer) throws JsonIOException, IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Gson gson = getGson();
        Intrinsics.needClassReification();
        gson.toJson(value, new TypeToken<T>() { // from class: com.posthog.internal.PostHogSerializer.serialize.1
        }.getType(), writer);
        writer.flush();
    }

    public final /* synthetic */ <T> T deserialize(Reader reader) throws JsonSyntaxException, JsonIOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Gson gson = getGson();
        Intrinsics.needClassReification();
        return (T) gson.fromJson(reader, new TypeToken<T>() { // from class: com.posthog.internal.PostHogSerializer.deserialize.1
        }.getType());
    }

    public final /* synthetic */ <T> List<T> deserializeList(List<?> list) throws JsonSyntaxException, JsonIOException {
        Intrinsics.checkNotNullParameter(list, "list");
        JsonElement jsonTree = getGson().toJsonTree(list);
        Gson gson = getGson();
        Intrinsics.needClassReification();
        return (List) gson.fromJson(jsonTree, new TypeToken<List<? extends T>>() { // from class: com.posthog.internal.PostHogSerializer.deserializeList.1
        }.getType());
    }

    public final Object deserializeString(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        return this.gson.fromJson(json, Object.class);
    }

    public final String serializeObject(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return this.gson.toJson(value, Object.class);
    }
}
