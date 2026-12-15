// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g39 b;

    public /* synthetic */ w29(g39 g39Var, byte b) {
        this.a = b;
        this.b = g39Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g39 g39Var = this.b;
        switch (b) {
            case 0:
                g39Var.c();
                break;
            case 1:
                g39Var.d();
                break;
            case 2:
                g39Var.g(false);
                break;
            default:
                g39Var.e();
                break;
        }
    }
}
