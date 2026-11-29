// default package

import org.json.JSONException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class y33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ y33(c43 c43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = c43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        c43 c43Var = this.b;
        switch (b) {
            case 0:
                o33 o33Var = c43Var.f;
                if (o33Var != null) {
                    o33Var.a(new y23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    pt5.e("callback");
                    throw null;
                }
            default:
                o33 o33Var2 = c43Var.f;
                if (o33Var2 == null) {
                    pt5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                o33Var2.a((message == null || message.length() <= 0) ? new y23(new i1((byte) 4), "Unknown error") : new y23(new i1((byte) 4), message));
                return;
        }
    }
}
