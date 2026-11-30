// default package

import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class z65 {
    public final long a;
    public final List b;
    public final long c;

    public z65(JSONObject jSONObject) {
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
            y65 y65Var = new y65(jSONArray.getJSONObject(i));
            long j2 = y65Var.e;
            long j3 = j + j2;
            if (!((j2 ^ j) < 0) && !((j ^ j3) >= 0)) {
                throw new ArithmeticException();
            }
            arrayList.add(y65Var);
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
            y65 y65Var = (y65) list.get(i);
            int i2 = i * 5;
            strArr[i2] = y65Var.a;
            strArr[i2 + 1] = Long.toString(y65Var.e);
            strArr[i2 + 2] = y65Var.b;
            strArr[i2 + 3] = y65Var.c;
            strArr[i2 + 4] = y65Var.f ? "1" : "0";
        }
        return strArr;
    }
}
