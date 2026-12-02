// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xl9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ in9 b;
    public final /* synthetic */ int c;

    public /* synthetic */ xl9(in9 in9Var, int i, byte b) {
        this.a = b;
        this.b = in9Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        in9 in9Var = this.b;
        switch (b) {
            case 0:
                in9Var.k4(i);
                break;
            case 1:
                in9Var.j4(i);
                break;
            case 2:
                in9Var.l4(i);
                break;
            default:
                in9Var.scrollBy(0, i);
                break;
        }
    }
}
