// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v52 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d62 b;
    public final /* synthetic */ tn5 c;

    public /* synthetic */ v52(d62 d62Var, tn5 tn5Var, byte b) {
        this.a = b;
        this.b = d62Var;
        this.c = tn5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tn5 tn5Var = this.c;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                try {
                    ((sn2) tn5Var).w();
                } catch (Exception unused) {
                }
                pl.e3(new v52(d62Var, tn5Var, (byte) 1));
                break;
            default:
                d62Var.i0(tn5Var);
                break;
        }
    }
}
