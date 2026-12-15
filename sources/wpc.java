// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class wpc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgc b;
    public final /* synthetic */ kc3 c;

    public /* synthetic */ wpc(jgc jgcVar, kc3 kc3Var, byte b) {
        this.a = b;
        this.b = jgcVar;
        this.c = kc3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                jgc jgcVar = this.b;
                kc3 kc3Var = this.c;
                xpc xpcVar = (xpc) jgcVar.c;
                String str = gmc.a;
                zc3 zc3Var = ((j94) xpcVar).a.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 1015, new vc3(U, kc3Var, (byte) 24));
                break;
            default:
                jgc jgcVar2 = this.b;
                kc3 kc3Var2 = this.c;
                synchronized (kc3Var2) {
                }
                xpc xpcVar2 = (xpc) jgcVar2.c;
                String str2 = gmc.a;
                o94 o94Var = ((j94) xpcVar2).a;
                zc3 zc3Var2 = o94Var.s;
                ok R = zc3Var2.R((w57) zc3Var2.d.e);
                zc3Var2.V(R, 1020, new ow2(R, kc3Var2, (byte) 16));
                o94Var.S = null;
                break;
        }
    }
}
