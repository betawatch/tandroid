// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yf5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ zf5 c;

    public yf5(zf5 zf5Var, int i, long j) {
        this.c = zf5Var;
        this.a = i;
        this.b = j;
    }

    public final void a(tmd tmdVar, xmd xmdVar, xmd xmdVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(xmdVar == null ? "none" : Integer.valueOf(xmdVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(xmdVar2 != null ? Integer.valueOf(xmdVar2.b()) : "none");
        cn.g3(new u27((Object) this.c, (Object) tmdVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(tmd tmdVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        tk4.b(sb.toString());
        try {
            cn.g3(new u27((Object) this, (Object) tmdVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            cn.g3(new xf5((Object) this, (Object) tmdVar, i, (byte) 0));
        }
    }
}
