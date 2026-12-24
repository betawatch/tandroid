// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vo1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ yx1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ fi7 d;

    public /* synthetic */ vo1(yx1 yx1Var, int i, fi7 fi7Var) {
        this.b = yx1Var;
        this.c = i;
        this.d = fi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.d;
        int i = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.H4 = null;
                fi7Var.k.replies.read_max_id = i;
                break;
            default:
                d61.b0(yx1Var).c(xo6.M0(2131754481, null)).j();
                pq7.v1(i).n0(false);
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                break;
        }
    }

    public /* synthetic */ vo1(yx1 yx1Var, fi7 fi7Var, int i) {
        this.b = yx1Var;
        this.d = fi7Var;
        this.c = i;
    }
}
