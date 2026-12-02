// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xza b;
    public final /* synthetic */ vy4 c;

    public /* synthetic */ vwa(xza xzaVar, vy4 vy4Var, byte b) {
        this.a = b;
        this.b = xzaVar;
        this.c = vy4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vy4 vy4Var = this.c;
        xza xzaVar = this.b;
        switch (b) {
            case 0:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    xzaVar.M0 = true;
                }
                xzaVar.dismiss();
                break;
            default:
                if (vy4Var != null) {
                    vy4Var.dismiss();
                    xzaVar.M0 = true;
                }
                xzaVar.dismiss();
                break;
        }
    }
}
