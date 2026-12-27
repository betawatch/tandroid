// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vg5 {
    public final long a;
    public final List b;
    public final long c;

    public vg5(JSONObject jSONObject) {
        long optLong = jSONObject.optLong("valid_until", 0L);
        this.a = optLong;
        JSONArray jSONArray = jSONObject.getJSONArray("messages");
        if (jSONArray.length() == 0 || jSONArray.length() > 255 || optLong < 0) {
            throw new JSONException("Invalid transaction");
        }
        ArrayList arrayList = new ArrayList();
        long j = 0;
        int i = 0;
        while (i < jSONArray.length()) {
            ug5 ug5Var = new ug5(jSONArray.getJSONObject(i));
            long j2 = ug5Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(ug5Var);
            i++;
            j = j3;
        }
        this.c = j;
        this.b = DesugarCollections.unmodifiableList(arrayList);
    }

    public final String[] a() {
        List list = this.b;
        String[] strArr = new String[list.size() * 5];
        for (int i = 0; i < list.size(); i++) {
            ug5 ug5Var = (ug5) list.get(i);
            int i2 = i * 5;
            strArr[i2] = ug5Var.a;
            strArr[i2 + 1] = Long.toString(ug5Var.e);
            strArr[i2 + 2] = ug5Var.b;
            strArr[i2 + 3] = ug5Var.c;
            strArr[i2 + 4] = ug5Var.f ? "1" : "0";
        }
        return strArr;
    }
}
