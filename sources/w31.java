// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w31 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c31 b;

    public /* synthetic */ w31(c31 c31Var, byte b) {
        this.a = b;
        this.b = c31Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c31 c31Var = this.b;
        switch (b) {
            case 0:
                c31Var.performHapticFeedback(3, 2);
                break;
            default:
                c31Var.performHapticFeedback(3, 2);
                break;
        }
    }
}
