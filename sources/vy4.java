// default package

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vy4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wy4 b;
    public final /* synthetic */ yy4 c;

    public /* synthetic */ vy4(wy4 wy4Var, yy4 yy4Var, byte b) {
        this.a = b;
        this.b = wy4Var;
        this.c = yy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yy4 yy4Var = this.c;
        wy4 wy4Var = this.b;
        switch (b) {
            case 0:
                ov ovVar = wy4Var.c.d;
                ovVar.getClass();
                int U = RecyclerView.U(yy4Var);
                if (U != -1) {
                    ye9 ye9Var = ovVar.X0;
                    if (ye9Var == null) {
                        ze9 ze9Var = ovVar.Y0;
                        if (ze9Var != null) {
                            ze9Var.e(0.0f, 0.0f, U, yy4Var);
                            break;
                        }
                    } else {
                        ye9Var.f(U, yy4Var);
                        break;
                    }
                }
                break;
            default:
                ov ovVar2 = wy4Var.c.d;
                ovVar2.getClass();
                int U2 = RecyclerView.U(yy4Var);
                if (U2 != -1) {
                    af9 af9Var = ovVar2.Z0;
                    if (af9Var == null) {
                        bf9 bf9Var = ovVar2.a1;
                        if (bf9Var != null) {
                            bf9Var.e(0.0f, 0.0f, U2, yy4Var);
                            break;
                        }
                    } else {
                        af9Var.f(U2, yy4Var);
                        break;
                    }
                }
                break;
        }
    }
}
