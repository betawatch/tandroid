// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ux0 b;

    public /* synthetic */ ww0(ux0 ux0Var, byte b) {
        this.a = b;
        this.b = ux0Var;
    }

    @Override // qic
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
