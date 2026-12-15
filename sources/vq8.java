// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dr8 b;

    public /* synthetic */ vq8(dr8 dr8Var, boolean z) {
        this.a = (byte) 0;
        this.b = dr8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dr8 dr8Var = this.b;
        switch (b) {
            case 0:
                bm.f3(new vq8(dr8Var, (byte) 3));
                yd2 yd2Var = dr8Var.M;
                if (yd2Var != null) {
                    yd2Var.setVisibility(0);
                    yd2 yd2Var2 = dr8Var.M;
                    yd2Var2.g6 = null;
                    yd2Var2.invalidate();
                }
                zu1 zu1Var = dr8Var.f0;
                if (zu1Var != null) {
                    bm.f3(zu1Var);
                    dr8Var.f0 = null;
                    break;
                }
                break;
            case 1:
                dr8Var.b(false);
                break;
            case 2:
                dr8Var.b(false);
                break;
            default:
                dr8Var.c();
                break;
        }
    }

    public /* synthetic */ vq8(dr8 dr8Var, byte b) {
        this.a = b;
        this.b = dr8Var;
    }
}
