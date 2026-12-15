// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a00 b;

    public /* synthetic */ vp1(a00 a00Var, byte b) {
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
                sp8 sp8Var = (sp8) a00Var.g2;
                yd2 yd2Var = sp8Var.n;
                if (yd2Var != null && yd2Var.getDelegate() != null) {
                    sp8Var.n.getDelegate().D1(sp8Var.n, false);
                    break;
                }
                break;
        }
    }
}
