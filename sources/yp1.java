// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p00 b;

    public /* synthetic */ yp1(p00 p00Var, byte b) {
        this.a = b;
        this.b = p00Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        p00 p00Var = this.b;
        switch (b) {
            case 0:
                nm.J3(p00Var);
                break;
            default:
                jp8 jp8Var = (jp8) p00Var.j2;
                od2 od2Var = jp8Var.n;
                if (od2Var != null && od2Var.getDelegate() != null) {
                    jp8Var.n.getDelegate().s1(jp8Var.n, false);
                    break;
                }
                break;
        }
    }
}
