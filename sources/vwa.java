// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
