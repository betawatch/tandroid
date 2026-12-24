// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vd7 extends wy3 {
    public final int[] O;
    public final /* synthetic */ fe7 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vd7(fe7 fe7Var, ud7 ud7Var, int i) {
        super(i, ud7Var);
        this.P = fe7Var;
        this.O = new int[2];
    }

    @Override // wy3
    public final void g(vy3 vy3Var) {
        fe7 fe7Var = this.P;
        be7 be7Var = fe7Var.K;
        if (vy3Var != null) {
            if (fe7Var.l0 != null) {
                vy3Var.c = true;
                float f = (wy3.f() * bm.p) / 1.3f;
                float f2 = f / 3.0f;
                vy3Var.d = f2;
                vy3Var.e = f2;
                vy3Var.a = Utilities.i(fe7Var.l0.right - (0.75f * f), bm.q.x - f, 0.0f);
                vy3Var.b = fe7Var.l0.bottom - (f / 2.0f);
                return;
            }
            yd2 yd2Var = fe7Var.Q;
            if (yd2Var == null || !yd2Var.isAttachedToWindow() || fe7Var.Q.getMessageObject() == null || fe7Var.Q.getMessageObject().i1() != fe7Var.R) {
                return;
            }
            fe7Var.Q.getLocationOnScreen(this.O);
            vy3Var.c = true;
            float f3 = (wy3.f() * bm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            vy3Var.d = f4;
            vy3Var.e = f4;
            float f5 = f3 / 2.0f;
            vy3Var.a = Utilities.i(((be7Var.getScaleX() * fe7Var.Q.getTimeX()) + r9[0]) - f5, bm.q.x - f3, 0.0f);
            vy3Var.b = ((be7Var.getScaleY() * fe7Var.Q.getTimeY()) + r9[1]) - f5;
        }
    }
}
