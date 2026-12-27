// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy8 b;

    public /* synthetic */ xx8(fy8 fy8Var, boolean z) {
        this.a = (byte) 0;
        this.b = fy8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fy8 fy8Var = this.b;
        switch (b) {
            case 0:
                an.h3(new xx8(fy8Var, (byte) 3));
                vf2 vf2Var = fy8Var.P;
                if (vf2Var != null) {
                    vf2Var.setVisibility(0);
                    vf2 vf2Var2 = fy8Var.P;
                    vf2Var2.j6 = null;
                    vf2Var2.invalidate();
                }
                iw1 iw1Var = fy8Var.i0;
                if (iw1Var != null) {
                    an.h3(iw1Var);
                    fy8Var.i0 = null;
                    break;
                }
                break;
            case 1:
                fy8Var.b(false);
                break;
            case 2:
                fy8Var.b(false);
                break;
            default:
                fy8Var.c();
                break;
        }
    }

    public /* synthetic */ xx8(fy8 fy8Var, byte b) {
        this.a = b;
        this.b = fy8Var;
    }
}
