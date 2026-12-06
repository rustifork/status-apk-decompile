package com.posthog.internal.surveys;

import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.apache.commons.codec.language.Soundex;

/* JADX INFO: compiled from: SurveyLanguageDetection.kt */
/* JADX INFO: loaded from: classes14.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\u001a6\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u0016\u0010\u0003\u001a\u0012\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0007\u001a0\u0010\u0007\u001a\u0004\u0018\u00010\u0001\"\u0004\b\u0000\u0010\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002H\b\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0007\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"detectSurveyLanguage", "", "overrideLanguage", "personProperties", "", "", "deviceLocale", "findBestTranslationMatch", "T", "translations", "targetLanguage", "PERSON_PROPERTY_LANGUAGE", "posthog"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class SurveyLanguageDetectionKt {
    private static final String PERSON_PROPERTY_LANGUAGE = "language";

    public static final String detectSurveyLanguage(String str, Map<String, ? extends Object> map, String str2) {
        String string;
        String string2;
        String string3;
        if (str != null && (string3 = StringsKt.trim((CharSequence) str).toString()) != null) {
            if (string3.length() <= 0) {
                string3 = null;
            }
            if (string3 != null) {
                return string3;
            }
        }
        Object obj = map != null ? map.get(PERSON_PROPERTY_LANGUAGE) : null;
        String str3 = obj instanceof String ? (String) obj : null;
        if (str3 != null && (string2 = StringsKt.trim((CharSequence) str3).toString()) != null) {
            if (string2.length() <= 0) {
                string2 = null;
            }
            if (string2 != null) {
                return string2;
            }
        }
        if (str2 != null && (string = StringsKt.trim((CharSequence) str2).toString()) != null) {
            if (string.length() <= 0) {
                string = null;
            }
            if (string != null) {
                return string;
            }
        }
        return null;
    }

    public static final <T> String findBestTranslationMatch(final Map<String, ? extends T> map, String str) {
        String str2;
        if (map != null && !map.isEmpty() && (str2 = str) != null && !StringsKt.isBlank(str2)) {
            String lowerCase = str.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Function1 function1 = new Function1() { // from class: com.posthog.internal.surveys.SurveyLanguageDetectionKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SurveyLanguageDetectionKt.findBestTranslationMatch$lambda$7(map, (String) obj);
                }
            };
            String str3 = (String) function1.invoke(lowerCase);
            if (str3 != null) {
                return str3;
            }
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase, Soundex.SILENT_MARKER, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0) {
                String strSubstring = lowerCase.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String str4 = (String) function1.invoke(strSubstring);
                if (str4 != null) {
                    return str4;
                }
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String findBestTranslationMatch$lambda$7(Map map, String target) {
        Object next;
        Intrinsics.checkNotNullParameter(target, "target");
        Iterator it = map.keySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String lowerCase = ((String) next).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.areEqual(lowerCase, target)) {
                break;
            }
        }
        return (String) next;
    }
}
