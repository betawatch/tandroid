// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh7 b;

    public /* synthetic */ yh7(zh7 zh7Var, byte b) {
        this.a = b;
        this.b = zh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh7 zh7Var = this.b;
        switch (b) {
            case 0:
                if (zh7Var.W != -1) {
                    q28.f(zh7Var.Y.g0.x).j(zh7Var.W);
                    zh7Var.W = -1;
                    break;
                }
                break;
            case 1:
                zh7Var.Y.i();
                break;
            default:
                if (zh7Var.W != -1) {
                    q28.f(zh7Var.Y.g0.x).j(zh7Var.W);
                    zh7Var.W = -1;
                    break;
                }
                break;
        }
    }
}
