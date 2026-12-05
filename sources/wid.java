// default package

import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class wid extends oqd {
    public final /* synthetic */ byte r;
    public final /* synthetic */ kg9 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wid(kg9 kg9Var) {
        super(kg9Var, true);
        this.r = (byte) 4;
        this.s = kg9Var;
    }

    @Override // oqd
    public final void n() {
        byte b = this.r;
        kg9 kg9Var = this.s;
        switch (b) {
            case 0:
                zld zldVar = kg9Var.c;
                gmd o = o();
                zldVar.getClass();
                JSONObject jSONObject = new JSONObject();
                long l = zldVar.l();
                try {
                    jSONObject.put("requestId", l);
                    jSONObject.put(TeXSymbolParser.TYPE_ATTR, "GET_STATUS");
                    r47 r47Var = zldVar.f;
                    if (r47Var != null) {
                        jSONObject.put("mediaSessionId", r47Var.b);
                    }
                } catch (JSONException unused) {
                }
                zldVar.n(l, jSONObject.toString());
                zldVar.p.a(l, o);
                break;
            case 1:
                kg9Var.c.a(o(), -1, null);
                break;
            case 2:
                kg9Var.c.a(o(), 1, null);
                break;
            case 3:
                kg9Var.c.a(o(), 0, 2);
                break;
            case 4:
                zld zldVar2 = kg9Var.c;
                gmd o2 = o();
                zldVar2.getClass();
                JSONObject jSONObject2 = new JSONObject();
                long l2 = zldVar2.l();
                try {
                    jSONObject2.put("requestId", l2);
                    jSONObject2.put(TeXSymbolParser.TYPE_ATTR, "QUEUE_GET_ITEM_IDS");
                    jSONObject2.put("mediaSessionId", zldVar2.p());
                } catch (JSONException unused2) {
                }
                zldVar2.n(l2, jSONObject2.toString());
                zldVar2.r.a(l2, o2);
                break;
            case 5:
                zld zldVar3 = kg9Var.c;
                gmd o3 = o();
                zldVar3.getClass();
                JSONObject jSONObject3 = new JSONObject();
                long l3 = zldVar3.l();
                try {
                    jSONObject3.put("requestId", l3);
                    jSONObject3.put(TeXSymbolParser.TYPE_ATTR, "PAUSE");
                    jSONObject3.put("mediaSessionId", zldVar3.p());
                } catch (JSONException unused3) {
                }
                zldVar3.n(l3, jSONObject3.toString());
                zldVar3.k.a(l3, o3);
                break;
            default:
                zld zldVar4 = kg9Var.c;
                gmd o4 = o();
                zldVar4.getClass();
                JSONObject jSONObject4 = new JSONObject();
                long l4 = zldVar4.l();
                try {
                    jSONObject4.put("requestId", l4);
                    jSONObject4.put(TeXSymbolParser.TYPE_ATTR, "PLAY");
                    jSONObject4.put("mediaSessionId", zldVar4.p());
                } catch (JSONException unused4) {
                }
                zldVar4.n(l4, jSONObject4.toString());
                zldVar4.l.a(l4, o4);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wid(kg9 kg9Var, byte b) {
        super(kg9Var, false);
        this.r = b;
        this.s = kg9Var;
    }
}
