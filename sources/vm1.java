// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ e97 d;

    public /* synthetic */ vm1(bw1 bw1Var, int i, e97 e97Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = e97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        e97 e97Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                e97Var.k.replies.read_max_id = i;
                break;
            default:
                c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                kh7.s1(i).n0(false);
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                break;
        }
    }

    public /* synthetic */ vm1(bw1 bw1Var, e97 e97Var, int i) {
        this.b = bw1Var;
        this.d = e97Var;
        this.c = i;
    }
}
