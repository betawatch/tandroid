// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a89 b;

    public /* synthetic */ w79(a89 a89Var, byte b) {
        this.a = b;
        this.b = a89Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a89 a89Var = this.b;
        switch (b) {
            case 0:
                if (a89Var.h == null && a89Var.d != null && !a89Var.isFinished && a89Var.getParentActivity() != null) {
                    a89Var.g0(a89Var.d.H0(), 0.0f, true);
                    a89Var.h.setVisibility(4);
                    a14 a14Var = a89Var.y;
                    if (a14Var != null) {
                        a14Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                a14 a14Var2 = a89Var.y;
                if (a14Var2 != null) {
                    a14Var2.invalidate();
                }
                a89Var.n0();
                break;
            default:
                a89Var.l0();
                break;
        }
    }
}
