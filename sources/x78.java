// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x78 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h88 b;

    public /* synthetic */ x78(h88 h88Var, byte b) {
        this.a = b;
        this.b = h88Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h88 h88Var = this.b;
        switch (b) {
            case 0:
                m88 m88Var = h88Var.x;
                i88 i88Var = m88Var.A1;
                if (i88Var != null) {
                    cfb cfbVar = ((teb) i88Var).d;
                    cfbVar.Z0 = false;
                    cfbVar.U();
                }
                m88Var.c1(false);
                m88Var.R2 = true;
                m88Var.u0.E(true);
                break;
            case 1:
                m88 m88Var2 = h88Var.x;
                m88Var2.D3 = true;
                m88Var2.setActive(false);
                break;
            case 2:
                m88 m88Var3 = h88Var.x;
                m88Var3.D3 = true;
                m88Var3.setActive(false);
                break;
            default:
                ((teb) h88Var.x.A1).g(false);
                break;
        }
    }
}
