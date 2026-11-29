// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ag8 b;

    public /* synthetic */ wf8(ag8 ag8Var, byte b) {
        this.a = b;
        this.b = ag8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ag8 ag8Var = this.b;
        switch (b) {
            case 0:
                ag8Var.d();
                break;
            default:
                ag8Var.f();
                break;
        }
    }
}
