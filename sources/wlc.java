// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qib b;
    public final /* synthetic */ ob3 c;

    public /* synthetic */ wlc(qib qibVar, ob3 ob3Var, byte b) {
        this.a = b;
        this.b = qibVar;
        this.c = ob3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qib qibVar = this.b;
                ob3 ob3Var = this.c;
                xlc xlcVar = (xlc) qibVar.c;
                String str = hic.a;
                dc3 dc3Var = ((o84) xlcVar).a.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 1015, new zb3(U, ob3Var, (byte) 24));
                break;
            default:
                qib qibVar2 = this.b;
                ob3 ob3Var2 = this.c;
                synchronized (ob3Var2) {
                }
                xlc xlcVar2 = (xlc) qibVar2.c;
                String str2 = hic.a;
                t84 t84Var = ((o84) xlcVar2).a;
                dc3 dc3Var2 = t84Var.s;
                bk R = dc3Var2.R((s37) dc3Var2.d.e);
                dc3Var2.V(R, 1020, new dv2(R, ob3Var2, (byte) 17));
                t84Var.S = null;
                break;
        }
    }
}
