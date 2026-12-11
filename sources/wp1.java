// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz b;

    public /* synthetic */ wp1(zz zzVar, byte b) {
        this.a = b;
        this.b = zzVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zz zzVar = this.b;
        switch (b) {
            case 0:
                am.H3(zzVar);
                break;
            default:
                oo8 oo8Var = (oo8) zzVar.g2;
                td2 td2Var = oo8Var.n;
                if (td2Var != null && td2Var.getDelegate() != null) {
                    oo8Var.n.getDelegate().p1(oo8Var.n, false);
                    break;
                }
                break;
        }
    }
}
