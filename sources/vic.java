// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class vic implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ ufb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vic(ufb ufbVar, int i, long j) {
        this.b = ufbVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ufb ufbVar = this.b;
        switch (b) {
            case 0:
                xic xicVar = (xic) ufbVar.c;
                String str = ifc.a;
                mb3 mb3Var = ((q74) xicVar).a.s;
                uk R = mb3Var.R((s17) mb3Var.d.e);
                mb3Var.V(R, 1018, new ib3(R, i, j));
                break;
            default:
                xic xicVar2 = (xic) ufbVar.c;
                String str2 = ifc.a;
                mb3 mb3Var2 = ((q74) xicVar2).a.s;
                uk R2 = mb3Var2.R((s17) mb3Var2.d.e);
                mb3Var2.V(R2, 1021, new ib3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ vic(ufb ufbVar, long j, int i) {
        this.b = ufbVar;
        this.c = j;
        this.d = i;
    }
}
