// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zw9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ky9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ zw9(ky9 ky9Var, int i, byte b) {
        this.a = b;
        this.b = ky9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        ky9 ky9Var = this.b;
        switch (b) {
            case 0:
                ky9Var.l4(i);
                break;
            case 1:
                ky9Var.k4(i);
                break;
            case 2:
                ky9Var.m4(i);
                break;
            default:
                ky9Var.scrollBy(0, i);
                break;
        }
    }
}
