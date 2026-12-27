// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sc8 b;
    public final /* synthetic */ l6a c;

    public /* synthetic */ wb8(sc8 sc8Var, l6a l6aVar, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = l6aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        l6a l6aVar = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.x0(l6aVar, true);
                break;
            default:
                sc8Var.v0(l6aVar);
                break;
        }
    }
}
