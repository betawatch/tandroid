// default package

import org.json.JSONException;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y65 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ z65 c;

    public y65(z65 z65Var, int i, long j) {
        this.c = z65Var;
        this.a = i;
        this.b = j;
    }

    public final void a(r7g r7gVar, v7g v7gVar, v7g v7gVar2, boolean z) {
        StringBuilder sb = new StringBuilder("websocket disconnected; closedByServer=");
        sb.append(z);
        sb.append(", serverCloseCode=");
        sb.append(v7gVar == null ? "none" : Integer.valueOf(v7gVar.b()));
        sb.append(", clientCloseCode=");
        sb.append(v7gVar2 != null ? Integer.valueOf(v7gVar2.b()) : "none");
        pm.h3(new er6((Object) this.c, (Object) r7gVar, this.a, (Object) sb.toString(), (byte) 25));
    }

    public final void b(r7g r7gVar, String str) {
        StringBuilder sb = new StringBuilder("[gram-wallet-streaming] account=");
        sb.append(this.c.a);
        sb.append(" generation=");
        int i = this.a;
        sb.append(i);
        sb.append(" receive <- ");
        sb.append(str);
        xc4.b(sb.toString());
        try {
            pm.h3(new er6((Object) this, (Object) r7gVar, i, (Object) y8i.c(str), (byte) 26));
        } catch (JSONException unused) {
            pm.h3(new x65((Object) this, (Object) r7gVar, i, (byte) 0));
        }
    }
}
