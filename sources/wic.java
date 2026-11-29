// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class wic implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ufb b;
    public final /* synthetic */ xa3 c;

    public /* synthetic */ wic(ufb ufbVar, xa3 xa3Var, byte b) {
        this.a = b;
        this.b = ufbVar;
        this.c = xa3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ufb ufbVar = this.b;
                xa3 xa3Var = this.c;
                xic xicVar = (xic) ufbVar.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) xicVar).a.s;
                uk U = mb3Var.U();
                mb3Var.V(U, 1015, new ib3(U, xa3Var, (byte) 24));
                break;
            default:
                ufb ufbVar2 = this.b;
                xa3 xa3Var2 = this.c;
                synchronized (xa3Var2) {
                }
                xic xicVar2 = (xic) ufbVar2.c;
                String str2 = ifc.a;
                v74 v74Var = ((q74) xicVar2).a;
                mb3 mb3Var2 = v74Var.s;
                uk R = mb3Var2.R((s17) mb3Var2.d.e);
                mb3Var2.V(R, 1020, new uh2(R, xa3Var2, (byte) 19));
                v74Var.S = null;
                break;
        }
    }
}
