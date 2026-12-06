package n.o.t.i.f.e.e;

import android.graphics.Color;
import android.os.Bundle;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f11306a;

    public d(Bundle bundle) {
        this.f11306a = bundle;
    }

    public Integer a() {
        if (this.f11306a.containsKey("lightColor")) {
            return Integer.valueOf(Color.parseColor(this.f11306a.getString("lightColor")));
        }
        return null;
    }
}
