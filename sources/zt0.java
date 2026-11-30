// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt0 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rv0 b;
    public final /* synthetic */ pv0 c;

    public /* synthetic */ zt0(rv0 rv0Var, pv0 pv0Var, byte b) {
        this.a = b;
        this.b = rv0Var;
        this.c = pv0Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        pv0 pv0Var = this.c;
        rv0 rv0Var = this.b;
        switch (b) {
            case 0:
                rv0Var.u(pv0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                rv0Var.u(pv0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    rv0Var.u(pv0Var, "home_screen_failed", rv0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    rv0Var.u(pv0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
