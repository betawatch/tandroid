// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class y95 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z95 c;

    public y95(z95 z95Var, int i, long j) {
        this.c = z95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(v9d v9dVar, z9d z9dVar, z9d z9dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(z9dVar == null ? "none" : Integer.valueOf(z9dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(z9dVar2 != null ? Integer.valueOf(z9dVar2.b()) : "none");
        bm.f3(new nv6((Object) this.c, (Object) v9dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(v9d v9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        cg4.b(sb.toString());
        try {
            bm.f3(new nv6((Object) this, (Object) v9dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new ql7((Object) this, (Object) v9dVar, i, (byte) 29));
        }
    }
}
