// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class wz6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n07 b;

    public /* synthetic */ wz6(n07 n07Var, byte b) {
        this.a = b;
        this.b = n07Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n07 n07Var = this.b;
        switch (b) {
            case 0:
                n07Var.m0(new wz6(n07Var, (byte) 1));
                break;
            default:
                n07Var.p0();
                break;
        }
    }
}
