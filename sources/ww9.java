// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ww9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx9 b;

    public /* synthetic */ ww9(cx9 cx9Var, byte b) {
        this.a = b;
        this.b = cx9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cx9 cx9Var = this.b;
        switch (b) {
            case 0:
                cx9Var.Q = null;
                cx9Var.J();
                break;
            default:
                boolean z = cx9Var.w;
                if (!z) {
                    jy9 jy9Var = cx9Var.O;
                    if (jy9Var == null) {
                        cx9Var.P = false;
                        if (!z && jy9Var == null) {
                            byte b2 = 3;
                            if (!cx9Var.G) {
                                cx9Var.G = true;
                                pl.e3(new ge6(cx9Var, b2));
                            }
                            jy9 jy9Var2 = new jy9(cx9Var.e, cx9Var.f, cx9Var.k(), new zw9(cx9Var));
                            cx9Var.O = jy9Var2;
                            iy9 iy9Var = cx9Var.U;
                            bx9 bx9Var = iy9Var != null ? new bx9(cx9Var, iy9Var) : null;
                            cx9Var.V = bx9Var;
                            jy9Var2.l(bx9Var, null);
                            jy9 jy9Var3 = cx9Var.O;
                            float f = cx9Var.H;
                            jy9Var3.getClass();
                            jy9Var3.b.post(new vt(jy9Var3, f, (byte) 5));
                            cx9Var.O.k(a.o());
                            jy9 jy9Var4 = cx9Var.O;
                            jy9Var4.getClass();
                            jy9Var4.b.post(new yw9(jy9Var4, b2));
                            break;
                        }
                    } else if (cx9Var.P) {
                        cx9Var.P = false;
                        w01 w01Var = jy9Var.e;
                        Objects.requireNonNull(w01Var);
                        jy9Var.b.post(new f01(w01Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
