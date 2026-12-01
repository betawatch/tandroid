// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ep7 b;

    public /* synthetic */ xo7(ep7 ep7Var, byte b) {
        this.a = b;
        this.b = ep7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ep7 ep7Var = this.b;
        switch (b) {
            case 0:
                gl.u1(ep7Var.h1);
                break;
            default:
                gl.F3(ep7Var.i1.getEditText());
                break;
        }
    }
}
