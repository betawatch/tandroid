// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x58 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i68 b;

    public /* synthetic */ x58(i68 i68Var, byte b) {
        this.a = b;
        this.b = i68Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        i68 i68Var = this.b;
        switch (b) {
            case 0:
                if (i68Var.H) {
                    i68Var.b.invalidate();
                    break;
                }
                break;
            case 1:
                i68Var.h();
                break;
            default:
                int i = i68.r0;
                i68Var.h();
                break;
        }
    }
}
