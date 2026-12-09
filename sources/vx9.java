// default package

import j$.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy9 b;

    public /* synthetic */ vx9(cy9 cy9Var, byte b) {
        this.a = b;
        this.b = cy9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy9 cy9Var = this.b;
        switch (b) {
            case 0:
                pz9 pz9Var = cy9Var.V;
                if (pz9Var != null && cy9Var.X) {
                    cy9Var.X = false;
                    g11 g11Var = pz9Var.e;
                    Objects.requireNonNull(g11Var);
                    pz9Var.b.post(new p01(g11Var, (byte) 7));
                    break;
                } else if (!cy9Var.w && cy9Var.P != null && pz9Var == null) {
                    cy9Var.V = new pz9(cy9Var.e, cy9Var.f, cy9Var.k(), new by9(cy9Var));
                    qz9 qz9Var = new qz9();
                    cy9Var.W = qz9Var;
                    zx9 zx9Var = cy9Var.Q;
                    if (zx9Var != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList = qz9Var.a;
                        if (!copyOnWriteArrayList.contains(zx9Var)) {
                            copyOnWriteArrayList.add(zx9Var);
                        }
                    }
                    cy9Var.V.l(cy9Var.W, null);
                    pz9 pz9Var2 = cy9Var.V;
                    float f = cy9Var.H;
                    pz9Var2.getClass();
                    pz9Var2.b.post(new fu(pz9Var2, f, (byte) 5));
                    cy9Var.V.k(a.o());
                    pz9 pz9Var3 = cy9Var.V;
                    pz9Var3.getClass();
                    pz9Var3.b.post(new gy9(pz9Var3, (byte) 3));
                    break;
                }
                break;
            case 1:
                cy9Var.C(true);
                break;
            default:
                cy9Var.C(true);
                break;
        }
    }
}
