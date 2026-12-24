// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;

    public /* synthetic */ vi7(wi7 wi7Var, byte b) {
        this.a = b;
        this.b = wi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                if (wi7Var.W != -1) {
                    j38.f(wi7Var.Y.g0.x).j(wi7Var.W);
                    wi7Var.W = -1;
                    break;
                }
                break;
            case 1:
                wi7Var.Y.i();
                break;
            default:
                if (wi7Var.W != -1) {
                    j38.f(wi7Var.Y.g0.x).j(wi7Var.W);
                    wi7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
