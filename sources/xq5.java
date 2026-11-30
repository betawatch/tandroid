// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar5 b;

    public /* synthetic */ xq5(ar5 ar5Var, byte b) {
        this.a = b;
        this.b = ar5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ar5 ar5Var = this.b;
        switch (b) {
            case 0:
                w01 w01Var = ar5Var.A;
                if (w01Var != null) {
                    ar5Var.a.g(w01Var);
                    ar5Var.A = null;
                    break;
                }
                break;
            default:
                ar5Var.a(null, true, null);
                break;
        }
    }
}
