// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx0 implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ty0 b;

    public /* synthetic */ vx0(ty0 ty0Var, byte b) {
        this.a = b;
        this.b = ty0Var;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ty0 ty0Var = this.b;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                ly0 ly0Var = ty0Var.H;
                if (ly0Var != null) {
                    if (!bool.booleanValue()) {
                        ly0Var.T = System.currentTimeMillis();
                        ly0Var.v("secondary_button_pressed", null);
                        break;
                    } else {
                        ly0Var.T = System.currentTimeMillis();
                        ly0Var.v("main_button_pressed", null);
                        break;
                    }
                }
                break;
            default:
                cm.f3(new n40(ty0Var, (TLRPC.UserFull) obj, (byte) 22));
                break;
        }
    }
}
