// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class wlc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qib b;
    public final /* synthetic */ pb3 c;

    public /* synthetic */ wlc(qib qibVar, pb3 pb3Var, byte b) {
        this.a = b;
        this.b = qibVar;
        this.c = pb3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                qib qibVar = this.b;
                pb3 pb3Var = this.c;
                xlc xlcVar = (xlc) qibVar.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) xlcVar).a.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 1015, new ac3(U, pb3Var, (byte) 24));
                break;
            default:
                qib qibVar2 = this.b;
                pb3 pb3Var2 = this.c;
                synchronized (pb3Var2) {
                }
                xlc xlcVar2 = (xlc) qibVar2.c;
                String str2 = hic.a;
                u84 u84Var = ((p84) xlcVar2).a;
                ec3 ec3Var2 = u84Var.s;
                ck R = ec3Var2.R((t37) ec3Var2.d.e);
                ec3Var2.V(R, 1020, new ev2(R, pb3Var2, (byte) 17));
                u84Var.S = null;
                break;
        }
    }
}
