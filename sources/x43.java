// default package

import org.json.JSONException;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class x43 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b53 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ x43(b53 b53Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = b53Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        b53 b53Var = this.b;
        switch (b) {
            case 0:
                n43 n43Var = b53Var.f;
                if (n43Var != null) {
                    n43Var.D(new y33(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    fx5.e("callback");
                    throw null;
                }
            default:
                n43 n43Var2 = b53Var.f;
                if (n43Var2 == null) {
                    fx5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                n43Var2.D((message == null || message.length() <= 0) ? new y33(new i1((byte) 4), "Unknown error") : new y33(new i1((byte) 4), message));
                return;
        }
    }
}
