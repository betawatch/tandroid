// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
