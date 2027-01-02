// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x32 {
    public static final eo i = new eo("headerAlpha", (byte) 9);
    public final a a;
    public final sja b;
    public final pk6 c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public x32(a aVar, sja sjaVar, pk6 pk6Var) {
        this.a = aVar;
        this.b = sjaVar;
        this.c = pk6Var;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        sja sjaVar = this.b;
        sjaVar.setAlpha(max);
        sjaVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            f12 f12Var = (f12) this.c.b;
            if (f == 0.0f) {
                t02 t02Var = f12Var.L1;
                if (t02Var == null) {
                    t02Var = f12Var.K1;
                }
                f12Var.p1(t02Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                f12Var.D(true);
            }
            p02 p02Var = f12Var.d;
            c02 c02Var = f12Var.P1;
            c02 c02Var2 = f12Var.E2;
            if (p02Var != null) {
                p02Var.invalidate();
            }
            if (c02Var != null && c02Var2 != null) {
                Object tag = c02Var.getTag();
                t02 t02Var2 = f12Var.K1;
                if (tag == null) {
                    if (t02Var2 == null || t02Var2.X()) {
                        c02Var2.setAlpha(1.0f - f);
                        c02Var2.setTranslationY(pm.M(44.0f) * f);
                    }
                    c02Var.setTranslationY(pm.M(48.0f) * f);
                } else if (t02Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (c02Var2.getAlpha() != f3) {
                        c02Var2.setAlpha(f3);
                    }
                }
            }
            w32 w32Var = f12Var.F1;
            if (w32Var == null || f12Var.K1 != w32Var) {
                return;
            }
            w32Var.invalidate();
        }
    }
}
