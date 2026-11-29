// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class wjd extends old {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ nc9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wjd(nc9 nc9Var, double d, byte b) {
        super(nc9Var, false);
        this.r = b;
        this.t = nc9Var;
        this.s = d;
    }

    @Override // old
    public final void n() {
        byte b = this.r;
        double d = this.s;
        nc9 nc9Var = this.t;
        switch (b) {
            case 0:
                ahd ahdVar = nc9Var.c;
                hhd o = o();
                ahdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = ahdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", ahdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                ahdVar.n(l, jSONObject.toString());
                ahdVar.n.a(l, o);
                return;
            default:
                ahd ahdVar2 = nc9Var.c;
                hhd o2 = o();
                if (ahdVar2.f == null) {
                    throw new ogd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = ahdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    hze.i(ahdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", ahdVar2.f.b);
                } catch (JSONException unused2) {
                }
                ahdVar2.n(l2, jSONObject3.toString());
                ahdVar2.u.a(l2, o2);
                return;
        }
    }
}
