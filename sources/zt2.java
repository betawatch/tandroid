// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lu2 b;

    public /* synthetic */ zt2(lu2 lu2Var, byte b) {
        this.a = b;
        this.b = lu2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lu2 lu2Var = this.b;
        switch (b) {
            case 0:
                lu2Var.c0();
                break;
            case 1:
                if (lu2Var.K) {
                    lu2Var.d.d.requestFocus();
                    gl.F3(lu2Var.d.d);
                    break;
                }
                break;
            default:
                lu2Var.presentFragment(cv1.ga(lu2Var.I), true);
                break;
        }
    }
}
