// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ au4 b;

    public /* synthetic */ zt4(au4 au4Var, byte b) {
        this.a = b;
        this.b = au4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        au4 au4Var = this.b;
        switch (b) {
            case 0:
                if (au4Var.d.N == au4Var) {
                    au4Var.d.d0 = false;
                    au4Var.d.e0 = null;
                    au4Var.d.h();
                    break;
                }
                break;
            default:
                if (au4Var.d.N == au4Var && !au4Var.b) {
                    au4Var.d.d0 = true;
                    Runnable runnable = au4Var.d.e0;
                    au4Var.d.e0 = null;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
        }
    }
}
