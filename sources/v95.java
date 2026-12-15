// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class v95 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ w95 c;

    public v95(w95 w95Var, int i, long j) {
        this.c = w95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(k9d k9dVar, o9d o9dVar, o9d o9dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(o9dVar == null ? "none" : Integer.valueOf(o9dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(o9dVar2 != null ? Integer.valueOf(o9dVar2.b()) : "none");
        bm.f3(new jv6((Object) this.c, (Object) k9dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(k9d k9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        zf4.b(sb.toString());
        try {
            bm.f3(new jv6((Object) this, (Object) k9dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new ml7((Object) this, (Object) k9dVar, i, (byte) 29));
        }
    }
}
