// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class w20 implements yof {
    public long a;
    public Object b;
    public Object c;

    public w20(File file, long j, byte[] bArr) {
        this.b = file;
        this.a = j;
        this.c = bArr == null ? null : (byte[]) bArr.clone();
    }

    public static String b(long j, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("token", str);
            jSONObject.put("appVersion", str2);
            jSONObject.put("timestamp", j);
            return jSONObject.toString();
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to encode token: " + e);
            return null;
        }
    }

    public static w20 c(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (!str.startsWith("{")) {
            return new w20(0L, str, obj);
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            return new w20(jSONObject.getLong("timestamp"), jSONObject.getString("token"), jSONObject.getString("appVersion"));
        } catch (JSONException e) {
            Log.w("FirebaseMessaging", "Failed to parse token: " + e);
            return null;
        }
    }

    public final x20 a() {
        Object obj;
        if (!((exb) this.b).p() && (obj = this.c) != null) {
            y1f.f(((exb) this.b).b(obj) != -1);
        }
        return new x20(this);
    }

    @Override // yof
    public final px zza() {
        fxe fxeVar = (fxe) this.b;
        vff vffVar = (vff) this.c;
        long j = this.a;
        df4 df4Var = new df4();
        df4Var.c = eff.b;
        nxd nxdVar = new nxd((byte) 11);
        nxdVar.d = fxeVar.e.a();
        nxdVar.b = vffVar;
        nxdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        df4Var.e = new ulf(nxdVar);
        return new px(df4Var, 0);
    }

    public w20() {
        this.a = 0L;
        this.b = exb.a;
        this.c = null;
    }

    public /* synthetic */ w20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
