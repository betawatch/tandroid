// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw0 implements fkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ xw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // fkc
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
