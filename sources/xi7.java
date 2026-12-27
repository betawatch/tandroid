// default package

import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xi7 extends s24 {
    public final int[] R;
    public final /* synthetic */ hj7 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi7(hj7 hj7Var, wi7 wi7Var, int i) {
        super(i, wi7Var);
        this.S = hj7Var;
        this.R = new int[2];
    }

    @Override // s24
    public final void g(r24 r24Var) {
        hj7 hj7Var = this.S;
        dj7 dj7Var = hj7Var.N;
        if (r24Var != null) {
            if (hj7Var.o0 != null) {
                r24Var.c = true;
                float f = (s24.f() * an.p) / 1.3f;
                float f2 = f / 3.0f;
                r24Var.d = f2;
                r24Var.e = f2;
                r24Var.a = Utilities.i(hj7Var.o0.right - (0.75f * f), an.q.x - f, 0.0f);
                r24Var.b = hj7Var.o0.bottom - (f / 2.0f);
                return;
            }
            vf2 vf2Var = hj7Var.T;
            if (vf2Var == null || !vf2Var.isAttachedToWindow() || hj7Var.T.getMessageObject() == null || hj7Var.T.getMessageObject().i1() != hj7Var.U) {
                return;
            }
            hj7Var.T.getLocationOnScreen(this.R);
            r24Var.c = true;
            float f3 = (s24.f() * an.p) / 1.3f;
            float f4 = f3 / 3.0f;
            r24Var.d = f4;
            r24Var.e = f4;
            float f5 = f3 / 2.0f;
            r24Var.a = Utilities.i(((dj7Var.getScaleX() * hj7Var.T.getTimeX()) + r9[0]) - f5, an.q.x - f3, 0.0f);
            r24Var.b = ((dj7Var.getScaleY() * hj7Var.T.getTimeY()) + r9[1]) - f5;
        }
    }
}
