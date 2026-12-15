// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fw2 b;
    public final /* synthetic */ int c;

    public /* synthetic */ yg7(fw2 fw2Var, int i, byte b) {
        this.a = b;
        this.b = fw2Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        fw2 fw2Var = this.b;
        switch (b) {
            case 0:
                fw2Var.accept(Integer.valueOf(i));
                break;
            default:
                fw2Var.accept(Integer.valueOf(i));
                break;
        }
    }
}
