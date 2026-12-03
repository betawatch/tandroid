// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pib b;
    public final /* synthetic */ ob3 c;

    public /* synthetic */ vlc(pib pibVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = pibVar;
        this.c = ob3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pib pibVar = this.b;
                ob3 ob3Var = this.c;
                wlc wlcVar = (wlc) pibVar.c;
                String str = gic.a;
                dc3 dc3Var = ((o84) wlcVar).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                break;
            default:
                pib pibVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                wlc wlcVar2 = (wlc) pibVar2.c;
                String str2 = gic.a;
                t84 t84Var = ((o84) wlcVar2).a;
                dc3 dc3Var2 = t84Var.s;
                bk R = dc3Var2.R((r37) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                break;
        }
    }
}
