// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ye4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ ye4(gf4 gf4Var, int i, byte b) {
        this.a = b;
        this.b = gf4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        gf4 gf4Var = this.b;
        switch (b) {
            case 0:
                uf4 uf4Var = gf4Var.g0;
                if (uf4Var != null) {
                    uf4Var.b(gf4Var, i);
                }
                gf4Var.g();
                break;
            case 1:
                gf4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                gf4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                gf4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
