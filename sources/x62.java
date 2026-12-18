// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class x62 {
    public static final qn i = new qn("headerAlpha", (byte) 9);
    public final a a;
    public final z2b b;
    public final y2a c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public x62(a aVar, z2b z2bVar, y2a y2aVar) {
        this.a = aVar;
        this.b = z2bVar;
        this.c = y2aVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        z2b z2bVar = this.b;
        z2bVar.setAlpha(max);
        z2bVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            d42 d42Var = (d42) this.c.b;
            if (f == 0.0f) {
                r32 r32Var = d42Var.L1;
                if (r32Var == null) {
                    r32Var = d42Var.K1;
                }
                d42Var.p1(r32Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                d42Var.D(true);
            }
            m32 m32Var = d42Var.d;
            x22 x22Var = d42Var.P1;
            x22 x22Var2 = d42Var.E2;
            if (m32Var != null) {
                m32Var.invalidate();
            }
            if (x22Var != null && x22Var2 != null) {
                Object tag = x22Var.getTag();
                r32 r32Var2 = d42Var.K1;
                if (tag == null) {
                    if (r32Var2 == null || r32Var2.X()) {
                        x22Var2.setAlpha(1.0f - f);
                        x22Var2.setTranslationY(cm.M(44.0f) * f);
                    }
                    x22Var.setTranslationY(cm.M(48.0f) * f);
                } else if (r32Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (x22Var2.getAlpha() != f3) {
                        x22Var2.setAlpha(f3);
                    }
                }
            }
            w62 w62Var = d42Var.F1;
            if (w62Var == null || d42Var.K1 != w62Var) {
                return;
            }
            w62Var.invalidate();
        }
    }
}
