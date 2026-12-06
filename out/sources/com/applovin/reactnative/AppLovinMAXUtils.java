package com.applovin.reactnative;

import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
class AppLovinMAXUtils {
    AppLovinMAXUtils() {
    }

    public static Map<String, Object> convertReadbleArrayToHashMap(ReadableArray readableArray) {
        if (readableArray == null || readableArray.size() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        for (int i = 0; i < readableArray.size(); i++) {
            ReadableMap map2 = readableArray.getMap(i);
            String string = map2.getString("key");
            if (AppLovinSdkUtils.isValidString(string) && map2.hasKey("value")) {
                Dynamic dynamic = map2.getDynamic("value");
                ReadableType type = map2.getType("value");
                if (type == ReadableType.String) {
                    map.put(string, dynamic.asString());
                } else if (type == ReadableType.Number) {
                    map.put(string, Double.valueOf(dynamic.asDouble()));
                } else if (type == ReadableType.Boolean) {
                    map.put(string, Boolean.valueOf(dynamic.asBoolean()));
                } else if (type == ReadableType.Null) {
                    map.put(string, null);
                }
            }
        }
        return map;
    }
}
