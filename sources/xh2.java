// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zh2 b;

    public /* synthetic */ xh2(zh2 zh2Var, byte b) {
        this.a = b;
        this.b = zh2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zh2 zh2Var = this.b;
        switch (b) {
            case 0:
                zh2Var.c(true);
                break;
            default:
                zh2Var.e = zh2Var.b();
                byte b2 = zh2Var.f;
                byte b3 = zh2Var.h;
                qx1 qx1Var = zh2Var.a;
                if (zh2Var.b == null) {
                    yh2 yh2Var = new yh2((qx1Var.getUserConfig().e() > qx1Var.a() ? 1 : (qx1Var.getUserConfig().e() == qx1Var.a() ? 0 : -1)) == 0 ? 3 : 0, qx1Var.getCurrentAccount(), qx1Var.getResourceProvider(), zh2Var.getContext(), zh2Var.a);
                    yh2Var.q1 = 1.0f;
                    yh2Var.setWillNotDraw(false);
                    zh2Var.b = yh2Var;
                    int M = an.M(4.0f) + (oo6.a0 ? (byte) 0 : b3);
                    int M2 = an.M(4.0f);
                    int M3 = an.M(4.0f);
                    if (!oo6.a0) {
                        b3 = 0;
                    }
                    yh2Var.setPadding(M, M2, M3 + b3, an.M(b2));
                    zh2Var.b.setDelegate(new xef(zh2Var, (byte) 21));
                    zh2Var.b.setClipChildren(false);
                    zh2Var.b.setClipToPadding(false);
                    zh2Var.addView(zh2Var.b, hyg.e(-2, b2 + 70, 5));
                }
                zh2Var.c(false);
                if (!zh2Var.b.isEnabled()) {
                    zh2Var.y = false;
                    zh2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    zh2Var.y = true;
                    zh2Var.b.m(zh2Var.e, qx1Var.y8, true);
                    zh2Var.b.p(false);
                    break;
                }
        }
    }
}
