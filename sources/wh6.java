// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class wh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hi6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wh6(hi6 hi6Var, int i, byte b) {
        this.a = b;
        this.b = hi6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hi6 hi6Var = this.b;
        switch (b) {
            case 0:
                hi6Var.P = false;
                hi6Var.j(i);
                break;
            case 1:
                hi6Var.P = false;
                hi6Var.j(i);
                break;
            case 2:
                hi6Var.Z0(i, null, true, null);
                break;
            default:
                hi6Var.Z0(i, null, true, null);
                break;
        }
    }
}
