// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
                dc3 dc3Var = ((o84) xlcVar).a.s;
                bk R = dc3Var.R((s37) dc3Var.d.e);
                dc3Var.V(R, 1018, new zb3(R, i, j));
                break;
            default:
                xlc xlcVar2 = (xlc) qibVar.c;
                String str2 = hic.a;
                dc3 dc3Var2 = ((o84) xlcVar2).a.s;
                bk R2 = dc3Var2.R((s37) dc3Var2.d.e);
                dc3Var2.V(R2, 1021, new zb3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ vlc(qib qibVar, long j, int i) {
        this.b = qibVar;
        this.c = j;
        this.d = i;
    }
}
