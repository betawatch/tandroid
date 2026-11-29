// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zdd extends old {
    public final /* synthetic */ byte r;
    public final /* synthetic */ nc9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zdd(nc9 nc9Var) {
        super(nc9Var, true);
        this.r = (byte) 4;
        this.s = nc9Var;
    }

    @Override // old
    public final void n() {
        byte b = this.r;
        nc9 nc9Var = this.s;
        switch (b) {
            case 0:
                ahd ahdVar = nc9Var.c;
                hhd o = o();
                ahdVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = ahdVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    g27 g27Var = ahdVar.f;
                    if (g27Var != null) {
                        jSONObject.put("mediaSessionId", g27Var.b);
                    }
                } catch (JSONException unused) {
                }
                ahdVar.n(l, jSONObject.toString());
                ahdVar.p.a(l, o);
                break;
            case 1:
                nc9Var.c.a(o(), -1, null);
                break;
            case 2:
                nc9Var.c.a(o(), 1, null);
                break;
            case 3:
                nc9Var.c.a(o(), 0, 2);
                break;
            case 4:
                ahd ahdVar2 = nc9Var.c;
                hhd o2 = o();
                ahdVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = ahdVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", ahdVar2.p());
                } catch (JSONException unused2) {
                }
                ahdVar2.n(l2, jSONObject2.toString());
                ahdVar2.r.a(l2, o2);
                break;
            case 5:
                ahd ahdVar3 = nc9Var.c;
                hhd o3 = o();
                ahdVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = ahdVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", ahdVar3.p());
                } catch (JSONException unused3) {
                }
                ahdVar3.n(l3, jSONObject3.toString());
                ahdVar3.k.a(l3, o3);
                break;
            default:
                ahd ahdVar4 = nc9Var.c;
                hhd o4 = o();
                ahdVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = ahdVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", ahdVar4.p());
                } catch (JSONException unused4) {
                }
                ahdVar4.n(l4, jSONObject4.toString());
                ahdVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zdd(nc9 nc9Var, byte b) {
        super(nc9Var, false);
        this.r = b;
        this.s = nc9Var;
    }
}
