// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xv9 {
    public static final wl4 a;

    static {
        h36 h36Var = new h36();
        x80 x80Var = x80.a;
        h36Var.a(xv9.class, x80Var);
        h36Var.a(tb0.class, x80Var);
        a = new wl4((Object) h36Var, (byte) 12);
    }

    public static tb0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new tb0(string, string2, string3, string4, j);
    }
}
