// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xu0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ow0 b;
    public final /* synthetic */ mw0 c;

    public /* synthetic */ xu0(ow0 ow0Var, mw0 mw0Var, byte b) {
        this.a = b;
        this.b = ow0Var;
        this.c = mw0Var;
    }

    @Override // qic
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
