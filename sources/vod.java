// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class vod extends oqd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ kg9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vod(kg9 kg9Var, double d, byte b) {
        super(kg9Var, false);
        this.r = b;
        this.t = kg9Var;
        this.s = d;
    }

    @Override // oqd
    public final void n() {
        byte b = this.r;
        double d = this.s;
        kg9 kg9Var = this.t;
        switch (b) {
            case 0:
                zld zldVar = kg9Var.c;
                gmd o = o();
                zldVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = zldVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", zldVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                zldVar.n(l, jSONObject.toString());
                zldVar.n.a(l, o);
                return;
            default:
                zld zldVar2 = kg9Var.c;
                gmd o2 = o();
                if (zldVar2.f == null) {
                    throw new mld();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = zldVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    n4f.i(zldVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", zldVar2.f.b);
                } catch (JSONException unused2) {
                }
                zldVar2.n(l2, jSONObject3.toString());
                zldVar2.u.a(l2, o2);
                return;
        }
    }
}
