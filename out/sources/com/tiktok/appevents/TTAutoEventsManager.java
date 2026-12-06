package com.tiktok.appevents;

import android.text.TextUtils;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.TTConst;
import com.tiktok.util.TTKeyValueStore;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class TTAutoEventsManager {
    private static final String TAG = "com.tiktok.appevents.TTAutoEventsManager";
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
    private static final SimpleDateFormat timeFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.getDefault());
    private final TTAppEventLogger appEventLogger;
    private final TTKeyValueStore store = new TTKeyValueStore(TikTokBusinessSdk.getApplicationContext());

    public TTAutoEventsManager(TTAppEventLogger appEventLogger) {
        this.appEventLogger = appEventLogger;
    }

    Boolean shouldTrackAppLifecycleEvents(TTConst.AutoEvents event) {
        return Boolean.valueOf(this.appEventLogger.lifecycleTrackEnable && !this.appEventLogger.disabledEvents.contains(event));
    }

    public void trackOnAppOpenEvents() {
        trackFirstInstallEvent();
        track2DayRetentionEvent();
        trackLaunchEvent();
    }

    private void trackFirstInstallEvent() {
        if (this.store.get(TTConst.TTSDK_APP_FIRST_INSTALL) != null) {
            return;
        }
        Date date = new Date();
        HashMap<String, Object> map = new HashMap<>();
        map.put(TTConst.TTSDK_APP_FIRST_INSTALL, timeFormat.format(date));
        if (shouldTrackAppLifecycleEvents(TTConst.AutoEvents.InstallApp).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", "auto");
                this.appEventLogger.track(TTConst.AutoEvents.InstallApp.name, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        this.store.set(map);
    }

    void track2DayRetentionEvent() {
        if (this.store.get(TTConst.TTSDK_APP_2DR_TIME) != null) {
            return;
        }
        String str = this.store.get(TTConst.TTSDK_APP_FIRST_INSTALL);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Date date = timeFormat.parse(str);
            Date date2 = new Date();
            if (shouldTrackAppLifecycleEvents(TTConst.AutoEvents.SecondDayRetention).booleanValue() && isSatisfyRetention(date, date2) && TTAppEventLogger.autoTrackRetentionEnable) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("type", "auto");
                    this.appEventLogger.track(TTConst.AutoEvents.SecondDayRetention.name, jSONObject);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                this.store.set(TTConst.TTSDK_APP_2DR_TIME, timeFormat.format(date2));
            }
        } catch (ParseException unused) {
        }
    }

    private void trackLaunchEvent() {
        if (shouldTrackAppLifecycleEvents(TTConst.AutoEvents.LaunchAPP).booleanValue()) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", "auto");
                this.appEventLogger.track(TTConst.AutoEvents.LaunchAPP.name, jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            this.store.set(TTConst.TTSDK_APP_LAST_LAUNCH, timeFormat.format(new Date()));
        }
    }

    private boolean isSatisfyRetention(Date firstLaunch, Date now) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(firstLaunch);
        calendar.add(5, 1);
        SimpleDateFormat simpleDateFormat = dateFormat;
        return simpleDateFormat.format(calendar.getTime()).equals(simpleDateFormat.format(now));
    }
}
