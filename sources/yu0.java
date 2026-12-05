// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yu0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pw0 b;
    public final /* synthetic */ nw0 c;

    public /* synthetic */ yu0(pw0 pw0Var, nw0 nw0Var, byte b) {
        this.a = b;
        this.b = pw0Var;
        this.c = nw0Var;
    }

    @Override // fkc
    public final void a(Object obj) {
        byte b = this.a;
        nw0 nw0Var = this.c;
        pw0 pw0Var = this.b;
        switch (b) {
            case 0:
                pw0Var.u(nw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                pw0Var.u(nw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    pw0Var.u(nw0Var, "home_screen_failed", pw0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    pw0Var.u(nw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
