// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ya2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hb2 b;

    public /* synthetic */ ya2(hb2 hb2Var, byte b) {
        this.a = b;
        this.b = hb2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hb2 hb2Var = this.b;
        switch (b) {
            case 0:
                hb2 hb2Var2 = this.b;
                hb2Var2.W(true, 2147483646, 0, 0L, false);
                hj7 hj7Var = hb2Var2.o0;
                if (hj7Var != null) {
                    hj7Var.f(false);
                    hb2Var2.o0 = null;
                    break;
                }
                break;
            case 1:
                hb2 hb2Var3 = this.b;
                hb2Var3.W(false, 0, 0, 0L, false);
                hj7 hj7Var2 = hb2Var3.o0;
                if (hj7Var2 != null) {
                    hj7Var2.f(true);
                    hb2Var3.o0 = null;
                    break;
                }
                break;
            case 2:
                if (!aee.h(hb2Var.M).p()) {
                    new w09(hb2Var.d.n1, hb2Var.getContext(), hb2Var.M, 43, true).show();
                    break;
                }
                break;
            case 3:
                if (hb2Var.d0 && hb2Var.f0 == null && hb2Var.g0 == 0) {
                    hb2Var.q0();
                    break;
                }
                break;
            case 4:
                zy9 zy9Var = hb2Var.O;
                if (zy9Var != null) {
                    zy9Var.setSendEnabled(hb2Var.N.R3());
                    break;
                }
                break;
            default:
                hb2Var.y0();
                break;
        }
    }
}
