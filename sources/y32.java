// default package

import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y32 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y32(s42 s42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = s42Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = s42Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        s42 s42Var = this.c;
        switch (b) {
            case 0:
                s42Var.l1 = f;
                g42 g42Var = s42Var.L1;
                if (g42Var != null) {
                    if ((g42Var instanceof n92) || (s42Var.K1 instanceof n92)) {
                        int max = Math.max(g42Var.getWidth(), s42Var.K1.getWidth());
                        boolean z = s42Var.L1 instanceof n92;
                        g42 g42Var2 = s42Var.K1;
                        if (z) {
                            g42Var2.setTranslationX((-max) * f);
                            s42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            g42Var2.setTranslationX(max * f);
                            s42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        g42Var.setAlpha(f);
                        s42Var.K1.setAlpha(1.0f - f);
                        s42Var.L1.D(f);
                        s42Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        n00 n00Var = s42Var.i3;
                        if (n00Var.m) {
                            n00Var.n = f;
                            n00Var.o = f;
                        }
                    }
                    s42Var.d.invalidate();
                    break;
                }
                break;
            default:
                n32 n32Var = s42Var.F2;
                int childCount = n32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = n32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = c93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(c93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (c93.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof j42) {
                        ((j42) childAt).a.setAttachScale(f2);
                    }
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(this.c.l1);
            default:
                return Float.valueOf(0.0f);
        }
    }
}
