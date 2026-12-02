// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i47 b;

    public /* synthetic */ z37(i47 i47Var, byte b) {
        this.a = b;
        this.b = i47Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i47 i47Var = this.b;
        switch (b) {
            case 0:
                i47Var.e();
                break;
            case 1:
                i47.k(i47Var.q, true, true);
                break;
            default:
                i47Var.e();
                break;
        }
    }
}
