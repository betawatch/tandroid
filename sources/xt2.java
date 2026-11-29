// default package

import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vz6 b;
    public final /* synthetic */ uy6 c;

    public /* synthetic */ xt2(vz6 vz6Var, uy6 uy6Var, byte b) {
        this.a = b;
        this.b = vz6Var;
        this.c = uy6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uy6 uy6Var = this.c;
        vz6 vz6Var = this.b;
        switch (b) {
            case 0:
                if (!vz6Var.i()) {
                    if (vz6Var.x) {
                        if (!vz6.j(uy6Var)) {
                            if (vz6Var.h(uy6Var)) {
                                vz6Var.x = false;
                            }
                        }
                    }
                    vz6Var.e.getClass();
                    break;
                }
                break;
            case 1:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 1, p17.X(new c17((byte) 2)));
                break;
            case 2:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 9, p17.X(new c17((byte) 7)));
                break;
            case 3:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 7, p17.X(new c17((byte) 4)));
                break;
            case 4:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 12, p17.X(new c17((byte) 6)));
                break;
            case 5:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 11, p17.X(new c17((byte) 3)));
                break;
            case 6:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 3, p17.X(new c17((byte) 8)));
                break;
            case 7:
                vz6Var.g.S(uy6Var, TLObject.FLAG_31, 1, p17.X(new c17((byte) 2)));
                break;
            case 8:
                vz6Var.g.Q(uy6Var, TLObject.FLAG_31);
                break;
            default:
                vz6Var.g.Q(uy6Var, TLObject.FLAG_31);
                break;
        }
    }
}
