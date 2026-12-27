// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cu6 b;
    public final /* synthetic */ int c;

    public /* synthetic */ vt6(cu6 cu6Var, int i, byte b) {
        this.a = b;
        this.b = cu6Var;
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.c;
        cu6 cu6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new vt6(cu6Var, i, (byte) 1));
                break;
            case 1:
                cu6Var.z(i);
                break;
            default:
                cu6Var.f.f[i].E(1.0f);
                break;
        }
    }
}
