// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vl1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ a77 d;

    public /* synthetic */ vl1(cv1 cv1Var, int i, a77 a77Var) {
        this.b = cv1Var;
        this.c = i;
        this.d = a77Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a77 a77Var = this.d;
        int i = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.D4 = null;
                a77Var.k.replies.read_max_id = i;
                break;
            default:
                e31.b0(cv1Var).c(xd6.M0(2131754481, null)).j();
                ef7.s1(i).n0(false);
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                break;
        }
    }

    public /* synthetic */ vl1(cv1 cv1Var, a77 a77Var, int i) {
        this.b = cv1Var;
        this.d = a77Var;
        this.c = i;
    }
}
