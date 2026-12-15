// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class y57 implements ew2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq b;
    public final /* synthetic */ zg6 c;
    public final /* synthetic */ lz6 d;

    public /* synthetic */ y57(kq kqVar, zg6 zg6Var, lz6 lz6Var, byte b) {
        this.a = b;
        this.b = kqVar;
        this.c = zg6Var;
        this.d = lz6Var;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        lz6 lz6Var = this.d;
        zg6 zg6Var = this.c;
        kq kqVar = this.b;
        a67 a67Var = (a67) obj;
        switch (b) {
            case 0:
                a67Var.u(kqVar.b, (w57) kqVar.c, zg6Var, lz6Var);
                break;
            default:
                a67Var.s(kqVar.b, (w57) kqVar.c, zg6Var, lz6Var);
                break;
        }
    }
}
