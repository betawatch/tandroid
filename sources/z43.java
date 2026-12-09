// default package

import org.json.JSONException;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class z43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d53 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ z43(d53 d53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = d53Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        d53 d53Var = this.b;
        switch (b) {
            case 0:
                p43 p43Var = d53Var.f;
                if (p43Var != null) {
                    p43Var.F(new a43(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    hx5.e("callback");
                    throw null;
                }
            default:
                p43 p43Var2 = d53Var.f;
                if (p43Var2 == null) {
                    hx5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                p43Var2.F((message == null || message.length() <= 0) ? new a43(new i1((byte) 4), "Unknown error") : new a43(new i1((byte) 4), message));
                return;
        }
    }
}
