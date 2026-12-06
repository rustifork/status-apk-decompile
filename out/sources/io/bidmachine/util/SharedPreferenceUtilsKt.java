package io.bidmachine.util;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SharedPreferenceUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a#\u0010\u0003\u001a\u00020\u0001*\u00020\u00022\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005¢\u0006\u0002\b\u0007\u001a\u001a\u0010\b\u001a\u00020\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t\u001a#\u0010\r\u001a\u0004\u0018\u00010\t*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u000e\u001a\u001a\u0010\u000f\u001a\u00020\u0010*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0010\u001a\u001a\u0010\u0011\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b\u001a \u0010\u0012\u001a\u0004\u0018\u00010\u000b*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u001a!\u0010\u0013\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0015\u001a!\u0010\u0013\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0016\u001a!\u0010\u0017\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0018\u001a!\u0010\u0017\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010\u0019\u001am\u0010\u001a\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u001b*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u0001H\u001b2A\u0010\u001c\u001a=\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u0007H\u0082\b¢\u0006\u0002\u0010 \u001am\u0010\u001a\u001a\u00020\u0006\"\u0004\b\u0000\u0010\u001b*\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u0001H\u001b2A\u0010\u001c\u001a=\u0012\u0004\u0012\u00020\u0006\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\n\u0012\u0013\u0012\u0011H\u001b¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00010\u001d¢\u0006\u0002\b\u0007H\u0082\b¢\u0006\u0002\u0010!\u001a\u001c\u0010\"\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u001a\u001c\u0010\"\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b\u001a#\u0010#\u001a\u00020\u0001*\u00020\u00022\u0012\u0010$\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0%\"\u00020\u000b¢\u0006\u0002\u0010&\u001a\u0012\u0010#\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\n\u001a\u00020\u000b¨\u0006'"}, d2 = {"clear", "", "Landroid/content/SharedPreferences;", "edit", "editAction", "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "Lkotlin/ExtensionFunctionType;", "optInt", "", "key", "", "defValue", "optIntOrNull", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/Integer;)Ljava/lang/Integer;", "optLong", "", "optString", "optStringOrNull", "putIntOrRemove", "value", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/Integer;)V", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Integer;)Landroid/content/SharedPreferences$Editor;", "putLongOrRemove", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/Long;)V", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Long;)Landroid/content/SharedPreferences$Editor;", "putOrRemove", "T", "action", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "(Landroid/content/SharedPreferences;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Landroid/content/SharedPreferences$Editor;", "putStringOrRemove", "remove", "keys", "", "(Landroid/content/SharedPreferences;[Ljava/lang/String;)V", "bidmachine-android-sdk_bd_3_7_1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class SharedPreferenceUtilsKt {
    public static /* synthetic */ String optStringOrNull$default(SharedPreferences sharedPreferences, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return optStringOrNull(sharedPreferences, str, str2);
    }

    public static final String optStringOrNull(SharedPreferences sharedPreferences, String key, String str) {
        String string;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (sharedPreferences.contains(key) && (string = sharedPreferences.getString(key, str)) != null) {
                return string;
            }
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
        return str;
    }

    public static final String optString(SharedPreferences sharedPreferences, String key, String defValue) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        String strOptStringOrNull = optStringOrNull(sharedPreferences, key, null);
        return strOptStringOrNull == null ? defValue : strOptStringOrNull;
    }

    public static final int optInt(SharedPreferences sharedPreferences, String key, int i) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getInt(key, i);
        }
        Unit unit = Unit.INSTANCE;
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer optIntOrNull(SharedPreferences sharedPreferences, String key, Integer num) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            if (sharedPreferences.contains(key)) {
                Object obj = sharedPreferences.getAll().get(key);
                if (obj instanceof Integer) {
                    numValueOf = (Integer) obj;
                } else {
                    numValueOf = obj instanceof Long ? Integer.valueOf((int) ((Number) obj).longValue()) : num;
                }
            }
        } catch (Throwable unused) {
            numValueOf = null;
        }
        return numValueOf == null ? num : numValueOf;
    }

    public static final long optLong(SharedPreferences sharedPreferences, String key, long j) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getLong(key, j);
        }
        Unit unit = Unit.INSTANCE;
        return j;
    }

    public static final void remove(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        sharedPreferences.edit().remove(key).apply();
    }

    public static final void remove(SharedPreferences sharedPreferences, String... keys) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(keys, "keys");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        for (String str : keys) {
            editorEdit.remove(str);
        }
        editorEdit.apply();
    }

    public static final void clear(SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        for (String key : sharedPreferences.getAll().keySet()) {
            Intrinsics.checkNotNullExpressionValue(key, "key");
            remove(sharedPreferences, key);
        }
    }

    public static final void edit(SharedPreferences sharedPreferences, Function1<? super SharedPreferences.Editor, Unit> editAction) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(editAction, "editAction");
        try {
            SharedPreferences.Editor edit$lambda$9$lambda$8 = sharedPreferences.edit();
            Intrinsics.checkNotNullExpressionValue(edit$lambda$9$lambda$8, "edit$lambda$9$lambda$8");
            editAction.invoke(edit$lambda$9$lambda$8);
            edit$lambda$9$lambda$8.apply();
            Unit unit = Unit.INSTANCE;
        } catch (Throwable unused) {
        }
    }

    private static final <T> void putOrRemove(SharedPreferences sharedPreferences, String str, T t, Function3<? super SharedPreferences.Editor, ? super String, ? super T, Unit> function3) {
        if (t == null) {
            remove(sharedPreferences, str);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$13 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$13, "putOrRemove$lambda$13");
        function3.invoke(putOrRemove$lambda$13, str, t);
        putOrRemove$lambda$13.apply();
    }

    private static final <T> SharedPreferences.Editor putOrRemove(SharedPreferences.Editor editor, String str, T t, Function3<? super SharedPreferences.Editor, ? super String, ? super T, Unit> function3) {
        if (t == null) {
            editor.remove(str);
            return editor;
        }
        function3.invoke(editor, str, t);
        return editor;
    }

    public static final void putStringOrRemove(SharedPreferences sharedPreferences, String key, String str) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$13 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$13, "putOrRemove$lambda$13");
        putOrRemove$lambda$13.putString(key, str);
        putOrRemove$lambda$13.apply();
    }

    public static final void putIntOrRemove(SharedPreferences sharedPreferences, String key, Integer num) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (num == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$13 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$13, "putOrRemove$lambda$13");
        putOrRemove$lambda$13.putInt(key, num.intValue());
        putOrRemove$lambda$13.apply();
    }

    public static final void putLongOrRemove(SharedPreferences sharedPreferences, String key, Long l) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (l == null) {
            remove(sharedPreferences, key);
            return;
        }
        SharedPreferences.Editor putOrRemove$lambda$13 = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(putOrRemove$lambda$13, "putOrRemove$lambda$13");
        putOrRemove$lambda$13.putLong(key, l.longValue());
        putOrRemove$lambda$13.apply();
    }

    public static final SharedPreferences.Editor putStringOrRemove(SharedPreferences.Editor editor, String key, String str) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            editor.putString(key, str);
            return editor;
        }
        editor.remove(key);
        return editor;
    }

    public static final SharedPreferences.Editor putIntOrRemove(SharedPreferences.Editor editor, String key, Integer num) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (num != null) {
            editor.putInt(key, num.intValue());
            return editor;
        }
        editor.remove(key);
        return editor;
    }

    public static final SharedPreferences.Editor putLongOrRemove(SharedPreferences.Editor editor, String key, Long l) {
        Intrinsics.checkNotNullParameter(editor, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (l != null) {
            editor.putLong(key, l.longValue());
            return editor;
        }
        editor.remove(key);
        return editor;
    }
}
