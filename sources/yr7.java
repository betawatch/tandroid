// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ es7 b;

    public /* synthetic */ yr7(es7 es7Var, byte b) {
        this.a = b;
        this.b = es7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        es7 es7Var = this.b;
        switch (b) {
            case 0:
                bm.w1(es7Var.h1);
                break;
            default:
                bm.H3(es7Var.i1.getEditText());
                break;
        }
    }
}
