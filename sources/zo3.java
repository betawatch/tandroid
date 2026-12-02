// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ip3 b;

    public /* synthetic */ zo3(ip3 ip3Var, byte b) {
        this.a = b;
        this.b = ip3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ip3 ip3Var = this.b;
        switch (b) {
            case 0:
                ip3Var.d(null);
                break;
            case 1:
                ip3Var.g = true;
                ip3Var.d(null);
                break;
            case 2:
                ip3Var.d(null);
                break;
            default:
                ip3Var.f(2, "I recorded it this morning on my way to the office.");
                break;
        }
    }
}
