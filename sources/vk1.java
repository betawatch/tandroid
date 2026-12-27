// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl1 b;

    public /* synthetic */ vk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fl1 fl1Var = this.b;
        switch (b) {
            case 0:
                fl1Var.t0(true);
                break;
            case 1:
                fl1Var.y = null;
                fl1Var.H = null;
                fl1Var.p0 = null;
                fl1Var.q0 = null;
                fl1Var.s0 = null;
                fl1Var.r0 = null;
                fl1Var.t0 = 0.0d;
                fl1Var.q0(false, true);
                fl1Var.e.m(null, null, fl1Var.s, null);
                fl1Var.h.setAnimation(fl1Var.N);
                fl1Var.N.I(0);
                break;
            case 2:
                fl1Var.n0 = true;
                fl1Var.u0();
                break;
            case 3:
                fl1Var.t0(false);
                jhe jheVar = fl1Var.x0;
                if (jheVar != null) {
                    jheVar.a(fl1Var, Long.valueOf(fl1Var.m0));
                    break;
                }
                break;
            case 4:
                fl1Var.t0(false);
                jhe jheVar2 = fl1Var.x0;
                if (jheVar2 != null) {
                    jheVar2.a(fl1Var, Long.valueOf(fl1Var.m0));
                    break;
                }
                break;
            default:
                fl1Var.n0 = true;
                if (fl1Var.x.length() > 0) {
                    fl1Var.k0(fl1Var.x.getText().toString());
                }
                fl1Var.u0();
                break;
        }
    }
}
