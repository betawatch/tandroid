// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww0 implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux0 b;

    public /* synthetic */ ww0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        ux0 ux0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                mx0 mx0Var = ux0Var.E;
                if (mx0Var != null) {
                    if (!bool.booleanValue()) {
                        mx0Var.Q = System.currentTimeMillis();
                        mx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        mx0Var.Q = System.currentTimeMillis();
                        mx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                ol.d3(new w30(ux0Var, (TLRPC.UserFull) obj, (byte) 20));
                break;
        }
    }
}
