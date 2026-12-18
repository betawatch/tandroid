// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ zw1 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ug7 d;

    public /* synthetic */ xn1(zw1 zw1Var, int i, ug7 ug7Var) {
        this.b = zw1Var;
        this.c = i;
        this.d = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.d;
        int i = this.c;
        zw1 zw1Var = this.b;
        switch (b) {
            case 0:
                zw1Var.G4 = null;
                ug7Var.k.replies.read_max_id = i;
                break;
            default:
                d51.b0(zw1Var).c(on6.M0(2131754481, null)).j();
                ep7.s1(i).n0(false);
                zw1Var.eb(ug7Var);
                zw1Var.gb(ug7Var);
                break;
        }
    }

    public /* synthetic */ xn1(zw1 zw1Var, ug7 ug7Var, int i) {
        this.b = zw1Var;
        this.d = ug7Var;
        this.c = i;
    }
}
