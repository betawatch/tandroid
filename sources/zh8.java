// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ di8 b;

    public /* synthetic */ zh8(di8 di8Var, byte b) {
        this.a = b;
        this.b = di8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        di8 di8Var = this.b;
        switch (b) {
            case 0:
                di8Var.d();
                break;
            default:
                di8Var.f();
                break;
        }
    }
}
