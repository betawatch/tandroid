// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y67 extends pw3 {
    public final int[] R;
    public final /* synthetic */ h77 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y67(h77 h77Var, x67 x67Var, int i) {
        super(i, x67Var);
        this.S = h77Var;
        this.R = new int[2];
    }

    @Override // pw3
    public final void g(ow3 ow3Var) {
        h77 h77Var = this.S;
        d77 d77Var = h77Var.N;
        if (ow3Var != null) {
            if (h77Var.o0 != null) {
                ow3Var.c = true;
                float f = (pw3.f() * pm.p) / 1.3f;
                float f2 = f / 3.0f;
                ow3Var.d = f2;
                ow3Var.e = f2;
                ow3Var.a = Utilities.i(h77Var.o0.right - (0.75f * f), pm.q.x - f, 0.0f);
                ow3Var.b = h77Var.o0.bottom - (f / 2.0f);
                return;
            }
            nb2 nb2Var = h77Var.T;
            if (nb2Var == null || !nb2Var.isAttachedToWindow() || h77Var.T.getMessageObject() == null || h77Var.T.getMessageObject().j1() != h77Var.U) {
                return;
            }
            h77Var.T.getLocationOnScreen(this.R);
            ow3Var.c = true;
            float f3 = (pw3.f() * pm.p) / 1.3f;
            float f4 = f3 / 3.0f;
            ow3Var.d = f4;
            ow3Var.e = f4;
            float f5 = f3 / 2.0f;
            ow3Var.a = Utilities.i(((d77Var.getScaleX() * h77Var.T.getTimeX()) + r9[0]) - f5, pm.q.x - f3, 0.0f);
            ow3Var.b = ((d77Var.getScaleY() * h77Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
