// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a00 b;

    public /* synthetic */ yp1(a00 a00Var, byte b) {
        this.a = b;
        this.b = a00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a00 a00Var = this.b;
        switch (b) {
            case 0:
                bm.H3(a00Var);
                break;
            default:
                yo8 yo8Var = (yo8) a00Var.g2;
                vd2 vd2Var = yo8Var.n;
                if (vd2Var != null && vd2Var.getDelegate() != null) {
                    yo8Var.n.getDelegate().o1(yo8Var.n, false);
                    break;
                }
                break;
        }
    }
}
