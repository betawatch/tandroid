// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class z08 {
    public float a;
    public float b;
    public g9b c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ c18 g;

    public z08(c18 c18Var, float f, float f2) {
        this.g = c18Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            g9b g9bVar = new g9b(new tt4(this.a));
            this.c = g9bVar;
            g9bVar.m = ds1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new a40(this, (byte) 7));
            this.c.a(new dz0(this, (byte) 6));
        }
        g9b g9bVar2 = this.c;
        if (!g9bVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            g9bVar2.b = f2;
            g9bVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        g9bVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        g9b g9bVar = this.c;
        return g9bVar != null && g9bVar.f;
    }

    public final void c(float f) {
        this.f = true;
        g9b g9bVar = this.c;
        if (g9bVar != null && g9bVar.f) {
            g9bVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.D1();
    }
}
