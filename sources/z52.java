// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z52 {
    public static final pn i = new pn("headerAlpha", (byte) 9);
    public final a a;
    public final xta b;
    public final fid c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public z52(a aVar, xta xtaVar, fid fidVar) {
        this.a = aVar;
        this.b = xtaVar;
        this.c = fidVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        xta xtaVar = this.b;
        xtaVar.setAlpha(max);
        xtaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            f32 f32Var = (f32) this.c.b;
            if (f == 0.0f) {
                t22 t22Var = f32Var.I1;
                if (t22Var == null) {
                    t22Var = f32Var.H1;
                }
                f32Var.p1(t22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                f32Var.F(true);
            }
            o22 o22Var = f32Var.d;
            z12 z12Var = f32Var.M1;
            z12 z12Var2 = f32Var.B2;
            if (o22Var != null) {
                o22Var.invalidate();
            }
            if (z12Var != null && z12Var2 != null) {
                Object tag = z12Var.getTag();
                t22 t22Var2 = f32Var.H1;
                if (tag == null) {
                    if (t22Var2 == null || t22Var2.X()) {
                        z12Var2.setAlpha(1.0f - f);
                        z12Var2.setTranslationY(bm.M(44.0f) * f);
                    }
                    z12Var.setTranslationY(bm.M(48.0f) * f);
                } else if (t22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (z12Var2.getAlpha() != f3) {
                        z12Var2.setAlpha(f3);
                    }
                }
            }
            y52 y52Var = f32Var.C1;
            if (y52Var == null || f32Var.H1 != y52Var) {
                return;
            }
            y52Var.invalidate();
        }
    }
}
