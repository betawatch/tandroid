// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class z1e extends q3e {
    public final /* synthetic */ byte r;
    public final /* synthetic */ double s;
    public final /* synthetic */ tp9 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z1e(tp9 tp9Var, double d, byte b) {
        super(tp9Var, false);
        this.r = b;
        this.t = tp9Var;
        this.s = d;
    }

    @Override // q3e
    public final void n() {
        byte b = this.r;
        double d = this.s;
        tp9 tp9Var = this.t;
        switch (b) {
            case 0:
                ezd ezdVar = tp9Var.c;
                lzd o = o();
                ezdVar.getClass();
                if (Double.isInfinite(d) || Double.isNaN(d)) {
                    throw new IllegalArgumentException("Volume cannot be " + d);
                }
                JSONObject jSONObject = new JSONObject();
                long l = ezdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "SET_VOLUME");
                    jSONObject.put("mediaSessionId", ezdVar.p());
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("level", d);
                    jSONObject.put("volume", jSONObject2);
                } catch (JSONException unused) {
                }
                ezdVar.n(l, jSONObject.toString());
                ezdVar.n.a(l, o);
                return;
            default:
                ezd ezdVar2 = tp9Var.c;
                lzd o2 = o();
                if (ezdVar2.f == null) {
                    throw new tyd();
                }
                JSONObject jSONObject3 = new JSONObject();
                long l2 = ezdVar2.l();
                try {
                    jSONObject3.put("requestId", l2);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "SET_PLAYBACK_RATE");
                    jSONObject3.put("playbackRate", d);
                    mif.i(ezdVar2.f, "mediaStatus should not be null");
                    jSONObject3.put("mediaSessionId", ezdVar2.f.b);
                } catch (JSONException unused2) {
                }
                ezdVar2.n(l2, jSONObject3.toString());
                ezdVar2.u.a(l2, o2);
                return;
        }
    }
}
