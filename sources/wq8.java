// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er8 b;

    public /* synthetic */ wq8(er8 er8Var, boolean z) {
        this.a = (byte) 0;
        this.b = er8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        er8 er8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new wq8(er8Var, (byte) 3));
                yd2 yd2Var = er8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = er8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = er8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    er8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                er8Var.b(false);
                break;
            case 2:
                er8Var.b(false);
                break;
            default:
                er8Var.c();
                break;
        }
    }

    public /* synthetic */ wq8(er8 er8Var, byte b) {
        this.a = b;
        this.b = er8Var;
    }
}
