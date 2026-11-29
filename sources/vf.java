// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fh7 b;

    public /* synthetic */ vf(fh7 fh7Var, byte b) {
        this.a = b;
        this.b = fh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fh7 fh7Var = this.b;
        switch (b) {
            case 0:
                fh7Var.A(false);
                break;
            case 1:
                fh7Var.A(false);
                break;
            default:
                fh7Var.A(true);
                break;
        }
    }
}
