// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xi0 b;

    public /* synthetic */ vi0(xi0 xi0Var, byte b) {
        this.a = b;
        this.b = xi0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xi0 xi0Var = this.b;
        switch (b) {
            case 0:
                xi0Var.a(null, false);
                break;
            default:
                xi0Var.b(true);
                break;
        }
    }
}
