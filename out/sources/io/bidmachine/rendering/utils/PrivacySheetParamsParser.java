package io.bidmachine.rendering.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import io.bidmachine.rendering.model.PrivacySheetParams;
import io.bidmachine.util.UtilsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lio/bidmachine/rendering/utils/PrivacySheetParamsParser;", "", "<init>", "()V", "", "json", "Lio/bidmachine/rendering/model/PrivacySheetParams;", "parseJson", "(Ljava/lang/String;)Lio/bidmachine/rendering/model/PrivacySheetParams;", "typeName", "Lio/bidmachine/rendering/model/PrivacySheetParams$ActionType;", "a", "(Ljava/lang/String;)Lio/bidmachine/rendering/model/PrivacySheetParams$ActionType;", "base64Png", "Landroid/graphics/Bitmap;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "bidmachine-android-sdk_bb_3_7_1"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class PrivacySheetParamsParser {
    public static final PrivacySheetParamsParser INSTANCE = new PrivacySheetParamsParser();

    private PrivacySheetParamsParser() {
    }

    private final PrivacySheetParams.ActionType a(String typeName) {
        for (PrivacySheetParams.ActionType actionType : PrivacySheetParams.ActionType.values()) {
            if (StringsKt.equals(actionType.name(), typeName, true)) {
                return actionType;
            }
        }
        return null;
    }

    private final Bitmap b(String base64Png) {
        Object objM15024constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bytes = base64Png.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDecodeBase64$default = UtilsKt.decodeBase64$default(bytes, 0, 1, (Object) null);
            objM15024constructorimpl = Result.m15024constructorimpl(bArrDecodeBase64$default == null ? null : BitmapFactory.decodeByteArray(bArrDecodeBase64$default, 0, bArrDecodeBase64$default.length));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        return (Bitmap) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }

    @JvmStatic
    public static final PrivacySheetParams parseJson(String json) {
        Object objM15024constructorimpl;
        Intrinsics.checkNotNullParameter(json, "json");
        PrivacySheetParamsParser privacySheetParamsParser = INSTANCE;
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject(json);
            String strOptString = jSONObject.optString("title");
            Intrinsics.checkNotNullExpressionValue(strOptString, "rootObject.optString(\"title\")");
            String strOptString2 = jSONObject.optString("subtitle");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "rootObject.optString(\"subtitle\")");
            String strOptString3 = jSONObject.optString("footer_title");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "rootObject.optString(\"footer_title\")");
            String strOptString4 = jSONObject.optString("footer_text");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "rootObject.optString(\"footer_text\")");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("actions");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            } else {
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "rootObject.optJSONArray(\"actions\") ?: JSONArray()");
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "actionsArray.getJSONObject(i)");
                String strOptString5 = jSONObject2.optString("type");
                Intrinsics.checkNotNullExpressionValue(strOptString5, "actionObject.optString(\"type\")");
                PrivacySheetParams.ActionType actionTypeA = privacySheetParamsParser.a(strOptString5);
                if (actionTypeA != null) {
                    String strOptString6 = jSONObject2.optString("title");
                    Intrinsics.checkNotNullExpressionValue(strOptString6, "actionObject.optString(\"title\")");
                    String strOptString7 = jSONObject2.optString("data");
                    Intrinsics.checkNotNullExpressionValue(strOptString7, "actionObject.optString(\"data\")");
                    String it = jSONObject2.optString(RewardPlus.ICON);
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    if (StringsKt.isBlank(it)) {
                        it = null;
                    }
                    arrayList.add(new PrivacySheetParams.Action(actionTypeA, strOptString6, strOptString7, it != null ? privacySheetParamsParser.b(it) : null));
                }
            }
            objM15024constructorimpl = Result.m15024constructorimpl(new PrivacySheetParams(strOptString, strOptString2, arrayList, strOptString3, strOptString4));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM15024constructorimpl = Result.m15024constructorimpl(ResultKt.createFailure(th));
        }
        return (PrivacySheetParams) (Result.m15030isFailureimpl(objM15024constructorimpl) ? null : objM15024constructorimpl);
    }
}
