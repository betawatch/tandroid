// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class vlc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ qib b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vlc(qib qibVar, int i, long j) {
        this.b = qibVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qib qibVar = this.b;
        switch (b) {
            case 0:
                xlc xlcVar = (xlc) qibVar.c;
                String str = hic.a;
                ec3 ec3Var = ((p84) xlcVar).a.s;
                ck R = ec3Var.R((t37) ec3Var.d.e);
                ec3Var.V(R, 1018, new ac3(R, i, j));
                break;
            default:
                xlc xlcVar2 = (xlc) qibVar.c;
                String str2 = hic.a;
                ec3 ec3Var2 = ((p84) xlcVar2).a.s;
                ck R2 = ec3Var2.R((t37) ec3Var2.d.e);
                ec3Var2.V(R2, 1021, new ac3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ vlc(qib qibVar, long j, int i) {
        this.b = qibVar;
        this.c = j;
        this.d = i;
    }
}
