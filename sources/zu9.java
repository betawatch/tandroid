// default package

import j$.util.Objects;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ev9 b;

    public /* synthetic */ zu9(ev9 ev9Var, byte b) {
        this.a = b;
        this.b = ev9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ev9 ev9Var = this.b;
        switch (b) {
            case 0:
                ev9Var.Q = null;
                ev9Var.J();
                break;
            default:
                boolean z = ev9Var.w;
                if (!z) {
                    mw9 mw9Var = ev9Var.O;
                    if (mw9Var == null) {
                        ev9Var.P = false;
                        if (!z && mw9Var == null) {
                            byte b2 = 3;
                            if (!ev9Var.G) {
                                ev9Var.G = true;
                                gl.d3(new ad6(ev9Var, b2));
                            }
                            mw9 mw9Var2 = new mw9(ev9Var.e, ev9Var.f, ev9Var.k(), new cv9(ev9Var));
                            ev9Var.O = mw9Var2;
                            lw9 lw9Var = ev9Var.U;
                            dv9 dv9Var = lw9Var != null ? new dv9(ev9Var, lw9Var) : null;
                            ev9Var.V = dv9Var;
                            mw9Var2.l(dv9Var, null);
                            mw9 mw9Var3 = ev9Var.O;
                            float f = ev9Var.H;
                            mw9Var3.getClass();
                            mw9Var3.b.post(new gt(mw9Var3, f, (byte) 5));
                            ev9Var.O.k(a.o());
                            mw9 mw9Var4 = ev9Var.O;
                            mw9Var4.getClass();
                            mw9Var4.b.post(new bv9(mw9Var4, b2));
                            break;
                        }
                    } else if (ev9Var.P) {
                        ev9Var.P = false;
                        j01 j01Var = mw9Var.e;
                        Objects.requireNonNull(j01Var);
                        mw9Var.b.post(new sz0(j01Var, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }
}
