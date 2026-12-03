// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ xw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // qic
    public final void a(Object obj) {
        byte b = this.a;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                nx0 nx0Var = vx0Var.E;
                if (nx0Var != null) {
                    if (!bool.booleanValue()) {
                        nx0Var.Q = System.currentTimeMillis();
                        nx0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        nx0Var.Q = System.currentTimeMillis();
                        nx0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                pl.e3(new x30(vx0Var, (TLRPC.UserFull) obj, (byte) 20));
                break;
        }
    }
}
