// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zd8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce8 b;

    public /* synthetic */ zd8(ce8 ce8Var, byte b) {
        this.a = b;
        this.b = ce8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce8 ce8Var = this.b;
        switch (b) {
            case 0:
                ce8Var.c = null;
                c89 c89Var = ce8Var.a;
                if (c89Var != null) {
                    c89Var.n2();
                    break;
                }
                break;
            default:
                ce8Var.b();
                break;
        }
    }
}
