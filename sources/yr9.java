// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr9 b;

    public /* synthetic */ yr9(zr9 zr9Var, byte b) {
        this.a = b;
        this.b = zr9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zr9 zr9Var = this.b;
        switch (b) {
            case 0:
                int i = zr9Var.a;
                as9 as9Var = zr9Var.w;
                if (i != 0) {
                    as9Var.onBackPressed();
                    break;
                } else {
                    as9Var.dismiss();
                    break;
                }
            default:
                an.J3(zr9Var.n.d);
                break;
        }
    }
}
