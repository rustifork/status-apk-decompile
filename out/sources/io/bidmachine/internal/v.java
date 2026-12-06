package io.bidmachine.internal;

import io.bidmachine.util.UtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Lazy f10840a;

    static final class a extends Lambda implements Function0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f10841a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str) {
            super(0);
            this.f10841a = str;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final byte[] invoke() {
            byte[] bytes = this.f10841a.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return bytes;
        }
    }

    public v(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.f10840a = LazyKt.lazy(new a(key));
    }

    private final byte[] a() {
        return (byte[]) this.f10840a.getValue();
    }

    public final String a(byte[] input) {
        Intrinsics.checkNotNullParameter(input, "input");
        if (a().length == 0 || input.length == 0) {
            return "";
        }
        byte[] bArr = new byte[input.length];
        int length = input.length;
        for (int i = 0; i < length; i++) {
            bArr[i] = (byte) (input[i] ^ a()[i % a().length]);
        }
        String strEncodeToStringBase64$default = UtilsKt.encodeToStringBase64$default(bArr, 0, 1, null);
        return strEncodeToStringBase64$default == null ? "" : strEncodeToStringBase64$default;
    }
}
