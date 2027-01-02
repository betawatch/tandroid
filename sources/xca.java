// default package

import android.graphics.Typeface;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xca extends kb {
    public final /* synthetic */ yca x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xca(yca ycaVar, yca ycaVar2) {
        super(ycaVar2);
        this.x = ycaVar;
    }

    @Override // kb
    public final boolean b() {
        lda ldaVar = this.x.k0;
        if (ldaVar.L || !ldaVar.S1) {
            return false;
        }
        return !ldaVar.m1.o();
    }

    @Override // kb
    public final void e(float f, float f2, boolean z) {
        yca ycaVar = this.x;
        lda ldaVar = ycaVar.k0;
        int i = lda.S2;
        for (int i2 = 0; i2 < ldaVar.b.getChildCount(); i2++) {
            View childAt = ldaVar.b.getChildAt(i2);
            if (childAt != ldaVar.p1 && childAt != ldaVar.u1 && childAt != ldaVar.M1[1] && childAt != ldaVar.w1 && childAt != ldaVar.l1 && childAt != ldaVar.W1 && childAt != ldaVar.o1) {
                childAt.setTranslationY(f);
            }
        }
        pca pcaVar = ldaVar.z1;
        ldaVar.n2 = f;
        int i3 = ycaVar.f0;
        if (i3 != -1) {
            if (!z) {
                f2 = 1.0f - f2;
            }
            float f3 = 1.0f - f2;
            ldaVar.j2 = (int) ((ycaVar.g0 * f2) + (i3 * f3));
            float f4 = ((i3 - r5) * f3) + f;
            pcaVar.setTranslationY(f4);
            if (z) {
                ldaVar.A1.setTranslationY(f4);
            } else {
                ldaVar.A1.setTranslationY(f4 + ldaVar.z1.getPaddingTop());
            }
        } else {
            int i4 = ycaVar.h0;
            if (i4 != -1) {
                float f5 = 1.0f - f2;
                ldaVar.j2 = (int) ((ycaVar.i0 * f2) + (i4 * f5));
                if (!z) {
                    f5 = f2;
                }
                if (z) {
                    pcaVar.setTranslationY(f - ((i4 - r5) * f2));
                } else {
                    pcaVar.setTranslationY(((r5 - i4) * f5) + f);
                }
            }
        }
        ldaVar.z1.setTopGlowOffset((int) (ldaVar.j2 + ldaVar.n2));
        ldaVar.k1.setTranslationY(ldaVar.j2 + ldaVar.n2);
        ldaVar.K1.setTranslationY(ldaVar.j2 + ldaVar.n2);
        ldaVar.l1.invalidate();
        ldaVar.G0 = ldaVar.n2;
        ldaVar.c.invalidate();
        ldaVar.P0();
        ycaVar.invalidate();
    }

    @Override // kb
    public final void f() {
        lda ldaVar = this.x.k0;
        f02 f02Var = ldaVar.m1;
        if (f02Var == null || !f02Var.o()) {
            Typeface typeface = pm.a;
        }
        ldaVar.l2 = false;
        int i = ldaVar.j2;
        ldaVar.k2 = i;
        ldaVar.z1.setTopGlowOffset(i);
        ldaVar.k1.setTranslationY(ldaVar.j2);
        ldaVar.K1.setTranslationY(ldaVar.j2);
        ldaVar.z1.setTranslationY(0.0f);
        ldaVar.A1.setTranslationY(0.0f);
        ldaVar.P0();
    }

    @Override // kb
    public final void g(boolean z) {
        yca ycaVar = this.x;
        lda ldaVar = ycaVar.k0;
        int i = ldaVar.k2;
        int i2 = ldaVar.j2;
        if (i != i2) {
            ycaVar.f0 = i;
            ycaVar.g0 = i2;
            ldaVar.l2 = true;
            ldaVar.j2 = i;
            i2 = i;
        } else {
            ycaVar.f0 = -1;
            i = -1;
        }
        int i3 = ycaVar.d0;
        int i4 = ycaVar.e0;
        if (i3 != i4) {
            ycaVar.h0 = 0;
            ycaVar.i0 = 0;
            ldaVar.l2 = true;
            int i5 = i3 - i4;
            if (z) {
                ycaVar.i0 = i5;
            } else {
                ycaVar.i0 = 0 - i5;
                i = ycaVar.g0;
            }
            ldaVar.j2 = i;
            i2 = i;
        } else {
            ycaVar.h0 = -1;
        }
        ldaVar.z1.setTopGlowOffset((int) (ldaVar.n2 + i2));
        ldaVar.k1.setTranslationY(ldaVar.n2 + ldaVar.j2);
        ldaVar.K1.setTranslationY(ldaVar.n2 + ldaVar.j2);
        ycaVar.invalidate();
    }
}
