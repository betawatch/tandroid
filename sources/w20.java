// default package

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class w20 implements xof {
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
        if (!((cxb) this.b).p() && (obj = this.c) != null) {
            x1f.f(((cxb) this.b).b(obj) != -1);
        }
        return new x20(this);
    }

    @Override // xof
    public final px zza() {
        exe exeVar = (exe) this.b;
        uff uffVar = (uff) this.c;
        long j = this.a;
        ef4 ef4Var = new ef4();
        ef4Var.c = dff.b;
        mxd mxdVar = new mxd((byte) 11);
        mxdVar.d = exeVar.e.a();
        mxdVar.b = uffVar;
        mxdVar.c = Long.valueOf((SystemClock.elapsedRealtime() - j) & Long.MAX_VALUE);
        ef4Var.e = new tlf(mxdVar);
        return new px(ef4Var, 0);
    }

    public w20() {
        this.a = 0L;
        this.b = cxb.a;
        this.c = null;
    }

    public /* synthetic */ w20(long j, Object obj, Object obj2) {
        this.b = obj;
        this.c = obj2;
        this.a = j;
    }
}
