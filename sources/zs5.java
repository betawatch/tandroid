// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bt5 b;
    public final /* synthetic */ r58 c;

    public /* synthetic */ zs5(bt5 bt5Var, r58 r58Var, byte b) {
        this.a = b;
        this.b = bt5Var;
        this.c = r58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        r58 r58Var = this.c;
        bt5 bt5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new zs5(bt5Var, r58Var, (byte) 1));
                break;
            default:
                bt5Var.i = r58Var.a;
                break;
        }
    }
}
