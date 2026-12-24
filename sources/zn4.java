// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao4 b;

    public /* synthetic */ zn4(ao4 ao4Var, byte b) {
        this.a = b;
        this.b = ao4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ao4 ao4Var = this.b;
        switch (b) {
            case 0:
                ao4Var.d();
                break;
            case 1:
                ao4Var.a();
                break;
            default:
                ao4Var.b(ao4Var.H);
                break;
        }
    }
}
