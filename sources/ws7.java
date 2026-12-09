// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ws7 {
    public float a;
    public float b;
    public fya c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final /* synthetic */ zs7 g;

    public ws7(zs7 zs7Var, float f, float f2) {
        this.g = zs7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.f = false;
        this.b = f;
        if (this.c == null) {
            fya fyaVar = new fya(new fo4(this.a));
            this.c = fyaVar;
            fyaVar.m = nq1.l(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new q20(this, (byte) 7));
            this.c.a(new qx0(this, (byte) 6));
        }
        fya fyaVar2 = this.c;
        if (!fyaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            fyaVar2.b = f2;
            fyaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        fyaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        if (this.f) {
            return true;
        }
        fya fyaVar = this.c;
        return fyaVar != null && fyaVar.f;
    }

    public final void c(float f) {
        this.f = true;
        fya fyaVar = this.c;
        if (fyaVar != null && fyaVar.f) {
            fyaVar.d();
        }
        if (this.a == f) {
            return;
        }
        this.a = f;
        this.g.x1();
    }
}
