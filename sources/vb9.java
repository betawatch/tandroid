// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class vb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yb9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vb9(yb9 yb9Var, int i, byte b) {
        this.a = b;
        this.b = yb9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        yb9 yb9Var = this.b;
        switch (b) {
            case 0:
                yb9Var.b.f(i, yb9Var.d.i(i));
                break;
            default:
                yb9Var.b.f(i, yb9Var.d.i(i));
                break;
        }
    }
}
