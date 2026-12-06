package io.bidmachine.utils;

import io.ktor.http.ContentDisposition;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0002\u0010\u0010\n\u0002\u0010\u0007\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\u0010\u001c\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0000\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0006\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0007\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\b\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\t\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u0003\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\n\u001a\n\u0010\u0004\u001a\u00020\u0005*\u00020\u000b\u001a\u000e\u0010\u0004\u001a\u00020\u0005*\u0006\u0012\u0002\b\u00030\f\u001a\u0014\u0010\u0004\u001a\u00020\u0005*\f\u0012\u0004\u0012\u00020\u000b\u0012\u0002\b\u00030\r\u001a\u000e\u0010\u000e\u001a\u00020\u000f*\u0004\u0018\u00010\u000fH\u0002¨\u0006\u0010"}, d2 = {"createBigEndianBuffer", "Ljava/nio/ByteBuffer;", ContentDisposition.Parameters.Size, "", "protoSerialize", "", "", "", "", "", "", "", "", "", "toJsonValue", "", "bidmachine-android-sdk_ba_3_7_1"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class ProtoSerializerKt {
    private static final ByteBuffer createBigEndianBuffer(int i) {
        ByteBuffer byteBufferOrder = ByteBuffer.allocate(i).order(ByteOrder.BIG_ENDIAN);
        Intrinsics.checkNotNullExpressionValue(byteBufferOrder, "allocate(size).order(ByteOrder.BIG_ENDIAN)");
        return byteBufferOrder;
    }

    public static final byte[] protoSerialize(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = str.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    private static final Object toJsonValue(Object obj) throws JSONException {
        if (obj == null) {
            Object NULL = JSONObject.NULL;
            Intrinsics.checkNotNullExpressionValue(NULL, "NULL");
            return NULL;
        }
        if (!(obj instanceof JSONObject ? true : obj instanceof JSONArray)) {
            if (obj instanceof Map) {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if (key instanceof String) {
                        jSONObject.put((String) key, toJsonValue(value));
                    }
                }
                return jSONObject;
            }
            if (obj instanceof Iterable) {
                JSONArray jSONArray = new JSONArray();
                Iterator it = ((Iterable) obj).iterator();
                while (it.hasNext()) {
                    jSONArray.put(toJsonValue(it.next()));
                }
                return jSONArray;
            }
            if (obj instanceof Object[]) {
                return toJsonValue(ArraysKt.asIterable((Object[]) obj));
            }
            if (obj instanceof Enum) {
                return ((Enum) obj).name();
            }
            if (!(obj instanceof Boolean ? true : obj instanceof Number ? true : obj instanceof String)) {
                Object objWrap = JSONObject.wrap(obj);
                if (objWrap == null) {
                    objWrap = JSONObject.NULL;
                }
                Intrinsics.checkNotNullExpressionValue(objWrap, "JSONObject.wrap(this) ?: JSONObject.NULL");
                return objWrap;
            }
        }
        return obj;
    }

    public static final byte[] protoSerialize(Iterable<?> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        String string = toJsonValue(iterable).toString();
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = string.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final byte[] protoSerialize(Map<String, ?> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        String string = toJsonValue(map).toString();
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = string.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final byte[] protoSerialize(Enum<?> r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        String strName = r2.name();
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes = strName.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    public static final byte[] protoSerialize(float f) {
        byte[] bArrArray = createBigEndianBuffer(4).putFloat(f).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "createBigEndianBuffer(Fl…S).putFloat(this).array()");
        return bArrArray;
    }

    public static final byte[] protoSerialize(double d) {
        byte[] bArrArray = createBigEndianBuffer(8).putDouble(d).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "createBigEndianBuffer(Do…).putDouble(this).array()");
        return bArrArray;
    }

    public static final byte[] protoSerialize(int i) {
        byte[] bArrArray = createBigEndianBuffer(4).putInt(i).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "createBigEndianBuffer(In…TES).putInt(this).array()");
        return bArrArray;
    }

    public static final byte[] protoSerialize(long j) {
        byte[] bArrArray = createBigEndianBuffer(8).putLong(j).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "createBigEndianBuffer(Lo…ES).putLong(this).array()");
        return bArrArray;
    }

    public static final byte[] protoSerialize(boolean z) {
        return protoSerialize(z ? 1 : 0);
    }
}
