// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys9 b;

    public /* synthetic */ xs9(ys9 ys9Var, byte b) {
        this.a = b;
        this.b = ys9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ys9 ys9Var = this.b;
        switch (b) {
            case 0:
                int i = ys9Var.a;
                zs9 zs9Var = ys9Var.w;
                if (i != 0) {
                    zs9Var.onBackPressed();
                    break;
                } else {
                    zs9Var.dismiss();
                    break;
                }
            default:
                an.J3(ys9Var.n.d);
                break;
        }
    }
}
