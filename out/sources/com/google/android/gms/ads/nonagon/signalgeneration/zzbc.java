package com.google.android.gms.ads.nonagon.signalgeneration;

import android.os.Bundle;
import android.util.JsonReader;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzcbd;
import com.google.android.gms.internal.ads.zzdyu;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@25.2.0 */
/* JADX INFO: loaded from: classes11.dex */
public final class zzbc {
    public final String zza;
    public String zzb;
    public zzcbd zzc;
    public Bundle zzd = new Bundle();
    private long zze;
    private long zzf;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zzbc(JsonReader jsonReader, zzcbd zzcbdVar) throws IOException {
        Bundle bundle;
        byte b;
        this.zze = -1L;
        this.zzf = -1L;
        this.zzc = zzcbdVar;
        HashMap map = new HashMap();
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName = strNextName == null ? "" : strNextName;
            switch (strNextName.hashCode()) {
                case -1573145462:
                    b = strNextName.equals("start_time") ? (byte) 2 : (byte) -1;
                    break;
                case -995427962:
                    if (strNextName.equals(NativeProtocol.WEB_DIALOG_PARAMS)) {
                        b = 0;
                        break;
                    }
                    break;
                case -271442291:
                    if (strNextName.equals("signal_dictionary")) {
                        b = 1;
                        break;
                    }
                    break;
                case 1725551537:
                    if (strNextName.equals(SDKConstants.PARAM_TOURNAMENTS_END_TIME)) {
                        b = 3;
                        break;
                    }
                    break;
            }
            if (b == 0) {
                strNextString = jsonReader.nextString();
            } else if (b == 1) {
                map = new HashMap();
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    map.put(jsonReader.nextName(), jsonReader.nextString());
                }
                jsonReader.endObject();
            } else if (b == 2) {
                this.zze = jsonReader.nextLong();
            } else if (b != 3) {
                jsonReader.skipValue();
            } else {
                this.zzf = jsonReader.nextLong();
            }
        }
        this.zza = strNextString;
        jsonReader.endObject();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.zzd.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbiq.zzcN)).booleanValue() || zzcbdVar == null || (bundle = zzcbdVar.zzm) == null) {
            return;
        }
        bundle.putLong(zzdyu.GET_SIGNALS_SDKCORE_START.zza(), this.zze);
        zzcbdVar.zzm.putLong(zzdyu.GET_SIGNALS_SDKCORE_END.zza(), this.zzf);
    }
}
