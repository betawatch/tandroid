// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wv0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx0 b;
    public final /* synthetic */ kx0 c;

    public /* synthetic */ wv0(nx0 nx0Var, kx0 kx0Var, byte b) {
        this.a = b;
        this.b = nx0Var;
        this.c = kx0Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        kx0 kx0Var = this.c;
        nx0 nx0Var = this.b;
        switch (b) {
            case 0:
                nx0Var.u(kx0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                nx0Var.u(kx0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    nx0Var.u(kx0Var, "home_screen_failed", nx0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    nx0Var.u(kx0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
