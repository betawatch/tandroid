// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g76 b;

    public /* synthetic */ yq1(g76 g76Var, byte b) {
        this.a = b;
        this.b = g76Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g76 g76Var = this.b;
        switch (b) {
            case 0:
                g76Var.s();
                break;
            case 1:
                g76Var.s();
                break;
            case 2:
                g76Var.s();
                break;
            case 3:
                z66 z66Var = g76Var.m;
                if (z66Var != null) {
                    cn.x1(z66Var.getContentView());
                    break;
                }
                break;
            case 4:
                z66 z66Var2 = g76Var.m;
                if (z66Var2 != null) {
                    cn.x1(z66Var2.getContentView());
                    break;
                }
                break;
            case 5:
                z66 z66Var3 = g76Var.m;
                if (z66Var3 != null) {
                    cn.x1(z66Var3.getContentView());
                    break;
                }
                break;
            case 6:
                g76Var.s();
                break;
            case 7:
                g76Var.s();
                break;
            default:
                g76Var.v();
                break;
        }
    }
}
