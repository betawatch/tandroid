// default package

import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z32 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t42 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z32(t42 t42Var, byte b) {
        super("translation", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = t42Var;
                super("openProgress", (byte) 0);
                break;
            default:
                this.c = t42Var;
                break;
        }
    }

    @Override // rp
    public final void c(Object obj, float f) {
        float f2;
        byte b = this.b;
        t42 t42Var = this.c;
        switch (b) {
            case 0:
                t42Var.l1 = f;
                h42 h42Var = t42Var.L1;
                if (h42Var != null) {
                    if ((h42Var instanceof o92) || (t42Var.K1 instanceof o92)) {
                        int max = Math.max(h42Var.getWidth(), t42Var.K1.getWidth());
                        boolean z = t42Var.L1 instanceof o92;
                        h42 h42Var2 = t42Var.K1;
                        if (z) {
                            h42Var2.setTranslationX((-max) * f);
                            t42Var.L1.setTranslationX((1.0f - f) * max);
                        } else {
                            h42Var2.setTranslationX(max * f);
                            t42Var.L1.setTranslationX((1.0f - f) * (-max));
                        }
                    } else {
                        h42Var.setAlpha(f);
                        t42Var.K1.setAlpha(1.0f - f);
                        t42Var.L1.D(f);
                        t42Var.K1.D(1.0f - Math.min(1.0f, f / 0.7f));
                        n00 n00Var = t42Var.i3;
                        if (n00Var.m) {
                            n00Var.n = f;
                            n00Var.o = f;
                        }
                    }
                    t42Var.d.invalidate();
                    break;
                }
                break;
            default:
                o32 o32Var = t42Var.F2;
                int childCount = o32Var.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    float f3 = (3 - i) * 32.0f;
                    View childAt = o32Var.getChildAt(i);
                    if (f > f3) {
                        float f4 = f - f3;
                        if (f4 <= 200.0f) {
                            float f5 = f4 / 200.0f;
                            f2 = d93.g.getInterpolation(f5) * 1.1f;
                            childAt.setAlpha(d93.j.getInterpolation(f5));
                        } else {
                            childAt.setAlpha(1.0f);
                            float f6 = f4 - 200.0f;
                            f2 = f6 <= 100.0f ? 1.1f - (d93.i.getInterpolation(f6 / 100.0f) * 0.1f) : 1.0f;
                        }
                    } else {
                        f2 = 0.0f;
                    }
                    if (childAt instanceof k42) {
                        ((k42) childAt).a.setAttachScale(f2);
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
