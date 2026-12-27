// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd8 b;

    public /* synthetic */ zc8(cd8 cd8Var, byte b) {
        this.a = b;
        this.b = cd8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cd8 cd8Var = this.b;
        switch (b) {
            case 0:
                cd8Var.c = null;
                d79 d79Var = cd8Var.a;
                if (d79Var != null) {
                    d79Var.n2();
                    break;
                }
                break;
            default:
                cd8Var.b();
                break;
        }
    }
}
