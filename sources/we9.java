// default package

import android.os.SystemClock;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class we9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ye9 b;

    public /* synthetic */ we9(ye9 ye9Var, byte b) {
        this.a = b;
        this.b = ye9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ye9 ye9Var = this.b;
        switch (b) {
            case 0:
                ye9Var.s0 = false;
                ye9Var.A0 = false;
                ye9Var.w0 = SystemClock.elapsedRealtime();
                ye9Var.v0 = true;
                ye9Var.x0 = false;
                ye9Var.K.c(false);
                ye9Var.L.c(false);
                ye9Var.M.c(false);
                ((zkb) ye9Var.a).e(true);
                break;
            case 1:
                ye9Var.R = System.currentTimeMillis();
                ye9Var.S = 0L;
                ye9Var.s0 = true;
                ((zkb) ye9Var.a).a.K0.a(0L, true);
                break;
            case 2:
                if (!ye9Var.s0 && !ye9Var.b()) {
                    if (!((zkb) ye9Var.a).a.Z()) {
                        ye9Var.x0 = false;
                        ye9Var.K.c(false);
                        ye9Var.L.c(false);
                        ye9Var.M.c(false);
                        break;
                    } else {
                        ye9Var.A0 = true;
                        ye9Var.B0 = true;
                        ((zkb) ye9Var.a).f(new we9(ye9Var, (byte) 4), true);
                        break;
                    }
                }
                break;
            case 3:
                if (!ye9Var.s0 && !ye9Var.b()) {
                    elb elbVar = ((zkb) ye9Var.a).a.C0;
                    if (elbVar != null) {
                        elbVar.toggleDual();
                    }
                    ye9Var.d(360.0f);
                    ye9Var.x0 = false;
                    ye9Var.K.c(false);
                    ye9Var.L.c(false);
                    ye9Var.M.c(false);
                    break;
                }
                break;
            default:
                ye9Var.R = System.currentTimeMillis();
                ye9Var.s0 = true;
                xe9 xe9Var = ye9Var.a;
                ye9Var.S = 0L;
                ((zkb) xe9Var).a.K0.a(0L, true);
                break;
        }
    }
}
