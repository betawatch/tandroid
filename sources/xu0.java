// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xu0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;
    public final /* synthetic */ mw0 c;

    public /* synthetic */ xu0(ow0 ow0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        mw0 mw0Var = this.c;
        ow0 ow0Var = this.b;
        switch (b) {
            case 0:
                ow0Var.u(mw0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                ow0Var.u(mw0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    ow0Var.u(mw0Var, "home_screen_failed", ow0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    ow0Var.u(mw0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
