// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yd1 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ xd1(yd1 yd1Var, boolean z, byte b) {
        this.a = b;
        this.b = yd1Var;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        yd1 yd1Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    yd1Var.Y0.setVisibility(8);
                    break;
                }
                break;
            default:
                if (!z) {
                    yd1Var.c1.setVisibility(8);
                    break;
                }
                break;
        }
    }
}
