// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ar5 b;
    public final /* synthetic */ h38 c;

    public /* synthetic */ yq5(ar5 ar5Var, h38 h38Var, byte b) {
        this.a = b;
        this.b = ar5Var;
        this.c = h38Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h38 h38Var = this.c;
        ar5 ar5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new yq5(ar5Var, h38Var, (byte) 1));
                break;
            default:
                ar5Var.i = h38Var.a;
                break;
        }
    }
}
