package com.apollographql.apollo.api.internal;

import com.apollographql.apollo.api.Error;
import com.apollographql.apollo.api.json.JsonReader;
import com.apollographql.apollo.api.json.JsonReaders;
import com.mbridge.msdk.MBridgeConstans;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResponseParser.kt */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0002\u001a\u0014\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004*\u00020\u0002H\u0002\u001a\u0014\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004*\u00020\u0002H\u0002\u001a\f\u0010\b\u001a\u00020\u0007*\u00020\u0002H\u0002\u001a\u0012\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004*\u00020\u0002H\u0007¨\u0006\n"}, d2 = {"readError", "Lcom/apollographql/apollo/api/Error;", "Lcom/apollographql/apollo/api/json/JsonReader;", "readPath", "", "", "readErrorLocations", "Lcom/apollographql/apollo/api/Error$Location;", "readErrorLocation", "readErrors", "apollo-api"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ResponseParserKt {

    /* JADX INFO: compiled from: ResponseParser.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[JsonReader.Token.values().length];
            try {
                iArr[JsonReader.Token.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[JsonReader.Token.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Error readError(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        String str = "";
        List<Error.Location> errorLocations = null;
        List<Object> path = null;
        Map map = null;
        LinkedHashMap linkedHashMap = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            switch (strNextName.hashCode()) {
                case -1809421292:
                    if (!strNextName.equals("extensions")) {
                        if (linkedHashMap == null) {
                            linkedHashMap = new LinkedHashMap();
                        }
                        linkedHashMap.put(strNextName, JsonReaders.readAny(jsonReader));
                    } else {
                        Object any = JsonReaders.readAny(jsonReader);
                        map = !(any instanceof Map) ? null : (Map) any;
                    }
                    break;
                case -1197189282:
                    if (!strNextName.equals("locations")) {
                        if (linkedHashMap == null) {
                        }
                        linkedHashMap.put(strNextName, JsonReaders.readAny(jsonReader));
                    } else {
                        errorLocations = readErrorLocations(jsonReader);
                    }
                    break;
                case 3433509:
                    if (!strNextName.equals(MBridgeConstans.DYNAMIC_VIEW_WX_PATH)) {
                        if (linkedHashMap == null) {
                        }
                        linkedHashMap.put(strNextName, JsonReaders.readAny(jsonReader));
                    } else {
                        path = readPath(jsonReader);
                    }
                    break;
                case 954925063:
                    if (!strNextName.equals("message")) {
                        if (linkedHashMap == null) {
                        }
                        linkedHashMap.put(strNextName, JsonReaders.readAny(jsonReader));
                    } else {
                        String strNextString = jsonReader.nextString();
                        str = strNextString != null ? strNextString : "";
                    }
                    break;
                default:
                    if (linkedHashMap == null) {
                    }
                    linkedHashMap.put(strNextName, JsonReaders.readAny(jsonReader));
                    break;
            }
        }
        jsonReader.endObject();
        return new Error(str, errorLocations, path, map, linkedHashMap);
    }

    private static final List<Object> readPath(JsonReader jsonReader) throws IOException {
        if (jsonReader.getPeekedToken() == JsonReader.Token.NULL) {
            return (List) jsonReader.nextNull();
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[jsonReader.getPeekedToken().ordinal()];
            if (i == 1 || i == 2) {
                arrayList.add(Integer.valueOf(jsonReader.nextInt()));
            } else {
                String strNextString = jsonReader.nextString();
                Intrinsics.checkNotNull(strNextString);
                arrayList.add(strNextString);
            }
        }
        jsonReader.endArray();
        return arrayList;
    }

    private static final List<Error.Location> readErrorLocations(JsonReader jsonReader) throws IOException {
        if (jsonReader.getPeekedToken() == JsonReader.Token.NULL) {
            return (List) jsonReader.nextNull();
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(readErrorLocation(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }

    private static final Error.Location readErrorLocation(JsonReader jsonReader) throws IOException {
        jsonReader.beginObject();
        int iNextInt = -1;
        int iNextInt2 = -1;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (Intrinsics.areEqual(strNextName, "line")) {
                iNextInt = jsonReader.nextInt();
            } else if (Intrinsics.areEqual(strNextName, "column")) {
                iNextInt2 = jsonReader.nextInt();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return new Error.Location(iNextInt, iNextInt2);
    }

    public static final List<Error> readErrors(JsonReader jsonReader) throws IOException {
        Intrinsics.checkNotNullParameter(jsonReader, "<this>");
        if (jsonReader.getPeekedToken() == JsonReader.Token.NULL) {
            jsonReader.nextNull();
            return CollectionsKt.emptyList();
        }
        jsonReader.beginArray();
        ArrayList arrayList = new ArrayList();
        while (jsonReader.hasNext()) {
            arrayList.add(readError(jsonReader));
        }
        jsonReader.endArray();
        return arrayList;
    }
}
