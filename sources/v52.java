// default package

import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class v52 {
    public static final in i = new in("headerAlpha", (byte) 9);
    public final a a;
    public final ata b;
    public final mhd c;
    public float d;
    public float e;
    public boolean f;
    public boolean g = true;
    public boolean h = true;

    public v52(a aVar, ata ataVar, mhd mhdVar) {
        this.a = aVar;
        this.b = ataVar;
        this.c = mhdVar;
        a();
    }

    public final void a() {
        boolean z = this.h;
        float f = (z || !this.g) ? 0.0f : this.d;
        float max = (z && this.g) ? Math.max(this.d, this.e) : 0.0f;
        a aVar = this.a;
        aVar.setAlpha(f);
        aVar.setVisibility(f > 0.0f ? 0 : 4);
        ata ataVar = this.b;
        ataVar.setAlpha(max);
        ataVar.setVisibility(max > 0.0f ? 0 : 4);
    }

    public final void b(float f) {
        float f2 = this.d;
        if (f2 != f) {
            this.d = f;
            a();
            b32 b32Var = (b32) this.c.a;
            if (f == 0.0f) {
                p22 p22Var = b32Var.I1;
                if (p22Var == null) {
                    p22Var = b32Var.H1;
                }
                b32Var.p1(p22Var);
            }
            if ((f2 < 0.5f) != (f < 0.5f) || f == 0.0f) {
                b32Var.E(true);
            }
            k22 k22Var = b32Var.d;
            v12 v12Var = b32Var.M1;
            v12 v12Var2 = b32Var.B2;
            if (k22Var != null) {
                k22Var.invalidate();
            }
            if (v12Var != null && v12Var2 != null) {
                Object tag = v12Var.getTag();
                p22 p22Var2 = b32Var.H1;
                if (tag == null) {
                    if (p22Var2 == null || p22Var2.X()) {
                        v12Var2.setAlpha(1.0f - f);
                        v12Var2.setTranslationY(ul.M(44.0f) * f);
                    }
                    v12Var.setTranslationY(ul.M(48.0f) * f);
                } else if (p22Var2 == null) {
                    float f3 = f == 0.0f ? 1.0f : 0.0f;
                    if (v12Var2.getAlpha() != f3) {
                        v12Var2.setAlpha(f3);
                    }
                }
            }
            u52 u52Var = b32Var.C1;
            if (u52Var == null || b32Var.H1 != u52Var) {
                return;
            }
            u52Var.invalidate();
        }
    }
}
