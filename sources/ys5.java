// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at5 b;
    public final /* synthetic */ t58 c;

    public /* synthetic */ ys5(at5 at5Var, t58 t58Var, byte b) {
        this.a = b;
        this.b = at5Var;
        this.c = t58Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        t58 t58Var = this.c;
        at5 at5Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new ys5(at5Var, t58Var, (byte) 1));
                break;
            default:
                at5Var.i = t58Var.a;
                break;
        }
    }
}
