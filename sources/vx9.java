// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ay9 b;

    public /* synthetic */ vx9(ay9 ay9Var, byte b) {
        this.a = b;
        this.b = ay9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ay9 ay9Var = this.b;
        switch (b) {
            case 0:
                ay9Var.Q = null;
                ay9Var.J();
                break;
            default:
                boolean z = ay9Var.w;
                if (!z) {
                    gz9 gz9Var = ay9Var.O;
                    if (gz9Var == null) {
                        ay9Var.P = false;
                        if (!z && gz9Var == null) {
                            byte b2 = 3;
                            if (!ay9Var.G) {
                                ay9Var.G = true;
                                am.f3(new pf6(ay9Var, b2));
                            }
                            gz9 gz9Var2 = new gz9(ay9Var.e, ay9Var.f, ay9Var.k(), new yx9(ay9Var));
                            ay9Var.O = gz9Var2;
                            fz9 fz9Var = ay9Var.U;
                            zx9 zx9Var = fz9Var != null ? new zx9(ay9Var, fz9Var) : null;
                            ay9Var.V = zx9Var;
                            gz9Var2.l(zx9Var, null);
                            gz9 gz9Var3 = ay9Var.O;
                            float f = ay9Var.H;
                            gz9Var3.getClass();
                            gz9Var3.b.post(new fu(gz9Var3, f, (byte) 5));
                            ay9Var.O.k(a.o());
                            gz9 gz9Var4 = ay9Var.O;
                            gz9Var4.getClass();
                            gz9Var4.b.post(new xx9(gz9Var4, b2));
                            break;
                        }
                    } else if (ay9Var.P) {
                        ay9Var.P = false;
                        g11 g11Var = gz9Var.e;
                        Objects.requireNonNull(g11Var);
                        gz9Var.b.post(new p01(g11Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
