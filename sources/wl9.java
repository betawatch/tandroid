// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hn9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wl9(hn9 hn9Var, int i, byte b) {
        this.a = b;
        this.b = hn9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        hn9 hn9Var = this.b;
        switch (b) {
            case 0:
                hn9Var.k4(i);
                break;
            case 1:
                hn9Var.j4(i);
                break;
            case 2:
                hn9Var.l4(i);
                break;
            default:
                hn9Var.scrollBy(0, i);
                break;
        }
    }
}
