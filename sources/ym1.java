// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ym1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fc7 d;

    public /* synthetic */ ym1(zv1 zv1Var, int i, fc7 fc7Var) {
        this.b = zv1Var;
        this.c = i;
        this.d = fc7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fc7 fc7Var = this.d;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.E4 = null;
                fc7Var.k.replies.read_max_id = i;
                break;
            default:
                j41.b0(zv1Var).c(wi6.M0(2131754481, null)).j();
                pk7.u1(i).n0(false);
                zv1Var.Za(fc7Var);
                zv1Var.bb(fc7Var);
                break;
        }
    }

    public /* synthetic */ ym1(zv1 zv1Var, fc7 fc7Var, int i) {
        this.b = zv1Var;
        this.d = fc7Var;
        this.c = i;
    }
}
