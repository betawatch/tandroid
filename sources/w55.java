// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class w55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p14 b;
    public final /* synthetic */ int c;

    public /* synthetic */ w55(p14 p14Var, int i, byte b) {
        this.a = b;
        this.b = p14Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        p14 p14Var = this.b;
        switch (b) {
            case 0:
                p27 p27Var = ((y55) ((lp3) p14Var.f).d).d;
                if (p27Var != null) {
                    p27Var.j(i);
                    break;
                }
                break;
            default:
                p27 p27Var2 = ((y55) ((lp3) p14Var.f).d).d;
                if (p27Var2 != null) {
                    p27Var2.k(i);
                    break;
                }
                break;
        }
    }
}
