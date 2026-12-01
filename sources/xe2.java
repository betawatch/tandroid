// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xe2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ze2 b;

    public /* synthetic */ xe2(ze2 ze2Var, byte b) {
        this.a = b;
        this.b = ze2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ze2 ze2Var = this.b;
        switch (b) {
            case 0:
                ze2Var.c(true);
                break;
            default:
                ze2Var.e = ze2Var.b();
                byte b2 = ze2Var.f;
                byte b3 = ze2Var.h;
                ov1 ov1Var = ze2Var.a;
                if (ze2Var.b == null) {
                    ye2 ye2Var = new ye2((ov1Var.getUserConfig().e() > ov1Var.a() ? 1 : (ov1Var.getUserConfig().e() == ov1Var.a() ? 0 : -1)) == 0 ? 3 : 0, ov1Var.getCurrentAccount(), ov1Var.getResourceProvider(), ze2Var.getContext(), ze2Var.a);
                    ye2Var.n1 = 1.0f;
                    ye2Var.setWillNotDraw(false);
                    ze2Var.b = ye2Var;
                    int M = gl.M(4.0f) + (ve6.a0 ? (byte) 0 : b3);
                    int M2 = gl.M(4.0f);
                    int M3 = gl.M(4.0f);
                    if (!ve6.a0) {
                        b3 = 0;
                    }
                    ye2Var.setPadding(M, M2, M3 + b3, gl.M(b2));
                    ze2Var.b.setDelegate(new tr9(ze2Var, (byte) 21));
                    ze2Var.b.setClipChildren(false);
                    ze2Var.b.setClipToPadding(false);
                    ze2Var.addView(ze2Var.b, uxe.e(-2, b2 + 70, 5));
                }
                ze2Var.c(false);
                if (!ze2Var.b.isEnabled()) {
                    ze2Var.y = false;
                    ze2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    ze2Var.y = true;
                    ze2Var.b.m(ze2Var.e, ov1Var.s8, true);
                    ze2Var.b.p(false);
                    break;
                }
        }
    }
}
