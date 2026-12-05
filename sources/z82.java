// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j92 b;

    public /* synthetic */ z82(j92 j92Var, byte b) {
        this.a = b;
        this.b = j92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                j92 j92Var2 = this.b;
                j92Var2.W(true, 2147483646, 0, 0L, false);
                eb7 eb7Var = j92Var2.l0;
                if (eb7Var != null) {
                    eb7Var.f(false);
                    j92Var2.l0 = null;
                    break;
                }
                break;
            case 1:
                j92 j92Var3 = this.b;
                j92Var3.W(false, 0, 0, 0L, false);
                eb7 eb7Var2 = j92Var3.l0;
                if (eb7Var2 != null) {
                    eb7Var2.f(true);
                    j92Var3.l0 = null;
                    break;
                }
                break;
            case 2:
                if (!nic.h(j92Var.J).p()) {
                    new mr8(j92Var.d.k1, j92Var.getContext(), j92Var.J, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (j92Var.a0 && j92Var.c0 == null && j92Var.d0 == 0) {
                    j92Var.p0();
                    break;
                }
                break;
            case 4:
                ip9 ip9Var = j92Var.L;
                if (ip9Var != null) {
                    ip9Var.setSendEnabled(j92Var.K.O3());
                    break;
                }
                break;
            default:
                j92Var.x0();
                break;
        }
    }
}
