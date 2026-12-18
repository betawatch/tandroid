// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class x2a {
    public static final ah3 a;

    static {
        o86 o86Var = new o86();
        i90 i90Var = i90.a;
        o86Var.a(x2a.class, i90Var);
        o86Var.a(ec0.class, i90Var);
        a = new ah3(o86Var);
    }

    public static ec0 a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        String string = jSONObject.getString("rolloutId");
        String string2 = jSONObject.getString("parameterKey");
        String string3 = jSONObject.getString("parameterValue");
        String string4 = jSONObject.getString("variantId");
        long j = jSONObject.getLong("templateVersion");
        if (string3.length() > 256) {
            string3 = string3.substring(0, 256);
        }
        return new ec0(string, string2, string3, string4, j);
    }
}
