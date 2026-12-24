// default package

import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.MediaStreamTrack;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class x14 {
    public static final x14 c;
    public final b16 a;
    public final b16 b;

    static {
        bw4 bw4Var = b16.b;
        zq9 zq9Var = zq9.e;
        c = new x14(zq9Var, zq9Var);
    }

    public x14(List list, List list2) {
        this.a = b16.q(list);
        this.b = b16.q(list2);
    }

    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        b16 b16Var = this.a;
        boolean isEmpty = b16Var.isEmpty();
        b16 b16Var2 = this.b;
        if (isEmpty && b16Var2.isEmpty()) {
            return jSONObject;
        }
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < b16Var.size(); i++) {
            jSONArray.put(((h50) b16Var.get(i)).getClass().getSimpleName());
        }
        try {
            jSONObject.put(MediaStreamTrack.AUDIO_TRACK_KIND, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            for (int i2 = 0; i2 < b16Var2.size(); i2++) {
                jSONArray2.put(((w14) b16Var2.get(i2)).getClass().getSimpleName());
            }
            jSONObject.put(MediaStreamTrack.VIDEO_TRACK_KIND, jSONArray2);
            return jSONObject;
        } catch (JSONException e) {
            j3e.h("Effects", "JSON conversion failed.", e);
            return new JSONObject();
        }
    }

    public final String toString() {
        return a().toString();
    }
}
