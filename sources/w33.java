// default package

import org.json.JSONException;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class w33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a43 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ w33(a43 a43Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = a43Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        a43 a43Var = this.b;
        switch (b) {
            case 0:
                l33 l33Var = a43Var.f;
                if (l33Var != null) {
                    l33Var.a(new w23(new i1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    uu5.e("callback");
                    throw null;
                }
            default:
                l33 l33Var2 = a43Var.f;
                if (l33Var2 == null) {
                    uu5.e("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                l33Var2.a((message == null || message.length() <= 0) ? new w23(new i1((byte) 4), "Unknown error") : new w23(new i1((byte) 4), message));
                return;
        }
    }
}
