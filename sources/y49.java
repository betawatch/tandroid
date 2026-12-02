// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y49 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ y49(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                if (c59Var.h == null && c59Var.d != null && !c59Var.isFinished && c59Var.getParentActivity() != null) {
                    c59Var.g0(c59Var.d.H0(), 0.0f, true);
                    c59Var.h.setVisibility(4);
                    q04 q04Var = c59Var.y;
                    if (q04Var != null) {
                        q04Var.setVisibility(4);
                        break;
                    }
                }
                break;
            case 1:
                q04 q04Var2 = c59Var.y;
                if (q04Var2 != null) {
                    q04Var2.invalidate();
                }
                c59Var.n0();
                break;
            default:
                c59Var.l0();
                break;
        }
    }
}
