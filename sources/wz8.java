// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zz8 b;
    public final /* synthetic */ int c;

    public /* synthetic */ wz8(zz8 zz8Var, int i, byte b) {
        this.a = b;
        this.b = zz8Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        zz8 zz8Var = this.b;
        switch (b) {
            case 0:
                zz8Var.b.e(i, zz8Var.d.i(i));
                break;
            default:
                zz8Var.b.e(i, zz8Var.d.i(i));
                break;
        }
    }
}
