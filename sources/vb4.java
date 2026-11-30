// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class vb4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dc4 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vb4(dc4 dc4Var, int i, byte b) {
        this.a = b;
        this.b = dc4Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        dc4 dc4Var = this.b;
        switch (b) {
            case 0:
                rc4 rc4Var = dc4Var.g0;
                if (rc4Var != null) {
                    rc4Var.b(dc4Var, i);
                }
                dc4Var.g();
                break;
            case 1:
                dc4Var.F0.add(Integer.valueOf(i));
                break;
            case 2:
                dc4Var.F0.remove(Integer.valueOf(i));
                break;
            default:
                dc4Var.F0.remove(Integer.valueOf(i));
                break;
        }
    }
}
