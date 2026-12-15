// default package

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x95 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ y95 c;

    public x95(y95 y95Var, int i, long j) {
        this.c = y95Var;
        this.a = i;
        this.b = j;
    }

    public final void a(t9d t9dVar, x9d x9dVar, x9d x9dVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(x9dVar == null ? "none" : Integer.valueOf(x9dVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(x9dVar2 != null ? Integer.valueOf(x9dVar2.b()) : "none");
        bm.f3(new mv6((Object) this.c, (Object) t9dVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(t9d t9dVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        bg4.b(sb.toString());
        try {
            bm.f3(new mv6((Object) this, (Object) t9dVar, i, (Object) new JSONObject(str), (byte) 26));
        } catch (JSONException unused) {
            bm.f3(new pl7((Object) this, (Object) t9dVar, i, (byte) 29));
        }
    }
}
