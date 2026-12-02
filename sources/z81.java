// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z81 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w91 b;

    public /* synthetic */ z81(w91 w91Var, byte b) {
        this.a = b;
        this.b = w91Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        w91 w91Var = this.b;
        switch (b) {
            case 0:
                w91Var.l0(false);
                break;
            default:
                w91Var.c0();
                break;
        }
    }
}
