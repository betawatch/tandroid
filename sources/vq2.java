// default package

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class vq2 {
    public final /* synthetic */ byte a = 0;
    public xp5 b;
    public kfi c;
    public pv3 d;
    public boolean e;
    public boolean f;

    public vq2(List list, kfi kfiVar, pv3 pv3Var, boolean z, boolean z2) {
        boolean z3 = true;
        Iterator it = list.iterator();
        if (it.hasNext()) {
            ((jv3) it.next()).getClass();
        } else {
            z3 = false;
        }
        d7i.e("Composition must have at least one non-looping sequence.", z3);
        this.b = xp5.q(list);
        this.c = kfiVar;
        this.d = pv3Var;
        this.e = z;
        this.f = z2;
    }

    public final vq2 a() {
        return new vq2(this.b, this.c, this.d, this.e, this.f);
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                xp5 xp5Var = this.b;
                JSONObject jSONObject = new JSONObject();
                try {
                    JSONArray jSONArray = new JSONArray();
                    for (int i = 0; i < xp5Var.size(); i++) {
                        jSONArray.put(((jv3) xp5Var.get(i)).b());
                    }
                    jSONObject.put("sequences", jSONArray);
                    jSONObject.put("effects", this.d.a());
                    jSONObject.put("transmuxAudio", false);
                    jSONObject.put("transmuxVideo", this.e);
                    jSONObject.put("hdrMode", 0);
                    jSONObject.put("retainHdrFromUltraHdrImage", this.f);
                } catch (JSONException e) {
                    dog.h("Composition", "JSON conversion failed.", e);
                    jSONObject = new JSONObject();
                }
                return jSONObject.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ vq2() {
    }
}
