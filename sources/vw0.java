// default package

import org.json.JSONObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vw0 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ my0 b;
    public final /* synthetic */ jy0 c;

    public /* synthetic */ vw0(my0 my0Var, jy0 jy0Var, byte b) {
        this.a = b;
        this.b = my0Var;
        this.c = jy0Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        byte b = this.a;
        jy0 jy0Var = this.c;
        my0 my0Var = this.b;
        switch (b) {
            case 0:
                my0Var.u(jy0Var, "location_requested", (JSONObject) obj);
                break;
            case 1:
                my0Var.u(jy0Var, "location_requested", (JSONObject) obj);
                break;
            default:
                if (!((Boolean) obj).booleanValue()) {
                    my0Var.u(jy0Var, "home_screen_failed", my0.x("UNSUPPORTED", "error"));
                    break;
                } else {
                    my0Var.u(jy0Var, "home_screen_added", null);
                    break;
                }
        }
    }
}
