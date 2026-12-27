// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yya extends o0b {
    public final /* synthetic */ s1b U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yya(s1b s1bVar, Context context) {
        super(context);
        this.U = s1bVar;
    }

    @Override // android.view.View
    public final void setTranslationX(float f) {
        o0b o0bVar;
        float translationX = getTranslationX();
        super.setTranslationX(f);
        s1b s1bVar = this.U;
        o0b[] o0bVarArr = s1bVar.b0;
        if (o0bVarArr[0] == this) {
            float f2 = translationX - f;
            ea5 ea5Var = s1bVar.W1;
            if (ea5Var != null) {
                float f3 = s1bVar.X1 + f2;
                s1bVar.X1 = f3;
                int i = (int) f3;
                if (i != 0) {
                    s1bVar.X1 = f3 - i;
                    ea5Var.h(i, 0);
                }
            }
        }
        if (s1bVar.Z0 && (o0bVar = o0bVarArr[0]) == this) {
            float abs = Math.abs(o0bVar.getTranslationX()) / o0bVarArr[0].getMeasuredWidth();
            s1bVar.m1(abs, o0bVarArr[1].y);
            if (s1bVar.q()) {
                byte b = s1bVar.o0;
                if (b == 2) {
                    s1bVar.f0 = 1.0f - abs;
                } else if (b == 1) {
                    s1bVar.f0 = abs;
                }
                s1bVar.P1(abs);
                float V = s1bVar.V(abs);
                s1bVar.g0 = V;
                s1bVar.i0.setVisibility((V == 0.0f || !s1bVar.q() || s1bVar.n0()) ? 4 : 0);
            } else {
                s1bVar.f0 = 0.0f;
            }
            s1bVar.L1(false);
        }
        s1bVar.C();
        cq3 cq3Var = s1bVar.G0;
        if (cq3Var != null) {
            cq3Var.setTranslationY(s1bVar.B1);
        }
    }
}
