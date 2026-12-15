// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ y58(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.c = null;
                iv8 iv8Var = b68Var.a;
                if (iv8Var != null) {
                    iv8Var.o2();
                    break;
                }
                break;
            default:
                b68Var.b();
                break;
        }
    }
}
