package app.notifee.core.model;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: loaded from: classes8.dex */
public class NotificationModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Bundle f4254a;

    public NotificationModel(Bundle bundle) {
        this.f4254a = bundle;
    }

    public NotificationAndroidModel a() {
        return NotificationAndroidModel.fromBundle(this.f4254a.getBundle("android"));
    }

    public Integer b() {
        return Integer.valueOf(c().hashCode());
    }

    public String c() {
        return (String) Objects.requireNonNull(this.f4254a.getString("id"));
    }

    public Bundle toBundle() {
        return (Bundle) this.f4254a.clone();
    }
}
