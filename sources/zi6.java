// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl3 b;

    public /* synthetic */ zi6(gl3 gl3Var, byte b) {
        this.a = b;
        this.b = gl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gl3 gl3Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new zi6(gl3Var, (byte) 1));
                break;
            default:
                gl3Var.a("CANCELLED");
                break;
        }
    }
}
