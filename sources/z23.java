// default package

import org.json.JSONException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class z23 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d33 b;
    public final /* synthetic */ JSONException c;

    public /* synthetic */ z23(d33 d33Var, JSONException jSONException, byte b) {
        this.a = b;
        this.b = d33Var;
        this.c = jSONException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        JSONException jSONException = this.c;
        d33 d33Var = this.b;
        switch (b) {
            case 0:
                p23 p23Var = d33Var.f;
                if (p23Var != null) {
                    p23Var.f(new a23(new h1((byte) 4), jSONException.getMessage()));
                    return;
                } else {
                    lv5.f("callback");
                    throw null;
                }
            default:
                p23 p23Var2 = d33Var.f;
                if (p23Var2 == null) {
                    lv5.f("callback");
                    throw null;
                }
                String message = jSONException.getMessage();
                p23Var2.f((message == null || message.length() <= 0) ? new a23(new h1((byte) 4), "Unknown error") : new a23(new h1((byte) 4), message));
                return;
        }
    }
}
