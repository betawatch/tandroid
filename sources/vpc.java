// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vpc implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ jgc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vpc(jgc jgcVar, int i, long j) {
        this.b = jgcVar;
        this.d = i;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        jgc jgcVar = this.b;
        switch (b) {
            case 0:
                xpc xpcVar = (xpc) jgcVar.c;
                String str = gmc.a;
                zc3 zc3Var = ((j94) xpcVar).a.s;
                ok R = zc3Var.R((w57) zc3Var.d.e);
                zc3Var.V(R, 1018, new vc3(R, i, j));
                break;
            default:
                xpc xpcVar2 = (xpc) jgcVar.c;
                String str2 = gmc.a;
                zc3 zc3Var2 = ((j94) xpcVar2).a.s;
                ok R2 = zc3Var2.R((w57) zc3Var2.d.e);
                zc3Var2.V(R2, 1021, new vc3(R2, j, i));
                break;
        }
    }

    public /* synthetic */ vpc(jgc jgcVar, long j, int i) {
        this.b = jgcVar;
        this.c = j;
        this.d = i;
    }
}
