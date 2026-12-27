// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ai2 b;

    public /* synthetic */ yh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 0:
                ai2Var.c(true);
                break;
            default:
                ai2Var.e = ai2Var.b();
                byte b2 = ai2Var.f;
                byte b3 = ai2Var.h;
                rx1 rx1Var = ai2Var.a;
                if (ai2Var.b == null) {
                    zh2 zh2Var = new zh2((rx1Var.getUserConfig().e() > rx1Var.a() ? 1 : (rx1Var.getUserConfig().e() == rx1Var.a() ? 0 : -1)) == 0 ? 3 : 0, rx1Var.getCurrentAccount(), rx1Var.getResourceProvider(), ai2Var.getContext(), ai2Var.a);
                    zh2Var.q1 = 1.0f;
                    zh2Var.setWillNotDraw(false);
                    ai2Var.b = zh2Var;
                    int M = an.M(4.0f) + (qo6.a0 ? (byte) 0 : b3);
                    int M2 = an.M(4.0f);
                    int M3 = an.M(4.0f);
                    if (!qo6.a0) {
                        b3 = 0;
                    }
                    zh2Var.setPadding(M, M2, M3 + b3, an.M(b2));
                    ai2Var.b.setDelegate(new mgf(ai2Var, (byte) 21));
                    ai2Var.b.setClipChildren(false);
                    ai2Var.b.setClipToPadding(false);
                    ai2Var.addView(ai2Var.b, tzg.e(-2, b2 + 70, 5));
                }
                ai2Var.c(false);
                if (!ai2Var.b.isEnabled()) {
                    ai2Var.y = false;
                    ai2Var.b.setTransitionProgress(1.0f);
                    break;
                } else {
                    ai2Var.y = true;
                    ai2Var.b.m(ai2Var.e, rx1Var.y8, true);
                    ai2Var.b.p(false);
                    break;
                }
        }
    }
}
