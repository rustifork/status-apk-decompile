package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.content.Context;
import android.text.TextUtils;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import io.bidmachine.core.Logger;
import io.bidmachine.internal.AbstractC6223s;
import io.bidmachine.rendering.measurer.HtmlMeasurer;
import io.bidmachine.rendering.measurer.MeasurerFactory;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AdMeasurerFactory implements MeasurerFactory {
    static final String JAVA_SCRIPT_RESOURCE_URL = "java_script_resource_url";
    static final String OM = "om";
    static final String SKIP_OFFSET = "skip_offset";
    static final String VENDOR = "vendor";
    static final String VERIFICATIONS = "verifications";
    static final String VERIFICATION_PARAMETERS = "verification_parameters";

    static void addVerificationScriptResource(List<VerificationScriptResource> list, String str, String str2, String str3) {
        try {
            URL url = new URL(str);
            list.add((TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str2, url, str3));
        } catch (Throwable th) {
            Logger.w(th);
        }
    }

    static Float getSkipOffsetSec(Map<String, String> map) {
        if (TextUtils.isEmpty(map.get(SKIP_OFFSET))) {
            return null;
        }
        try {
            return Float.valueOf(Long.parseLong(r4) / 1000.0f);
        } catch (Throwable unused) {
            return null;
        }
    }

    static List<VerificationScriptResource> getVerificationScriptResourceList(Map<String, String> map) {
        String str = map.get(VERIFICATIONS);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    addVerificationScriptResource(arrayList, jSONObjectOptJSONObject.optString(JAVA_SCRIPT_RESOURCE_URL), jSONObjectOptJSONObject.optString("vendor"), jSONObjectOptJSONObject.optString(VERIFICATION_PARAMETERS));
                }
            }
            return arrayList;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.bidmachine.rendering.measurer.MeasurerFactory
    public HtmlMeasurer createHtmlMeasurer(Context context, String str, Map<String, String> map) {
        if (str.equalsIgnoreCase(OM) && AbstractC6223s.c()) {
            return new OMHtmlMeasurer();
        }
        return null;
    }

    @Override // io.bidmachine.rendering.measurer.MeasurerFactory
    public VideoMeasurer createVideoMeasurer(Context context, String str, Map<String, String> map) {
        List<VerificationScriptResource> verificationScriptResourceList;
        if (!str.equalsIgnoreCase(OM) || !AbstractC6223s.c() || map == null || map.isEmpty() || (verificationScriptResourceList = getVerificationScriptResourceList(map)) == null || verificationScriptResourceList.isEmpty()) {
            return null;
        }
        return new OMVideoMeasurer(verificationScriptResourceList, getSkipOffsetSec(map));
    }
}
