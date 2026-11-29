// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c86 b;

    public /* synthetic */ x76(c86 c86Var, byte b) {
        this.a = b;
        this.b = c86Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                c86Var.b();
                break;
            default:
                c86Var.c();
                break;
        }
    }
}
