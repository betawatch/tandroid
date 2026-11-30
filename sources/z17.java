// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i27 b;

    public /* synthetic */ z17(i27 i27Var, byte b) {
        this.a = b;
        this.b = i27Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i27 i27Var = this.b;
        switch (b) {
            case 0:
                i27Var.e();
                break;
            case 1:
                i27.k(i27Var.q, true, true);
                break;
            default:
                i27Var.e();
                break;
        }
    }
}
