// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vn1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn1 b;

    public /* synthetic */ vn1(zn1 zn1Var, byte b) {
        this.a = b;
        this.b = zn1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zn1 zn1Var = this.b;
        switch (b) {
            case 0:
                wn1 wn1Var = zn1Var.o0;
                if (wn1Var != null) {
                    wn1Var.x0(zn1Var);
                    break;
                }
                break;
            default:
                zn1Var.requestLayout();
                break;
        }
    }
}
