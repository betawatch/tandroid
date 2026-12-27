// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ by3 b;
    public final /* synthetic */ cy3 c;

    public /* synthetic */ zx3(by3 by3Var, cy3 cy3Var, byte b) {
        this.a = b;
        this.b = by3Var;
        this.c = cy3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy3 cy3Var = this.c;
        by3 by3Var = this.b;
        switch (b) {
            case 0:
                cy3Var.J(by3Var.a, by3Var.b);
                break;
            default:
                cy3Var.z(by3Var.a, by3Var.b);
                break;
        }
    }
}
