// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys1 b;

    public /* synthetic */ xs1(ys1 ys1Var, byte b) {
        this.a = b;
        this.b = ys1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ys1 ys1Var = this.b;
        switch (b) {
            case 0:
                as1 as1Var = ys1Var.I.a0;
                if (as1Var != null) {
                    as1Var.o1();
                    break;
                }
                break;
            default:
                as1 as1Var2 = ys1Var.I.a0;
                if (as1Var2 != null) {
                    as1Var2.U0 = false;
                    bz1 bz1Var = as1Var2.V0;
                    if (bz1Var != null) {
                        bz1Var.s(false);
                        break;
                    }
                }
                break;
        }
    }
}
