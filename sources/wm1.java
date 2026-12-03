// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ cw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ u87 d;

    public /* synthetic */ wm1(cw1 cw1Var, int i, u87 u87Var) {
        this.b = cw1Var;
        this.c = i;
        this.d = u87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        u87 u87Var = this.d;
        int i = this.c;
        cw1 cw1Var = this.b;
        switch (b) {
            case 0:
                cw1Var.D4 = null;
                u87Var.k.replies.read_max_id = i;
                break;
            default:
                c41.b0(cw1Var).c(qf6.M0(2131754481, null)).j();
                ah7.s1(i).n0(false);
                cw1Var.ab(u87Var);
                cw1Var.cb(u87Var);
                break;
        }
    }

    public /* synthetic */ wm1(cw1 cw1Var, u87 u87Var, int i) {
        this.b = cw1Var;
        this.d = u87Var;
        this.c = i;
    }
}
